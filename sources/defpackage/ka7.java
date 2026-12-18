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
public final class ka7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ka7(lq9 lq9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = lq9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        yvc yvcVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                v87 v87Var = (v87) obj;
                w97 w97Var = ((na7) ((w84) obj3).e).j;
                w97Var.t();
                cw8 cw8Var = w97Var.t;
                rff.b(cw8Var, (w87) obj2);
                int h = cw8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (cw8Var.m0(2)) {
                            cw8Var.d();
                        }
                    } else if (h == 4 && cw8Var.m0(4)) {
                        cw8Var.E();
                    }
                }
                if (z2 && cw8Var.m0(1)) {
                    cw8Var.i();
                }
                mv8 mv8Var = new mv8();
                mv8Var.a.d(31, 2);
                mv8Var.a(1, z2);
                mv8Var.b();
                w97Var.n(v87Var);
                return;
            case 1:
                g16 g16Var = (g16) obj;
                ((sc8) obj3).l((tg8) obj2, z3, z2);
                if (g16Var != null) {
                    g16Var.run();
                    return;
                }
                return;
            case 2:
                RectF rectF = ProfileActivity.v7;
                ((ProfileActivity) obj3).X2((TLRPC.User) obj2, (String) obj, z3, z2);
                return;
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                sc8 sc8Var = ((lq9) obj3).H.c;
                g4b g4bVar = sc8Var.g;
                bb4 h2 = sc8Var.h(new RectF(0.0f, 0.0f, g4bVar.a, g4bVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final iia iiaVar = (iia) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = l47.d0(iiaVar.c0).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = m14.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                yvc yvcVar2 = new yvc() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final iia iiaVar2 = iia.this;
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
                        cm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                iia iiaVar3 = iia.this;
                                lga lgaVar = iiaVar3.N1;
                                if (lgaVar != null) {
                                    cm.r(lgaVar);
                                    iiaVar3.N1 = null;
                                }
                                String str3 = iiaVar3.E1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                iiaVar3.D1 = true;
                                iiaVar3.y(true, z6);
                                zga zgaVar = iiaVar3.j0;
                                if (zgaVar != null) {
                                    zgaVar.d(true);
                                }
                                ArrayList arrayList9 = iiaVar3.F1;
                                if (arrayList9 == null) {
                                    iiaVar3.F1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = iiaVar3.I1;
                                if (arrayList10 == null) {
                                    iiaVar3.I1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = iiaVar3.H1;
                                if (arrayList11 == null) {
                                    iiaVar3.H1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = iiaVar3.G1;
                                if (arrayList12 == null) {
                                    iiaVar3.G1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                iiaVar3.m0.B0(0);
                                int i2 = iiaVar3.d0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        iiaVar3.F1.addAll(arrayList13);
                                    } else {
                                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hashMap3.get(str4);
                                        if (tL_availableReaction != null) {
                                            iiaVar3.F1.add(vk9.c(tL_availableReaction));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        iiaVar3.G1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = iiaVar3.F1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    iiaVar3.F1.add(vk9.b((String) it2.next()));
                                }
                                iiaVar3.I1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    iiaVar3.H1.addAll((ArrayList) obj6);
                                }
                                iiaVar3.u0.E(!z7);
                            }
                        });
                    }
                };
                int i = iiaVar.d0;
                if (i == 13) {
                    Utilities.u(0, new yvc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    iia iiaVar2 = iiaVar;
                                    l47.d0(iiaVar2.c0).X(iia.f2, str, false, new g8a(linkedHashSet2, (Runnable) obj4, (byte) 3), false, false, false, false, 0);
                                    return;
                                default:
                                    iia iiaVar3 = iiaVar;
                                    String str2 = str;
                                    l47 d0 = l47.d0(iiaVar3.c0);
                                    sga sgaVar = new sga(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        sgaVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new j37(str2, d0.t0(5), d0.w0[1], sgaVar, (byte) 0));
                                    return;
                            }
                        }
                    }, yvcVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        yvcVar = new yvc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = ep7.s1(iiaVar.c0).E0();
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
                                                        arrayList5.add(vk9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        iia iiaVar2 = iiaVar;
                                        l47.d0(iiaVar2.c0).X(iia.f2, str, false, new ou(iiaVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        yvcVar = new yvc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = ep7.s1(iiaVar.c0).E0();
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
                                                        arrayList5.add(vk9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        iia iiaVar2 = iiaVar;
                                        l47.d0(iiaVar2.c0).X(iia.f2, str, false, new ou(iiaVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.u(0, yvcVar, yvcVar2);
                    return;
                } else {
                    Utilities.u(0, new w72(d, str, linkedHashSet, (byte) 4), new yvc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    iia iiaVar2 = iiaVar;
                                    l47.d0(iiaVar2.c0).X(iia.f2, str, false, new g8a(linkedHashSet, (Runnable) obj4, (byte) 3), false, false, false, false, 0);
                                    return;
                                default:
                                    iia iiaVar3 = iiaVar;
                                    String str2 = str;
                                    l47 d0 = l47.d0(iiaVar3.c0);
                                    sga sgaVar = new sga(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        sgaVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.b(new j37(str2, d0.t0(5), d0.w0[1], sgaVar, (byte) 0));
                                    return;
                            }
                        }
                    }, new hw0(iiaVar, strArr, str, linkedHashSet, (byte) 20), new t49(iiaVar, d, linkedHashSet, str, hashMap, arrayList), new hw0((Object) iiaVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 21), new a08(iiaVar, str, arrayList4, false, (byte) 7), yvcVar2);
                    return;
                }
            case 5:
                vnb vnbVar = (vnb) obj3;
                TL_stories.TL_stories_getAllStories tL_stories_getAllStories = (TL_stories.TL_stories_getAllStories) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = vnbVar.a;
                SharedPreferences sharedPreferences = vnbVar.l;
                if (z3) {
                    vnbVar.r = false;
                } else {
                    vnbVar.q = false;
                }
                pj4.b("StoriesController loaded stories from server state=" + tL_stories_getAllStories.state + " more=" + tL_stories_getAllStories.next + "  " + tLObject);
                if (tLObject instanceof TL_stories.TL_stories_allStories) {
                    TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) tLObject;
                    sr7.a0(i2).q1(tL_stories_allStories.users, null, true, true);
                    int i3 = tL_stories_allStories.count;
                    if (!z3) {
                        vnbVar.u = i3;
                        vnbVar.p = tL_stories_allStories.has_more;
                        vnbVar.o = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state", vnbVar.o).putBoolean("last_stories_has_more", vnbVar.p).putInt("total_stores", vnbVar.u).apply();
                    } else {
                        vnbVar.v = i3;
                        vnbVar.z = tL_stories_allStories.has_more;
                        vnbVar.y = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", vnbVar.y).putBoolean("last_stories_has_more_hidden", vnbVar.z).putInt("total_stores_hidden", vnbVar.v).apply();
                    }
                    vnbVar.a0(tL_stories_allStories, z3, false, z2);
                    return;
                } else if (tLObject instanceof TL_stories.TL_stories_allStoriesNotModified) {
                    if (!z3) {
                        vnbVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        vnbVar.o = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", vnbVar.o).apply();
                        z = vnbVar.p;
                    } else {
                        vnbVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        vnbVar.y = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", vnbVar.y).apply();
                        z = vnbVar.z;
                    }
                    if (z) {
                        v18.f(i2).k(330, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                gob gobVar = (gob) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                vc vcVar = (vc) obj;
                int i4 = gobVar.a;
                sr7 sr7Var = gobVar.b;
                SQLiteDatabase sQLiteDatabase = sr7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList5.get(i5);
                    long n = gl3.n(peerStories.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = peerStories.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = gobVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                TLRPC.User X1 = ep7.s1(i4).X1(Long.valueOf(longValue));
                                if (X1 == null) {
                                    X1 = sr7.a0(i4).i0(longValue);
                                }
                                if (X1 == null || (X1.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                TLRPC.Chat M0 = ep7.s1(i4).M0(Long.valueOf(j));
                                if (M0 == null) {
                                    M0 = sr7.a0(i4).P(j);
                                }
                                if (M0 == null || (M0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (g31.a) {
                            pj4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        String join = TextUtils.join(",", arrayList7);
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + join + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        sr7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList5.get(i7);
                    gobVar.g(gl3.n(peerStories2.peer), peerStories2);
                }
                cm.f3(vcVar);
                return;
        }
    }

    public ka7(vnb vnbVar, boolean z, TL_stories.TL_stories_getAllStories tL_stories_getAllStories, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = vnbVar;
        this.b = z;
        this.e = tL_stories_getAllStories;
        this.f = tLObject;
        this.c = z2;
    }

    public ka7(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public ka7(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
