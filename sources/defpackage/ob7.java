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
public final class ob7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ob7(xr9 xr9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = xr9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        qhe qheVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                z97 z97Var = (z97) obj;
                ab7 ab7Var = ((sb7) ((x94) obj3).e).j;
                ab7Var.t();
                kx8 kx8Var = ab7Var.t;
                l1h.b(kx8Var, (aa7) obj2);
                int h = kx8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (kx8Var.m0(2)) {
                            kx8Var.d();
                        }
                    } else if (h == 4 && kx8Var.m0(4)) {
                        kx8Var.E();
                    }
                }
                if (z2 && kx8Var.m0(1)) {
                    kx8Var.i();
                }
                uw8 uw8Var = new uw8();
                uw8Var.a.d(31, 2);
                uw8Var.a(1, z2);
                uw8Var.b();
                ab7Var.n(z97Var);
                return;
            case 1:
                f26 f26Var = (f26) obj;
                ((ce8) obj3).l((ai8) obj2, z3, z2);
                if (f26Var != null) {
                    f26Var.run();
                    return;
                }
                return;
            case 2:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).b3((TLRPC.User) obj2, (String) obj, z3, z2);
                return;
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                ce8 ce8Var = ((xr9) obj3).H.c;
                v5b v5bVar = ce8Var.g;
                ti4 h2 = ce8Var.h(new RectF(0.0f, 0.0f, v5bVar.a, v5bVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final pja pjaVar = (pja) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = q57.e0(pjaVar.c0).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = p24.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                qhe qheVar2 = new qhe() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final pja pjaVar2 = pja.this;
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
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                pja pjaVar3 = pja.this;
                                tha thaVar = pjaVar3.N1;
                                if (thaVar != null) {
                                    an.r(thaVar);
                                    pjaVar3.N1 = null;
                                }
                                String str3 = pjaVar3.E1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                pjaVar3.D1 = true;
                                pjaVar3.y(true, z6);
                                hia hiaVar = pjaVar3.j0;
                                if (hiaVar != null) {
                                    hiaVar.d(true);
                                }
                                ArrayList arrayList9 = pjaVar3.F1;
                                if (arrayList9 == null) {
                                    pjaVar3.F1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = pjaVar3.I1;
                                if (arrayList10 == null) {
                                    pjaVar3.I1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = pjaVar3.H1;
                                if (arrayList11 == null) {
                                    pjaVar3.H1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = pjaVar3.G1;
                                if (arrayList12 == null) {
                                    pjaVar3.G1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                pjaVar3.m0.B0(0);
                                int i2 = pjaVar3.d0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        pjaVar3.F1.addAll(arrayList13);
                                    } else {
                                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hashMap3.get(str4);
                                        if (tL_availableReaction != null) {
                                            pjaVar3.F1.add(jm9.c(tL_availableReaction));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        pjaVar3.G1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = pjaVar3.F1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    pjaVar3.F1.add(jm9.b((String) it2.next()));
                                }
                                pjaVar3.I1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    pjaVar3.H1.addAll((ArrayList) obj6);
                                }
                                pjaVar3.u0.E(!z7);
                            }
                        });
                    }
                };
                int i = pjaVar.d0;
                if (i == 13) {
                    Utilities.u(0, new qhe() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    pja pjaVar2 = pjaVar;
                                    q57.e0(pjaVar2.c0).Y(pja.f2, str, false, new m6a(linkedHashSet2, (Runnable) obj4, (byte) 5), false, false, false, false, 0);
                                    return;
                                default:
                                    pja pjaVar3 = pjaVar;
                                    String str2 = str;
                                    q57 e0 = q57.e0(pjaVar3.c0);
                                    aia aiaVar = new aia(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        aiaVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new oi5(str2, e0.u0(5), e0.w0[1], aiaVar));
                                    return;
                            }
                        }
                    }, qheVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        qheVar = new qhe() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects G0 = kq7.w1(pjaVar.c0).G0();
                                        if (G0 != null) {
                                            for (int i2 = 0; i2 < G0.effects.size(); i2++) {
                                                try {
                                                    TLRPC.TL_availableEffect tL_availableEffect = G0.effects.get(i2);
                                                    if (str2.contains(tL_availableEffect.emoticon)) {
                                                        if (tL_availableEffect.effect_animation_id == 0) {
                                                            arrayList5 = arrayList2;
                                                        } else {
                                                            arrayList5 = arrayList;
                                                        }
                                                        arrayList5.add(jm9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        pja pjaVar2 = pjaVar;
                                        q57.e0(pjaVar2.c0).Y(pja.f2, str, false, new mv(pjaVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        qheVar = new qhe() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects G0 = kq7.w1(pjaVar.c0).G0();
                                        if (G0 != null) {
                                            for (int i2 = 0; i2 < G0.effects.size(); i2++) {
                                                try {
                                                    TLRPC.TL_availableEffect tL_availableEffect = G0.effects.get(i2);
                                                    if (str2.contains(tL_availableEffect.emoticon)) {
                                                        if (tL_availableEffect.effect_animation_id == 0) {
                                                            arrayList5 = arrayList2;
                                                        } else {
                                                            arrayList5 = arrayList;
                                                        }
                                                        arrayList5.add(jm9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        pja pjaVar2 = pjaVar;
                                        q57.e0(pjaVar2.c0).Y(pja.f2, str, false, new mv(pjaVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.u(0, qheVar, qheVar2);
                    return;
                } else {
                    Utilities.u(0, new m82(d, str, linkedHashSet, (byte) 4), new qhe() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    pja pjaVar2 = pjaVar;
                                    q57.e0(pjaVar2.c0).Y(pja.f2, str, false, new m6a(linkedHashSet, (Runnable) obj4, (byte) 5), false, false, false, false, 0);
                                    return;
                                default:
                                    pja pjaVar3 = pjaVar;
                                    String str2 = str;
                                    q57 e0 = q57.e0(pjaVar3.c0);
                                    aia aiaVar = new aia(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        aiaVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new oi5(str2, e0.u0(5), e0.w0[1], aiaVar));
                                    return;
                            }
                        }
                    }, new bx0(pjaVar, strArr, str, linkedHashSet, (byte) 20), new z69(pjaVar, d, linkedHashSet, str, hashMap, arrayList), new bx0((Object) pjaVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 21), new mn7(pjaVar, str, arrayList4, (byte) 8), qheVar2);
                    return;
                }
            case 5:
                npb npbVar = (npb) obj3;
                lid lidVar = (lid) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = npbVar.a;
                SharedPreferences sharedPreferences = npbVar.l;
                if (z3) {
                    npbVar.r = false;
                } else {
                    npbVar.q = false;
                }
                mk4.b("StoriesController loaded stories from server state=" + lidVar.state + " more=" + lidVar.next + "  " + tLObject);
                if (tLObject instanceof TL_stories.TL_stories_allStories) {
                    TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) tLObject;
                    at7.b0(i2).r1(tL_stories_allStories.users, null, true, true);
                    int i3 = tL_stories_allStories.count;
                    if (!z3) {
                        npbVar.u = i3;
                        npbVar.p = tL_stories_allStories.has_more;
                        npbVar.o = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state", npbVar.o).putBoolean("last_stories_has_more", npbVar.p).putInt("total_stores", npbVar.u).apply();
                    } else {
                        npbVar.v = i3;
                        npbVar.z = tL_stories_allStories.has_more;
                        npbVar.y = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", npbVar.y).putBoolean("last_stories_has_more_hidden", npbVar.z).putInt("total_stores_hidden", npbVar.v).apply();
                    }
                    npbVar.a0(tL_stories_allStories, z3, false, z2);
                    return;
                } else if (tLObject instanceof TL_stories.TL_stories_allStoriesNotModified) {
                    if (!z3) {
                        npbVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        npbVar.o = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", npbVar.o).apply();
                        z = npbVar.p;
                    } else {
                        npbVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        npbVar.y = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", npbVar.y).apply();
                        z = npbVar.z;
                    }
                    if (z) {
                        e38.f(i2).k(334, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                ypb ypbVar = (ypb) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                wd wdVar = (wd) obj;
                int i4 = ypbVar.a;
                at7 at7Var = ypbVar.b;
                SQLiteDatabase sQLiteDatabase = at7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList5.get(i5);
                    long n = dm3.n(peerStories.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = peerStories.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = ypbVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                TLRPC.User b2 = kq7.w1(i4).b2(Long.valueOf(longValue));
                                if (b2 == null) {
                                    b2 = at7.b0(i4).j0(longValue);
                                }
                                if (b2 == null || (b2.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                TLRPC.Chat O0 = kq7.w1(i4).O0(Long.valueOf(j));
                                if (O0 == null) {
                                    O0 = at7.b0(i4).Q(j);
                                }
                                if (O0 == null || (O0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (a41.a) {
                            mk4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        String join = TextUtils.join(",", arrayList7);
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + join + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        at7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList5.get(i7);
                    ypbVar.g(dm3.n(peerStories2.peer), peerStories2);
                }
                an.h3(wdVar);
                return;
        }
    }

    public ob7(npb npbVar, boolean z, lid lidVar, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = npbVar;
        this.b = z;
        this.e = lidVar;
        this.f = tLObject;
        this.c = z2;
    }

    public ob7(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public ob7(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
