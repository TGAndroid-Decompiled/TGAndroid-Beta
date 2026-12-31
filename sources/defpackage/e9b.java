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
public final class e9b {
    public int a;
    public wi7 b;

    public static void a(int i, long j, z77 z77Var, e0d e0dVar) {
        tcd tcdVar;
        fac facVar = z77Var.k;
        ihc ihcVar = facVar.reply_to;
        if ((ihcVar instanceof phc) && ihcVar.story_id == e0dVar.id) {
            facVar.replyStory = b(i, j, e0dVar);
        }
        int i2 = z77Var.D;
        if (i2 == 23 || i2 == 24) {
            p77 p77Var = new p77((byte) 0);
            p77Var.user_id = nth.n(z77Var.k.media.peer);
            mfc mfcVar = z77Var.k.media;
            p77Var.peer = mfcVar.peer;
            p77Var.id = mfcVar.id;
            p77Var.storyItem = b(i, j, e0dVar);
            fac facVar2 = z77Var.k;
            p77Var.via_mention = facVar2.media.via_mention;
            facVar2.media = p77Var;
        }
        mfc mfcVar2 = z77Var.k.media;
        if (mfcVar2 != null && (tcdVar = mfcVar2.webpage) != null && tcdVar.attributes != null) {
            for (int i3 = 0; i3 < z77Var.k.media.webpage.attributes.size(); i3++) {
                ucd ucdVar = z77Var.k.media.webpage.attributes.get(i3);
                if (ucdVar instanceof zcd) {
                    zcd zcdVar = (zcd) ucdVar;
                    if (zcdVar.id == e0dVar.id) {
                        ucdVar.flags |= 1;
                        zcdVar.storyItem = b(i, j, e0dVar);
                    }
                }
            }
        }
    }

    public static e0d b(int i, long j, e0d e0dVar) {
        if (e0dVar instanceof g0d) {
            return e0dVar;
        }
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        int i2 = e0dVar.expire_date;
        boolean z = false;
        if (i2 <= 0 ? currentTime - e0dVar.date > 86400 : currentTime > i2) {
            z = true;
        }
        if (!e0dVar.pinned && z && j != 0 && j != zhf.h(i).n) {
            e0d e0dVar2 = new e0d();
            e0dVar2.id = e0dVar.id;
            return e0dVar2;
        }
        return e0dVar;
    }

    public static int d(z77 z77Var) {
        tcd tcdVar;
        int i = z77Var.D;
        if (i != 23 && i != 24) {
            mfc mfcVar = z77Var.k.media;
            if (mfcVar != null && (tcdVar = mfcVar.webpage) != null && tcdVar.attributes != null) {
                for (int i2 = 0; i2 < z77Var.k.media.webpage.attributes.size(); i2++) {
                    ucd ucdVar = z77Var.k.media.webpage.attributes.get(i2);
                    if (ucdVar instanceof zcd) {
                        return ((zcd) ucdVar).id;
                    }
                }
            }
            return z77Var.k.reply_to.story_id;
        }
        return z77Var.k.media.id;
    }

    public final void c(bm6 bm6Var, Runnable runnable, int i, boolean z, uze uzeVar) {
        e9b e9bVar = this;
        uze uzeVar2 = uzeVar;
        int i2 = e9bVar.a;
        if (bm6Var == null) {
            runnable.run();
            return;
        }
        ArrayList arrayList = new ArrayList();
        tze d = uze.d(uzeVar2, "fillMessagesWithStories: applying stories for existing array");
        int i3 = 0;
        while (i3 < bm6Var.m()) {
            long j = bm6Var.j(i3);
            ArrayList arrayList2 = (ArrayList) bm6Var.n(i3);
            int i4 = 0;
            while (i4 < arrayList2.size()) {
                z77 z77Var = (z77) arrayList2.get(i4);
                e0d e = e9bVar.e(d(z77Var), j);
                if (e != null && !(e instanceof h0d)) {
                    a(i2, j, z77Var, e);
                    arrayList.add(z77Var);
                    arrayList2.remove(i4);
                    i4--;
                    if (arrayList2.isEmpty()) {
                        Object[] objArr = bm6Var.c;
                        Object obj = objArr[i3];
                        Object obj2 = mog.a;
                        if (obj != obj2) {
                            objArr[i3] = obj2;
                            bm6Var.a = true;
                        }
                        i3--;
                    }
                }
                i4++;
            }
            i3++;
        }
        uze.a(d);
        if (z) {
            e9bVar.j(arrayList);
        }
        if (!bm6Var.i()) {
            int[] iArr = {bm6Var.m()};
            int i5 = 0;
            while (i5 < bm6Var.m()) {
                long j2 = bm6Var.j(i5);
                ArrayList arrayList3 = (ArrayList) bm6Var.n(i5);
                lme lmeVar = new lme();
                lmeVar.peer = gg7.w1(i2).n1(j2);
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    lmeVar.id.add(Integer.valueOf(d((z77) arrayList3.get(i6))));
                }
                StringBuilder o = qp8.o(j2, "fillMessagesWithStories: getStoriesByID did=", " ids=");
                o.append(TextUtils.join(",", lmeVar.id));
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(lmeVar, new yt6(e9bVar, uze.d(uzeVar2, o.toString()), arrayList3, j2, z, uzeVar2, iArr, runnable));
                if (i != 0) {
                    ConnectionsManager.getInstance(i2).bindRequestToGuid(sendRequest, i);
                }
                i5++;
                e9bVar = this;
                uzeVar2 = uzeVar;
            }
            return;
        }
        runnable.run();
    }

    public final e0d e(int i, long j) {
        SQLiteDatabase sQLiteDatabase = this.b.b;
        e0d e0dVar = null;
        try {
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + j + " AND story_id = " + i, new Object[0]);
            if (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                if (byteBufferValue != null) {
                    e0dVar = e0d.a(byteBufferValue, byteBufferValue.readInt32(true), true);
                    e0dVar.dialogId = j;
                    byteBufferValue.reuse();
                }
                if (e0dVar != null) {
                    vab.a(e0dVar, byteBufferValue2);
                }
                if (byteBufferValue2 != null) {
                    byteBufferValue2.reuse();
                }
            }
            queryFinalized.dispose();
            return e0dVar;
        } catch (SQLiteException e) {
            qe4.g(e, true);
            return e0dVar;
        }
    }

    public final void f(defpackage.z7b r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e9b.f(z7b):void");
    }

    public final void g(long j, qnc qncVar) {
        SQLiteDatabase sQLiteDatabase = this.b.b;
        if (qncVar != null) {
            try {
                ArrayList<e0d> arrayList = qncVar.stories;
                SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
                for (int i = 0; i < arrayList.size(); i++) {
                    executeFast.requery();
                    e0d e0dVar = arrayList.get(i);
                    if (e0dVar instanceof g0d) {
                        qe4.d("try write deleted story");
                    } else {
                        executeFast.bindLong(1, j);
                        executeFast.bindLong(2, e0dVar.id);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(e0dVar.getObjectSize());
                        e0dVar.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(3, nativeByteBuffer);
                        NativeByteBuffer b = vab.b(e0dVar);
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
                sQLiteDatabase.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + qncVar.max_read_id + ")").stepThis().dispose();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public final void h(long j, e0d e0dVar) {
        try {
            SQLitePreparedStatement executeFast = this.b.b.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
            if (e0dVar instanceof g0d) {
                qe4.d("putStoryInternal: try write deleted story");
                return;
            }
            executeFast.bindLong(1, j);
            executeFast.bindLong(2, e0dVar.id);
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(e0dVar.getObjectSize());
            e0dVar.serializeToStream(nativeByteBuffer);
            executeFast.bindByteBuffer(3, nativeByteBuffer);
            NativeByteBuffer b = vab.b(e0dVar);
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
            qe4.g(e, true);
        }
    }

    public final void i(int i, long j) {
        qnc qncVar;
        qnc qncVar2;
        wi7 wi7Var = this.b;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i3 = this.a;
        if (i2 > 0) {
            t8d c2 = gg7.w1(i3).c2(j);
            if (c2 != null && (qncVar2 = c2.stories) != null) {
                qncVar2.max_read_id = i;
                wi7Var.r2(c2, false);
            }
        } else {
            lqb P0 = gg7.w1(i3).P0(-j);
            if (P0 != null && (qncVar = P0.stories) != null) {
                qncVar.max_read_id = i;
                wi7Var.U1(P0, false);
            }
        }
        wi7Var.a.b(new c9b(this, j, i, (byte) 1));
    }

    public final void j(List list) {
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        wi7 wi7Var = this.b;
        try {
            SQLiteDatabase sQLiteDatabase = wi7Var.b;
            if (!list.isEmpty()) {
                SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("UPDATE messages_v2 SET replydata = ? WHERE mid = ? AND uid = ?");
                SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("UPDATE messages_topics SET replydata = ? WHERE mid = ? AND uid = ?");
                SQLitePreparedStatement executeFast3 = sQLiteDatabase.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                SQLitePreparedStatement executeFast4 = sQLiteDatabase.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                for (int i = 0; i < list.size(); i++) {
                    z77 z77Var = (z77) list.get(i);
                    for (int i2 = 0; i2 < 2; i2++) {
                        if (z77Var.k.replyStory != null) {
                            if (i2 == 0) {
                                sQLitePreparedStatement2 = executeFast;
                            } else {
                                sQLitePreparedStatement2 = executeFast2;
                            }
                            if (sQLitePreparedStatement2 != null) {
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(z77Var.k.replyStory.getObjectSize());
                                z77Var.k.replyStory.serializeToStream(nativeByteBuffer);
                                sQLitePreparedStatement2.requery();
                                sQLitePreparedStatement2.bindByteBuffer(1, nativeByteBuffer);
                                sQLitePreparedStatement2.bindInteger(2, z77Var.j1());
                                sQLitePreparedStatement2.bindLong(3, z77.E0(z77Var.k));
                                sQLitePreparedStatement2.step();
                            }
                        } else {
                            if (i2 == 0) {
                                sQLitePreparedStatement = executeFast3;
                            } else {
                                sQLitePreparedStatement = executeFast4;
                            }
                            if (sQLitePreparedStatement != null) {
                                NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(z77Var.k.getObjectSize());
                                z77Var.k.serializeToStream(nativeByteBuffer2);
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer2);
                                sQLitePreparedStatement.bindInteger(2, z77Var.j1());
                                sQLitePreparedStatement.bindLong(3, z77.E0(z77Var.k));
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
            wi7Var.p(th, true);
        }
    }

    public final void k(long j, e0d e0dVar) {
        if (j == 0) {
            return;
        }
        this.b.a.b(new nx9(this, j, e0dVar, (byte) 8));
    }

    public final void l(long j, e0d e0dVar) {
        if (j != 0 && e0dVar != null) {
            if (e0dVar instanceof g0d) {
                qe4.d("StoriesStorage: try write deleted story");
            }
            if (h9b.w(this.a, e0dVar)) {
                qe4.d("StoriesStorage: try write expired story");
            }
            try {
                SQLitePreparedStatement executeFast = this.b.b.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
                executeFast.requery();
                executeFast.bindLong(1, j);
                executeFast.bindLong(2, e0dVar.id);
                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(e0dVar.getObjectSize());
                e0dVar.serializeToStream(nativeByteBuffer);
                executeFast.bindByteBuffer(3, nativeByteBuffer);
                NativeByteBuffer b = vab.b(e0dVar);
                if (b != null) {
                    executeFast.bindByteBuffer(4, b);
                    b.reuse();
                } else {
                    executeFast.bindNull(4);
                }
                executeFast.step();
                nativeByteBuffer.reuse();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }
}
