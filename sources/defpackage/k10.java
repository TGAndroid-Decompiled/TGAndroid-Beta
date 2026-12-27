package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class k10 implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public k10(wpa wpaVar, vh7 vh7Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 10;
        this.d = wpaVar;
        this.e = vh7Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        boolean z2;
        at7 at7Var = (at7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        fv6 fv6Var = at7Var.N;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                at7Var.b.beginTransaction();
                executeFast = at7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (arrayList != null) {
                int size = arrayList.size();
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    j3c j3cVar = (j3c) arrayList.get(i2);
                    long n = dm3.n(j3cVar.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, j3cVar.folder_id);
                    if (j3cVar.folder_id == 1) {
                        z2 = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    fv6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z2 = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    m4c m4cVar = (m4c) arrayList2.get(i3);
                    long m = dm3.m(m4cVar.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, m4cVar.folder_id);
                    if (m4cVar.folder_id == 1) {
                        z2 = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    fv6Var.l(m);
                }
            } else {
                executeFast.requery();
                executeFast.bindInteger(1, i);
                if (i == 1) {
                    z = true;
                } else {
                    z = false;
                }
                executeFast.bindInteger(2, 0);
                executeFast.bindLong(3, j);
                executeFast.step();
                z2 = z;
            }
            executeFast.dispose();
            at7Var.b.commitTransaction();
            if (!z2) {
                at7Var.m(1);
            }
            at7Var.y1(false);
            SQLiteDatabase sQLiteDatabase = at7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            at7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = at7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = at7Var.b;
            if (sQLiteDatabase3 != null) {
                sQLiteDatabase3.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
            throw th;
        }
    }

    private final void b() {
        TL_stories.StoryItem storyItem;
        npb npbVar = (npb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = npbVar.a;
        HashSet hashSet = npbVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            kq7.w1(i).q4(tL_stories_stories.users, false);
            kq7.w1(i).j4(tL_stories_stories.chats, false);
            for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                if (tL_stories_stories.stories.get(i3).id == i2) {
                    storyItem = tL_stories_stories.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        npbVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            ?? tLObject2 = new TLObject();
            tLObject2.peer = kq7.w1(i).C1(j);
            tLObject2.story = storyItem;
            npbVar.b0(tLObject2);
            return;
        }
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (str2.endsWith(":" + j + ":" + i2)) {
                hashSet.remove(str2);
                break;
            }
        }
        hashSet.add(str);
        npbVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void c() {
        String str;
        String str2;
        qnd qndVar = (qnd) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        fv6 fv6Var = qndVar.l;
        fv6 fv6Var2 = qndVar.k;
        fv6 fv6Var3 = qndVar.j;
        if (this.c == qndVar.c) {
            long j = this.b;
            fv6Var3.k(j, arrayList);
            fv6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) fv6Var.f(j);
            fv6Var.l(j);
            if (j == qndVar.d) {
                ta7 ta7Var = qndVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) fv6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) fv6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        ta7Var.v0(arrayList5);
                        ga7 ga7Var = (ga7) ta7Var.b;
                        if (dm3.D(j)) {
                            TLRPC.User user = (TLRPC.User) qndVar.h.f(j);
                            if (user != null) {
                                str2 = b03.m(0, user.first_name, user.last_name);
                            } else {
                                str2 = "DELETED USER";
                            }
                            ga7Var.a.setQueueTitle(str2);
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) qndVar.i.f(-j);
                            if (chat != null) {
                                str = chat.title;
                            } else {
                                str = "DELETED CHAT";
                            }
                            ga7Var.a.setQueueTitle(str);
                        }
                        vh7 vh7Var = (vh7) arrayList4.get(0);
                        bl3 bl3Var = new bl3((byte) 21);
                        bl3Var.V((long) (vh7Var.P0() * 1000.0d));
                        bl3Var.X("android.media.metadata.ARTIST", vh7Var.A1(true));
                        bl3Var.X("android.media.metadata.TITLE", vh7Var.C1(true));
                        ta7Var.t0(new MediaMetadataCompat((Bundle) bl3Var.b));
                    }
                }
            }
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    ((Runnable) arrayList3.get(i)).run();
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k10.run():void");
    }

    public k10(qs0 qs0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = qs0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public k10(Context context, int i, d55 d55Var, long j, d85 d85Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = d55Var;
        this.b = j;
        this.f = d85Var;
    }

    public k10(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public k10(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public k10(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public k10(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
