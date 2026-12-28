package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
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
public final class r47 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public r47(si9 si9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = si9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        d8f d8fVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                c37 c37Var = (c37) obj;
                d47 d47Var = ((v47) ((h64) obj3).e).j;
                d47Var.t();
                ap8 ap8Var = d47Var.t;
                dsh.b(ap8Var, (d37) obj2);
                int h = ap8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (ap8Var.m0(2)) {
                            ap8Var.a();
                        }
                    } else if (h == 4 && ap8Var.m0(4)) {
                        ap8Var.E();
                    }
                }
                if (z2 && ap8Var.m0(1)) {
                    ap8Var.i();
                }
                ko8 ko8Var = new ko8();
                ko8Var.a.g(31, 2);
                ko8Var.a(1, z2);
                ko8Var.b();
                d47Var.n(c37Var);
                return;
            case 1:
                pw5 pw5Var = (pw5) obj;
                ((i68) obj3).l((ca8) obj2, z3, z2);
                if (pw5Var != null) {
                    pw5Var.run();
                    return;
                }
                return;
            case 2:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).b3((qzc) obj2, (String) obj, z3, z2);
                return;
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                i68 i68Var = ((si9) obj3).H.c;
                uua uuaVar = i68Var.g;
                dy3 h2 = i68Var.h(new RectF(0.0f, 0.0f, uuaVar.a, uuaVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final v9a v9aVar = (v9a) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = sy6.e0(v9aVar.c0).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = nz3.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                d8f d8fVar2 = new d8f() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final v9a v9aVar2 = v9a.this;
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
                                v9a v9aVar3 = v9a.this;
                                y7a y7aVar = v9aVar3.N1;
                                if (y7aVar != null) {
                                    nm.r(y7aVar);
                                    v9aVar3.N1 = null;
                                }
                                String str3 = v9aVar3.E1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                v9aVar3.D1 = true;
                                v9aVar3.y(true, z6);
                                n8a n8aVar = v9aVar3.j0;
                                if (n8aVar != null) {
                                    n8aVar.d(true);
                                }
                                ArrayList arrayList9 = v9aVar3.F1;
                                if (arrayList9 == null) {
                                    v9aVar3.F1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = v9aVar3.I1;
                                if (arrayList10 == null) {
                                    v9aVar3.I1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = v9aVar3.H1;
                                if (arrayList11 == null) {
                                    v9aVar3.H1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = v9aVar3.G1;
                                if (arrayList12 == null) {
                                    v9aVar3.G1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                v9aVar3.m0.B0(0);
                                int i2 = v9aVar3.d0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        v9aVar3.F1.addAll(arrayList13);
                                    } else {
                                        dqb dqbVar = (dqb) hashMap3.get(str4);
                                        if (dqbVar != null) {
                                            v9aVar3.F1.add(id9.b(dqbVar));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        v9aVar3.G1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = v9aVar3.F1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    v9aVar3.F1.add(id9.c((String) it2.next()));
                                }
                                v9aVar3.I1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    v9aVar3.H1.addAll((ArrayList) obj6);
                                }
                                v9aVar3.u0.E(!z7);
                            }
                        });
                    }
                };
                int i = v9aVar.d0;
                if (i == 13) {
                    Utilities.v(0, new d8f() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    v9a v9aVar2 = v9aVar;
                                    sy6.e0(v9aVar2.c0).Y(v9a.f2, str, false, new dx9(linkedHashSet2, (Runnable) obj4, (byte) 5), false, false, false, false, 0);
                                    return;
                                default:
                                    v9a v9aVar3 = v9aVar;
                                    String str2 = str;
                                    sy6 e0 = sy6.e0(v9aVar3.c0);
                                    f8a f8aVar = new f8a(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        f8aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new ke5(str2, e0.u0(5), e0.w0[1], f8aVar));
                                    return;
                            }
                        }
                    }, d8fVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        d8fVar = new d8f() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        cad G0 = gj7.w1(v9aVar.c0).G0();
                                        if (G0 != null) {
                                            for (int i2 = 0; i2 < G0.effects.size(); i2++) {
                                                try {
                                                    cqb cqbVar = G0.effects.get(i2);
                                                    if (str2.contains(cqbVar.emoticon)) {
                                                        if (cqbVar.effect_animation_id == 0) {
                                                            arrayList5 = arrayList2;
                                                        } else {
                                                            arrayList5 = arrayList;
                                                        }
                                                        arrayList5.add(id9.d(cqbVar));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        v9a v9aVar2 = v9aVar;
                                        sy6.e0(v9aVar2.c0).Y(v9a.f2, str, false, new yu(v9aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        d8fVar = new d8f() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        cad G0 = gj7.w1(v9aVar.c0).G0();
                                        if (G0 != null) {
                                            for (int i2 = 0; i2 < G0.effects.size(); i2++) {
                                                try {
                                                    cqb cqbVar = G0.effects.get(i2);
                                                    if (str2.contains(cqbVar.emoticon)) {
                                                        if (cqbVar.effect_animation_id == 0) {
                                                            arrayList5 = arrayList2;
                                                        } else {
                                                            arrayList5 = arrayList;
                                                        }
                                                        arrayList5.add(id9.d(cqbVar));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        v9a v9aVar2 = v9aVar;
                                        sy6.e0(v9aVar2.c0).Y(v9a.f2, str, false, new yu(v9aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.v(0, d8fVar, d8fVar2);
                    return;
                } else {
                    Utilities.v(0, new m62(d, str, linkedHashSet, (byte) 4), new d8f() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    v9a v9aVar2 = v9aVar;
                                    sy6.e0(v9aVar2.c0).Y(v9a.f2, str, false, new dx9(linkedHashSet, (Runnable) obj4, (byte) 5), false, false, false, false, 0);
                                    return;
                                default:
                                    v9a v9aVar3 = v9aVar;
                                    String str2 = str;
                                    sy6 e0 = sy6.e0(v9aVar3.c0);
                                    f8a f8aVar = new f8a(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        f8aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new ke5(str2, e0.u0(5), e0.w0[1], f8aVar));
                                    return;
                            }
                        }
                    }, new bw0(v9aVar, strArr, str, linkedHashSet, (byte) 20), new ly8(v9aVar, d, linkedHashSet, str, hashMap, arrayList), new bw0((Object) v9aVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 21), new bg7(v9aVar, str, arrayList4, (byte) 8), d8fVar2);
                    return;
                }
            case 5:
                deb debVar = (deb) obj3;
                iae iaeVar = (iae) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = debVar.a;
                SharedPreferences sharedPreferences = debVar.l;
                if (z3) {
                    debVar.r = false;
                } else {
                    debVar.q = false;
                }
                tg4.b("StoriesController loaded stories from server state=" + iaeVar.state + " more=" + iaeVar.next + "  " + tLObject);
                if (tLObject instanceof phd) {
                    phd phdVar = (phd) tLObject;
                    xl7.b0(i2).r1(phdVar.users, null, true, true);
                    int i3 = phdVar.count;
                    if (!z3) {
                        debVar.u = i3;
                        debVar.p = phdVar.has_more;
                        debVar.o = phdVar.state;
                        sharedPreferences.edit().putString("last_stories_state", debVar.o).putBoolean("last_stories_has_more", debVar.p).putInt("total_stores", debVar.u).apply();
                    } else {
                        debVar.v = i3;
                        debVar.z = phdVar.has_more;
                        debVar.y = phdVar.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", debVar.y).putBoolean("last_stories_has_more_hidden", debVar.z).putInt("total_stores_hidden", debVar.v).apply();
                    }
                    debVar.a0(phdVar, z3, false, z2);
                    return;
                } else if (tLObject instanceof qhd) {
                    if (!z3) {
                        debVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        debVar.o = ((qhd) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", debVar.o).apply();
                        z = debVar.p;
                    } else {
                        debVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        debVar.y = ((qhd) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", debVar.y).apply();
                        z = debVar.z;
                    }
                    if (z) {
                        yv7.f(i2).k(334, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                peb pebVar = (peb) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                sd sdVar = (sd) obj;
                int i4 = pebVar.a;
                xl7 xl7Var = pebVar.b;
                SQLiteDatabase sQLiteDatabase = xl7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    nic nicVar = (nic) arrayList5.get(i5);
                    long n = fj3.n(nicVar.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = nicVar.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = pebVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                qzc b2 = gj7.w1(i4).b2(Long.valueOf(longValue));
                                if (b2 == null) {
                                    b2 = xl7.b0(i4).j0(longValue);
                                }
                                if (b2 == null || (b2.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                tub O0 = gj7.w1(i4).O0(Long.valueOf(j));
                                if (O0 == null) {
                                    O0 = xl7.b0(i4).Q(j);
                                }
                                if (O0 == null || (O0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (y21.a) {
                            tg4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        String join = TextUtils.join(",", arrayList7);
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + join + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        xl7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    nic nicVar2 = (nic) arrayList5.get(i7);
                    pebVar.g(fj3.n(nicVar2.peer), nicVar2);
                }
                nm.h3(sdVar);
                return;
        }
    }

    public r47(deb debVar, boolean z, iae iaeVar, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = debVar;
        this.b = z;
        this.e = iaeVar;
        this.f = tLObject;
        this.c = z2;
    }

    public r47(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public r47(ProfileActivity profileActivity, qzc qzcVar, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = qzcVar;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
