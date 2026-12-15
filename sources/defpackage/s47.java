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
public final class s47 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public s47(nj9 nj9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = nj9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        zmc zmcVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                b37 b37Var = (b37) obj;
                e47 e47Var = ((v47) ((d64) obj3).d).j;
                e47Var.t();
                jp8 jp8Var = e47Var.t;
                y4f.b(jp8Var, (c37) obj2);
                int h = jp8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (jp8Var.m0(2)) {
                            jp8Var.a();
                        }
                    } else if (h == 4 && jp8Var.m0(4)) {
                        jp8Var.E();
                    }
                }
                if (z2 && jp8Var.m0(1)) {
                    jp8Var.l();
                }
                to8 to8Var = new to8();
                to8Var.a.e(31, 2);
                to8Var.a(1, z2);
                to8Var.b();
                e47Var.n(b37Var);
                return;
            case 1:
                jw5 jw5Var = (jw5) obj;
                ((c68) obj3).l((aa8) obj2, z3, z2);
                if (jw5Var != null) {
                    jw5Var.run();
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
                c68 c68Var = ((nj9) obj3).E.c;
                iwa iwaVar = c68Var.g;
                rq4 h2 = c68Var.h(new RectF(0.0f, 0.0f, iwaVar.a, iwaVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final naa naaVar = (naa) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = qy6.d0(naaVar.W).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = ry3.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                zmc zmcVar2 = new zmc() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final naa naaVar2 = naa.this;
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
                                naa naaVar3 = naa.this;
                                p8a p8aVar = naaVar3.K1;
                                if (p8aVar != null) {
                                    bm.r(p8aVar);
                                    naaVar3.K1 = null;
                                }
                                String str3 = naaVar3.B1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                naaVar3.A1 = true;
                                naaVar3.z(true, z6);
                                d9a d9aVar = naaVar3.g0;
                                if (d9aVar != null) {
                                    d9aVar.d(true);
                                }
                                ArrayList arrayList9 = naaVar3.C1;
                                if (arrayList9 == null) {
                                    naaVar3.C1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = naaVar3.F1;
                                if (arrayList10 == null) {
                                    naaVar3.F1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = naaVar3.E1;
                                if (arrayList11 == null) {
                                    naaVar3.E1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = naaVar3.D1;
                                if (arrayList12 == null) {
                                    naaVar3.D1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                naaVar3.j0.A0(0);
                                int i2 = naaVar3.a0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        naaVar3.C1.addAll(arrayList13);
                                    } else {
                                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hashMap3.get(str4);
                                        if (tL_availableReaction != null) {
                                            naaVar3.C1.add(yd9.c(tL_availableReaction));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        naaVar3.D1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = naaVar3.C1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    naaVar3.C1.add(yd9.b((String) it2.next()));
                                }
                                naaVar3.F1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    naaVar3.E1.addAll((ArrayList) obj6);
                                }
                                naaVar3.r0.E(!z7);
                            }
                        });
                    }
                };
                int i = naaVar.a0;
                if (i == 13) {
                    Utilities.u(0, new zmc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    naa naaVar2 = naaVar;
                                    qy6.d0(naaVar2.W).X(naa.c2, str, false, new y0a(linkedHashSet2, (Runnable) obj4, (byte) 2), false, false, false, false, 0);
                                    return;
                                default:
                                    naa naaVar3 = naaVar;
                                    String str2 = str;
                                    qy6 d0 = qy6.d0(naaVar3.W);
                                    w8a w8aVar = new w8a(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        w8aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new hb5(str2, d0.t0(5), d0.t0[1], w8aVar, (byte) 29));
                                    return;
                            }
                        }
                    }, zmcVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        zmcVar = new zmc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = mj7.s1(naaVar.W).E0();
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
                                                        arrayList5.add(yd9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        naa naaVar2 = naaVar;
                                        qy6.d0(naaVar2.W).X(naa.c2, str, false, new mu(naaVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        zmcVar = new zmc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = mj7.s1(naaVar.W).E0();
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
                                                        arrayList5.add(yd9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        naa naaVar2 = naaVar;
                                        qy6.d0(naaVar2.W).X(naa.c2, str, false, new mu(naaVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.u(0, zmcVar, zmcVar2);
                    return;
                } else {
                    Utilities.u(0, new u62(d, str, linkedHashSet, (byte) 4), new zmc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    naa naaVar2 = naaVar;
                                    qy6.d0(naaVar2.W).X(naa.c2, str, false, new y0a(linkedHashSet, (Runnable) obj4, (byte) 2), false, false, false, false, 0);
                                    return;
                                default:
                                    naa naaVar3 = naaVar;
                                    String str2 = str;
                                    qy6 d0 = qy6.d0(naaVar3.W);
                                    w8a w8aVar = new w8a(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        w8aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new hb5(str2, d0.t0(5), d0.t0[1], w8aVar, (byte) 29));
                                    return;
                            }
                        }
                    }, new tv0(naaVar, strArr, str, linkedHashSet, (byte) 20), new yx8(naaVar, d, linkedHashSet, str, hashMap, arrayList), new tv0((Object) naaVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 21), new yt7(naaVar, str, arrayList4, false, (byte) 7), zmcVar2);
                    return;
                }
            case 5:
                cgb cgbVar = (cgb) obj3;
                TL_stories.TL_stories_getAllStories tL_stories_getAllStories = (TL_stories.TL_stories_getAllStories) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = cgbVar.a;
                SharedPreferences sharedPreferences = cgbVar.l;
                if (z3) {
                    cgbVar.r = false;
                } else {
                    cgbVar.q = false;
                }
                cg4.b("StoriesController loaded stories from server state=" + tL_stories_getAllStories.state + " more=" + tL_stories_getAllStories.next + "  " + tLObject);
                if (tLObject instanceof TL_stories.TL_stories_allStories) {
                    TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) tLObject;
                    am7.a0(i2).q1(tL_stories_allStories.users, null, true, true);
                    int i3 = tL_stories_allStories.count;
                    if (!z3) {
                        cgbVar.u = i3;
                        cgbVar.p = tL_stories_allStories.has_more;
                        cgbVar.o = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state", cgbVar.o).putBoolean("last_stories_has_more", cgbVar.p).putInt("total_stores", cgbVar.u).apply();
                    } else {
                        cgbVar.v = i3;
                        cgbVar.z = tL_stories_allStories.has_more;
                        cgbVar.y = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", cgbVar.y).putBoolean("last_stories_has_more_hidden", cgbVar.z).putInt("total_stores_hidden", cgbVar.v).apply();
                    }
                    cgbVar.a0(tL_stories_allStories, z3, false, z2);
                    return;
                } else if (tLObject instanceof TL_stories.TL_stories_allStoriesNotModified) {
                    if (!z3) {
                        cgbVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        cgbVar.o = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", cgbVar.o).apply();
                        z = cgbVar.p;
                    } else {
                        cgbVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        cgbVar.y = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", cgbVar.y).apply();
                        z = cgbVar.z;
                    }
                    if (z) {
                        sv7.f(i2).k(330, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                ngb ngbVar = (ngb) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                vc vcVar = (vc) obj;
                int i4 = ngbVar.a;
                am7 am7Var = ngbVar.b;
                SQLiteDatabase sQLiteDatabase = am7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList5.get(i5);
                    long n = si3.n(peerStories.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = peerStories.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = ngbVar.e(arrayList6.get(i6).id, n);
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
                                TLRPC.User X1 = mj7.s1(i4).X1(Long.valueOf(longValue));
                                if (X1 == null) {
                                    X1 = am7.a0(i4).i0(longValue);
                                }
                                if (X1 == null || (X1.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                TLRPC.Chat M0 = mj7.s1(i4).M0(Long.valueOf(j));
                                if (M0 == null) {
                                    M0 = am7.a0(i4).P(j);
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
                        am7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList5.get(i7);
                    ngbVar.g(si3.n(peerStories2.peer), peerStories2);
                }
                bm.f3(vcVar);
                return;
        }
    }

    public s47(cgb cgbVar, boolean z, TL_stories.TL_stories_getAllStories tL_stories_getAllStories, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = cgbVar;
        this.b = z;
        this.e = tL_stories_getAllStories;
        this.f = tLObject;
        this.c = z2;
    }

    public s47(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public s47(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
