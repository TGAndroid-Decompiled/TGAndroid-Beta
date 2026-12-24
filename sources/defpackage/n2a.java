package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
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
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.tlgen.TLMethod_stickers_deleteStickerSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpReceiver;
public final class n2a implements NativeLifecycleLock.NativePointerRunnable, u2a, vd, rz6, QuickAckDelegate, vm7, qh9, cw2, qe7, rh9, is8, a69, sh9, ftb {
    public final byte a;
    public final Object b;
    public final Object c;

    public n2a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        m6c m6cVar = (m6c) this.b;
        zv1 zv1Var = (zv1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = m6cVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        m6cVar.H.k.media = messageMedia;
        zv1Var.getSendMessagesHelper().s(m6cVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        arb arbVar = (arb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        f73 f73Var = (f73) obj;
        zqb zqbVar = new zqb(f73Var.b, llf.l3(f73Var.a, f73Var.c));
        arbVar.c.add(zqbVar);
        long j = f73Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = arbVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        arbVar.g(zqbVar);
    }

    @Override
    public final Object apply(Object obj) {
        fx8[] values;
        w2a w2aVar = (w2a) this.b;
        cc0 cc0Var = (cc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        bb0 bb0Var = w2aVar.d;
        ArrayList e = w2aVar.e(sQLiteDatabase, cc0Var, bb0Var.b);
        for (fx8 fx8Var : fx8.values()) {
            if (fx8Var != cc0Var.c) {
                int size = bb0Var.b - e.size();
                if (size <= 0) {
                    break;
                }
                e.addAll(w2aVar.e(sQLiteDatabase, cc0Var.b(fx8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < e.size(); i++) {
            sb.append(((pb0) e.get(i)).a);
            if (i < e.size() - 1) {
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
                set.add(new v2a(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = e.listIterator();
        while (listIterator.hasNext()) {
            pb0 pb0Var = (pb0) listIterator.next();
            long j2 = pb0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                za0 c = pb0Var.c.c();
                for (v2a v2aVar : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(v2aVar.a, v2aVar.b);
                }
                listIterator.set(new pb0(j2, pb0Var.b, c.b()));
            }
        }
        return e;
    }

    @Override
    public final void b(iz7 iz7Var) {
        ycc yccVar = ((vcc) this.b).a;
        yccVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        yccVar.a0();
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((qz6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = sy3.c(((qz6) arrayList.get(i)).a);
                    if (sy3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final boolean e(int i, View view) {
        String str;
        kec kecVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 14:
                f0 f0Var = (f0) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (i < 0 || i >= g0Var.e.size()) {
                    return false;
                }
                n0c n0cVar = (n0c) g0Var.e.get(i);
                if (n0cVar.a < 100 || n0cVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = wi6.M0(2131747390, "OpenInEditor");
                String M02 = wi6.M0(2131745010, "ShareTheme");
                TLRPC.TL_theme tL_theme = n0cVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = wi6.M0(2131743622, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, wi6.M0(2131751442, "DeleteTheme")};
                qu5 qu5Var = new qu5(f0Var, n0cVar, g0Var, (byte) 1);
                de deVar = alertDialog$Builder.a;
                deVar.Q = charSequenceArr;
                deVar.R = new int[]{2131232130, 2131232377, 2131232217, 2131232122};
                deVar.N = qu5Var;
                themeActivity.showDialog(deVar);
                deVar.m(deVar.L0.size() - 1, p0c.v0(null, p0c.k7, false), p0c.v0(null, p0c.j7, false));
                return true;
            default:
                et1 et1Var = (et1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((hdc) ((ldc) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (kecVar = et1Var.a.h2) == null || !kecVar.l(tL_forumTopic, view, true)) {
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
            case 9:
                vlb vlbVar = (vlb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = vlbVar.M;
                kp6 kp6Var = vlbVar.b;
                plb plbVar = vlbVar.y;
                HashMap hashMap = vlbVar.d;
                ArrayList arrayList3 = vlbVar.c;
                bmb bmbVar = vlbVar.a0;
                iy0 iy0Var = bmbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    llb llbVar = (llb) arrayList2.get(i);
                    int i6 = llbVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (llbVar.n && bmbVar.v1) {
                            new hlb(context, bmbVar.a, bmbVar.A1, bmbVar.i1, new nlb(vlbVar, (byte) 0), bmbVar.H0).show();
                            return;
                        }
                        byte b2 = llbVar.i;
                        if (b2 == 1) {
                            if (bmbVar.D1 == 1 || bmbVar.D0().isEmpty()) {
                                bmbVar.C1 = 1;
                                bmbVar.h1.E(1);
                            }
                            bmbVar.D1 = 1;
                            vlbVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (bmbVar.D1 == 3 || (bmbVar.n1.isEmpty() && bmbVar.o1.isEmpty())) {
                                bmbVar.C1 = 3;
                                bmbVar.h1.E(1);
                            }
                            bmbVar.D1 = 3;
                            vlbVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (bmbVar.D1 == 2) {
                                bmbVar.C1 = 2;
                                bmbVar.h1.E(1);
                            }
                            bmbVar.D1 = 2;
                            vlbVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (bmbVar.D1 == 4) {
                                bmbVar.C1 = 4;
                                bmbVar.h1.E(1);
                            }
                            bmbVar.D1 = 4;
                            vlbVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                bmbVar.D1 = llbVar.i;
                                plbVar.d.a();
                            } else {
                                TLRPC.Chat chat = llbVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = bmb.T1;
                                    if (bmbVar.F0(chat) > 200) {
                                        try {
                                            vlbVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bmbVar.H0, vlbVar.getContext());
                                        String M0 = wi6.M0(2131749066, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = wi6.M0(2131749065, null);
                                        o40.v(null, 2131747424, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                kp6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        vlbVar.j(true);
                                    } else {
                                        TLRPC.Chat M02 = pk7.u1(bmbVar.a).M0(Long.valueOf(j));
                                        TLRPC.ChatFull N0 = pk7.u1(bmbVar.a).N0(j);
                                        if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && N0.participants.participants.size() >= N0.participants_count - 1) {
                                            vlbVar.e(j, N0.participants);
                                        } else {
                                            de deVar2 = vlbVar.H;
                                            if (deVar2 != null) {
                                                deVar2.dismiss();
                                                vlbVar.H = null;
                                            }
                                            vlbVar.I = j;
                                            de deVar3 = new de(3, bmbVar.H0, vlbVar.getContext());
                                            vlbVar.H = deVar3;
                                            deVar3.r(50L);
                                            en7 a0 = en7.a0(bmbVar.a);
                                            a0.a.b(new zb9(vlbVar, M02, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(vlbVar.J)) {
                                            plbVar.setText("");
                                            vlbVar.J = null;
                                            vlbVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = llbVar.g;
                                    if (user != null) {
                                        if (vlbVar.a == 0) {
                                            bmbVar.D1 = 0;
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
                                            kp6Var.k(j2, Boolean.FALSE);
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
                                            if (!TextUtils.isEmpty(vlbVar.J)) {
                                                plbVar.setText("");
                                                vlbVar.J = null;
                                                vlbVar.h(false);
                                            }
                                            kp6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        vlbVar.j(true);
                                    }
                                }
                            }
                            vlbVar.g(true);
                            vlbVar.f(true);
                            plbVar.M = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof gxb) {
                            gxb gxbVar = (gxb) view;
                            gxbVar.setChecked(!gxbVar.d());
                            llbVar.k = gxbVar.d();
                            byte b3 = llbVar.c;
                            if (b3 == 0) {
                                boolean d = gxbVar.d();
                                bmbVar.s1 = d;
                                if (bmbVar.D1 == 4) {
                                    i7 = 1;
                                }
                                k0c k0cVar = bmbVar.H0;
                                if (d) {
                                    j41 j41Var = new j41(iy0Var, k0cVar);
                                    if (i7 != 0) {
                                        i5 = 2131744147;
                                    } else {
                                        i5 = 2131744148;
                                    }
                                    b41 G = j41Var.G(2131624058, 4, wi6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                j41 j41Var2 = new j41(iy0Var, k0cVar);
                                if (i7 != 0) {
                                    i4 = 2131744161;
                                } else {
                                    i4 = 2131744162;
                                }
                                b41 G2 = j41Var2.G(2131624117, 4, wi6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = gxbVar.d();
                                bmbVar.t1 = d2;
                                boolean z = bmbVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                k0c k0cVar2 = bmbVar.H0;
                                if (d2) {
                                    j41 j41Var3 = new j41(iy0Var, k0cVar2);
                                    if (z) {
                                        i3 = 2131744185;
                                    } else {
                                        i3 = 2131744149;
                                    }
                                    b41 G3 = j41Var3.G(2131624105, 4, wi6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    j41 j41Var4 = new j41(iy0Var, k0cVar2);
                                    if (z) {
                                        i2 = 2131744186;
                                    } else {
                                        i2 = 2131744163;
                                    }
                                    b41 G4 = j41Var4.G(2131624021, 4, wi6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                vlbVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                bmbVar.r1 = gxbVar.d();
                                vlbVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = llbVar.q;
                        if (b4 == 0) {
                            gmb gmbVar = bmbVar.S1;
                            if (gmbVar != null) {
                                gmbVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = bmbVar.i1;
                            if (inputPeer != null) {
                                e = qi3.m(inputPeer);
                            } else {
                                e = znc.h(bmbVar.a).e();
                            }
                            int i9 = bmb.T1;
                            g16 I = g16.I(vlbVar, bmbVar.H0, view);
                            I.b(2131232060, wi6.M0(2131744266, null), new fr9(vlbVar, e, (byte) 7), false);
                            I.k();
                            g16.e(I, pk7.u1(bmbVar.a).Q1().A(e, true), bmbVar.q1, false, null, new co9(vlbVar, I, (byte) 22));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = vlbVar.getContext();
                            int i10 = bmb.T1;
                            de deVar4 = new de(3, bmbVar.H0, context2);
                            deVar4.r(500L);
                            TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = new TLMethod_phone_getGroupCallStreamRtmpUrl();
                            tLMethod_phone_getGroupCallStreamRtmpUrl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = bmbVar.i1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            tLMethod_phone_getGroupCallStreamRtmpUrl.peer = inputPeer2;
                            ConnectionsManager.getInstance(bmbVar.a).sendRequest(tLMethod_phone_getGroupCallStreamRtmpUrl, new lc8(vlbVar, deVar4, tLMethod_phone_getGroupCallStreamRtmpUrl, (byte) 28));
                            return;
                        } else if (b4 == 6) {
                            bmbVar.w1 = false;
                            vlbVar.h(true);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 12:
                ((ThemeActivity) obj2).A0((Context) obj, view, i, f);
                return;
            default:
                aqc aqcVar = (aqc) obj;
                ykc G5 = ((pmc) obj2).g3.G(i);
                if (G5 != null) {
                    aqcVar.j(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    return;
                }
                return;
        }
    }

    @Override
    public final Object n() {
        byte b = this.a;
        Object obj = this.c;
        kb0 kb0Var = (kb0) this.b;
        switch (b) {
            case 23:
                Iterable iterable = (Iterable) obj;
                w2a w2aVar = (w2a) kb0Var.c;
                w2aVar.getClass();
                if (iterable.iterator().hasNext()) {
                    w2aVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(w2a.h(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((w2a) kb0Var.i).f(((Integer) entry.getValue()).intValue(), kl6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void p(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                kua kuaVar = (kua) obj2;
                e eVar = kuaVar.h1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((tw7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(182, Long.valueOf(kuaVar.Z0), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().e5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                scc sccVar = ((ecc) obj2).b;
                sccVar.getNotificationCenter().n(sccVar, 4);
                sccVar.getNotificationCenter().k(4, new Object[0]);
                sccVar.finishFragment();
                sccVar.getNotificationCenter().k(182, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final void run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        bm.g3(new oga((pia) this.b, message, message.id, (byte) 1));
    }

    @Override
    public final void s(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void u(de deVar, int i) {
        boolean z;
        boolean z2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ul3 ul3Var = (ul3) obj2;
                ul3Var.getClass();
                deVar.dismiss();
                ul3Var.M0.getDownloadController().j((ArrayList) obj);
                ul3Var.R(false);
                return;
            case 5:
                yca ycaVar = (yca) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    ycaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    ve8 ve8Var = new ve8(ycaVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.Z = (byte) 0;
                    twoStepVerificationActivity.b0 = ve8Var;
                    T.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 8:
                ((Runnable) obj2).run();
                TLMethod_stickers_deleteStickerSet tLMethod_stickers_deleteStickerSet = new TLMethod_stickers_deleteStickerSet();
                tLMethod_stickers_deleteStickerSet.stickerset = uz6.c0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(znc.t0).sendRequest(tLMethod_stickers_deleteStickerSet, new eh2((byte) 9));
                return;
            case 11:
                ((ThemeActivity) obj2).z0((ijb) obj);
                return;
            case 15:
                f0 f0Var = (f0) obj2;
                o0c o0cVar = (o0c) obj;
                f0Var.getClass();
                pk7 u1 = pk7.u1(o0cVar.F);
                if (o0cVar == p0c.J) {
                    z = true;
                } else {
                    z = false;
                }
                u1.L4(o0cVar, null, z, true);
                HashMap hashMap = p0c.H;
                if (o0cVar.b == null) {
                    z2 = false;
                } else {
                    if (p0c.I == o0cVar) {
                        p0c.q(p0c.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (o0cVar == p0c.J) {
                        p0c.J = (o0c) hashMap.get("Dark Blue");
                    }
                    o0cVar.s();
                    p0c.G.remove(o0cVar);
                    hashMap.remove(o0cVar.a);
                    j0c j0cVar = o0cVar.j0;
                    if (j0cVar != null) {
                        j0cVar.a();
                    }
                    p0c.F.remove(o0cVar);
                    new File(o0cVar.b).delete();
                    p0c.w1(true, false);
                }
                if (z2) {
                    ((ActionBarLayout) ThemeActivity.v0(f0Var.e)).V(true, true);
                }
                xw7.e().k(274, new Object[0]);
                return;
            case 20:
                ((lkc) obj2).t0((byte[]) obj);
                return;
            case 25:
                hyc hycVar = (hyc) obj2;
                ((boolean[]) obj)[0] = true;
                hycVar.p0 = 17;
                Intent intent = new Intent(hycVar.b, VoIPService.class);
                intent.putExtra("user_id", hycVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", hycVar.a);
                try {
                    hycVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    zf4.g(th, true);
                    return;
                }
            case 26:
                Activity activity = (Activity) obj2;
                Intent intent2 = new Intent(activity, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent2);
                return;
            case 27:
                deVar.dismiss();
                b7d b7dVar = new b7d();
                b7dVar.r = !((Boolean) obj).booleanValue();
                ((h7d) obj2).presentFragment(b7dVar);
                return;
            case 28:
                ((c5d) obj2).run();
                ((ry0) obj).dismiss();
                return;
            default:
                c cVar = (c) obj;
                r11 h = deVar.h(i, true, true);
                h.d();
                e7d e7dVar = new e7d((h7d) obj2, h, (byte) 1);
                c.V("disableBackupWithoutUpdatingPhrase");
                cVar.H0(new mb1((Object) cVar, (Object) new w85(cVar, e7dVar, (byte) 1), true, false, (byte) 3));
                return;
        }
    }

    @Override
    public final boolean v(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void run(long j) {
        ((RtpReceiver) this.b).lambda$SetObserver$4((RtpReceiver.Observer) this.c, j);
    }

    @Override
    public final void g() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void m(float f) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void i(View view, float f, float f2) {
    }

    private final void j(View view, float f, float f2) {
    }

    @Override
    public final boolean mo14f(float f, float f2, int i, View view) {
        bqc bqcVar = (bqc) this.c;
        ykc G = ((pmc) this.b).g3.G(i);
        if (G == null) {
            return false;
        }
        return bqcVar.d(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
