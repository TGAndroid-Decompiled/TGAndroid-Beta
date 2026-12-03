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
public final class k27 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public k27(xf9 xf9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = xf9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        qic qicVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                u07 u07Var = (u07) obj;
                w17 w17Var = ((o27) ((g54) obj3).d).j;
                w17Var.t();
                ul8 ul8Var = w17Var.t;
                j0f.b(ul8Var, (v07) obj2);
                int h = ul8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (ul8Var.m0(2)) {
                            ul8Var.a();
                        }
                    } else if (h == 4 && ul8Var.m0(4)) {
                        ul8Var.E();
                    }
                }
                if (z2 && ul8Var.m0(1)) {
                    ul8Var.j();
                }
                el8 el8Var = new el8();
                el8Var.a.d(31, 2);
                el8Var.a(1, z2);
                el8Var.b();
                w17Var.n(u07Var);
                return;
            case 1:
                ut5 ut5Var = (ut5) obj;
                ((m28) obj3).l((j68) obj2, z3, z2);
                if (ut5Var != null) {
                    ut5Var.run();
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
                m28 m28Var = ((xf9) obj3).E.c;
                gsa gsaVar = m28Var.g;
                em4 h2 = m28Var.h(new RectF(0.0f, 0.0f, gsaVar.a, gsaVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final y6a y6aVar = (y6a) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = iw6.d0(y6aVar.W).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = tx3.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                qic qicVar2 = new qic() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final y6a y6aVar2 = y6a.this;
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
                                y6a y6aVar3 = y6a.this;
                                b5a b5aVar = y6aVar3.K1;
                                if (b5aVar != null) {
                                    pl.r(b5aVar);
                                    y6aVar3.K1 = null;
                                }
                                String str3 = y6aVar3.B1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                y6aVar3.A1 = true;
                                y6aVar3.z(true, z6);
                                p5a p5aVar = y6aVar3.g0;
                                if (p5aVar != null) {
                                    p5aVar.d(true);
                                }
                                ArrayList arrayList9 = y6aVar3.C1;
                                if (arrayList9 == null) {
                                    y6aVar3.C1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = y6aVar3.F1;
                                if (arrayList10 == null) {
                                    y6aVar3.F1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = y6aVar3.E1;
                                if (arrayList11 == null) {
                                    y6aVar3.E1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = y6aVar3.D1;
                                if (arrayList12 == null) {
                                    y6aVar3.D1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                y6aVar3.j0.z0(0);
                                int i2 = y6aVar3.a0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        y6aVar3.C1.addAll(arrayList13);
                                    } else {
                                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hashMap3.get(str4);
                                        if (tL_availableReaction != null) {
                                            y6aVar3.C1.add(ga9.c(tL_availableReaction));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        y6aVar3.D1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = y6aVar3.C1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    y6aVar3.C1.add(ga9.b((String) it2.next()));
                                }
                                y6aVar3.F1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    y6aVar3.E1.addAll((ArrayList) obj6);
                                }
                                y6aVar3.r0.E(!z7);
                            }
                        });
                    }
                };
                int i = y6aVar.a0;
                if (i == 13) {
                    Utilities.u(0, new qic() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    y6a y6aVar2 = y6aVar;
                                    iw6.d0(y6aVar2.W).X(y6a.c2, str, false, new k2a(linkedHashSet2, (Runnable) obj4, (byte) 1), false, false, false, false, 0);
                                    return;
                                default:
                                    y6a y6aVar3 = y6aVar;
                                    String str2 = str;
                                    iw6 d0 = iw6.d0(y6aVar3.W);
                                    i5a i5aVar = new i5a(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        i5aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new aa5(str2, d0.t0(5), d0.t0[1], i5aVar, (byte) 28));
                                    return;
                            }
                        }
                    }, qicVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        qicVar = new qic() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = ah7.s1(y6aVar.W).E0();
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
                                                        arrayList5.add(ga9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        y6a y6aVar2 = y6aVar;
                                        iw6.d0(y6aVar2.W).X(y6a.c2, str, false, new bu(y6aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        qicVar = new qic() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = ah7.s1(y6aVar.W).E0();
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
                                                        arrayList5.add(ga9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        y6a y6aVar2 = y6aVar;
                                        iw6.d0(y6aVar2.W).X(y6a.c2, str, false, new bu(y6aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.u(0, qicVar, qicVar2);
                    return;
                } else {
                    Utilities.u(0, new p62(d, str, linkedHashSet, (byte) 4), new qic() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    y6a y6aVar2 = y6aVar;
                                    iw6.d0(y6aVar2.W).X(y6a.c2, str, false, new k2a(linkedHashSet, (Runnable) obj4, (byte) 1), false, false, false, false, 0);
                                    return;
                                default:
                                    y6a y6aVar3 = y6aVar;
                                    String str2 = str;
                                    iw6 d0 = iw6.d0(y6aVar3.W);
                                    i5a i5aVar = new i5a(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        i5aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new aa5(str2, d0.t0(5), d0.t0[1], i5aVar, (byte) 28));
                                    return;
                            }
                        }
                    }, new jv0(y6aVar, strArr, str, linkedHashSet, (byte) 19), new mu8(y6aVar, d, linkedHashSet, str, hashMap, arrayList), new jv0((Object) y6aVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 20), new cr7(y6aVar, str, arrayList4, false, (byte) 7), qicVar2);
                    return;
                }
            case 5:
                xbb xbbVar = (xbb) obj3;
                TL_stories.TL_stories_getAllStories tL_stories_getAllStories = (TL_stories.TL_stories_getAllStories) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = xbbVar.a;
                SharedPreferences sharedPreferences = xbbVar.l;
                if (z3) {
                    xbbVar.r = false;
                } else {
                    xbbVar.q = false;
                }
                ve4.b("StoriesController loaded stories from server state=" + tL_stories_getAllStories.state + " more=" + tL_stories_getAllStories.next + "  " + tLObject);
                if (tLObject instanceof TL_stories.TL_stories_allStories) {
                    TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) tLObject;
                    pj7.a0(i2).o1(tL_stories_allStories.users, null, true, true);
                    int i3 = tL_stories_allStories.count;
                    if (!z3) {
                        xbbVar.u = i3;
                        xbbVar.p = tL_stories_allStories.has_more;
                        xbbVar.o = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state", xbbVar.o).putBoolean("last_stories_has_more", xbbVar.p).putInt("total_stores", xbbVar.u).apply();
                    } else {
                        xbbVar.v = i3;
                        xbbVar.z = tL_stories_allStories.has_more;
                        xbbVar.y = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", xbbVar.y).putBoolean("last_stories_has_more_hidden", xbbVar.z).putInt("total_stores_hidden", xbbVar.v).apply();
                    }
                    xbbVar.a0(tL_stories_allStories, z3, false, z2);
                    return;
                } else if (tLObject instanceof TL_stories.TL_stories_allStoriesNotModified) {
                    if (!z3) {
                        xbbVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        xbbVar.o = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", xbbVar.o).apply();
                        z = xbbVar.p;
                    } else {
                        xbbVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        xbbVar.y = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", xbbVar.y).apply();
                        z = xbbVar.z;
                    }
                    if (z) {
                        es7.f(i2).k(328, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                icb icbVar = (icb) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                sc scVar = (sc) obj;
                int i4 = icbVar.a;
                pj7 pj7Var = icbVar.b;
                SQLiteDatabase sQLiteDatabase = pj7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList5.get(i5);
                    long n = vh3.n(peerStories.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = peerStories.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = icbVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                TLRPC.User X1 = ah7.s1(i4).X1(Long.valueOf(longValue));
                                if (X1 == null) {
                                    X1 = pj7.a0(i4).i0(longValue);
                                }
                                if (X1 == null || (X1.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                TLRPC.Chat M0 = ah7.s1(i4).M0(Long.valueOf(j));
                                if (M0 == null) {
                                    M0 = pj7.a0(i4).P(j);
                                }
                                if (M0 == null || (M0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (e21.a) {
                            ve4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        String join = TextUtils.join(",", arrayList7);
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + join + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        pj7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList5.get(i7);
                    icbVar.g(vh3.n(peerStories2.peer), peerStories2);
                }
                pl.e3(scVar);
                return;
        }
    }

    public k27(xbb xbbVar, boolean z, TL_stories.TL_stories_getAllStories tL_stories_getAllStories, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = xbbVar;
        this.b = z;
        this.e = tL_stories_getAllStories;
        this.f = tLObject;
        this.c = z2;
    }

    public k27(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public k27(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
