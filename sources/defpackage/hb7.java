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
import org.telegram.tlgen.TLMethod_stories_getAllStories;
import org.telegram.ui.ProfileActivity;
public final class hb7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public hb7(dr9 dr9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = dr9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        cxc cxcVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                s97 s97Var = (s97) obj;
                ta7 ta7Var = ((lb7) ((ba4) obj3).e).j;
                ta7Var.t();
                pw8 pw8Var = ta7Var.t;
                wgf.b(pw8Var, (t97) obj2);
                int h = pw8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (pw8Var.m0(2)) {
                            pw8Var.d();
                        }
                    } else if (h == 4 && pw8Var.m0(4)) {
                        pw8Var.E();
                    }
                }
                if (z2 && pw8Var.m0(1)) {
                    pw8Var.i();
                }
                zv8 zv8Var = new zv8();
                zv8Var.a.d(31, 2);
                zv8Var.a(1, z2);
                zv8Var.b();
                ta7Var.n(s97Var);
                return;
            case 1:
                j26 j26Var = (j26) obj;
                ((hd8) obj3).l((fh8) obj2, z3, z2);
                if (j26Var != null) {
                    j26Var.run();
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
                hd8 hd8Var = ((dr9) obj3).H.c;
                d5b d5bVar = hd8Var.g;
                yi4 h2 = hd8Var.h(new RectF(0.0f, 0.0f, d5bVar.a, d5bVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final xia xiaVar = (xia) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = i57.e0(xiaVar.c0).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = s24.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                cxc cxcVar2 = new cxc() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final xia xiaVar2 = xia.this;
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
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                xia xiaVar3 = xia.this;
                                aha ahaVar = xiaVar3.N1;
                                if (ahaVar != null) {
                                    cn.r(ahaVar);
                                    xiaVar3.N1 = null;
                                }
                                String str3 = xiaVar3.E1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                xiaVar3.D1 = true;
                                xiaVar3.y(true, z6);
                                oha ohaVar = xiaVar3.j0;
                                if (ohaVar != null) {
                                    ohaVar.d(true);
                                }
                                ArrayList arrayList9 = xiaVar3.F1;
                                if (arrayList9 == null) {
                                    xiaVar3.F1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = xiaVar3.I1;
                                if (arrayList10 == null) {
                                    xiaVar3.I1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = xiaVar3.H1;
                                if (arrayList11 == null) {
                                    xiaVar3.H1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = xiaVar3.G1;
                                if (arrayList12 == null) {
                                    xiaVar3.G1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                xiaVar3.m0.B0(0);
                                int i2 = xiaVar3.d0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        xiaVar3.F1.addAll(arrayList13);
                                    } else {
                                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hashMap3.get(str4);
                                        if (tL_availableReaction != null) {
                                            xiaVar3.F1.add(pl9.c(tL_availableReaction));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        xiaVar3.G1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = xiaVar3.F1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    xiaVar3.F1.add(pl9.b((String) it2.next()));
                                }
                                xiaVar3.I1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    xiaVar3.H1.addAll((ArrayList) obj6);
                                }
                                xiaVar3.u0.E(!z7);
                            }
                        });
                    }
                };
                int i = xiaVar.d0;
                if (i == 13) {
                    Utilities.u(0, new cxc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    xia xiaVar2 = xiaVar;
                                    i57.e0(xiaVar2.c0).Y(xia.f2, str, false, new l8a(linkedHashSet2, (Runnable) obj4, (byte) 4), false, false, false, false, 0);
                                    return;
                                default:
                                    xia xiaVar3 = xiaVar;
                                    String str2 = str;
                                    i57 e0 = i57.e0(xiaVar3.c0);
                                    hha hhaVar = new hha(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        hhaVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new ti5(str2, e0.u0(5), e0.w0[1], hhaVar));
                                    return;
                            }
                        }
                    }, cxcVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        cxcVar = new cxc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects G0 = cq7.w1(xiaVar.c0).G0();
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
                                                        arrayList5.add(pl9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        xia xiaVar2 = xiaVar;
                                        i57.e0(xiaVar2.c0).Y(xia.f2, str, false, new ov(xiaVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        cxcVar = new cxc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects G0 = cq7.w1(xiaVar.c0).G0();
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
                                                        arrayList5.add(pl9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        xia xiaVar2 = xiaVar;
                                        i57.e0(xiaVar2.c0).Y(xia.f2, str, false, new ov(xiaVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.u(0, cxcVar, cxcVar2);
                    return;
                } else {
                    Utilities.u(0, new r82(d, str, linkedHashSet, (byte) 4), new cxc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    xia xiaVar2 = xiaVar;
                                    i57.e0(xiaVar2.c0).Y(xia.f2, str, false, new l8a(linkedHashSet, (Runnable) obj4, (byte) 4), false, false, false, false, 0);
                                    return;
                                default:
                                    xia xiaVar3 = xiaVar;
                                    String str2 = str;
                                    i57 e0 = i57.e0(xiaVar3.c0);
                                    hha hhaVar = new hha(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        hhaVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new ti5(str2, e0.u0(5), e0.w0[1], hhaVar));
                                    return;
                            }
                        }
                    }, new fx0(xiaVar, strArr, str, linkedHashSet, (byte) 20), new f69(xiaVar, d, linkedHashSet, str, hashMap, arrayList), new fx0((Object) xiaVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 21), new z08(xiaVar, str, arrayList4, false, (byte) 7), cxcVar2);
                    return;
                }
            case 5:
                uob uobVar = (uob) obj3;
                TLMethod_stories_getAllStories tLMethod_stories_getAllStories = (TLMethod_stories_getAllStories) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = uobVar.a;
                SharedPreferences sharedPreferences = uobVar.l;
                if (z3) {
                    uobVar.r = false;
                } else {
                    uobVar.q = false;
                }
                rk4.b("StoriesController loaded stories from server state=" + tLMethod_stories_getAllStories.state + " more=" + tLMethod_stories_getAllStories.next + "  " + tLObject);
                if (tLObject instanceof TL_stories.TL_stories_allStories) {
                    TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) tLObject;
                    qs7.a0(i2).q1(tL_stories_allStories.users, null, true, true);
                    int i3 = tL_stories_allStories.count;
                    if (!z3) {
                        uobVar.u = i3;
                        uobVar.p = tL_stories_allStories.has_more;
                        uobVar.o = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state", uobVar.o).putBoolean("last_stories_has_more", uobVar.p).putInt("total_stores", uobVar.u).apply();
                    } else {
                        uobVar.v = i3;
                        uobVar.z = tL_stories_allStories.has_more;
                        uobVar.y = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", uobVar.y).putBoolean("last_stories_has_more_hidden", uobVar.z).putInt("total_stores_hidden", uobVar.v).apply();
                    }
                    uobVar.a0(tL_stories_allStories, z3, false, z2);
                    return;
                } else if (tLObject instanceof TL_stories.TL_stories_allStoriesNotModified) {
                    if (!z3) {
                        uobVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        uobVar.o = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", uobVar.o).apply();
                        z = uobVar.p;
                    } else {
                        uobVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        uobVar.y = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", uobVar.y).apply();
                        z = uobVar.z;
                    }
                    if (z) {
                        v28.f(i2).k(334, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                gpb gpbVar = (gpb) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                wd wdVar = (wd) obj;
                int i4 = gpbVar.a;
                qs7 qs7Var = gpbVar.b;
                SQLiteDatabase sQLiteDatabase = qs7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList5.get(i5);
                    long n = im3.n(peerStories.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = peerStories.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = gpbVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                TLRPC.User b2 = cq7.w1(i4).b2(Long.valueOf(longValue));
                                if (b2 == null) {
                                    b2 = qs7.a0(i4).i0(longValue);
                                }
                                if (b2 == null || (b2.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                TLRPC.Chat O0 = cq7.w1(i4).O0(Long.valueOf(j));
                                if (O0 == null) {
                                    O0 = qs7.a0(i4).P(j);
                                }
                                if (O0 == null || (O0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (e41.a) {
                            rk4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        String join = TextUtils.join(",", arrayList7);
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + join + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        qs7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList5.get(i7);
                    gpbVar.g(im3.n(peerStories2.peer), peerStories2);
                }
                cn.g3(wdVar);
                return;
        }
    }

    public hb7(uob uobVar, boolean z, TLMethod_stories_getAllStories tLMethod_stories_getAllStories, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = uobVar;
        this.b = z;
        this.e = tLMethod_stories_getAllStories;
        this.f = tLObject;
        this.c = z2;
    }

    public hb7(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public hb7(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
