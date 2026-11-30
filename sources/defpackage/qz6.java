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
public final class qz6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qz6(vc9 vc9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = vc9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        gfc gfcVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                by6 by6Var = (by6) obj;
                cz6 cz6Var = ((uz6) ((l34) obj3).d).j;
                cz6Var.t();
                qi8 qi8Var = cz6Var.t;
                lwe.b(qi8Var, (cy6) obj2);
                int h = qi8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (qi8Var.m0(2)) {
                            qi8Var.a();
                        }
                    } else if (h == 4 && qi8Var.m0(4)) {
                        qi8Var.E();
                    }
                }
                if (z2 && qi8Var.m0(1)) {
                    qi8Var.j();
                }
                ai8 ai8Var = new ai8();
                ai8Var.a.d(31, 2);
                ai8Var.a(1, z2);
                ai8Var.b();
                cz6Var.n(by6Var);
                return;
            case 1:
                yq5 yq5Var = (yq5) obj;
                ((kz7) obj3).l((h38) obj2, z3, z2);
                if (yq5Var != null) {
                    yq5Var.run();
                    return;
                }
                return;
            case 2:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj3).E2((TLRPC.User) obj2, (String) obj, z3, z2);
                return;
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                kz7 kz7Var = ((vc9) obj3).E.c;
                cpa cpaVar = kz7Var.g;
                vn4 h2 = kz7Var.h(new RectF(0.0f, 0.0f, cpaVar.a, cpaVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final y3a y3aVar = (y3a) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = ot6.d0(y3aVar.W).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = yv3.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                gfc gfcVar2 = new gfc() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final y3a y3aVar2 = y3a.this;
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
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                y3a y3aVar3 = y3a.this;
                                b2a b2aVar = y3aVar3.K1;
                                if (b2aVar != null) {
                                    gl.r(b2aVar);
                                    y3aVar3.K1 = null;
                                }
                                String str3 = y3aVar3.B1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                y3aVar3.A1 = true;
                                y3aVar3.z(true, z6);
                                p2a p2aVar = y3aVar3.g0;
                                if (p2aVar != null) {
                                    p2aVar.d(true);
                                }
                                ArrayList arrayList9 = y3aVar3.C1;
                                if (arrayList9 == null) {
                                    y3aVar3.C1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = y3aVar3.F1;
                                if (arrayList10 == null) {
                                    y3aVar3.F1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = y3aVar3.E1;
                                if (arrayList11 == null) {
                                    y3aVar3.E1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = y3aVar3.D1;
                                if (arrayList12 == null) {
                                    y3aVar3.D1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                y3aVar3.j0.y0(0);
                                int i2 = y3aVar3.a0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        y3aVar3.C1.addAll(arrayList13);
                                    } else {
                                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hashMap3.get(str4);
                                        if (tL_availableReaction != null) {
                                            y3aVar3.C1.add(e79.c(tL_availableReaction));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        y3aVar3.D1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = y3aVar3.C1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    y3aVar3.C1.add(e79.b((String) it2.next()));
                                }
                                y3aVar3.F1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    y3aVar3.E1.addAll((ArrayList) obj6);
                                }
                                y3aVar3.r0.E(!z7);
                            }
                        });
                    }
                };
                int i = y3aVar.a0;
                if (i == 13) {
                    Utilities.u(0, new gfc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    y3a y3aVar2 = y3aVar;
                                    ot6.d0(y3aVar2.W).X(y3a.c2, str, false, new kz9(linkedHashSet2, (Runnable) obj4, (byte) 1), false, false, false, false, 0);
                                    return;
                                default:
                                    y3a y3aVar3 = y3aVar;
                                    String str2 = str;
                                    ot6 d0 = ot6.d0(y3aVar3.W);
                                    i2a i2aVar = new i2a(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        i2aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.c(new d75(str2, d0.t0(5), d0.t0[1], i2aVar, (byte) 28));
                                    return;
                            }
                        }
                    }, gfcVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        gfcVar = new gfc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = ce7.s1(y3aVar.W).E0();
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
                                                        arrayList5.add(e79.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        y3a y3aVar2 = y3aVar;
                                        ot6.d0(y3aVar2.W).X(y3a.c2, str, false, new ot(y3aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        gfcVar = new gfc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = ce7.s1(y3aVar.W).E0();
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
                                                        arrayList5.add(e79.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        y3a y3aVar2 = y3aVar;
                                        ot6.d0(y3aVar2.W).X(y3a.c2, str, false, new ot(y3aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.u(0, gfcVar, gfcVar2);
                    return;
                } else {
                    Utilities.u(0, new k52(d, str, linkedHashSet, (byte) 4), new gfc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    y3a y3aVar2 = y3aVar;
                                    ot6.d0(y3aVar2.W).X(y3a.c2, str, false, new kz9(linkedHashSet, (Runnable) obj4, (byte) 1), false, false, false, false, 0);
                                    return;
                                default:
                                    y3a y3aVar3 = y3aVar;
                                    String str2 = str;
                                    ot6 d0 = ot6.d0(y3aVar3.W);
                                    i2a i2aVar = new i2a(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        i2aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.c(new d75(str2, d0.t0(5), d0.t0[1], i2aVar, (byte) 28));
                                    return;
                            }
                        }
                    }, new ku0(y3aVar, strArr, str, linkedHashSet, (byte) 19), new ir8(y3aVar, d, linkedHashSet, str, hashMap, arrayList), new ku0((Object) y3aVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 20), new uu7(y3aVar, str, arrayList4), gfcVar2);
                    return;
                }
            case 5:
                s8b s8bVar = (s8b) obj3;
                TL_stories.TL_stories_getAllStories tL_stories_getAllStories = (TL_stories.TL_stories_getAllStories) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = s8bVar.a;
                SharedPreferences sharedPreferences = s8bVar.l;
                if (z3) {
                    s8bVar.r = false;
                } else {
                    s8bVar.q = false;
                }
                yc4.b("StoriesController loaded stories from server state=" + tL_stories_getAllStories.state + " more=" + tL_stories_getAllStories.next + "  " + tLObject);
                if (tLObject instanceof TL_stories.TL_stories_allStories) {
                    TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) tLObject;
                    rg7.a0(i2).n1(tL_stories_allStories.users, null, true, true);
                    int i3 = tL_stories_allStories.count;
                    if (!z3) {
                        s8bVar.u = i3;
                        s8bVar.p = tL_stories_allStories.has_more;
                        s8bVar.o = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state", s8bVar.o).putBoolean("last_stories_has_more", s8bVar.p).putInt("total_stores", s8bVar.u).apply();
                    } else {
                        s8bVar.v = i3;
                        s8bVar.z = tL_stories_allStories.has_more;
                        s8bVar.y = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", s8bVar.y).putBoolean("last_stories_has_more_hidden", s8bVar.z).putInt("total_stores_hidden", s8bVar.v).apply();
                    }
                    s8bVar.a0(tL_stories_allStories, z3, false, z2);
                    return;
                } else if (tLObject instanceof TL_stories.TL_stories_allStoriesNotModified) {
                    if (!z3) {
                        s8bVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        s8bVar.o = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", s8bVar.o).apply();
                        z = s8bVar.p;
                    } else {
                        s8bVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        s8bVar.y = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", s8bVar.y).apply();
                        z = s8bVar.z;
                    }
                    if (z) {
                        ep7.f(i2).k(328, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                d9b d9bVar = (d9b) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                jc jcVar = (jc) obj;
                int i4 = d9bVar.a;
                rg7 rg7Var = d9bVar.b;
                SQLiteDatabase sQLiteDatabase = rg7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList5.get(i5);
                    long n = fg3.n(peerStories.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = peerStories.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = d9bVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                TLRPC.User X1 = ce7.s1(i4).X1(Long.valueOf(longValue));
                                if (X1 == null) {
                                    X1 = rg7.a0(i4).i0(longValue);
                                }
                                if (X1 == null || (X1.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                TLRPC.Chat M0 = ce7.s1(i4).M0(Long.valueOf(j));
                                if (M0 == null) {
                                    M0 = rg7.a0(i4).P(j);
                                }
                                if (M0 == null || (M0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (g11.a) {
                            yc4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        String join = TextUtils.join(",", arrayList7);
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + join + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        rg7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList5.get(i7);
                    d9bVar.g(fg3.n(peerStories2.peer), peerStories2);
                }
                gl.d3(jcVar);
                return;
        }
    }

    public qz6(s8b s8bVar, boolean z, TL_stories.TL_stories_getAllStories tL_stories_getAllStories, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = s8bVar;
        this.b = z;
        this.e = tL_stories_getAllStories;
        this.f = tLObject;
        this.c = z2;
    }

    public qz6(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public qz6(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
