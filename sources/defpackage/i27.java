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
public final class i27 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public i27(wf9 wf9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = wf9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        pic picVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                t07 t07Var = (t07) obj;
                u17 u17Var = ((m27) ((f54) obj3).d).j;
                u17Var.t();
                tl8 tl8Var = u17Var.t;
                j0f.b(tl8Var, (u07) obj2);
                int h = tl8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (tl8Var.m0(2)) {
                            tl8Var.a();
                        }
                    } else if (h == 4 && tl8Var.m0(4)) {
                        tl8Var.E();
                    }
                }
                if (z2 && tl8Var.m0(1)) {
                    tl8Var.j();
                }
                dl8 dl8Var = new dl8();
                dl8Var.a.d(31, 2);
                dl8Var.a(1, z2);
                dl8Var.b();
                u17Var.n(t07Var);
                return;
            case 1:
                st5 st5Var = (st5) obj;
                ((l28) obj3).l((i68) obj2, z3, z2);
                if (st5Var != null) {
                    st5Var.run();
                    return;
                }
                return;
            case 2:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj3).F2((TLRPC.User) obj2, (String) obj, z3, z2);
                return;
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                l28 l28Var = ((wf9) obj3).E.c;
                fsa fsaVar = l28Var.g;
                dm4 h2 = l28Var.h(new RectF(0.0f, 0.0f, fsaVar.a, fsaVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final x6a x6aVar = (x6a) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = gw6.d0(x6aVar.W).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = sx3.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                pic picVar2 = new pic() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final x6a x6aVar2 = x6a.this;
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
                        ol.d3(new Runnable() {
                            @Override
                            public final void run() {
                                x6a x6aVar3 = x6a.this;
                                a5a a5aVar = x6aVar3.K1;
                                if (a5aVar != null) {
                                    ol.r(a5aVar);
                                    x6aVar3.K1 = null;
                                }
                                String str3 = x6aVar3.B1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                x6aVar3.A1 = true;
                                x6aVar3.z(true, z6);
                                o5a o5aVar = x6aVar3.g0;
                                if (o5aVar != null) {
                                    o5aVar.d(true);
                                }
                                ArrayList arrayList9 = x6aVar3.C1;
                                if (arrayList9 == null) {
                                    x6aVar3.C1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = x6aVar3.F1;
                                if (arrayList10 == null) {
                                    x6aVar3.F1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = x6aVar3.E1;
                                if (arrayList11 == null) {
                                    x6aVar3.E1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = x6aVar3.D1;
                                if (arrayList12 == null) {
                                    x6aVar3.D1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                x6aVar3.j0.z0(0);
                                int i2 = x6aVar3.a0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        x6aVar3.C1.addAll(arrayList13);
                                    } else {
                                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hashMap3.get(str4);
                                        if (tL_availableReaction != null) {
                                            x6aVar3.C1.add(ea9.c(tL_availableReaction));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        x6aVar3.D1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = x6aVar3.C1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    x6aVar3.C1.add(ea9.b((String) it2.next()));
                                }
                                x6aVar3.F1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    x6aVar3.E1.addAll((ArrayList) obj6);
                                }
                                x6aVar3.r0.E(!z7);
                            }
                        });
                    }
                };
                int i = x6aVar.a0;
                if (i == 13) {
                    Utilities.u(0, new pic() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    x6a x6aVar2 = x6aVar;
                                    gw6.d0(x6aVar2.W).X(x6a.c2, str, false, new j2a(linkedHashSet2, (Runnable) obj4, (byte) 1), false, false, false, false, 0);
                                    return;
                                default:
                                    x6a x6aVar3 = x6aVar;
                                    String str2 = str;
                                    gw6 d0 = gw6.d0(x6aVar3.W);
                                    h5a h5aVar = new h5a(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        h5aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.c(new y95(str2, d0.t0(5), d0.t0[1], h5aVar, (byte) 28));
                                    return;
                            }
                        }
                    }, picVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        picVar = new pic() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = yg7.s1(x6aVar.W).E0();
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
                                                        arrayList5.add(ea9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        x6a x6aVar2 = x6aVar;
                                        gw6.d0(x6aVar2.W).X(x6a.c2, str, false, new au(x6aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        picVar = new pic() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = yg7.s1(x6aVar.W).E0();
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
                                                        arrayList5.add(ea9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        x6a x6aVar2 = x6aVar;
                                        gw6.d0(x6aVar2.W).X(x6a.c2, str, false, new au(x6aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.u(0, picVar, picVar2);
                    return;
                } else {
                    Utilities.u(0, new o62(d, str, linkedHashSet, (byte) 4), new pic() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    x6a x6aVar2 = x6aVar;
                                    gw6.d0(x6aVar2.W).X(x6a.c2, str, false, new j2a(linkedHashSet, (Runnable) obj4, (byte) 1), false, false, false, false, 0);
                                    return;
                                default:
                                    x6a x6aVar3 = x6aVar;
                                    String str2 = str;
                                    gw6 d0 = gw6.d0(x6aVar3.W);
                                    h5a h5aVar = new h5a(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        h5aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.c(new y95(str2, d0.t0(5), d0.t0[1], h5aVar, (byte) 28));
                                    return;
                            }
                        }
                    }, new iv0(x6aVar, strArr, str, linkedHashSet, (byte) 19), new lu8(x6aVar, d, linkedHashSet, str, hashMap, arrayList), new iv0((Object) x6aVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 20), new br7(x6aVar, str, arrayList4, false, (byte) 7), picVar2);
                    return;
                }
            case 5:
                wbb wbbVar = (wbb) obj3;
                TL_stories.TL_stories_getAllStories tL_stories_getAllStories = (TL_stories.TL_stories_getAllStories) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = wbbVar.a;
                SharedPreferences sharedPreferences = wbbVar.l;
                if (z3) {
                    wbbVar.r = false;
                } else {
                    wbbVar.q = false;
                }
                ue4.b("StoriesController loaded stories from server state=" + tL_stories_getAllStories.state + " more=" + tL_stories_getAllStories.next + "  " + tLObject);
                if (tLObject instanceof TL_stories.TL_stories_allStories) {
                    TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) tLObject;
                    oj7.a0(i2).n1(tL_stories_allStories.users, null, true, true);
                    int i3 = tL_stories_allStories.count;
                    if (!z3) {
                        wbbVar.u = i3;
                        wbbVar.p = tL_stories_allStories.has_more;
                        wbbVar.o = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state", wbbVar.o).putBoolean("last_stories_has_more", wbbVar.p).putInt("total_stores", wbbVar.u).apply();
                    } else {
                        wbbVar.v = i3;
                        wbbVar.z = tL_stories_allStories.has_more;
                        wbbVar.y = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", wbbVar.y).putBoolean("last_stories_has_more_hidden", wbbVar.z).putInt("total_stores_hidden", wbbVar.v).apply();
                    }
                    wbbVar.a0(tL_stories_allStories, z3, false, z2);
                    return;
                } else if (tLObject instanceof TL_stories.TL_stories_allStoriesNotModified) {
                    if (!z3) {
                        wbbVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        wbbVar.o = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", wbbVar.o).apply();
                        z = wbbVar.p;
                    } else {
                        wbbVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        wbbVar.y = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", wbbVar.y).apply();
                        z = wbbVar.z;
                    }
                    if (z) {
                        ds7.f(i2).k(328, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                hcb hcbVar = (hcb) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                rc rcVar = (rc) obj;
                int i4 = hcbVar.a;
                oj7 oj7Var = hcbVar.b;
                SQLiteDatabase sQLiteDatabase = oj7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList5.get(i5);
                    long n = uh3.n(peerStories.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = peerStories.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = hcbVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        ue4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                TLRPC.User X1 = yg7.s1(i4).X1(Long.valueOf(longValue));
                                if (X1 == null) {
                                    X1 = oj7.a0(i4).i0(longValue);
                                }
                                if (X1 == null || (X1.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                TLRPC.Chat M0 = yg7.s1(i4).M0(Long.valueOf(j));
                                if (M0 == null) {
                                    M0 = oj7.a0(i4).P(j);
                                }
                                if (M0 == null || (M0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (d21.a) {
                            ue4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        String join = TextUtils.join(",", arrayList7);
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + join + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        oj7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList5.get(i7);
                    hcbVar.g(uh3.n(peerStories2.peer), peerStories2);
                }
                ol.d3(rcVar);
                return;
        }
    }

    public i27(wbb wbbVar, boolean z, TL_stories.TL_stories_getAllStories tL_stories_getAllStories, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = wbbVar;
        this.b = z;
        this.e = tL_stories_getAllStories;
        this.f = tLObject;
        this.c = z2;
    }

    public i27(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public i27(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
