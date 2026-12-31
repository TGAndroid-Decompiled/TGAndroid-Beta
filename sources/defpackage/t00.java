package defpackage;

import android.content.Context;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
public final class t00 implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public t00(kh9 kh9Var, int i, TLObject tLObject, String str, long j) {
        this.a = (byte) 10;
        this.d = kh9Var;
        this.c = i;
        this.e = tLObject;
        this.f = str;
        this.b = j;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        wi7 wi7Var = (wi7) this.d;
        int i = this.c;
        long j = this.b;
        fac facVar = (fac) this.e;
        String str = (String) this.f;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                wi7Var.b.beginTransaction();
                thc g0 = wi7Var.g0(i, j);
                g0.voiceTranscriptionOpen = facVar.voiceTranscriptionOpen;
                g0.voiceTranscriptionRated = facVar.voiceTranscriptionRated;
                g0.voiceTranscriptionFinal = facVar.voiceTranscriptionFinal;
                g0.voiceTranscriptionForce = facVar.voiceTranscriptionForce;
                g0.voiceTranscriptionId = facVar.voiceTranscriptionId;
                g0.voiceTranscriptionExpanded = facVar.voiceTranscriptionExpanded;
                g0.voiceTranscription = str;
                g0.voiceTranscriptionLocal = facVar.voiceTranscriptionLocal;
                g0.voiceTranscriptionWords = facVar.voiceTranscriptionWords;
                for (int i2 = 0; i2 < 2; i2++) {
                    SQLiteDatabase sQLiteDatabase = wi7Var.b;
                    if (i2 == 0) {
                        executeFast = sQLiteDatabase.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?");
                    } else {
                        executeFast = sQLiteDatabase.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                    }
                    try {
                        executeFast.requery();
                        NativeByteBuffer c = a77.c(g0);
                        if (c != null) {
                            executeFast.bindByteBuffer(1, c);
                        } else {
                            executeFast.bindNull(1);
                        }
                        executeFast.bindInteger(2, i);
                        executeFast.bindLong(3, j);
                        executeFast.step();
                        executeFast.dispose();
                        wi7Var.b.commitTransaction();
                        if (c != null) {
                            c.reuse();
                        }
                    } catch (Exception e) {
                        e = e;
                        sQLitePreparedStatement = executeFast;
                        wi7Var.p(e, true);
                        SQLiteDatabase sQLiteDatabase2 = wi7Var.b;
                        if (sQLiteDatabase2 != null) {
                            sQLiteDatabase2.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        sQLitePreparedStatement = executeFast;
                        SQLiteDatabase sQLiteDatabase3 = wi7Var.b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteDatabase3.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                }
                SQLiteDatabase sQLiteDatabase4 = wi7Var.b;
                if (sQLiteDatabase4 != null) {
                    sQLiteDatabase4.commitTransaction();
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void b() {
        boolean z;
        boolean z2;
        boolean z3;
        kh9 kh9Var = (kh9) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        HashMap hashMap = kh9Var.p;
        HashMap hashMap2 = kh9Var.r;
        HashMap hashMap3 = kh9Var.q;
        yjf yjfVar = kh9Var.d;
        int i = kh9Var.a;
        ArrayList arrayList = kh9Var.e;
        if (this.c == kh9Var.D) {
            kh9Var.C = -1;
            boolean z4 = true;
            if (!(tLObject instanceof rqd)) {
                kh9Var.A = false;
                kh9Var.B = true;
                if (yjfVar != null) {
                    yjfVar.a(Boolean.valueOf(TextUtils.isEmpty(str)));
                    return;
                }
                return;
            }
            rqd rqdVar = (rqd) tLObject;
            gg7.w1(i).o4(rqdVar.users, false);
            gg7.w1(i).h4(rqdVar.chats, false);
            if (TextUtils.isEmpty(str)) {
                arrayList.clear();
                kh9Var.g = 0;
                kh9Var.x = 0;
                z = true;
            } else {
                z = false;
            }
            ArrayList<fwc> arrayList2 = rqdVar.gifts;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                fwc fwcVar = arrayList2.get(i2);
                i2++;
                boolean z5 = z4;
                fwc fwcVar2 = fwcVar;
                if (fwcVar2 instanceof nxc) {
                    nxc nxcVar = (nxc) fwcVar2;
                    if (!zxa.E1(i, nxcVar) && (!kh9Var.y || !mz7.p(nxcVar))) {
                        arrayList.add(nxcVar);
                    } else {
                        kh9Var.x++;
                    }
                }
                z4 = z5;
            }
            boolean z6 = z4;
            kh9Var.f = Math.max(arrayList.size(), rqdVar.count - kh9Var.x);
            if (TLObject.hasFlag(rqdVar.flags, 8)) {
                kh9Var.g = rqdVar.unlisted_count;
            }
            if (arrayList.size() < kh9Var.f && !TextUtils.isEmpty(rqdVar.next_offset)) {
                z2 = false;
            } else {
                z2 = z6;
            }
            kh9Var.B = z2;
            kh9Var.t = rqdVar.next_offset;
            kh9Var.A = false;
            ArrayList<hwc> arrayList3 = rqdVar.attributes;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ArrayList<hwc> arrayList4 = rqdVar.attributes;
                long j = rqdVar.attributes_hash;
                HashMap l = kh9.l(i);
                z3 = z;
                long j2 = this.b;
                l.put(Long.valueOf(j2), new ih9(arrayList4, j));
                wi7 c0 = wi7.c0(i);
                c0.a.b(new k50(arrayList4, c0, j2, j, (byte) 13));
                kh9Var.z();
            } else {
                z3 = z;
            }
            if (!rqdVar.counters.isEmpty() || TextUtils.isEmpty(str)) {
                hashMap3.clear();
                hashMap2.clear();
                hashMap.clear();
                ArrayList<iwc> arrayList5 = rqdVar.counters;
                int size2 = arrayList5.size();
                int i3 = 0;
                while (i3 < size2) {
                    iwc iwcVar = arrayList5.get(i3);
                    i3++;
                    iwc iwcVar2 = iwcVar;
                    jwc jwcVar = iwcVar2.attribute;
                    if (jwcVar instanceof kwc) {
                        hashMap3.put(Integer.valueOf(jwcVar.backdrop_id), Integer.valueOf(iwcVar2.count));
                    } else if (jwcVar instanceof mwc) {
                        hashMap2.put(Long.valueOf(jwcVar.document_id), Integer.valueOf(iwcVar2.count));
                    } else if (jwcVar instanceof lwc) {
                        hashMap.put(Long.valueOf(jwcVar.document_id), Integer.valueOf(iwcVar2.count));
                    }
                }
            }
            if (yjfVar != null) {
                yjfVar.a(Boolean.valueOf(z3));
            }
        }
    }

    private final void c() {
        hba hbaVar = (hba) this.d;
        z77 z77Var = (z77) this.e;
        fac facVar = (fac) this.f;
        int j1 = z77Var.j1();
        z77Var.k = facVar;
        z77Var.M1 = true;
        ws7 notificationCenter = hbaVar.getNotificationCenter();
        Integer valueOf = Integer.valueOf(j1);
        Integer valueOf2 = Integer.valueOf(facVar.id);
        long j = this.b;
        Long valueOf3 = Long.valueOf(j);
        Boolean bool = Boolean.FALSE;
        notificationCenter.k(ws7.J, valueOf, valueOf2, facVar, valueOf3, 0L, 0, bool);
        hbaVar.getNotificationCenter().k(ws7.K, Integer.valueOf(j1), Integer.valueOf(facVar.id), facVar, Long.valueOf(j), 0L, 0, bool);
        int i = this.c;
        hbaVar.c0(i);
        hbaVar.h0(i, false);
    }

    private final void d() {
        e0d e0dVar;
        t8b t8bVar = (t8b) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = t8bVar.a;
        HashSet hashSet = t8bVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            itd itdVar = (itd) tLObject;
            gg7.w1(i).o4(itdVar.users, false);
            gg7.w1(i).h4(itdVar.chats, false);
            for (int i3 = 0; i3 < itdVar.stories.size(); i3++) {
                if (itdVar.stories.get(i3).id == i2) {
                    e0dVar = itdVar.stories.get(i3);
                    break;
                }
            }
        }
        e0dVar = null;
        t8bVar.W.remove(str);
        long j = this.b;
        if (e0dVar != null) {
            e0dVar.dialogId = j;
            ?? tLObject2 = new TLObject();
            tLObject2.peer = gg7.w1(i).C1(j);
            tLObject2.story = e0dVar;
            t8bVar.b0(tLObject2);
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
        t8bVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void e() {
        String str;
        String str2;
        bre breVar = (bre) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        bm6 bm6Var = breVar.l;
        bm6 bm6Var2 = breVar.k;
        bm6 bm6Var3 = breVar.j;
        if (this.c == breVar.c) {
            long j = this.b;
            bm6Var3.k(j, arrayList);
            bm6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) bm6Var.f(j);
            bm6Var.l(j);
            if (j == breVar.d) {
                f17 f17Var = breVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) bm6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) bm6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        f17Var.s0(arrayList5);
                        s07 s07Var = (s07) f17Var.b;
                        if (nth.D(j)) {
                            s8d s8dVar = (s8d) breVar.h.f(j);
                            if (s8dVar != null) {
                                str2 = uv2.m(0, s8dVar.first_name, s8dVar.last_name);
                            } else {
                                str2 = "DELETED USER";
                            }
                            s07Var.a.setQueueTitle(str2);
                        } else {
                            iqb iqbVar = (iqb) breVar.i.f(-j);
                            if (iqbVar != null) {
                                str = iqbVar.title;
                            } else {
                                str = "DELETED CHAT";
                            }
                            s07Var.a.setQueueTitle(str);
                        }
                        z77 z77Var = (z77) arrayList4.get(0);
                        gx6 gx6Var = new gx6();
                        gx6Var.i((long) (z77Var.P0() * 1000.0d));
                        gx6Var.j("android.media.metadata.ARTIST", z77Var.B1(true));
                        gx6Var.j("android.media.metadata.TITLE", z77Var.D1(true));
                        f17Var.q0(new MediaMetadataCompat(gx6Var.a));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t00.run():void");
    }

    public t00(kr0 kr0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = kr0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public t00(hba hbaVar, z77 z77Var, fac facVar, long j, int i) {
        this.a = (byte) 11;
        this.d = hbaVar;
        this.e = z77Var;
        this.f = facVar;
        this.b = j;
        this.c = i;
    }

    public t00(Context context, int i, ny4 ny4Var, long j, k15 k15Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = ny4Var;
        this.b = j;
        this.f = k15Var;
    }

    public t00(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public t00(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public t00(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public t00(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
