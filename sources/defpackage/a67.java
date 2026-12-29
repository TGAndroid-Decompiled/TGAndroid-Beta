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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ProfileActivity;
public final class a67 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public a67(kk9 kk9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = kk9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        ubf ubfVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                j47 j47Var = (j47) obj;
                l57 l57Var = ((d67) ((i64) obj3).e).j;
                l57Var.t();
                sq8 sq8Var = l57Var.t;
                wvh.b(sq8Var, (k47) obj2);
                int h = sq8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (sq8Var.m0(2)) {
                            sq8Var.a();
                        }
                    } else if (h == 4 && sq8Var.m0(4)) {
                        sq8Var.E();
                    }
                }
                if (z2 && sq8Var.m0(1)) {
                    sq8Var.i();
                }
                cq8 cq8Var = new cq8();
                cq8Var.a.g(31, 2);
                cq8Var.a(1, z2);
                cq8Var.b();
                l57Var.n(j47Var);
                return;
            case 1:
                rw5 rw5Var = (rw5) obj;
                ((a88) obj3).l((ub8) obj2, z3, z2);
                if (rw5Var != null) {
                    rw5Var.run();
                    return;
                }
                return;
            case 2:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).b3((k2d) obj2, (String) obj, z3, z2);
                return;
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                a88 a88Var = ((kk9) obj3).H.c;
                owa owaVar = a88Var.g;
                ey3 h2 = a88Var.h(new RectF(0.0f, 0.0f, owaVar.a, owaVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final qba qbaVar = (qba) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = zz6.e0(qbaVar.c0).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = oz3.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                ubf ubfVar2 = new ubf() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final qba qbaVar2 = qba.this;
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
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                qba qbaVar3 = qba.this;
                                t9a t9aVar = qbaVar3.N1;
                                if (t9aVar != null) {
                                    nm.r(t9aVar);
                                    qbaVar3.N1 = null;
                                }
                                String str3 = qbaVar3.E1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                qbaVar3.D1 = true;
                                qbaVar3.y(true, z6);
                                iaa iaaVar = qbaVar3.j0;
                                if (iaaVar != null) {
                                    iaaVar.d(true);
                                }
                                ArrayList arrayList9 = qbaVar3.F1;
                                if (arrayList9 == null) {
                                    qbaVar3.F1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = qbaVar3.I1;
                                if (arrayList10 == null) {
                                    qbaVar3.I1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = qbaVar3.H1;
                                if (arrayList11 == null) {
                                    qbaVar3.H1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = qbaVar3.G1;
                                if (arrayList12 == null) {
                                    qbaVar3.G1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                qbaVar3.m0.B0(0);
                                int i2 = qbaVar3.d0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        qbaVar3.F1.addAll(arrayList13);
                                    } else {
                                        lsb lsbVar = (lsb) hashMap3.get(str4);
                                        if (lsbVar != null) {
                                            qbaVar3.F1.add(af9.b(lsbVar));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        qbaVar3.G1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = qbaVar3.F1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    qbaVar3.F1.add(af9.c((String) it2.next()));
                                }
                                qbaVar3.I1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    qbaVar3.H1.addAll((ArrayList) obj6);
                                }
                                qbaVar3.u0.E(!z7);
                            }
                        });
                    }
                };
                int i = qbaVar.d0;
                if (i == 13) {
                    Utilities.v(0, new ubf() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    qba qbaVar2 = qbaVar;
                                    zz6.e0(qbaVar2.c0).Y(qba.f2, str, false, new hv9(linkedHashSet2, (Runnable) obj4, (byte) 6), false, false, false, false, 0);
                                    return;
                                default:
                                    qba qbaVar3 = qbaVar;
                                    String str2 = str;
                                    zz6 e0 = zz6.e0(qbaVar3.c0);
                                    aaa aaaVar = new aaa(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        aaaVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new me5(str2, (Serializable) e0.u0(5), (Serializable) e0.w0[1], (Object) aaaVar, (byte) 29));
                                    return;
                            }
                        }
                    }, ubfVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        ubfVar = new ubf() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        wcd G0 = mk7.w1(qbaVar.c0).G0();
                                        if (G0 != null) {
                                            for (int i2 = 0; i2 < G0.effects.size(); i2++) {
                                                try {
                                                    ksb ksbVar = G0.effects.get(i2);
                                                    if (str2.contains(ksbVar.emoticon)) {
                                                        if (ksbVar.effect_animation_id == 0) {
                                                            arrayList5 = arrayList2;
                                                        } else {
                                                            arrayList5 = arrayList;
                                                        }
                                                        arrayList5.add(af9.d(ksbVar));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        qba qbaVar2 = qbaVar;
                                        zz6.e0(qbaVar2.c0).Y(qba.f2, str, false, new yu(qbaVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        ubfVar = new ubf() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        wcd G0 = mk7.w1(qbaVar.c0).G0();
                                        if (G0 != null) {
                                            for (int i2 = 0; i2 < G0.effects.size(); i2++) {
                                                try {
                                                    ksb ksbVar = G0.effects.get(i2);
                                                    if (str2.contains(ksbVar.emoticon)) {
                                                        if (ksbVar.effect_animation_id == 0) {
                                                            arrayList5 = arrayList2;
                                                        } else {
                                                            arrayList5 = arrayList;
                                                        }
                                                        arrayList5.add(af9.d(ksbVar));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        qba qbaVar2 = qbaVar;
                                        zz6.e0(qbaVar2.c0).Y(qba.f2, str, false, new yu(qbaVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.v(0, ubfVar, ubfVar2);
                    return;
                } else {
                    Utilities.v(0, new n62(d, str, linkedHashSet, (byte) 4), new ubf() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    qba qbaVar2 = qbaVar;
                                    zz6.e0(qbaVar2.c0).Y(qba.f2, str, false, new hv9(linkedHashSet, (Runnable) obj4, (byte) 6), false, false, false, false, 0);
                                    return;
                                default:
                                    qba qbaVar3 = qbaVar;
                                    String str2 = str;
                                    zz6 e0 = zz6.e0(qbaVar3.c0);
                                    aaa aaaVar = new aaa(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        aaaVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new me5(str2, (Serializable) e0.u0(5), (Serializable) e0.w0[1], (Object) aaaVar, (byte) 29));
                                    return;
                            }
                        }
                    }, new bw0(qbaVar, strArr, str, linkedHashSet, (byte) 20), new d09(qbaVar, d, linkedHashSet, str, hashMap, arrayList), new bw0((Object) qbaVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 21), new wy6(qbaVar, str, arrayList4, (byte) 10), ubfVar2);
                    return;
                }
            case 5:
                xfb xfbVar = (xfb) obj3;
                fde fdeVar = (fde) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = xfbVar.a;
                SharedPreferences sharedPreferences = xfbVar.l;
                if (z3) {
                    xfbVar.r = false;
                } else {
                    xfbVar.q = false;
                }
                ug4.b("StoriesController loaded stories from server state=" + fdeVar.state + " more=" + fdeVar.next + "  " + tLObject);
                if (tLObject instanceof jkd) {
                    jkd jkdVar = (jkd) tLObject;
                    cn7.c0(i2).s1(jkdVar.users, null, true, true);
                    int i3 = jkdVar.count;
                    if (!z3) {
                        xfbVar.u = i3;
                        xfbVar.p = jkdVar.has_more;
                        xfbVar.o = jkdVar.state;
                        sharedPreferences.edit().putString("last_stories_state", xfbVar.o).putBoolean("last_stories_has_more", xfbVar.p).putInt("total_stores", xfbVar.u).apply();
                    } else {
                        xfbVar.v = i3;
                        xfbVar.z = jkdVar.has_more;
                        xfbVar.y = jkdVar.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", xfbVar.y).putBoolean("last_stories_has_more_hidden", xfbVar.z).putInt("total_stores_hidden", xfbVar.v).apply();
                    }
                    xfbVar.a0(jkdVar, z3, false, z2);
                    return;
                } else if (tLObject instanceof kkd) {
                    if (!z3) {
                        xfbVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        xfbVar.o = ((kkd) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", xfbVar.o).apply();
                        z = xfbVar.p;
                    } else {
                        xfbVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        xfbVar.y = ((kkd) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", xfbVar.y).apply();
                        z = xfbVar.z;
                    }
                    if (z) {
                        ex7.f(i2).k(334, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                igb igbVar = (igb) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                sd sdVar = (sd) obj;
                int i4 = igbVar.a;
                cn7 cn7Var = igbVar.b;
                SQLiteDatabase sQLiteDatabase = cn7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    flc flcVar = (flc) arrayList5.get(i5);
                    long n = gj3.n(flcVar.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = flcVar.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = igbVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                k2d b2 = mk7.w1(i4).b2(Long.valueOf(longValue));
                                if (b2 == null) {
                                    b2 = cn7.c0(i4).k0(longValue);
                                }
                                if (b2 == null || (b2.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                bxb O0 = mk7.w1(i4).O0(Long.valueOf(j));
                                if (O0 == null) {
                                    O0 = cn7.c0(i4).R(j);
                                }
                                if (O0 == null || (O0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (z21.a) {
                            ug4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        String join = TextUtils.join(",", arrayList7);
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + join + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        cn7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    flc flcVar2 = (flc) arrayList5.get(i7);
                    igbVar.g(gj3.n(flcVar2.peer), flcVar2);
                }
                nm.h3(sdVar);
                return;
        }
    }

    public a67(xfb xfbVar, boolean z, fde fdeVar, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = xfbVar;
        this.b = z;
        this.e = fdeVar;
        this.f = tLObject;
        this.c = z2;
    }

    public a67(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public a67(ProfileActivity profileActivity, k2d k2dVar, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = k2dVar;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
