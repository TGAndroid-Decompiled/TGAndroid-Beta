package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.QuickAckDelegate;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpReceiver;
public final class g8a implements NativeLifecycleLock.NativePointerRunnable, n8a, wd, i47, QuickAckDelegate, wvc, jr7, qm9, kx2, fj7, rm9, jx8, ya9, yj6, sm9, azb {
    public final byte a;
    public final Object b;
    public final Object c;

    public g8a(d99 d99Var, wd4 wd4Var, td4 td4Var) {
        this.a = (byte) 21;
        this.b = d99Var;
        this.c = td4Var;
    }

    @Override
    public final boolean J(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        ecc eccVar = (ecc) this.b;
        zw1 zw1Var = (zw1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = eccVar.K.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        eccVar.K.k.media = messageMedia;
        zw1Var.getSendMessagesHelper().s(eccVar.K, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        twb twbVar = (twb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        n83 n83Var = (n83) obj;
        swb swbVar = new swb(n83Var.b, en2.s(n83Var.a, n83Var.c));
        twbVar.c.add(swbVar);
        long j = n83Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = twbVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        twbVar.g(swbVar);
    }

    @Override
    public final Object apply(Object obj) {
        i29[] values;
        p8a p8aVar = (p8a) this.b;
        nc0 nc0Var = (nc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        mb0 mb0Var = p8aVar.d;
        ArrayList d = p8aVar.d(sQLiteDatabase, nc0Var, mb0Var.b);
        for (i29 i29Var : i29.values()) {
            if (i29Var != nc0Var.c) {
                int size = mb0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(p8aVar.d(sQLiteDatabase, nc0Var.b(i29Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < d.size(); i++) {
            sb.append(((ac0) d.get(i)).a);
            if (i < d.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (query.moveToNext()) {
            try {
                long j = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j), set);
                }
                set.add(new o8a(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d.listIterator();
        while (listIterator.hasNext()) {
            ac0 ac0Var = (ac0) listIterator.next();
            long j2 = ac0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                kb0 c = ac0Var.c.c();
                for (o8a o8aVar : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(o8aVar.a, o8aVar.b);
                }
                listIterator.set(new ac0(j2, ac0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((h47) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = m14.c(((h47) arrayList.get(i)).a);
                    if (m14.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final boolean d(int i, View view) {
        String str;
        ekc ekcVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                f0 f0Var = (f0) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (i < 0 || i >= g0Var.e.size()) {
                    return false;
                }
                h6c h6cVar = (h6c) g0Var.e.get(i);
                if (h6cVar.a < 100 || h6cVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = on6.M0(2131747403, "OpenInEditor");
                String M02 = on6.M0(2131745024, "ShareTheme");
                TLRPC.TL_theme tL_theme = h6cVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = on6.M0(2131743665, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, on6.M0(2131751445, "DeleteTheme")};
                az5 az5Var = new az5(f0Var, h6cVar, g0Var, (byte) 1);
                ee eeVar = alertDialog$Builder.a;
                eeVar.T = charSequenceArr;
                eeVar.U = new int[]{2131232130, 2131232377, 2131232217, 2131232122};
                eeVar.Q = az5Var;
                themeActivity.showDialog(eeVar);
                eeVar.m(eeVar.O0.size() - 1, j6c.v0(null, j6c.k7, false), j6c.v0(null, j6c.j7, false));
                return true;
            default:
                cu1 cu1Var = (cu1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((bjc) ((fjc) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (ekcVar = cu1Var.a.j2) == null || !ekcVar.l(tL_forumTopic, view, true)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        long e;
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                prb prbVar = (prb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = prbVar.P;
                cu6 cu6Var = prbVar.b;
                jrb jrbVar = prbVar.y;
                HashMap hashMap = prbVar.d;
                ArrayList arrayList3 = prbVar.c;
                urb urbVar = prbVar.d0;
                az0 az0Var = urbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    erb erbVar = (erb) arrayList2.get(i);
                    int i6 = erbVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (erbVar.n && urbVar.y1) {
                            new arb(context, urbVar.a, urbVar.D1, urbVar.l1, new hrb(prbVar, (byte) 0), urbVar.K0).show();
                            return;
                        }
                        byte b2 = erbVar.i;
                        if (b2 == 1) {
                            if (urbVar.G1 == 1 || urbVar.C0().isEmpty()) {
                                urbVar.F1 = 1;
                                urbVar.k1.E(1);
                            }
                            urbVar.G1 = 1;
                            prbVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (urbVar.G1 == 3 || (urbVar.q1.isEmpty() && urbVar.r1.isEmpty())) {
                                urbVar.F1 = 3;
                                urbVar.k1.E(1);
                            }
                            urbVar.G1 = 3;
                            prbVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (urbVar.G1 == 2) {
                                urbVar.F1 = 2;
                                urbVar.k1.E(1);
                            }
                            urbVar.G1 = 2;
                            prbVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (urbVar.G1 == 4) {
                                urbVar.F1 = 4;
                                urbVar.k1.E(1);
                            }
                            urbVar.G1 = 4;
                            prbVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                urbVar.G1 = erbVar.i;
                                jrbVar.d.a();
                            } else {
                                TLRPC.Chat chat = erbVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = urb.W1;
                                    if (urbVar.E0(chat) > 200) {
                                        try {
                                            prbVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, urbVar.K0, prbVar.getContext());
                                        String M0 = on6.M0(2131749079, null);
                                        ee eeVar = alertDialog$Builder.a;
                                        eeVar.V = M0;
                                        eeVar.X = on6.M0(2131749078, null);
                                        y40.v(null, 2131747437, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                cu6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        prbVar.j(true);
                                    } else {
                                        TLRPC.Chat M02 = ep7.s1(urbVar.a).M0(Long.valueOf(j));
                                        TLRPC.ChatFull N0 = ep7.s1(urbVar.a).N0(j);
                                        if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && N0.participants.participants.size() >= N0.participants_count - 1) {
                                            prbVar.e(j, N0.participants);
                                        } else {
                                            ee eeVar2 = prbVar.K;
                                            if (eeVar2 != null) {
                                                eeVar2.dismiss();
                                                prbVar.K = null;
                                            }
                                            prbVar.L = j;
                                            ee eeVar3 = new ee(3, urbVar.K0, prbVar.getContext());
                                            prbVar.K = eeVar3;
                                            eeVar3.r(50L);
                                            sr7 a0 = sr7.a0(urbVar.a);
                                            a0.a.b(new zg9(prbVar, M02, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(prbVar.M)) {
                                            jrbVar.setText("");
                                            prbVar.M = null;
                                            prbVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = erbVar.g;
                                    if (user != null) {
                                        if (prbVar.a == 0) {
                                            urbVar.G1 = 0;
                                        }
                                        long j2 = user.id;
                                        HashSet hashSet = new HashSet(arrayList3);
                                        if (arrayList3.contains(Long.valueOf(j2))) {
                                            Iterator it = hashMap.entrySet().iterator();
                                            while (it.hasNext()) {
                                                Map.Entry entry = (Map.Entry) it.next();
                                                if (((ArrayList) entry.getValue()).contains(Long.valueOf(j2))) {
                                                    it.remove();
                                                    hashSet.addAll((Collection) entry.getValue());
                                                }
                                            }
                                            hashSet.remove(Long.valueOf(j2));
                                            cu6Var.k(j2, Boolean.FALSE);
                                        } else {
                                            Iterator it2 = hashMap.entrySet().iterator();
                                            while (it2.hasNext()) {
                                                Map.Entry entry2 = (Map.Entry) it2.next();
                                                if (((ArrayList) entry2.getValue()).contains(Long.valueOf(j2))) {
                                                    it2.remove();
                                                    hashSet.addAll((Collection) entry2.getValue());
                                                }
                                            }
                                            hashSet.add(Long.valueOf(j2));
                                            if (!TextUtils.isEmpty(prbVar.M)) {
                                                jrbVar.setText("");
                                                prbVar.M = null;
                                                prbVar.h(false);
                                            }
                                            cu6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        prbVar.j(true);
                                    }
                                }
                            }
                            prbVar.g(true);
                            prbVar.f(true);
                            jrbVar.P = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof b3c) {
                            b3c b3cVar = (b3c) view;
                            b3cVar.setChecked(!b3cVar.d());
                            erbVar.k = b3cVar.d();
                            byte b3 = erbVar.c;
                            if (b3 == 0) {
                                boolean d = b3cVar.d();
                                urbVar.v1 = d;
                                if (urbVar.G1 == 4) {
                                    i7 = 1;
                                }
                                f6c f6cVar = urbVar.K0;
                                if (d) {
                                    d51 d51Var = new d51(az0Var, f6cVar);
                                    if (i7 != 0) {
                                        i5 = 2131744190;
                                    } else {
                                        i5 = 2131744191;
                                    }
                                    w41 G = d51Var.G(2131624071, 4, on6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                d51 d51Var2 = new d51(az0Var, f6cVar);
                                if (i7 != 0) {
                                    i4 = 2131744204;
                                } else {
                                    i4 = 2131744205;
                                }
                                w41 G2 = d51Var2.G(2131624132, 4, on6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = b3cVar.d();
                                urbVar.w1 = d2;
                                boolean z = urbVar.l1 instanceof TLRPC.TL_inputPeerChannel;
                                f6c f6cVar2 = urbVar.K0;
                                if (d2) {
                                    d51 d51Var3 = new d51(az0Var, f6cVar2);
                                    if (z) {
                                        i3 = 2131744228;
                                    } else {
                                        i3 = 2131744192;
                                    }
                                    w41 G3 = d51Var3.G(2131624120, 4, on6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    d51 d51Var4 = new d51(az0Var, f6cVar2);
                                    if (z) {
                                        i2 = 2131744229;
                                    } else {
                                        i2 = 2131744206;
                                    }
                                    w41 G4 = d51Var4.G(2131624021, 4, on6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                prbVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                urbVar.u1 = b3cVar.d();
                                prbVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = erbVar.q;
                        if (b4 == 0) {
                            zrb zrbVar = urbVar.V1;
                            if (zrbVar != null) {
                                zrbVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = urbVar.l1;
                            if (inputPeer != null) {
                                e = gl3.m(inputPeer);
                            } else {
                                e = ztc.h(urbVar.a).e();
                            }
                            int i9 = urb.W1;
                            y56 I = y56.I(prbVar, urbVar.K0, view);
                            I.b(2131232060, on6.M0(2131744309, null), new hw9(prbVar, e, (byte) 10), false);
                            I.k();
                            y56.e(I, ep7.s1(urbVar.a).O1().A(e, true), urbVar.t1, false, null, new tv9(prbVar, I, (byte) 17));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = prbVar.getContext();
                            int i10 = urb.W1;
                            ee eeVar4 = new ee(3, urbVar.K0, context2);
                            eeVar4.r(500L);
                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                            getgroupcallstreamrtmpurl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = urbVar.l1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            getgroupcallstreamrtmpurl.peer = inputPeer2;
                            ConnectionsManager.getInstance(urbVar.a).sendRequest(getgroupcallstreamrtmpurl, new nh8(prbVar, eeVar4, getgroupcallstreamrtmpurl, (byte) 28));
                            return;
                        } else if (b4 == 6) {
                            urbVar.z1 = false;
                            prbVar.h(true);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 13:
                ((ThemeActivity) obj2).H0((Context) obj, view, i, f);
                return;
            default:
                wvc wvcVar = (wvc) obj;
                zqc G5 = ((qsc) obj2).k3.G(i);
                if (G5 != null) {
                    wvcVar.k(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    return;
                }
                return;
        }
    }

    @Override
    public final void g(g48 g48Var) {
        sic sicVar = ((pic) this.b).a;
        sicVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        sicVar.h0();
    }

    @Override
    public final Object i() {
        byte b = this.a;
        Object obj = this.c;
        vb0 vb0Var = (vb0) this.b;
        switch (b) {
            case 25:
                Iterable iterable = (Iterable) obj;
                p8a p8aVar = (p8a) vb0Var.c;
                p8aVar.getClass();
                if (iterable.iterator().hasNext()) {
                    p8aVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(p8a.i(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((p8a) vb0Var.i).e(((Integer) entry.getValue()).intValue(), dq6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void invoke(Object obj) {
        y3a y3aVar = (y3a) obj;
        ((ulc) ((d99) this.b).b).p.getClass();
        y3aVar.getClass();
        pj4.g((td4) this.c, true);
        y3aVar.b.countDown();
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        lza lzaVar = ((m0b) this.b).N1;
        float floatValue = ((Float) number).floatValue();
        float floatValue2 = ((Float) serializable).floatValue();
        float floatValue3 = ((Float) serializable2).floatValue();
        ProfileActivity profileActivity = (ProfileActivity) ((br4) lzaVar).b;
        RectF rectF = ProfileActivity.v7;
        profileActivity.e2((Canvas) obj, (txa) this.c, (RectF) obj2, floatValue, floatValue2, floatValue3);
    }

    @Override
    public final void m(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                m0b m0bVar = (m0b) obj2;
                e eVar = m0bVar.i1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((r18) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(182, Long.valueOf(m0bVar.a1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().c5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                lic licVar = ((xhc) obj2).b;
                licVar.getNotificationCenter().n(licVar, 4);
                licVar.getNotificationCenter().k(4, new Object[0]);
                licVar.finishFragment();
                licVar.getNotificationCenter().k(182, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        boolean z;
        boolean z2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                io3 io3Var = (io3) obj2;
                io3Var.getClass();
                eeVar.dismiss();
                io3Var.P0.getDownloadController().j((ArrayList) obj);
                io3Var.R(false);
                return;
            case 5:
                wia wiaVar = (wia) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    wiaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    xj8 xj8Var = new xj8(wiaVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.c0 = (byte) 0;
                    twoStepVerificationActivity.e0 = xj8Var;
                    S.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 9:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = l47.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(ztc.w0).sendRequest(tL_stickers_deleteStickerSet, new hi2((byte) 9));
                return;
            case 12:
                ((ThemeActivity) obj2).G0((hob) obj);
                return;
            case 16:
                f0 f0Var = (f0) obj2;
                i6c i6cVar = (i6c) obj;
                f0Var.getClass();
                ep7 s1 = ep7.s1(i6cVar.I);
                if (i6cVar == j6c.J) {
                    z = true;
                } else {
                    z = false;
                }
                s1.J4(i6cVar, null, z, true);
                HashMap hashMap = j6c.H;
                if (i6cVar.b == null) {
                    z2 = false;
                } else {
                    if (j6c.I == i6cVar) {
                        j6c.q(j6c.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i6cVar == j6c.J) {
                        j6c.J = (i6c) hashMap.get("Dark Blue");
                    }
                    i6cVar.s();
                    j6c.G.remove(i6cVar);
                    hashMap.remove(i6cVar.a);
                    e6c e6cVar = i6cVar.m0;
                    if (e6cVar != null) {
                        e6cVar.a();
                    }
                    j6c.F.remove(i6cVar);
                    new File(i6cVar.b).delete();
                    j6c.w1(true, false);
                }
                if (z2) {
                    ((ActionBarLayout) ThemeActivity.C0(f0Var.e)).V(true, true);
                }
                v18.e().k(271, new Object[0]);
                return;
            case 22:
                ((mqc) obj2).A0((byte[]) obj);
                return;
            case 27:
                i5d i5dVar = (i5d) obj2;
                ((boolean[]) obj)[0] = true;
                i5dVar.s0 = 17;
                Intent intent = new Intent(i5dVar.b, VoIPService.class);
                intent.putExtra("user_id", i5dVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", i5dVar.a);
                try {
                    i5dVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    pj4.g(th, true);
                    return;
                }
            case 28:
                Activity activity = (Activity) obj2;
                Intent intent2 = new Intent(activity, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent2);
                return;
            default:
                eeVar.dismiss();
                ced cedVar = new ced();
                cedVar.r = !((Boolean) obj).booleanValue();
                ((jed) obj2).presentFragment(cedVar);
                return;
        }
    }

    @Override
    public final void run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        cm.f3(new sma((noa) this.b, message, message.id, (byte) 1));
    }

    @Override
    public final void y(View view, float f, float f2) {
        byte b = this.a;
    }

    public g8a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(long j) {
        ((RtpReceiver) this.b).lambda$SetObserver$4((RtpReceiver.Observer) this.c, j);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void j(float f) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void l(View view, float f, float f2) {
    }

    private final void n(View view, float f, float f2) {
    }

    @Override
    public final boolean mo9f(float f, float f2, int i, View view) {
        xvc xvcVar = (xvc) this.c;
        zqc G = ((qsc) this.b).k3.G(i);
        if (G == null) {
            return false;
        }
        return xvcVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
