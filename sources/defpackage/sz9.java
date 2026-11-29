package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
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
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.telegram.utils.twidget.w;
public final class sz9 implements fe, fu6, QuickAckDelegate, fh7, j99, tu2, k99, hk8, ox8, l99, sjb, OnSuccessListener, t3d {
    public final byte a;
    public final Object b;
    public final Object c;

    public sz9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void A(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                zla zlaVar = (zla) obj2;
                e eVar = zlaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((kp7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(180, Long.valueOf(zlaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().c5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                u2c u2cVar = ((f2c) obj2).b;
                u2cVar.getNotificationCenter().n(u2cVar, 4);
                u2cVar.getNotificationCenter().k(4, new Object[0]);
                u2cVar.finishFragment();
                u2cVar.getNotificationCenter().k(180, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        lwb lwbVar = (lwb) this.b;
        zv1 zv1Var = (zv1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = lwbVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        lwbVar.H.k.media = messageMedia;
        zv1Var.getSendMessagesHelper().s(lwbVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        nhb nhbVar = (nhb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        w53 w53Var = (w53) obj;
        mhb mhbVar = new mhb(w53Var.b, iaf.l3(w53Var.a, w53Var.c));
        nhbVar.c.add(mhbVar);
        long j = w53Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = nhbVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        nhbVar.g(mhbVar);
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((eu6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = uw3.c(((eu6) arrayList.get(i)).a);
                    if (uw3.g(c) != null) {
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
        m4c m4cVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 11:
                f0 f0Var = (f0) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (i < 0 || i >= g0Var.e.size()) {
                    return false;
                }
                zqb zqbVar = (zqb) g0Var.e.get(i);
                if (zqbVar.a < 100 || zqbVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = nd6.M0(2131747492, "OpenInEditor");
                String M02 = nd6.M0(2131745122, "ShareTheme");
                TLRPC.TL_theme tL_theme = zqbVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = nd6.M0(2131743766, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, nd6.M0(2131751419, "DeleteTheme")};
                pp5 pp5Var = new pp5(f0Var, zqbVar, g0Var, (byte) 1);
                ie ieVar = alertDialog$Builder.a;
                ieVar.Q = charSequenceArr;
                ieVar.R = new int[]{2131232122, 2131232369, 2131232209, 2131232114};
                ieVar.N = pp5Var;
                themeActivity.showDialog(ieVar);
                ieVar.l(ieVar.O0.size() - 1, brb.w0(null, brb.q7, false), brb.w0(null, brb.p7, false));
                return true;
            default:
                ct1 ct1Var = (ct1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((k3c) ((o3c) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (m4cVar = ct1Var.a.g2) == null || !m4cVar.l(tL_forumTopic, view, true)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void e(bs7 bs7Var) {
        a3c a3cVar = ((x2c) this.b).a;
        a3cVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        a3cVar.a0();
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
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
            case 7:
                rcb rcbVar = (rcb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = rcbVar.M;
                zj6 zj6Var = rcbVar.b;
                kcb kcbVar = rcbVar.y;
                HashMap hashMap = rcbVar.d;
                ArrayList arrayList3 = rcbVar.c;
                wcb wcbVar = rcbVar.a0;
                dy0 dy0Var = wcbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    gcb gcbVar = (gcb) arrayList2.get(i);
                    int i6 = gcbVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (gcbVar.n && wcbVar.z1) {
                            new ccb(context, wcbVar.a, wcbVar.E1, wcbVar.m1, new icb(rcbVar, (byte) 0), wcbVar.J0).show();
                            return;
                        }
                        byte b2 = gcbVar.i;
                        if (b2 == 1) {
                            if (wcbVar.H1 == 1 || wcbVar.I0().isEmpty()) {
                                wcbVar.G1 = 1;
                                wcbVar.l1.F(1);
                            }
                            wcbVar.H1 = 1;
                            rcbVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (wcbVar.H1 == 3 || (wcbVar.r1.isEmpty() && wcbVar.s1.isEmpty())) {
                                wcbVar.G1 = 3;
                                wcbVar.l1.F(1);
                            }
                            wcbVar.H1 = 3;
                            rcbVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (wcbVar.H1 == 2) {
                                wcbVar.G1 = 2;
                                wcbVar.l1.F(1);
                            }
                            wcbVar.H1 = 2;
                            rcbVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (wcbVar.H1 == 4) {
                                wcbVar.G1 = 4;
                                wcbVar.l1.F(1);
                            }
                            wcbVar.H1 = 4;
                            rcbVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                wcbVar.H1 = gcbVar.i;
                                kcbVar.d.a();
                            } else {
                                TLRPC.Chat chat = gcbVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = wcb.X1;
                                    if (wcbVar.K0(chat) > 200) {
                                        try {
                                            rcbVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wcbVar.J0, rcbVar.getContext());
                                        String M0 = nd6.M0(2131749116, null);
                                        ie ieVar = alertDialog$Builder.a;
                                        ieVar.S = M0;
                                        ieVar.U = nd6.M0(2131749115, null);
                                        b10.u(null, 2131747526, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                zj6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        rcbVar.j(true);
                                    } else {
                                        TLRPC.Chat N0 = ye7.t1(wcbVar.a).N0(Long.valueOf(j));
                                        TLRPC.ChatFull O0 = ye7.t1(wcbVar.a).O0(j);
                                        if (O0 != null && (chatParticipants = O0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && O0.participants.participants.size() >= O0.participants_count - 1) {
                                            rcbVar.e(j, O0.participants);
                                        } else {
                                            ie ieVar2 = rcbVar.H;
                                            if (ieVar2 != null) {
                                                ieVar2.dismiss();
                                                rcbVar.H = null;
                                            }
                                            rcbVar.I = j;
                                            ie ieVar3 = new ie(3, wcbVar.J0, rcbVar.getContext());
                                            rcbVar.H = ieVar3;
                                            ieVar3.q(50L);
                                            nh7 a0 = nh7.a0(wcbVar.a);
                                            a0.a.c(new o39(rcbVar, N0, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(rcbVar.J)) {
                                            kcbVar.setText("");
                                            rcbVar.J = null;
                                            rcbVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = gcbVar.g;
                                    if (user != null) {
                                        if (rcbVar.a == 0) {
                                            wcbVar.H1 = 0;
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
                                            zj6Var.k(j2, Boolean.FALSE);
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
                                            if (!TextUtils.isEmpty(rcbVar.J)) {
                                                kcbVar.setText("");
                                                rcbVar.J = null;
                                                rcbVar.h(false);
                                            }
                                            zj6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        rcbVar.j(true);
                                    }
                                }
                            }
                            rcbVar.g(true);
                            rcbVar.f(true);
                            kcbVar.M = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof tnb) {
                            tnb tnbVar = (tnb) view;
                            tnbVar.setChecked(!tnbVar.d());
                            gcbVar.k = tnbVar.d();
                            byte b3 = gcbVar.c;
                            if (b3 == 0) {
                                boolean d = tnbVar.d();
                                wcbVar.w1 = d;
                                if (wcbVar.H1 == 4) {
                                    i7 = 1;
                                }
                                wqb wqbVar = wcbVar.J0;
                                if (d) {
                                    d41 d41Var = new d41(dy0Var, wqbVar);
                                    if (i7 != 0) {
                                        i5 = 2131744291;
                                    } else {
                                        i5 = 2131744292;
                                    }
                                    v31 G = d41Var.G(2131624056, 4, nd6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                d41 d41Var2 = new d41(dy0Var, wqbVar);
                                if (i7 != 0) {
                                    i4 = 2131744305;
                                } else {
                                    i4 = 2131744306;
                                }
                                v31 G2 = d41Var2.G(2131624113, 4, nd6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = tnbVar.d();
                                wcbVar.x1 = d2;
                                boolean z = wcbVar.m1 instanceof TLRPC.TL_inputPeerChannel;
                                wqb wqbVar2 = wcbVar.J0;
                                if (d2) {
                                    d41 d41Var3 = new d41(dy0Var, wqbVar2);
                                    if (z) {
                                        i3 = 2131744329;
                                    } else {
                                        i3 = 2131744293;
                                    }
                                    v31 G3 = d41Var3.G(2131624103, 4, nd6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    d41 d41Var4 = new d41(dy0Var, wqbVar2);
                                    if (z) {
                                        i2 = 2131744330;
                                    } else {
                                        i2 = 2131744307;
                                    }
                                    v31 G4 = d41Var4.G(2131624021, 4, nd6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                rcbVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                wcbVar.v1 = tnbVar.d();
                                rcbVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = gcbVar.q;
                        if (b4 == 0) {
                            bdb bdbVar = wcbVar.W1;
                            if (bdbVar != null) {
                                bdbVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = wcbVar.m1;
                            if (inputPeer != null) {
                                e = fh3.m(inputPeer);
                            } else {
                                e = aec.h(wcbVar.a).e();
                            }
                            int i9 = wcb.X1;
                            bw5 G5 = bw5.G(rcbVar, wcbVar.J0, view);
                            G5.b(2131232052, nd6.M0(2131744410, null), new kta(rcbVar, e, (byte) 5), false);
                            G5.j();
                            bw5.e(G5, ye7.t1(wcbVar.a).P1().A(e, true), wcbVar.u1, false, null, new xt9(rcbVar, G5, (byte) 14));
                            G5.a0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = rcbVar.getContext();
                            int i10 = wcb.X1;
                            ie ieVar4 = new ie(3, wcbVar.J0, context2);
                            ieVar4.q(500L);
                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                            getgroupcallstreamrtmpurl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = wcbVar.m1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            getgroupcallstreamrtmpurl.peer = inputPeer2;
                            ConnectionsManager.getInstance(wcbVar.a).sendRequest(getgroupcallstreamrtmpurl, new dq8(rcbVar, ieVar4, getgroupcallstreamrtmpurl, (byte) 22));
                            return;
                        } else if (b4 == 6) {
                            wcbVar.A1 = false;
                            rcbVar.h(true);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 10:
                ((ThemeActivity) obj2).z0((Context) obj, view, i, f);
                return;
            default:
                pfc pfcVar = (pfc) obj;
                ebc G6 = ((scc) obj2).g3.G(i);
                if (G6 != null) {
                    pfcVar.m(G6, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    return;
                }
                return;
        }
    }

    @Override
    public final Object k() {
        byte b = this.a;
        Object obj = this.c;
        bb0 bb0Var = (bb0) this.b;
        switch (b) {
            case 20:
                Iterable iterable = (Iterable) obj;
                wu9 wu9Var = (wu9) bb0Var.c;
                wu9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    wu9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(wu9.g(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((wu9) bb0Var.i).e(((Integer) entry.getValue()).intValue(), bg6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        fd4.b("wear-auth: /token delivered to " + ((String) ((hn2) this.b).e));
        ((c61) this.c).setLoading(false);
        szc.d = null;
        my0 my0Var = szc.c;
        if (my0Var != null) {
            my0Var.dismiss();
            szc.c = null;
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object run() {
        w wVar = (w) this.b;
        byte[] bArr = (byte[]) this.c;
        synchronized (wVar) {
            if (bArr != null) {
                if (wVar.d.size() + bArr.length <= 16777216) {
                    wVar.d.write(bArr, 0, bArr.length);
                }
            }
            wVar.d.reset();
            throw new IllegalStateException("Widget engine: argument too large");
        }
        return null;
    }

    @Override
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        boolean z;
        boolean z2;
        qm5 qm5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hk3 hk3Var = (hk3) obj2;
                hk3Var.getClass();
                ieVar.dismiss();
                hk3Var.M0.getDownloadController().j((ArrayList) obj);
                hk3Var.S(false);
                return;
            case 3:
                u4a u4aVar = (u4a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    u4aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    w68 w68Var = new w68(u4aVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = w68Var;
                    S.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 6:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = iu6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(aec.t0).sendRequest(tL_stickers_deleteStickerSet, new dg2((byte) 9));
                return;
            case 9:
                ((ThemeActivity) obj2).y0((wbb) obj);
                return;
            case 12:
                f0 f0Var = (f0) obj2;
                arb arbVar = (arb) obj;
                f0Var.getClass();
                ye7 t1 = ye7.t1(arbVar.F);
                if (arbVar == brb.J) {
                    z = true;
                } else {
                    z = false;
                }
                t1.J4(arbVar, null, z, true);
                HashMap hashMap = brb.H;
                if (arbVar.b == null) {
                    z2 = false;
                } else {
                    if (brb.I == arbVar) {
                        brb.t(brb.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (arbVar == brb.J) {
                        brb.J = (arb) hashMap.get("Dark Blue");
                    }
                    arbVar.s();
                    brb.G.remove(arbVar);
                    hashMap.remove(arbVar.a);
                    vqb vqbVar = arbVar.j0;
                    if (vqbVar != null) {
                        vqbVar.a();
                    }
                    brb.F.remove(arbVar);
                    new File(arbVar.b).delete();
                    brb.w1(true, false);
                }
                if (z2) {
                    qm5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) qm5Var).W(true, true);
                }
                op7.e().k(269, new Object[0]);
                return;
            case 17:
                ((rac) obj2).y0((byte[]) obj);
                return;
            case 22:
                pnc pncVar = (pnc) obj2;
                ((boolean[]) obj)[0] = true;
                pncVar.p0 = 17;
                Intent intent = new Intent(pncVar.b, VoIPService.class);
                intent.putExtra("user_id", pncVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", pncVar.a);
                try {
                    pncVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    fd4.g(th, true);
                    return;
                }
            case 23:
                Activity activity = (Activity) obj2;
                Intent intent2 = new Intent(activity, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent2);
                return;
            case 24:
                ieVar.dismiss();
                gwc gwcVar = new gwc();
                gwcVar.r = !((Boolean) obj).booleanValue();
                ((mwc) obj2).presentFragment(gwcVar);
                return;
            case 25:
                ((xmc) obj2).run();
                ((my0) obj).dismiss();
                return;
            case 26:
                c cVar = (c) obj;
                l11 g = ieVar.g(i, true, true);
                g.d();
                jwc jwcVar = new jwc((mwc) obj2, g, (byte) 1);
                c.P("disableBackupWithoutUpdatingPhrase");
                cVar.A0(new db1((Object) cVar, (Object) new i45(cVar, jwcVar, (byte) 0), true, false, (byte) 3));
                return;
            default:
                m11.r((Activity) obj2, Uri.parse((String) obj), true, false);
                return;
        }
    }

    @Override
    public final void g() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void mo23run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        hm.c3(new o8a((jaa) this.b, message, message.id, (byte) 1));
    }

    private final void b(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }

    private final void l(View view, float f, float f2) {
    }

    @Override
    public final boolean mo22h(float f, float f2, int i, View view) {
        qfc qfcVar = (qfc) this.c;
        ebc G = ((scc) this.b).g3.G(i);
        if (G == null) {
            return false;
        }
        return qfcVar.d(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
