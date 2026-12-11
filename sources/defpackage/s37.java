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
public final class s37 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public s37(hi9 hi9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = hi9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        xkc xkcVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                d27 d27Var = (d27) obj;
                e37 e37Var = ((w37) ((m54) obj3).d).j;
                e37Var.t();
                fo8 fo8Var = e37Var.t;
                q2f.b(fo8Var, (e27) obj2);
                int h = fo8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (fo8Var.m0(2)) {
                            fo8Var.a();
                        }
                    } else if (h == 4 && fo8Var.m0(4)) {
                        fo8Var.E();
                    }
                }
                if (z2 && fo8Var.m0(1)) {
                    fo8Var.i();
                }
                pn8 pn8Var = new pn8();
                pn8Var.a.e(31, 2);
                pn8Var.a(1, z2);
                pn8Var.b();
                e37Var.n(d27Var);
                return;
            case 1:
                lv5 lv5Var = (lv5) obj;
                ((x48) obj3).l((u88) obj2, z3, z2);
                if (lv5Var != null) {
                    lv5Var.run();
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
                x48 x48Var = ((hi9) obj3).E.c;
                wua wuaVar = x48Var.g;
                bq4 h2 = x48Var.h(new RectF(0.0f, 0.0f, wuaVar.a, wuaVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final e9a e9aVar = (e9a) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = rx6.d0(e9aVar.W).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = ay3.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                xkc xkcVar2 = new xkc() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final e9a e9aVar2 = e9a.this;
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
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                e9a e9aVar3 = e9a.this;
                                h7a h7aVar = e9aVar3.K1;
                                if (h7aVar != null) {
                                    am.r(h7aVar);
                                    e9aVar3.K1 = null;
                                }
                                String str3 = e9aVar3.B1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                e9aVar3.A1 = true;
                                e9aVar3.z(true, z6);
                                v7a v7aVar = e9aVar3.g0;
                                if (v7aVar != null) {
                                    v7aVar.d(true);
                                }
                                ArrayList arrayList9 = e9aVar3.C1;
                                if (arrayList9 == null) {
                                    e9aVar3.C1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = e9aVar3.F1;
                                if (arrayList10 == null) {
                                    e9aVar3.F1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = e9aVar3.E1;
                                if (arrayList11 == null) {
                                    e9aVar3.E1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = e9aVar3.D1;
                                if (arrayList12 == null) {
                                    e9aVar3.D1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                e9aVar3.j0.z0(0);
                                int i2 = e9aVar3.a0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        e9aVar3.C1.addAll(arrayList13);
                                    } else {
                                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hashMap3.get(str4);
                                        if (tL_availableReaction != null) {
                                            e9aVar3.C1.add(sc9.c(tL_availableReaction));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        e9aVar3.D1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = e9aVar3.C1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    e9aVar3.C1.add(sc9.b((String) it2.next()));
                                }
                                e9aVar3.F1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    e9aVar3.E1.addAll((ArrayList) obj6);
                                }
                                e9aVar3.r0.E(!z7);
                            }
                        });
                    }
                };
                int i = e9aVar.a0;
                if (i == 13) {
                    Utilities.u(0, new xkc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    e9a e9aVar2 = e9aVar;
                                    rx6.d0(e9aVar2.W).X(e9a.c2, str, false, new n4a(linkedHashSet2, (Runnable) obj4, (byte) 1), false, false, false, false, 0);
                                    return;
                                default:
                                    e9a e9aVar3 = e9aVar;
                                    String str2 = str;
                                    rx6 d0 = rx6.d0(e9aVar3.W);
                                    o7a o7aVar = new o7a(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        o7aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new tb5(str2, d0.t0(5), d0.t0[1], o7aVar, (byte) 28));
                                    return;
                            }
                        }
                    }, xkcVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        xkcVar = new xkc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = li7.s1(e9aVar.W).E0();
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
                                                        arrayList5.add(sc9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        e9a e9aVar2 = e9aVar;
                                        rx6.d0(e9aVar2.W).X(e9a.c2, str, false, new lu(e9aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        xkcVar = new xkc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = li7.s1(e9aVar.W).E0();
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
                                                        arrayList5.add(sc9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        e9a e9aVar2 = e9aVar;
                                        rx6.d0(e9aVar2.W).X(e9a.c2, str, false, new lu(e9aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.u(0, xkcVar, xkcVar2);
                    return;
                } else {
                    Utilities.u(0, new u62(d, str, linkedHashSet, (byte) 4), new xkc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    e9a e9aVar2 = e9aVar;
                                    rx6.d0(e9aVar2.W).X(e9a.c2, str, false, new n4a(linkedHashSet, (Runnable) obj4, (byte) 1), false, false, false, false, 0);
                                    return;
                                default:
                                    e9a e9aVar3 = e9aVar;
                                    String str2 = str;
                                    rx6 d0 = rx6.d0(e9aVar3.W);
                                    o7a o7aVar = new o7a(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        o7aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new tb5(str2, d0.t0(5), d0.t0[1], o7aVar, (byte) 28));
                                    return;
                            }
                        }
                    }, new tv0(e9aVar, strArr, str, linkedHashSet, (byte) 20), new uw8(e9aVar, d, linkedHashSet, str, hashMap, arrayList), new tv0((Object) e9aVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 21), new xs7(e9aVar, str, arrayList4, false, (byte) 7), xkcVar2);
                    return;
                }
            case 5:
                meb mebVar = (meb) obj3;
                TL_stories.TL_stories_getAllStories tL_stories_getAllStories = (TL_stories.TL_stories_getAllStories) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = mebVar.a;
                SharedPreferences sharedPreferences = mebVar.l;
                if (z3) {
                    mebVar.r = false;
                } else {
                    mebVar.q = false;
                }
                lf4.b("StoriesController loaded stories from server state=" + tL_stories_getAllStories.state + " more=" + tL_stories_getAllStories.next + "  " + tLObject);
                if (tLObject instanceof TL_stories.TL_stories_allStories) {
                    TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) tLObject;
                    zk7.a0(i2).o1(tL_stories_allStories.users, null, true, true);
                    int i3 = tL_stories_allStories.count;
                    if (!z3) {
                        mebVar.u = i3;
                        mebVar.p = tL_stories_allStories.has_more;
                        mebVar.o = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state", mebVar.o).putBoolean("last_stories_has_more", mebVar.p).putInt("total_stores", mebVar.u).apply();
                    } else {
                        mebVar.v = i3;
                        mebVar.z = tL_stories_allStories.has_more;
                        mebVar.y = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", mebVar.y).putBoolean("last_stories_has_more_hidden", mebVar.z).putInt("total_stores_hidden", mebVar.v).apply();
                    }
                    mebVar.a0(tL_stories_allStories, z3, false, z2);
                    return;
                } else if (tLObject instanceof TL_stories.TL_stories_allStoriesNotModified) {
                    if (!z3) {
                        mebVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        mebVar.o = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", mebVar.o).apply();
                        z = mebVar.p;
                    } else {
                        mebVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        mebVar.y = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", mebVar.y).apply();
                        z = mebVar.z;
                    }
                    if (z) {
                        ru7.f(i2).k(330, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                xeb xebVar = (xeb) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                uc ucVar = (uc) obj;
                int i4 = xebVar.a;
                zk7 zk7Var = xebVar.b;
                SQLiteDatabase sQLiteDatabase = zk7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList5.get(i5);
                    long n = fi3.n(peerStories.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = peerStories.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = xebVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                TLRPC.User X1 = li7.s1(i4).X1(Long.valueOf(longValue));
                                if (X1 == null) {
                                    X1 = zk7.a0(i4).i0(longValue);
                                }
                                if (X1 == null || (X1.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                TLRPC.Chat M0 = li7.s1(i4).M0(Long.valueOf(j));
                                if (M0 == null) {
                                    M0 = zk7.a0(i4).P(j);
                                }
                                if (M0 == null || (M0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (o21.a) {
                            lf4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        String join = TextUtils.join(",", arrayList7);
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + join + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        zk7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList5.get(i7);
                    xebVar.g(fi3.n(peerStories2.peer), peerStories2);
                }
                am.f3(ucVar);
                return;
        }
    }

    public s37(meb mebVar, boolean z, TL_stories.TL_stories_getAllStories tL_stories_getAllStories, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = mebVar;
        this.b = z;
        this.e = tL_stories_getAllStories;
        this.f = tLObject;
        this.c = z2;
    }

    public s37(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public s37(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
