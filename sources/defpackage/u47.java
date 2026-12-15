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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ProfileActivity;
public final class u47 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public u47(pj9 pj9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = pj9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        cnc cncVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                d37 d37Var = (d37) obj;
                g47 g47Var = ((x47) ((d64) obj3).d).j;
                g47Var.t();
                lp8 lp8Var = g47Var.t;
                a5f.b(lp8Var, (e37) obj2);
                int h = lp8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (lp8Var.m0(2)) {
                            lp8Var.a();
                        }
                    } else if (h == 4 && lp8Var.m0(4)) {
                        lp8Var.E();
                    }
                }
                if (z2 && lp8Var.m0(1)) {
                    lp8Var.l();
                }
                vo8 vo8Var = new vo8();
                vo8Var.a.e(31, 2);
                vo8Var.a(1, z2);
                vo8Var.b();
                g47Var.n(d37Var);
                return;
            case 1:
                lw5 lw5Var = (lw5) obj;
                ((e68) obj3).l((ca8) obj2, z3, z2);
                if (lw5Var != null) {
                    lw5Var.run();
                    return;
                }
                return;
            case 2:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj3).Q2((TLRPC.User) obj2, (String) obj, z3, z2);
                return;
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                e68 e68Var = ((pj9) obj3).E.c;
                kwa kwaVar = e68Var.g;
                rq4 h2 = e68Var.h(new RectF(0.0f, 0.0f, kwaVar.a, kwaVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final paa paaVar = (paa) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = sy6.d0(paaVar.W).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = ry3.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                cnc cncVar2 = new cnc() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final paa paaVar2 = paa.this;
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
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                paa paaVar3 = paa.this;
                                r8a r8aVar = paaVar3.K1;
                                if (r8aVar != null) {
                                    bm.r(r8aVar);
                                    paaVar3.K1 = null;
                                }
                                String str3 = paaVar3.B1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                paaVar3.A1 = true;
                                paaVar3.z(true, z6);
                                f9a f9aVar = paaVar3.g0;
                                if (f9aVar != null) {
                                    f9aVar.d(true);
                                }
                                ArrayList arrayList9 = paaVar3.C1;
                                if (arrayList9 == null) {
                                    paaVar3.C1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = paaVar3.F1;
                                if (arrayList10 == null) {
                                    paaVar3.F1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = paaVar3.E1;
                                if (arrayList11 == null) {
                                    paaVar3.E1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = paaVar3.D1;
                                if (arrayList12 == null) {
                                    paaVar3.D1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                paaVar3.j0.A0(0);
                                int i2 = paaVar3.a0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        paaVar3.C1.addAll(arrayList13);
                                    } else {
                                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hashMap3.get(str4);
                                        if (tL_availableReaction != null) {
                                            paaVar3.C1.add(ae9.c(tL_availableReaction));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        paaVar3.D1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = paaVar3.C1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    paaVar3.C1.add(ae9.b((String) it2.next()));
                                }
                                paaVar3.F1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    paaVar3.E1.addAll((ArrayList) obj6);
                                }
                                paaVar3.r0.E(!z7);
                            }
                        });
                    }
                };
                int i = paaVar.a0;
                if (i == 13) {
                    Utilities.u(0, new cnc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    paa paaVar2 = paaVar;
                                    sy6.d0(paaVar2.W).X(paa.c2, str, false, new a1a(linkedHashSet2, (Runnable) obj4, (byte) 2), false, false, false, false, 0);
                                    return;
                                default:
                                    paa paaVar3 = paaVar;
                                    String str2 = str;
                                    sy6 d0 = sy6.d0(paaVar3.W);
                                    y8a y8aVar = new y8a(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        y8aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new kb5(str2, d0.t0(5), d0.t0[1], y8aVar, (byte) 29));
                                    return;
                            }
                        }
                    }, cncVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        cncVar = new cnc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = oj7.s1(paaVar.W).E0();
                                        if (E0 != null) {
                                            for (int i2 = 0; i2 < E0.effects.size(); i2++) {
                                                try {
                                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i2);
                                                    if (str2.contains(tL_availableEffect.emoticon)) {
                                                        if (tL_availableEffect.effect_animation_id == 0) {
                                                            arrayList5 = arrayList2;
                                                        } else {
                                                            arrayList5 = arrayList;
                                                        }
                                                        arrayList5.add(ae9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        paa paaVar2 = paaVar;
                                        sy6.d0(paaVar2.W).X(paa.c2, str, false, new mu(paaVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        cncVar = new cnc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = oj7.s1(paaVar.W).E0();
                                        if (E0 != null) {
                                            for (int i2 = 0; i2 < E0.effects.size(); i2++) {
                                                try {
                                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i2);
                                                    if (str2.contains(tL_availableEffect.emoticon)) {
                                                        if (tL_availableEffect.effect_animation_id == 0) {
                                                            arrayList5 = arrayList2;
                                                        } else {
                                                            arrayList5 = arrayList;
                                                        }
                                                        arrayList5.add(ae9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        paa paaVar2 = paaVar;
                                        sy6.d0(paaVar2.W).X(paa.c2, str, false, new mu(paaVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.u(0, cncVar, cncVar2);
                    return;
                } else {
                    Utilities.u(0, new u62(d, str, linkedHashSet, (byte) 4), new cnc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    paa paaVar2 = paaVar;
                                    sy6.d0(paaVar2.W).X(paa.c2, str, false, new a1a(linkedHashSet, (Runnable) obj4, (byte) 2), false, false, false, false, 0);
                                    return;
                                default:
                                    paa paaVar3 = paaVar;
                                    String str2 = str;
                                    sy6 d0 = sy6.d0(paaVar3.W);
                                    y8a y8aVar = new y8a(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        y8aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new kb5(str2, d0.t0(5), d0.t0[1], y8aVar, (byte) 29));
                                    return;
                            }
                        }
                    }, new tv0(paaVar, strArr, str, linkedHashSet, (byte) 20), new ay8(paaVar, d, linkedHashSet, str, hashMap, arrayList), new tv0((Object) paaVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 21), new au7(paaVar, str, arrayList4, false, (byte) 7), cncVar2);
                    return;
                }
            case 5:
                egb egbVar = (egb) obj3;
                TL_stories.TL_stories_getAllStories tL_stories_getAllStories = (TL_stories.TL_stories_getAllStories) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = egbVar.a;
                SharedPreferences sharedPreferences = egbVar.l;
                if (z3) {
                    egbVar.r = false;
                } else {
                    egbVar.q = false;
                }
                cg4.b("StoriesController loaded stories from server state=" + tL_stories_getAllStories.state + " more=" + tL_stories_getAllStories.next + "  " + tLObject);
                if (tLObject instanceof TL_stories.TL_stories_allStories) {
                    TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) tLObject;
                    cm7.a0(i2).q1(tL_stories_allStories.users, null, true, true);
                    int i3 = tL_stories_allStories.count;
                    if (!z3) {
                        egbVar.u = i3;
                        egbVar.p = tL_stories_allStories.has_more;
                        egbVar.o = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state", egbVar.o).putBoolean("last_stories_has_more", egbVar.p).putInt("total_stores", egbVar.u).apply();
                    } else {
                        egbVar.v = i3;
                        egbVar.z = tL_stories_allStories.has_more;
                        egbVar.y = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", egbVar.y).putBoolean("last_stories_has_more_hidden", egbVar.z).putInt("total_stores_hidden", egbVar.v).apply();
                    }
                    egbVar.a0(tL_stories_allStories, z3, false, z2);
                    return;
                } else if (tLObject instanceof TL_stories.TL_stories_allStoriesNotModified) {
                    if (!z3) {
                        egbVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        egbVar.o = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", egbVar.o).apply();
                        z = egbVar.p;
                    } else {
                        egbVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        egbVar.y = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", egbVar.y).apply();
                        z = egbVar.z;
                    }
                    if (z) {
                        uv7.f(i2).k(330, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                pgb pgbVar = (pgb) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                vc vcVar = (vc) obj;
                int i4 = pgbVar.a;
                cm7 cm7Var = pgbVar.b;
                SQLiteDatabase sQLiteDatabase = cm7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList5.get(i5);
                    long n = si3.n(peerStories.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = peerStories.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = pgbVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                TLRPC.User X1 = oj7.s1(i4).X1(Long.valueOf(longValue));
                                if (X1 == null) {
                                    X1 = cm7.a0(i4).i0(longValue);
                                }
                                if (X1 == null || (X1.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                TLRPC.Chat M0 = oj7.s1(i4).M0(Long.valueOf(j));
                                if (M0 == null) {
                                    M0 = cm7.a0(i4).P(j);
                                }
                                if (M0 == null || (M0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (o21.a) {
                            cg4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        String join = TextUtils.join(",", arrayList7);
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + join + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        cm7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList5.get(i7);
                    pgbVar.g(si3.n(peerStories2.peer), peerStories2);
                }
                bm.f3(vcVar);
                return;
        }
    }

    public u47(egb egbVar, boolean z, TL_stories.TL_stories_getAllStories tL_stories_getAllStories, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = egbVar;
        this.b = z;
        this.e = tL_stories_getAllStories;
        this.f = tLObject;
        this.c = z2;
    }

    public u47(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public u47(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
