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
public final class j07 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public j07(fd9 fd9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = fd9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override
    public final void run() {
        rfc rfcVar;
        boolean z;
        byte b = this.a;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                uy6 uy6Var = (uy6) obj;
                vz6 vz6Var = ((n07) ((h44) obj3).d).j;
                vz6Var.t();
                zi8 zi8Var = vz6Var.t;
                axe.b(zi8Var, (vy6) obj2);
                int h = zi8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (zi8Var.m0(2)) {
                            zi8Var.a();
                        }
                    } else if (h == 4 && zi8Var.m0(4)) {
                        zi8Var.E();
                    }
                }
                if (z2 && zi8Var.m0(1)) {
                    zi8Var.j();
                }
                ji8 ji8Var = new ji8();
                ji8Var.a.d(31, 2);
                ji8Var.a(1, z2);
                ji8Var.b();
                vz6Var.n(uy6Var);
                return;
            case 1:
                ur5 ur5Var = (ur5) obj;
                ((wz7) obj3).l((r38) obj2, z3, z2);
                if (ur5Var != null) {
                    ur5Var.run();
                    return;
                }
                return;
            case 2:
                RectF rectF = ProfileActivity.e7;
                ((ProfileActivity) obj3).H2((TLRPC.User) obj2, (String) obj, z3, z2);
                return;
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                wz7 wz7Var = ((fd9) obj3).E.c;
                kpa kpaVar = wz7Var.g;
                pk4 h2 = wz7Var.h(new RectF(0.0f, 0.0f, kpaVar.a, kpaVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                return;
            case 4:
                final g4a g4aVar = (g4a) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = iu6.d0(g4aVar.W).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = uw3.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                rfc rfcVar2 = new rfc() {
                    @Override
                    public final void a(Object obj4) {
                        Runnable runnable = (Runnable) obj4;
                        final g4a g4aVar2 = g4a.this;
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
                        hm.c3(new Runnable() {
                            @Override
                            public final void run() {
                                g4a g4aVar3 = g4a.this;
                                j2a j2aVar = g4aVar3.K1;
                                if (j2aVar != null) {
                                    hm.r(j2aVar);
                                    g4aVar3.K1 = null;
                                }
                                String str3 = g4aVar3.B1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                g4aVar3.A1 = true;
                                g4aVar3.z(true, z6);
                                x2a x2aVar = g4aVar3.g0;
                                if (x2aVar != null) {
                                    x2aVar.d(true);
                                }
                                ArrayList arrayList9 = g4aVar3.C1;
                                if (arrayList9 == null) {
                                    g4aVar3.C1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = g4aVar3.F1;
                                if (arrayList10 == null) {
                                    g4aVar3.F1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = g4aVar3.E1;
                                if (arrayList11 == null) {
                                    g4aVar3.E1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = g4aVar3.D1;
                                if (arrayList12 == null) {
                                    g4aVar3.D1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                g4aVar3.j0.x0(0);
                                int i2 = g4aVar3.a0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (!arrayList13.isEmpty()) {
                                        g4aVar3.C1.addAll(arrayList13);
                                    } else {
                                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hashMap3.get(str4);
                                        if (tL_availableReaction != null) {
                                            g4aVar3.C1.add(l79.c(tL_availableReaction));
                                        }
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        g4aVar3.D1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = g4aVar3.C1;
                                    ?? obj5 = new Object();
                                    long longValue = l.longValue();
                                    obj5.g = longValue;
                                    obj5.h = longValue;
                                    arrayList15.add(obj5);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    g4aVar3.C1.add(l79.b((String) it2.next()));
                                }
                                g4aVar3.F1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj6 = arrayList16.get(i);
                                    i++;
                                    g4aVar3.E1.addAll((ArrayList) obj6);
                                }
                                g4aVar3.r0.E(!z7);
                            }
                        });
                    }
                };
                int i = g4aVar.a0;
                if (i == 13) {
                    Utilities.u(0, new rfc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    g4a g4aVar2 = g4aVar;
                                    iu6.d0(g4aVar2.W).X(g4a.c2, str, false, new sz9(linkedHashSet2, (Runnable) obj4, (byte) 1), false, false, false, false, 0);
                                    return;
                                default:
                                    g4a g4aVar3 = g4aVar;
                                    String str2 = str;
                                    iu6 d0 = iu6.d0(g4aVar3.W);
                                    q2a q2aVar = new q2a(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        q2aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.c(new y75(str2, d0.t0(5), d0.t0[1], q2aVar, (byte) 28));
                                    return;
                            }
                        }
                    }, rfcVar2);
                    return;
                } else if (i == 14) {
                    if (d) {
                        rfcVar = new rfc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects F0 = ye7.t1(g4aVar.W).F0();
                                        if (F0 != null) {
                                            for (int i2 = 0; i2 < F0.effects.size(); i2++) {
                                                try {
                                                    TLRPC.TL_availableEffect tL_availableEffect = F0.effects.get(i2);
                                                    if (str2.contains(tL_availableEffect.emoticon)) {
                                                        if (tL_availableEffect.effect_animation_id == 0) {
                                                            arrayList5 = arrayList2;
                                                        } else {
                                                            arrayList5 = arrayList;
                                                        }
                                                        arrayList5.add(l79.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        g4a g4aVar2 = g4aVar;
                                        iu6.d0(g4aVar2.W).X(g4a.c2, str, false, new ou(g4aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    } else {
                        rfcVar = new rfc() {
                            @Override
                            public final void a(Object obj4) {
                                ArrayList arrayList5;
                                switch (r5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects F0 = ye7.t1(g4aVar.W).F0();
                                        if (F0 != null) {
                                            for (int i2 = 0; i2 < F0.effects.size(); i2++) {
                                                try {
                                                    TLRPC.TL_availableEffect tL_availableEffect = F0.effects.get(i2);
                                                    if (str2.contains(tL_availableEffect.emoticon)) {
                                                        if (tL_availableEffect.effect_animation_id == 0) {
                                                            arrayList5 = arrayList2;
                                                        } else {
                                                            arrayList5 = arrayList;
                                                        }
                                                        arrayList5.add(l79.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        return;
                                    default:
                                        g4a g4aVar2 = g4aVar;
                                        iu6.d0(g4aVar2.W).X(g4a.c2, str, false, new ou(g4aVar2, arrayList2, arrayList, (Runnable) obj4, (byte) 19), false, false, false, false, 0);
                                        return;
                                }
                            }
                        };
                    }
                    Utilities.u(0, rfcVar, rfcVar2);
                    return;
                } else {
                    Utilities.u(0, new f62(d, str, linkedHashSet, (byte) 4), new rfc() {
                        @Override
                        public final void a(Object obj4) {
                            switch (r4) {
                                case 0:
                                    g4a g4aVar2 = g4aVar;
                                    iu6.d0(g4aVar2.W).X(g4a.c2, str, false, new sz9(linkedHashSet, (Runnable) obj4, (byte) 1), false, false, false, false, 0);
                                    return;
                                default:
                                    g4a g4aVar3 = g4aVar;
                                    String str2 = str;
                                    iu6 d0 = iu6.d0(g4aVar3.W);
                                    q2a q2aVar = new q2a(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 == null) {
                                        q2aVar.a(new ArrayList());
                                        return;
                                    }
                                    Utilities.g.c(new y75(str2, d0.t0(5), d0.t0[1], q2aVar, (byte) 28));
                                    return;
                            }
                        }
                    }, new kv0(g4aVar, strArr, str, linkedHashSet, (byte) 19), new rr8(g4aVar, d, linkedHashSet, str, hashMap, arrayList), new kv0((Object) g4aVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 20), new e88(g4aVar, str, arrayList4, (byte) 5), rfcVar2);
                    return;
                }
            case 5:
                z8b z8bVar = (z8b) obj3;
                TL_stories.TL_stories_getAllStories tL_stories_getAllStories = (TL_stories.TL_stories_getAllStories) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = z8bVar.a;
                SharedPreferences sharedPreferences = z8bVar.l;
                if (z3) {
                    z8bVar.r = false;
                } else {
                    z8bVar.q = false;
                }
                fd4.b("StoriesController loaded stories from server state=" + tL_stories_getAllStories.state + " more=" + tL_stories_getAllStories.next + "  " + tLObject);
                if (tLObject instanceof TL_stories.TL_stories_allStories) {
                    TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) tLObject;
                    nh7.a0(i2).n1(tL_stories_allStories.users, null, true, true);
                    int i3 = tL_stories_allStories.count;
                    if (!z3) {
                        z8bVar.u = i3;
                        z8bVar.p = tL_stories_allStories.has_more;
                        z8bVar.o = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state", z8bVar.o).putBoolean("last_stories_has_more", z8bVar.p).putInt("total_stores", z8bVar.u).apply();
                    } else {
                        z8bVar.v = i3;
                        z8bVar.z = tL_stories_allStories.has_more;
                        z8bVar.y = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", z8bVar.y).putBoolean("last_stories_has_more_hidden", z8bVar.z).putInt("total_stores_hidden", z8bVar.v).apply();
                    }
                    z8bVar.a0(tL_stories_allStories, z3, false, z2);
                    return;
                } else if (tLObject instanceof TL_stories.TL_stories_allStoriesNotModified) {
                    if (!z3) {
                        z8bVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        z8bVar.o = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", z8bVar.o).apply();
                        z = z8bVar.p;
                    } else {
                        z8bVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        z8bVar.y = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", z8bVar.y).apply();
                        z = z8bVar.z;
                    }
                    if (z) {
                        op7.f(i2).k(328, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                l9b l9bVar = (l9b) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                kd kdVar = (kd) obj;
                int i4 = l9bVar.a;
                nh7 nh7Var = l9bVar.b;
                SQLiteDatabase sQLiteDatabase = nh7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList5.get(i5);
                    long n = fh3.n(peerStories.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = peerStories.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = l9bVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                TLRPC.User Y1 = ye7.t1(i4).Y1(Long.valueOf(longValue));
                                if (Y1 == null) {
                                    Y1 = nh7.a0(i4).i0(longValue);
                                }
                                if (Y1 == null || (Y1.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                TLRPC.Chat N0 = ye7.t1(i4).N0(Long.valueOf(j));
                                if (N0 == null) {
                                    N0 = nh7.a0(i4).P(j);
                                }
                                if (N0 == null || (N0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (f21.a) {
                            fd4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        String join = TextUtils.join(",", arrayList7);
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + join + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        nh7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList5.get(i7);
                    l9bVar.g(fh3.n(peerStories2.peer), peerStories2);
                }
                hm.c3(kdVar);
                return;
        }
    }

    public j07(z8b z8bVar, boolean z, TL_stories.TL_stories_getAllStories tL_stories_getAllStories, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = z8bVar;
        this.b = z;
        this.e = tL_stories_getAllStories;
        this.f = tLObject;
        this.c = z2;
    }

    public j07(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public j07(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
