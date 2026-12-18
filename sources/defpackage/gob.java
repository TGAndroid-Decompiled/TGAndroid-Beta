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
public final class gob {
    public int a;
    public sr7 b;

    public static void a(int i, long j, ug7 ug7Var, TL_stories.StoryItem storyItem) {
        TLRPC.WebPage webPage;
        TLRPC.Message message = ug7Var.k;
        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
        if ((messageReplyHeader instanceof TLRPC.TL_messageReplyStoryHeader) && messageReplyHeader.story_id == storyItem.id) {
            message.replyStory = b(i, j, storyItem);
        }
        int i2 = ug7Var.D;
        if (i2 == 23 || i2 == 24) {
            TLRPC.TL_messageMediaStory tL_messageMediaStory = new TLRPC.TL_messageMediaStory();
            tL_messageMediaStory.user_id = gl3.n(ug7Var.k.media.peer);
            TLRPC.MessageMedia messageMedia = ug7Var.k.media;
            tL_messageMediaStory.peer = messageMedia.peer;
            tL_messageMediaStory.id = messageMedia.id;
            tL_messageMediaStory.storyItem = b(i, j, storyItem);
            TLRPC.Message message2 = ug7Var.k;
            tL_messageMediaStory.via_mention = message2.media.via_mention;
            message2.media = tL_messageMediaStory;
        }
        TLRPC.MessageMedia messageMedia2 = ug7Var.k.media;
        if (messageMedia2 != null && (webPage = messageMedia2.webpage) != null && webPage.attributes != null) {
            for (int i3 = 0; i3 < ug7Var.k.media.webpage.attributes.size(); i3++) {
                TLRPC.WebPageAttribute webPageAttribute = ug7Var.k.media.webpage.attributes.get(i3);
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
        if (!storyItem.pinned && z && j != 0 && j != ztc.h(i).n) {
            TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
            tL_storyItemDeleted.id = storyItem.id;
            return tL_storyItemDeleted;
        }
        return storyItem;
    }

    public static int d(ug7 ug7Var) {
        TLRPC.WebPage webPage;
        int i = ug7Var.D;
        if (i != 23 && i != 24) {
            TLRPC.MessageMedia messageMedia = ug7Var.k.media;
            if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                for (int i2 = 0; i2 < ug7Var.k.media.webpage.attributes.size(); i2++) {
                    TLRPC.WebPageAttribute webPageAttribute = ug7Var.k.media.webpage.attributes.get(i2);
                    if (webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) {
                        return ((TLRPC.TL_webPageAttributeStory) webPageAttribute).id;
                    }
                }
            }
            return ug7Var.k.reply_to.story_id;
        }
        return ug7Var.k.media.id;
    }

    public final void c(cu6 cu6Var, Runnable runnable, int i, boolean z, lbc lbcVar) {
        gob gobVar = this;
        lbc lbcVar2 = lbcVar;
        int i2 = gobVar.a;
        if (cu6Var == null) {
            runnable.run();
            return;
        }
        ArrayList arrayList = new ArrayList();
        kbc d = lbc.d(lbcVar2, "fillMessagesWithStories: applying stories for existing array");
        int i3 = 0;
        while (i3 < cu6Var.m()) {
            long j = cu6Var.j(i3);
            ArrayList arrayList2 = (ArrayList) cu6Var.n(i3);
            int i4 = 0;
            while (i4 < arrayList2.size()) {
                ug7 ug7Var = (ug7) arrayList2.get(i4);
                TL_stories.StoryItem e = gobVar.e(d(ug7Var), j);
                if (e != null && !(e instanceof TL_stories.TL_storyItemSkipped)) {
                    a(i2, j, ug7Var, e);
                    arrayList.add(ug7Var);
                    arrayList2.remove(i4);
                    i4--;
                    if (arrayList2.isEmpty()) {
                        Object[] objArr = cu6Var.c;
                        Object obj = objArr[i3];
                        Object obj2 = w0e.a;
                        if (obj != obj2) {
                            objArr[i3] = obj2;
                            cu6Var.a = true;
                        }
                        i3--;
                    }
                }
                i4++;
            }
            i3++;
        }
        lbc.a(d);
        if (z) {
            gobVar.j(arrayList);
        }
        if (!cu6Var.i()) {
            int[] iArr = {cu6Var.m()};
            int i5 = 0;
            while (i5 < cu6Var.m()) {
                long j2 = cu6Var.j(i5);
                ArrayList arrayList3 = (ArrayList) cu6Var.n(i5);
                TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                tL_stories_getStoriesByID.peer = ep7.s1(i2).j1(j2);
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(d((ug7) arrayList3.get(i6))));
                }
                StringBuilder o = wz8.o(j2, "fillMessagesWithStories: getStoriesByID did=", " ids=");
                o.append(TextUtils.join(",", tL_stories_getStoriesByID.id));
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_stories_getStoriesByID, new f27(gobVar, lbc.d(lbcVar2, o.toString()), arrayList3, j2, z, lbcVar2, iArr, runnable));
                if (i != 0) {
                    ConnectionsManager.getInstance(i2).bindRequestToGuid(sendRequest, i);
                }
                i5++;
                gobVar = this;
                lbcVar2 = lbcVar;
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
                    upb.a(storyItem, byteBufferValue2);
                }
                if (byteBufferValue2 != null) {
                    byteBufferValue2.reuse();
                }
            }
            queryFinalized.dispose();
            return storyItem;
        } catch (SQLiteException e) {
            pj4.g(e, true);
            return storyItem;
        }
    }

    public final void f(defpackage.bnb r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gob.f(bnb):void");
    }

    public final void g(long j, TL_stories.PeerStories peerStories) {
        SQLiteDatabase sQLiteDatabase = this.b.b;
        if (peerStories != null) {
            try {
                ArrayList<TL_stories.StoryItem> arrayList = peerStories.stories;
                SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
                for (int i = 0; i < arrayList.size(); i++) {
                    executeFast.requery();
                    TL_stories.StoryItem storyItem = arrayList.get(i);
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        pj4.d("try write deleted story");
                    } else {
                        executeFast.bindLong(1, j);
                        executeFast.bindLong(2, storyItem.id);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                        storyItem.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(3, nativeByteBuffer);
                        NativeByteBuffer b = upb.b(storyItem);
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
                sQLiteDatabase.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + peerStories.max_read_id + ")").stepThis().dispose();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final void h(long j, TL_stories.StoryItem storyItem) {
        try {
            SQLitePreparedStatement executeFast = this.b.b.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
            if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                pj4.d("putStoryInternal: try write deleted story");
                return;
            }
            executeFast.bindLong(1, j);
            executeFast.bindLong(2, storyItem.id);
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
            storyItem.serializeToStream(nativeByteBuffer);
            executeFast.bindByteBuffer(3, nativeByteBuffer);
            NativeByteBuffer b = upb.b(storyItem);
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
            pj4.g(e, true);
        }
    }

    public final void i(int i, long j) {
        TL_stories.PeerStories peerStories;
        TL_stories.PeerStories peerStories2;
        sr7 sr7Var = this.b;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i3 = this.a;
        if (i2 > 0) {
            TLRPC.UserFull Y1 = ep7.s1(i3).Y1(j);
            if (Y1 != null && (peerStories2 = Y1.stories) != null) {
                peerStories2.max_read_id = i;
                sr7Var.p2(Y1, false);
            }
        } else {
            TLRPC.ChatFull N0 = ep7.s1(i3).N0(-j);
            if (N0 != null && (peerStories = N0.stories) != null) {
                peerStories.max_read_id = i;
                sr7Var.S1(N0, false);
            }
        }
        sr7Var.a.b(new eob(this, j, i, (byte) 1));
    }

    public final void j(List list) {
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        sr7 sr7Var = this.b;
        try {
            SQLiteDatabase sQLiteDatabase = sr7Var.b;
            if (!list.isEmpty()) {
                SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("UPDATE messages_v2 SET replydata = ? WHERE mid = ? AND uid = ?");
                SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("UPDATE messages_topics SET replydata = ? WHERE mid = ? AND uid = ?");
                SQLitePreparedStatement executeFast3 = sQLiteDatabase.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                SQLitePreparedStatement executeFast4 = sQLiteDatabase.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                for (int i = 0; i < list.size(); i++) {
                    ug7 ug7Var = (ug7) list.get(i);
                    for (int i2 = 0; i2 < 2; i2++) {
                        if (ug7Var.k.replyStory != null) {
                            if (i2 == 0) {
                                sQLitePreparedStatement2 = executeFast;
                            } else {
                                sQLitePreparedStatement2 = executeFast2;
                            }
                            if (sQLitePreparedStatement2 != null) {
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ug7Var.k.replyStory.getObjectSize());
                                ug7Var.k.replyStory.serializeToStream(nativeByteBuffer);
                                sQLitePreparedStatement2.requery();
                                sQLitePreparedStatement2.bindByteBuffer(1, nativeByteBuffer);
                                sQLitePreparedStatement2.bindInteger(2, ug7Var.f1());
                                sQLitePreparedStatement2.bindLong(3, ug7.B0(ug7Var.k));
                                sQLitePreparedStatement2.step();
                            }
                        } else {
                            if (i2 == 0) {
                                sQLitePreparedStatement = executeFast3;
                            } else {
                                sQLitePreparedStatement = executeFast4;
                            }
                            if (sQLitePreparedStatement != null) {
                                NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(ug7Var.k.getObjectSize());
                                ug7Var.k.serializeToStream(nativeByteBuffer2);
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer2);
                                sQLitePreparedStatement.bindInteger(2, ug7Var.f1());
                                sQLitePreparedStatement.bindLong(3, ug7.B0(ug7Var.k));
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
            sr7Var.p(th, true);
        }
    }

    public final void k(long j, TL_stories.StoryItem storyItem) {
        if (j == 0) {
            return;
        }
        this.b.a.b(new exa(this, j, storyItem, (byte) 7));
    }

    public final void l(long j, TL_stories.StoryItem storyItem) {
        if (j != 0 && storyItem != null) {
            if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                pj4.d("StoriesStorage: try write deleted story");
            }
            if (mob.w(this.a, storyItem)) {
                pj4.d("StoriesStorage: try write expired story");
            }
            try {
                SQLitePreparedStatement executeFast = this.b.b.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
                executeFast.requery();
                executeFast.bindLong(1, j);
                executeFast.bindLong(2, storyItem.id);
                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                storyItem.serializeToStream(nativeByteBuffer);
                executeFast.bindByteBuffer(3, nativeByteBuffer);
                NativeByteBuffer b = upb.b(storyItem);
                if (b != null) {
                    executeFast.bindByteBuffer(4, b);
                    b.reuse();
                } else {
                    executeFast.bindNull(4);
                }
                executeFast.step();
                nativeByteBuffer.reuse();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }
}
