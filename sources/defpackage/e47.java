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
public final class e47 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public e47(qi9 qi9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = qi9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        glc glcVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                p27 p27Var = (p27) obj;
                q37 q37Var = ((i47) ((o54) obj3).d).j;
                q37Var.t();
                po8 po8Var = q37Var.t;
                z2f.b(po8Var, (q27) obj2);
                int h = po8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (po8Var.m0(2)) {
                            po8Var.a();
                        }
                    } else if (h == 4 && po8Var.m0(4)) {
                        po8Var.E();
                    }
                }
                if (z2 && po8Var.m0(1)) {
                    po8Var.i();
                }
                zn8 zn8Var = new zn8();
                zn8Var.a.f(31, 2);
                zn8Var.a(1, z2);
                zn8Var.b();
                q37Var.n(p27Var);
                return;
            case 1:
                mv5 mv5Var = (mv5) obj;
                ((i58) obj3).l((e98) obj2, z3, z2);
                if (mv5Var != null) {
                    mv5Var.run();
                    return;
                }
                return;
            case 2:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj3).P2((TLRPC.User) obj2, (String) obj, z3, z2);
                return;
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                i58 i58Var = ((qi9) obj3).E.c;
                cva cvaVar = i58Var.g;
                dq4 h2 = i58Var.h(new RectF(0.0f, 0.0f, cvaVar.a, cvaVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final m9a m9aVar = (m9a) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = dy6.d0(m9aVar.W).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = dy3.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                glc glcVar2 = new glc() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final m9a m9aVar2 = m9a.this;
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
                                m9a m9aVar3 = m9a.this;
                                n7a n7aVar = m9aVar3.K1;
                                if (n7aVar != null) {
                                    bm.r(n7aVar);
                                    m9aVar3.K1 = null;
                                }
                                String str3 = m9aVar3.B1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                m9aVar3.A1 = true;
                                m9aVar3.z(true, z6);
                                c8a c8aVar = m9aVar3.g0;
                                if (c8aVar != null) {
                                    c8aVar.d(true);
                                }
                                ArrayList arrayList9 = m9aVar3.C1;
                                if (arrayList9 == null) {
                                    m9aVar3.C1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = m9aVar3.F1;
                                if (arrayList10 == null) {
                                    m9aVar3.F1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = m9aVar3.E1;
                                if (arrayList11 == null) {
                                    m9aVar3.E1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = m9aVar3.D1;
                                if (arrayList12 == null) {
                                    m9aVar3.D1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                m9aVar3.j0.z0(0);
                                int i2 = m9aVar3.a0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        m9aVar3.C1.addAll(arrayList13);
                                    } else {
                                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hashMap3.get(str4);
                                        if (tL_availableReaction != null) {
                                            m9aVar3.C1.add(bd9.c(tL_availableReaction));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        m9aVar3.D1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = m9aVar3.C1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    m9aVar3.C1.add(bd9.b((String) it2.next()));
                                }
                                m9aVar3.F1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    m9aVar3.E1.addAll((ArrayList) obj6);
                                }
                                m9aVar3.r0.E(!z7);
                            }
                        });
                    }
                };
                int i = m9aVar.a0;
                if (i == 13) {
                    Utilities.u(0, new glc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    m9a m9aVar2 = m9aVar;
                                    dy6.d0(m9aVar2.W).X(m9a.c2, str, false, new v7a(linkedHashSet2, (Runnable) obj4, (byte) 0), false, false, false, false, 0);
                                    return;
                                default:
                                    m9a m9aVar3 = m9aVar;
                                    String str2 = str;
                                    dy6 d0 = dy6.d0(m9aVar3.W);
                                    u7a u7aVar = new u7a(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        u7aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new tb5(str2, d0.t0(5), d0.t0[1], u7aVar, (byte) 28));
                                    return;
                            }
                        }
                    }, glcVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        glcVar = new glc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = xi7.s1(m9aVar.W).E0();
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
                                                        arrayList5.add(bd9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        m9a m9aVar2 = m9aVar;
                                        dy6.d0(m9aVar2.W).X(m9a.c2, str, false, new lu(m9aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        glcVar = new glc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = xi7.s1(m9aVar.W).E0();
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
                                                        arrayList5.add(bd9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        m9a m9aVar2 = m9aVar;
                                        dy6.d0(m9aVar2.W).X(m9a.c2, str, false, new lu(m9aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.u(0, glcVar, glcVar2);
                    return;
                } else {
                    Utilities.u(0, new x62(d, str, linkedHashSet, (byte) 4), new glc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    m9a m9aVar2 = m9aVar;
                                    dy6.d0(m9aVar2.W).X(m9a.c2, str, false, new v7a(linkedHashSet, (Runnable) obj4, (byte) 0), false, false, false, false, 0);
                                    return;
                                default:
                                    m9a m9aVar3 = m9aVar;
                                    String str2 = str;
                                    dy6 d0 = dy6.d0(m9aVar3.W);
                                    u7a u7aVar = new u7a(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        u7aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new tb5(str2, d0.t0(5), d0.t0[1], u7aVar, (byte) 28));
                                    return;
                            }
                        }
                    }, new tv0(m9aVar, strArr, str, linkedHashSet, (byte) 20), new dx8(m9aVar, d, linkedHashSet, str, hashMap, arrayList), new tv0((Object) m9aVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 21), new cg7(m9aVar, str, arrayList4, (byte) 8), glcVar2);
                    return;
                }
            case 5:
                reb rebVar = (reb) obj3;
                TL_stories.TL_stories_getAllStories tL_stories_getAllStories = (TL_stories.TL_stories_getAllStories) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = rebVar.a;
                SharedPreferences sharedPreferences = rebVar.l;
                if (z3) {
                    rebVar.r = false;
                } else {
                    rebVar.q = false;
                }
                mf4.b("StoriesController loaded stories from server state=" + tL_stories_getAllStories.state + " more=" + tL_stories_getAllStories.next + "  " + tLObject);
                if (tLObject instanceof TL_stories.TL_stories_allStories) {
                    TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) tLObject;
                    ml7.a0(i2).o1(tL_stories_allStories.users, null, true, true);
                    int i3 = tL_stories_allStories.count;
                    if (!z3) {
                        rebVar.u = i3;
                        rebVar.p = tL_stories_allStories.has_more;
                        rebVar.o = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state", rebVar.o).putBoolean("last_stories_has_more", rebVar.p).putInt("total_stores", rebVar.u).apply();
                    } else {
                        rebVar.v = i3;
                        rebVar.z = tL_stories_allStories.has_more;
                        rebVar.y = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", rebVar.y).putBoolean("last_stories_has_more_hidden", rebVar.z).putInt("total_stores_hidden", rebVar.v).apply();
                    }
                    rebVar.a0(tL_stories_allStories, z3, false, z2);
                    return;
                } else if (tLObject instanceof TL_stories.TL_stories_allStoriesNotModified) {
                    if (!z3) {
                        rebVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        rebVar.o = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", rebVar.o).apply();
                        z = rebVar.p;
                    } else {
                        rebVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        rebVar.y = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", rebVar.y).apply();
                        z = rebVar.z;
                    }
                    if (z) {
                        dv7.f(i2).k(330, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                cfb cfbVar = (cfb) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                vc vcVar = (vc) obj;
                int i4 = cfbVar.a;
                ml7 ml7Var = cfbVar.b;
                SQLiteDatabase sQLiteDatabase = ml7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList5.get(i5);
                    long n = gi3.n(peerStories.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = peerStories.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = cfbVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                TLRPC.User X1 = xi7.s1(i4).X1(Long.valueOf(longValue));
                                if (X1 == null) {
                                    X1 = ml7.a0(i4).i0(longValue);
                                }
                                if (X1 == null || (X1.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                TLRPC.Chat M0 = xi7.s1(i4).M0(Long.valueOf(j));
                                if (M0 == null) {
                                    M0 = ml7.a0(i4).P(j);
                                }
                                if (M0 == null || (M0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (o21.a) {
                            mf4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        String join = TextUtils.join(",", arrayList7);
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + join + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        ml7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList5.get(i7);
                    cfbVar.g(gi3.n(peerStories2.peer), peerStories2);
                }
                bm.f3(vcVar);
                return;
        }
    }

    public e47(reb rebVar, boolean z, TL_stories.TL_stories_getAllStories tL_stories_getAllStories, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = rebVar;
        this.b = z;
        this.e = tL_stories_getAllStories;
        this.f = tLObject;
        this.c = z2;
    }

    public e47(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public e47(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
