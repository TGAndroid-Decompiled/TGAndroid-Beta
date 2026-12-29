package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class igb {
    public int a;
    public cn7 b;

    public static void a(int i, long j, dc7 dc7Var, TL_stories.StoryItem storyItem) {
        d5d d5dVar;
        TLRPC.Message message = dc7Var.k;
        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
        if ((messageReplyHeader instanceof TLRPC.TL_messageReplyStoryHeader) && messageReplyHeader.story_id == storyItem.id) {
            message.replyStory = b(i, j, storyItem);
        }
        int i2 = dc7Var.D;
        if (i2 == 23 || i2 == 24) {
            TLRPC.TL_messageMediaStory tL_messageMediaStory = new TLRPC.TL_messageMediaStory();
            tL_messageMediaStory.user_id = gj3.n(dc7Var.k.media.peer);
            TLRPC.MessageMedia messageMedia = dc7Var.k.media;
            tL_messageMediaStory.peer = messageMedia.peer;
            tL_messageMediaStory.id = messageMedia.id;
            tL_messageMediaStory.storyItem = b(i, j, storyItem);
            TLRPC.Message message2 = dc7Var.k;
            tL_messageMediaStory.via_mention = message2.media.via_mention;
            message2.media = tL_messageMediaStory;
        }
        TLRPC.MessageMedia messageMedia2 = dc7Var.k.media;
        if (messageMedia2 != null && (d5dVar = messageMedia2.webpage) != null && d5dVar.attributes != null) {
            for (int i3 = 0; i3 < dc7Var.k.media.webpage.attributes.size(); i3++) {
                TLRPC.WebPageAttribute webPageAttribute = dc7Var.k.media.webpage.attributes.get(i3);
                if (webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) {
                    TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPageAttribute;
                    if (tL_webPageAttributeStory.id == storyItem.id) {
                        webPageAttribute.flags |= 1;
                        tL_webPageAttributeStory.storyItem = b(i, j, storyItem);
                    }
                }
            }
        }
    }

    public static TL_stories.StoryItem b(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
            return storyItem;
        }
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        int i2 = storyItem.expire_date;
        boolean z = false;
        if (i2 <= 0 ? currentTime - storyItem.date > 86400 : currentTime > i2) {
            z = true;
        }
        if (!storyItem.pinned && z && j != 0 && j != t9f.h(i).n) {
            TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
            tL_storyItemDeleted.id = storyItem.id;
            return tL_storyItemDeleted;
        }
        return storyItem;
    }

    public static int d(dc7 dc7Var) {
        d5d d5dVar;
        int i = dc7Var.D;
        if (i != 23 && i != 24) {
            TLRPC.MessageMedia messageMedia = dc7Var.k.media;
            if (messageMedia != null && (d5dVar = messageMedia.webpage) != null && d5dVar.attributes != null) {
                for (int i2 = 0; i2 < dc7Var.k.media.webpage.attributes.size(); i2++) {
                    TLRPC.WebPageAttribute webPageAttribute = dc7Var.k.media.webpage.attributes.get(i2);
                    if (webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) {
                        return ((TLRPC.TL_webPageAttributeStory) webPageAttribute).id;
                    }
                }
            }
            return dc7Var.k.reply_to.story_id;
        }
        return dc7Var.k.media.id;
    }

    public final void c(sp6 sp6Var, Runnable runnable, int i, boolean z, xqe xqeVar) {
        igb igbVar = this;
        xqe xqeVar2 = xqeVar;
        int i2 = igbVar.a;
        if (sp6Var == null) {
            runnable.run();
            return;
        }
        ArrayList arrayList = new ArrayList();
        wqe d = xqe.d(xqeVar2, "fillMessagesWithStories: applying stories for existing array");
        int i3 = 0;
        while (i3 < sp6Var.m()) {
            long j = sp6Var.j(i3);
            ArrayList arrayList2 = (ArrayList) sp6Var.n(i3);
            int i4 = 0;
            while (i4 < arrayList2.size()) {
                dc7 dc7Var = (dc7) arrayList2.get(i4);
                TL_stories.StoryItem e = igbVar.e(d(dc7Var), j);
                if (e != null && !(e instanceof TL_stories.TL_storyItemSkipped)) {
                    a(i2, j, dc7Var, e);
                    arrayList.add(dc7Var);
                    arrayList2.remove(i4);
                    i4--;
                    if (arrayList2.isEmpty()) {
                        Object[] objArr = sp6Var.c;
                        Object obj = objArr[i3];
                        Object obj2 = wgg.a;
                        if (obj != obj2) {
                            objArr[i3] = obj2;
                            sp6Var.a = true;
                        }
                        i3--;
                    }
                }
                i4++;
            }
            i3++;
        }
        xqe.a(d);
        if (z) {
            igbVar.j(arrayList);
        }
        if (!sp6Var.i()) {
            int[] iArr = {sp6Var.m()};
            int i5 = 0;
            while (i5 < sp6Var.m()) {
                long j2 = sp6Var.j(i5);
                ArrayList arrayList3 = (ArrayList) sp6Var.n(i5);
                kde kdeVar = new kde();
                kdeVar.peer = mk7.w1(i2).n1(j2);
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    kdeVar.id.add(Integer.valueOf(d((dc7) arrayList3.get(i6))));
                }
                StringBuilder o = nu8.o(j2, "fillMessagesWithStories: getStoriesByID did=", " ids=");
                o.append(TextUtils.join(",", kdeVar.id));
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(kdeVar, new tx6(igbVar, xqe.d(xqeVar2, o.toString()), arrayList3, j2, z, xqeVar2, iArr, runnable));
                if (i != 0) {
                    ConnectionsManager.getInstance(i2).bindRequestToGuid(sendRequest, i);
                }
                i5++;
                igbVar = this;
                xqeVar2 = xqeVar;
            }
            return;
        }
        runnable.run();
    }

    public final TL_stories.StoryItem e(int i, long j) {
        SQLiteDatabase sQLiteDatabase = this.b.b;
        TL_stories.StoryItem storyItem = null;
        try {
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + j + " AND story_id = " + i, new Object[0]);
            if (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                if (byteBufferValue != null) {
                    storyItem = TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true);
                    storyItem.dialogId = j;
                    byteBufferValue.reuse();
                }
                if (storyItem != null) {
                    zhb.a(storyItem, byteBufferValue2);
                }
                if (byteBufferValue2 != null) {
                    byteBufferValue2.reuse();
                }
            }
            queryFinalized.dispose();
            return storyItem;
        } catch (SQLiteException e) {
            ug4.g(e, true);
            return storyItem;
        }
    }

    public final void f(defpackage.cfb r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.igb.f(cfb):void");
    }

    public final void g(long j, flc flcVar) {
        SQLiteDatabase sQLiteDatabase = this.b.b;
        if (flcVar != null) {
            try {
                ArrayList<TL_stories.StoryItem> arrayList = flcVar.stories;
                SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
                for (int i = 0; i < arrayList.size(); i++) {
                    executeFast.requery();
                    TL_stories.StoryItem storyItem = arrayList.get(i);
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        ug4.d("try write deleted story");
                    } else {
                        executeFast.bindLong(1, j);
                        executeFast.bindLong(2, storyItem.id);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                        storyItem.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(3, nativeByteBuffer);
                        NativeByteBuffer b = zhb.b(storyItem);
                        if (b != null) {
                            executeFast.bindByteBuffer(4, b);
                            b.reuse();
                        } else {
                            executeFast.bindNull(4);
                        }
                        executeFast.step();
                        nativeByteBuffer.reuse();
                    }
                }
                executeFast.dispose();
                Locale locale = Locale.US;
                sQLiteDatabase.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + flcVar.max_read_id + ")").stepThis().dispose();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final void h(long j, TL_stories.StoryItem storyItem) {
        try {
            SQLitePreparedStatement executeFast = this.b.b.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
            if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                ug4.d("putStoryInternal: try write deleted story");
                return;
            }
            executeFast.bindLong(1, j);
            executeFast.bindLong(2, storyItem.id);
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
            storyItem.serializeToStream(nativeByteBuffer);
            executeFast.bindByteBuffer(3, nativeByteBuffer);
            NativeByteBuffer b = zhb.b(storyItem);
            if (b != null) {
                executeFast.bindByteBuffer(4, b);
                b.reuse();
            } else {
                executeFast.bindNull(4);
            }
            executeFast.step();
            nativeByteBuffer.reuse();
            executeFast.dispose();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void i(int i, long j) {
        flc flcVar;
        flc flcVar2;
        cn7 cn7Var = this.b;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i3 = this.a;
        if (i2 > 0) {
            l2d c2 = mk7.w1(i3).c2(j);
            if (c2 != null && (flcVar2 = c2.stories) != null) {
                flcVar2.max_read_id = i;
                cn7Var.r2(c2, false);
            }
        } else {
            dxb P0 = mk7.w1(i3).P0(-j);
            if (P0 != null && (flcVar = P0.stories) != null) {
                flcVar.max_read_id = i;
                cn7Var.U1(P0, false);
            }
        }
        cn7Var.a.b(new ggb(this, j, i, (byte) 1));
    }

    public final void j(List list) {
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        cn7 cn7Var = this.b;
        try {
            SQLiteDatabase sQLiteDatabase = cn7Var.b;
            if (!list.isEmpty()) {
                SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("UPDATE messages_v2 SET replydata = ? WHERE mid = ? AND uid = ?");
                SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("UPDATE messages_topics SET replydata = ? WHERE mid = ? AND uid = ?");
                SQLitePreparedStatement executeFast3 = sQLiteDatabase.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                SQLitePreparedStatement executeFast4 = sQLiteDatabase.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                for (int i = 0; i < list.size(); i++) {
                    dc7 dc7Var = (dc7) list.get(i);
                    for (int i2 = 0; i2 < 2; i2++) {
                        if (dc7Var.k.replyStory != null) {
                            if (i2 == 0) {
                                sQLitePreparedStatement2 = executeFast;
                            } else {
                                sQLitePreparedStatement2 = executeFast2;
                            }
                            if (sQLitePreparedStatement2 != null) {
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dc7Var.k.replyStory.getObjectSize());
                                dc7Var.k.replyStory.serializeToStream(nativeByteBuffer);
                                sQLitePreparedStatement2.requery();
                                sQLitePreparedStatement2.bindByteBuffer(1, nativeByteBuffer);
                                sQLitePreparedStatement2.bindInteger(2, dc7Var.j1());
                                sQLitePreparedStatement2.bindLong(3, dc7.E0(dc7Var.k));
                                sQLitePreparedStatement2.step();
                            }
                        } else {
                            if (i2 == 0) {
                                sQLitePreparedStatement = executeFast3;
                            } else {
                                sQLitePreparedStatement = executeFast4;
                            }
                            if (sQLitePreparedStatement != null) {
                                NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(dc7Var.k.getObjectSize());
                                dc7Var.k.serializeToStream(nativeByteBuffer2);
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer2);
                                sQLitePreparedStatement.bindInteger(2, dc7Var.j1());
                                sQLitePreparedStatement.bindLong(3, dc7.E0(dc7Var.k));
                                sQLitePreparedStatement.step();
                            }
                        }
                    }
                }
                executeFast.dispose();
                executeFast2.dispose();
                executeFast3.dispose();
                executeFast4.dispose();
            }
        } catch (Throwable th) {
            cn7Var.p(th, true);
        }
    }

    public final void k(long j, TL_stories.StoryItem storyItem) {
        if (j == 0) {
            return;
        }
        this.b.a.b(new l3a(this, j, storyItem, (byte) 8));
    }

    public final void l(long j, TL_stories.StoryItem storyItem) {
        if (j != 0 && storyItem != null) {
            if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                ug4.d("StoriesStorage: try write deleted story");
            }
            if (mgb.w(this.a, storyItem)) {
                ug4.d("StoriesStorage: try write expired story");
            }
            try {
                SQLitePreparedStatement executeFast = this.b.b.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
                executeFast.requery();
                executeFast.bindLong(1, j);
                executeFast.bindLong(2, storyItem.id);
                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                storyItem.serializeToStream(nativeByteBuffer);
                executeFast.bindByteBuffer(3, nativeByteBuffer);
                NativeByteBuffer b = zhb.b(storyItem);
                if (b != null) {
                    executeFast.bindByteBuffer(4, b);
                    b.reuse();
                } else {
                    executeFast.bindNull(4);
                }
                executeFast.step();
                nativeByteBuffer.reuse();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }
}
