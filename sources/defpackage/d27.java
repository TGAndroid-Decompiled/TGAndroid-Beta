package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;
public final class d27 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public d27(af9 af9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = af9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        yjf yjfVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                l07 l07Var = (l07) obj;
                n17 n17Var = ((g27) ((k44) obj3).e).j;
                n17Var.t();
                yl8 yl8Var = n17Var.t;
                z3i.b(yl8Var, (m07) obj2);
                int h = yl8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (yl8Var.m0(2)) {
                            yl8Var.a();
                        }
                    } else if (h == 4 && yl8Var.m0(4)) {
                        yl8Var.E();
                    }
                }
                if (z2 && yl8Var.m0(1)) {
                    yl8Var.i();
                }
                il8 il8Var = new il8();
                il8Var.a.f(31, 2);
                il8Var.a(1, z2);
                il8Var.b();
                n17Var.n(l07Var);
                return;
            case 1:
                ht5 ht5Var = (ht5) obj;
                ((q38) obj3).l((e78) obj2, z3, z2);
                if (ht5Var != null) {
                    ht5Var.run();
                    return;
                }
                return;
            case 2:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).b3((s8d) obj2, (String) obj, z3, z2);
                return;
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                q38 q38Var = ((af9) obj3).H.c;
                xpa xpaVar = q38Var.g;
                oj3 h2 = q38Var.h(new RectF(0.0f, 0.0f, xpaVar.a, xpaVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final q5a q5aVar = (q5a) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = cw6.e0(q5aVar.c0).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = wx3.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                yjf yjfVar2 = new yjf() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final q5a q5aVar2 = q5a.this;
                        final String str2 = str;
                        final boolean z6 = z4;
                        final ArrayList arrayList5 = arrayList;
                        final HashMap hashMap3 = hashMap;
                        final ArrayList arrayList6 = arrayList2;
                        final LinkedHashSet linkedHashSet3 = linkedHashSet;
                        final LinkedHashSet linkedHashSet4 = linkedHashSet2;
                        final ArrayList arrayList7 = arrayList4;
                        final ArrayList arrayList8 = arrayList3;
                        final boolean z7 = z5;
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                q5a q5aVar3 = q5a.this;
                                s3a s3aVar = q5aVar3.N1;
                                if (s3aVar != null) {
                                    pm.r(s3aVar);
                                    q5aVar3.N1 = null;
                                }
                                String str3 = q5aVar3.E1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                q5aVar3.D1 = true;
                                q5aVar3.y(true, z6);
                                h4a h4aVar = q5aVar3.j0;
                                if (h4aVar != null) {
                                    h4aVar.d(true);
                                }
                                ArrayList arrayList9 = q5aVar3.F1;
                                if (arrayList9 == null) {
                                    q5aVar3.F1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = q5aVar3.I1;
                                if (arrayList10 == null) {
                                    q5aVar3.I1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = q5aVar3.H1;
                                if (arrayList11 == null) {
                                    q5aVar3.H1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = q5aVar3.G1;
                                if (arrayList12 == null) {
                                    q5aVar3.G1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                q5aVar3.m0.B0(0);
                                int i2 = q5aVar3.d0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        q5aVar3.F1.addAll(arrayList13);
                                    } else {
                                        blb blbVar = (blb) hashMap3.get(str4);
                                        if (blbVar != null) {
                                            q5aVar3.F1.add(p99.b(blbVar));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        q5aVar3.G1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = q5aVar3.F1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    q5aVar3.F1.add(p99.c((String) it2.next()));
                                }
                                q5aVar3.I1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    q5aVar3.H1.addAll((ArrayList) obj6);
                                }
                                q5aVar3.u0.E(!z7);
                            }
                        });
                    }
                };
                int i = q5aVar.d0;
                if (i == 13) {
                    Utilities.v(0, new yjf() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    q5a q5aVar2 = q5aVar;
                                    cw6.e0(q5aVar2.c0).Y(q5a.f2, str, false, new zs9(linkedHashSet2, (Runnable) obj4, (byte) 5), false, false, false, false, 0);
                                    return;
                                default:
                                    q5a q5aVar3 = q5aVar;
                                    String str2 = str;
                                    cw6 e0 = cw6.e0(q5aVar3.c0);
                                    z3a z3aVar = new z3a(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        z3aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new tb5(str2, (Serializable) e0.u0(5), (Serializable) e0.w0[1], (Object) z3aVar, (byte) 29));
                                    return;
                            }
                        }
                    }, yjfVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        yjfVar = new yjf() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        cld G0 = gg7.w1(q5aVar.c0).G0();
                                        if (G0 != null) {
                                            for (int i2 = 0; i2 < G0.effects.size(); i2++) {
                                                try {
                                                    alb albVar = G0.effects.get(i2);
                                                    if (str2.contains(albVar.emoticon)) {
                                                        if (albVar.effect_animation_id == 0) {
                                                            arrayList5 = arrayList2;
                                                        } else {
                                                            arrayList5 = arrayList;
                                                        }
                                                        arrayList5.add(p99.d(albVar));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        q5a q5aVar2 = q5aVar;
                                        cw6.e0(q5aVar2.c0).Y(q5a.f2, str, false, new zu(q5aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        yjfVar = new yjf() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        cld G0 = gg7.w1(q5aVar.c0).G0();
                                        if (G0 != null) {
                                            for (int i2 = 0; i2 < G0.effects.size(); i2++) {
                                                try {
                                                    alb albVar = G0.effects.get(i2);
                                                    if (str2.contains(albVar.emoticon)) {
                                                        if (albVar.effect_animation_id == 0) {
                                                            arrayList5 = arrayList2;
                                                        } else {
                                                            arrayList5 = arrayList;
                                                        }
                                                        arrayList5.add(p99.d(albVar));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        q5a q5aVar2 = q5aVar;
                                        cw6.e0(q5aVar2.c0).Y(q5a.f2, str, false, new zu(q5aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.v(0, yjfVar, yjfVar2);
                    return;
                } else {
                    Utilities.v(0, new j52(d, str, linkedHashSet, (byte) 4), new yjf() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    q5a q5aVar2 = q5aVar;
                                    cw6.e0(q5aVar2.c0).Y(q5a.f2, str, false, new zs9(linkedHashSet, (Runnable) obj4, (byte) 5), false, false, false, false, 0);
                                    return;
                                default:
                                    q5a q5aVar3 = q5aVar;
                                    String str2 = str;
                                    cw6 e0 = cw6.e0(q5aVar3.c0);
                                    z3a z3aVar = new z3a(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        z3aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new tb5(str2, (Serializable) e0.u0(5), (Serializable) e0.w0[1], (Object) z3aVar, (byte) 29));
                                    return;
                            }
                        }
                    }, new qv0(q5aVar, strArr, str, linkedHashSet, (byte) 20), new hu8(q5aVar, d, linkedHashSet, str, hashMap, arrayList), new qv0((Object) q5aVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 21), new av6(q5aVar, str, arrayList4, (byte) 10), yjfVar2);
                    return;
                }
            case 5:
                t8b t8bVar = (t8b) obj3;
                gme gmeVar = (gme) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = t8bVar.a;
                SharedPreferences sharedPreferences = t8bVar.l;
                if (z3) {
                    t8bVar.r = false;
                } else {
                    t8bVar.q = false;
                }
                qe4.b("StoriesController loaded stories from server state=" + gmeVar.state + " more=" + gmeVar.next + "  " + tLObject);
                if (tLObject instanceof dtd) {
                    dtd dtdVar = (dtd) tLObject;
                    wi7.c0(i2).s1(dtdVar.users, null, true, true);
                    int i3 = dtdVar.count;
                    if (!z3) {
                        t8bVar.u = i3;
                        t8bVar.p = dtdVar.has_more;
                        t8bVar.o = dtdVar.state;
                        sharedPreferences.edit().putString("last_stories_state", t8bVar.o).putBoolean("last_stories_has_more", t8bVar.p).putInt("total_stores", t8bVar.u).apply();
                    } else {
                        t8bVar.v = i3;
                        t8bVar.z = dtdVar.has_more;
                        t8bVar.y = dtdVar.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", t8bVar.y).putBoolean("last_stories_has_more_hidden", t8bVar.z).putInt("total_stores_hidden", t8bVar.v).apply();
                    }
                    t8bVar.a0(dtdVar, z3, false, z2);
                    return;
                } else if (tLObject instanceof etd) {
                    if (!z3) {
                        t8bVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        t8bVar.o = ((etd) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", t8bVar.o).apply();
                        z = t8bVar.p;
                    } else {
                        t8bVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        t8bVar.y = ((etd) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", t8bVar.y).apply();
                        z = t8bVar.z;
                    }
                    if (z) {
                        ws7.f(i2).k(334, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                e9b e9bVar = (e9b) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ud udVar = (ud) obj;
                int i4 = e9bVar.a;
                wi7 wi7Var = e9bVar.b;
                SQLiteDatabase sQLiteDatabase = wi7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    qnc qncVar = (qnc) arrayList5.get(i5);
                    long n = nth.n(qncVar.peer);
                    try {
                        ArrayList<e0d> arrayList6 = qncVar.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof h0d) {
                                e0d e = e9bVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof f0d) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                s8d b2 = gg7.w1(i4).b2(Long.valueOf(longValue));
                                if (b2 == null) {
                                    b2 = wi7.c0(i4).k0(longValue);
                                }
                                if (b2 == null || (b2.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                iqb O0 = gg7.w1(i4).O0(Long.valueOf(j));
                                if (O0 == null) {
                                    O0 = wi7.c0(i4).R(j);
                                }
                                if (O0 == null || (O0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (n21.a) {
                            qe4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        String join = TextUtils.join(",", arrayList7);
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + join + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        wi7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    qnc qncVar2 = (qnc) arrayList5.get(i7);
                    e9bVar.g(nth.n(qncVar2.peer), qncVar2);
                }
                pm.h3(udVar);
                return;
        }
    }

    public d27(t8b t8bVar, boolean z, gme gmeVar, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = t8bVar;
        this.b = z;
        this.e = gmeVar;
        this.f = tLObject;
        this.c = z2;
    }

    public d27(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public d27(ProfileActivity profileActivity, s8d s8dVar, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = s8dVar;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
