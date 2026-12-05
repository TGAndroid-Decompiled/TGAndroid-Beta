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
public final class u27 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public u27(ch9 ch9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = ch9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        fkc fkcVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                f17 f17Var = (f17) obj;
                g27 g27Var = ((y27) ((g54) obj3).d).j;
                g27Var.t();
                bn8 bn8Var = g27Var.t;
                a2f.b(bn8Var, (g17) obj2);
                int h = bn8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (bn8Var.m0(2)) {
                            bn8Var.a();
                        }
                    } else if (h == 4 && bn8Var.m0(4)) {
                        bn8Var.E();
                    }
                }
                if (z2 && bn8Var.m0(1)) {
                    bn8Var.j();
                }
                lm8 lm8Var = new lm8();
                lm8Var.a.d(31, 2);
                lm8Var.a(1, z2);
                lm8Var.b();
                g27Var.n(f17Var);
                return;
            case 1:
                bu5 bu5Var = (bu5) obj;
                ((u38) obj3).l((s78) obj2, z3, z2);
                if (bu5Var != null) {
                    bu5Var.run();
                    return;
                }
                return;
            case 2:
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) obj3).F2((TLRPC.User) obj2, (String) obj, z3, z2);
                return;
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                u38 u38Var = ((ch9) obj3).E.c;
                sta staVar = u38Var.g;
                nm4 h2 = u38Var.h(new RectF(0.0f, 0.0f, staVar.a, staVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final g8a g8aVar = (g8a) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = sw6.d0(g8aVar.W).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = ux3.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                fkc fkcVar2 = new fkc() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final g8a g8aVar2 = g8a.this;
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
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                g8a g8aVar3 = g8a.this;
                                j6a j6aVar = g8aVar3.K1;
                                if (j6aVar != null) {
                                    pl.r(j6aVar);
                                    g8aVar3.K1 = null;
                                }
                                String str3 = g8aVar3.B1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                g8aVar3.A1 = true;
                                g8aVar3.z(true, z6);
                                x6a x6aVar = g8aVar3.g0;
                                if (x6aVar != null) {
                                    x6aVar.d(true);
                                }
                                ArrayList arrayList9 = g8aVar3.C1;
                                if (arrayList9 == null) {
                                    g8aVar3.C1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = g8aVar3.F1;
                                if (arrayList10 == null) {
                                    g8aVar3.F1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = g8aVar3.E1;
                                if (arrayList11 == null) {
                                    g8aVar3.E1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = g8aVar3.D1;
                                if (arrayList12 == null) {
                                    g8aVar3.D1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                g8aVar3.j0.z0(0);
                                int i2 = g8aVar3.a0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        g8aVar3.C1.addAll(arrayList13);
                                    } else {
                                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hashMap3.get(str4);
                                        if (tL_availableReaction != null) {
                                            g8aVar3.C1.add(nb9.c(tL_availableReaction));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        g8aVar3.D1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = g8aVar3.C1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    g8aVar3.C1.add(nb9.b((String) it2.next()));
                                }
                                g8aVar3.F1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    g8aVar3.E1.addAll((ArrayList) obj6);
                                }
                                g8aVar3.r0.E(!z7);
                            }
                        });
                    }
                };
                int i = g8aVar.a0;
                if (i == 13) {
                    Utilities.u(0, new fkc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    g8a g8aVar2 = g8aVar;
                                    sw6.d0(g8aVar2.W).X(g8a.c2, str, false, new q3a(linkedHashSet2, (Runnable) obj4, (byte) 1), false, false, false, false, 0);
                                    return;
                                default:
                                    g8a g8aVar3 = g8aVar;
                                    String str2 = str;
                                    sw6 d0 = sw6.d0(g8aVar3.W);
                                    q6a q6aVar = new q6a(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        q6aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new ia5(str2, d0.t0(5), d0.t0[1], q6aVar, (byte) 28));
                                    return;
                            }
                        }
                    }, fkcVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        fkcVar = new fkc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = kh7.s1(g8aVar.W).E0();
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
                                                        arrayList5.add(nb9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        g8a g8aVar2 = g8aVar;
                                        sw6.d0(g8aVar2.W).X(g8a.c2, str, false, new bu(g8aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        fkcVar = new fkc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = kh7.s1(g8aVar.W).E0();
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
                                                        arrayList5.add(nb9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        g8a g8aVar2 = g8aVar;
                                        sw6.d0(g8aVar2.W).X(g8a.c2, str, false, new bu(g8aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.u(0, fkcVar, fkcVar2);
                    return;
                } else {
                    Utilities.u(0, new o62(d, str, linkedHashSet, (byte) 4), new fkc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    g8a g8aVar2 = g8aVar;
                                    sw6.d0(g8aVar2.W).X(g8a.c2, str, false, new q3a(linkedHashSet, (Runnable) obj4, (byte) 1), false, false, false, false, 0);
                                    return;
                                default:
                                    g8a g8aVar3 = g8aVar;
                                    String str2 = str;
                                    sw6 d0 = sw6.d0(g8aVar3.W);
                                    q6a q6aVar = new q6a(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        q6aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new ia5(str2, d0.t0(5), d0.t0[1], q6aVar, (byte) 28));
                                    return;
                            }
                        }
                    }, new jv0(g8aVar, strArr, str, linkedHashSet, (byte) 20), new tv8(g8aVar, d, linkedHashSet, str, hashMap, arrayList), new jv0((Object) g8aVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 21), new xr7(g8aVar, str, arrayList4, false, (byte) 7), fkcVar2);
                    return;
                }
            case 5:
                mdb mdbVar = (mdb) obj3;
                TL_stories.TL_stories_getAllStories tL_stories_getAllStories = (TL_stories.TL_stories_getAllStories) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = mdbVar.a;
                SharedPreferences sharedPreferences = mdbVar.l;
                if (z3) {
                    mdbVar.r = false;
                } else {
                    mdbVar.q = false;
                }
                ef4.b("StoriesController loaded stories from server state=" + tL_stories_getAllStories.state + " more=" + tL_stories_getAllStories.next + "  " + tLObject);
                if (tLObject instanceof TL_stories.TL_stories_allStories) {
                    TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) tLObject;
                    ak7.a0(i2).o1(tL_stories_allStories.users, null, true, true);
                    int i3 = tL_stories_allStories.count;
                    if (!z3) {
                        mdbVar.u = i3;
                        mdbVar.p = tL_stories_allStories.has_more;
                        mdbVar.o = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state", mdbVar.o).putBoolean("last_stories_has_more", mdbVar.p).putInt("total_stores", mdbVar.u).apply();
                    } else {
                        mdbVar.v = i3;
                        mdbVar.z = tL_stories_allStories.has_more;
                        mdbVar.y = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", mdbVar.y).putBoolean("last_stories_has_more_hidden", mdbVar.z).putInt("total_stores_hidden", mdbVar.v).apply();
                    }
                    mdbVar.a0(tL_stories_allStories, z3, false, z2);
                    return;
                } else if (tLObject instanceof TL_stories.TL_stories_allStoriesNotModified) {
                    if (!z3) {
                        mdbVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        mdbVar.o = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", mdbVar.o).apply();
                        z = mdbVar.p;
                    } else {
                        mdbVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        mdbVar.y = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", mdbVar.y).apply();
                        z = mdbVar.z;
                    }
                    if (z) {
                        rt7.f(i2).k(330, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                ydb ydbVar = (ydb) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                sc scVar = (sc) obj;
                int i4 = ydbVar.a;
                ak7 ak7Var = ydbVar.b;
                SQLiteDatabase sQLiteDatabase = ak7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList5.get(i5);
                    long n = uh3.n(peerStories.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = peerStories.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = ydbVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                TLRPC.User X1 = kh7.s1(i4).X1(Long.valueOf(longValue));
                                if (X1 == null) {
                                    X1 = ak7.a0(i4).i0(longValue);
                                }
                                if (X1 == null || (X1.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                TLRPC.Chat M0 = kh7.s1(i4).M0(Long.valueOf(j));
                                if (M0 == null) {
                                    M0 = ak7.a0(i4).P(j);
                                }
                                if (M0 == null || (M0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (e21.a) {
                            ef4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        String join = TextUtils.join(",", arrayList7);
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + join + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        ak7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList5.get(i7);
                    ydbVar.g(uh3.n(peerStories2.peer), peerStories2);
                }
                pl.e3(scVar);
                return;
        }
    }

    public u27(mdb mdbVar, boolean z, TL_stories.TL_stories_getAllStories tL_stories_getAllStories, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = mdbVar;
        this.b = z;
        this.e = tL_stories_getAllStories;
        this.f = tLObject;
        this.c = z2;
    }

    public u27(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public u27(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
