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
public final class q1a implements ed, kv6, QuickAckDelegate, mi7, fb9, ru2, gb9, hm8, nz8, hb9, rlb, OnSuccessListener, c6d {
    public final byte a;
    public final Object b;
    public final Object c;

    public q1a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void H(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        lyb lybVar = (lyb) this.b;
        ov1 ov1Var = (ov1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = lybVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        lybVar.H.k.media = messageMedia;
        ov1Var.getSendMessagesHelper().s(lybVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        mjb mjbVar = (mjb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        v53 v53Var = (v53) obj;
        ljb ljbVar = new ljb(v53Var.b, ncf.l3(v53Var.a, v53Var.c));
        mjbVar.c.add(ljbVar);
        long j = v53Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = mjbVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        mjbVar.g(ljbVar);
    }

    @Override
    public final boolean c(int i, View view) {
        String str;
        l6c l6cVar;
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
                xsb xsbVar = (xsb) g0Var.e.get(i);
                if (xsbVar.a < 100 || xsbVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = ue6.M0(2131747516, "OpenInEditor");
                String M02 = ue6.M0(2131745146, "ShareTheme");
                TLRPC.TL_theme tL_theme = xsbVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = ue6.M0(2131743790, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, ue6.M0(2131751443, "DeleteTheme")};
                tq5 tq5Var = new tq5(f0Var, xsbVar, g0Var, (byte) 1);
                hd hdVar = alertDialog$Builder.a;
                hdVar.Q = charSequenceArr;
                hdVar.R = new int[]{2131232124, 2131232371, 2131232211, 2131232116};
                hdVar.N = tq5Var;
                themeActivity.showDialog(hdVar);
                hdVar.l(hdVar.O0.size() - 1, zsb.w0(null, zsb.q7, false), zsb.w0(null, zsb.p7, false));
                return true;
            default:
                ps1 ps1Var = (ps1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((j5c) ((n5c) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (l6cVar = ps1Var.a.g2) == null || !l6cVar.l(tL_forumTopic, view, true)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void e(zt7 zt7Var) {
        z4c z4cVar = ((w4c) this.b).a;
        z4cVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        z4cVar.Z();
    }

    @Override
    public final void f(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((jv6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = yw3.c(((jv6) arrayList.get(i)).a);
                    if (yw3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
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
                qeb qebVar = (qeb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = qebVar.M;
                fl6 fl6Var = qebVar.b;
                jeb jebVar = qebVar.y;
                HashMap hashMap = qebVar.d;
                ArrayList arrayList3 = qebVar.c;
                veb vebVar = qebVar.a0;
                px0 px0Var = vebVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    feb febVar = (feb) arrayList2.get(i);
                    int i6 = febVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (febVar.n && vebVar.v1) {
                            new beb(context, vebVar.a, vebVar.A1, vebVar.i1, new heb(qebVar, (byte) 0), vebVar.H0).show();
                            return;
                        }
                        byte b2 = febVar.i;
                        if (b2 == 1) {
                            if (vebVar.D1 == 1 || vebVar.C0().isEmpty()) {
                                vebVar.C1 = 1;
                                vebVar.h1.E(1);
                            }
                            vebVar.D1 = 1;
                            qebVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (vebVar.D1 == 3 || (vebVar.n1.isEmpty() && vebVar.o1.isEmpty())) {
                                vebVar.C1 = 3;
                                vebVar.h1.E(1);
                            }
                            vebVar.D1 = 3;
                            qebVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (vebVar.D1 == 2) {
                                vebVar.C1 = 2;
                                vebVar.h1.E(1);
                            }
                            vebVar.D1 = 2;
                            qebVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (vebVar.D1 == 4) {
                                vebVar.C1 = 4;
                                vebVar.h1.E(1);
                            }
                            vebVar.D1 = 4;
                            qebVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                vebVar.D1 = febVar.i;
                                jebVar.d.a();
                            } else {
                                TLRPC.Chat chat = febVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = veb.T1;
                                    if (vebVar.E0(chat) > 200) {
                                        try {
                                            qebVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vebVar.H0, qebVar.getContext());
                                        String M0 = ue6.M0(2131749140, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M0;
                                        hdVar.U = ue6.M0(2131749139, null);
                                        m00.u(null, 2131747550, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                fl6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        qebVar.j(true);
                                    } else {
                                        TLRPC.Chat M02 = fg7.s1(vebVar.a).M0(Long.valueOf(j));
                                        TLRPC.ChatFull N0 = fg7.s1(vebVar.a).N0(j);
                                        if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && N0.participants.participants.size() >= N0.participants_count - 1) {
                                            qebVar.e(j, N0.participants);
                                        } else {
                                            hd hdVar2 = qebVar.H;
                                            if (hdVar2 != null) {
                                                hdVar2.dismiss();
                                                qebVar.H = null;
                                            }
                                            qebVar.I = j;
                                            hd hdVar3 = new hd(3, vebVar.H0, qebVar.getContext());
                                            qebVar.H = hdVar3;
                                            hdVar3.q(50L);
                                            ui7 a0 = ui7.a0(vebVar.a);
                                            a0.a.c(new m59(qebVar, M02, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(qebVar.J)) {
                                            jebVar.setText("");
                                            qebVar.J = null;
                                            qebVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = febVar.g;
                                    if (user != null) {
                                        if (qebVar.a == 0) {
                                            vebVar.D1 = 0;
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
                                            fl6Var.k(j2, Boolean.FALSE);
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
                                            if (!TextUtils.isEmpty(qebVar.J)) {
                                                jebVar.setText("");
                                                qebVar.J = null;
                                                qebVar.h(false);
                                            }
                                            fl6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        qebVar.j(true);
                                    }
                                }
                            }
                            qebVar.g(true);
                            qebVar.f(true);
                            jebVar.M = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof spb) {
                            spb spbVar = (spb) view;
                            spbVar.setChecked(!spbVar.d());
                            febVar.k = spbVar.d();
                            byte b3 = febVar.c;
                            if (b3 == 0) {
                                boolean d = spbVar.d();
                                vebVar.s1 = d;
                                if (vebVar.D1 == 4) {
                                    i7 = 1;
                                }
                                vsb vsbVar = vebVar.H0;
                                if (d) {
                                    p31 p31Var = new p31(px0Var, vsbVar);
                                    if (i7 != 0) {
                                        i5 = 2131744315;
                                    } else {
                                        i5 = 2131744316;
                                    }
                                    h31 G = p31Var.G(2131624056, 4, ue6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                p31 p31Var2 = new p31(px0Var, vsbVar);
                                if (i7 != 0) {
                                    i4 = 2131744329;
                                } else {
                                    i4 = 2131744330;
                                }
                                h31 G2 = p31Var2.G(2131624115, 4, ue6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = spbVar.d();
                                vebVar.t1 = d2;
                                boolean z = vebVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                vsb vsbVar2 = vebVar.H0;
                                if (d2) {
                                    p31 p31Var3 = new p31(px0Var, vsbVar2);
                                    if (z) {
                                        i3 = 2131744353;
                                    } else {
                                        i3 = 2131744317;
                                    }
                                    h31 G3 = p31Var3.G(2131624103, 4, ue6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    p31 p31Var4 = new p31(px0Var, vsbVar2);
                                    if (z) {
                                        i2 = 2131744354;
                                    } else {
                                        i2 = 2131744331;
                                    }
                                    h31 G4 = p31Var4.G(2131624021, 4, ue6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                qebVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                vebVar.r1 = spbVar.d();
                                qebVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = febVar.q;
                        if (b4 == 0) {
                            afb afbVar = vebVar.S1;
                            if (afbVar != null) {
                                afbVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = vebVar.i1;
                            if (inputPeer != null) {
                                e = bh3.m(inputPeer);
                            } else {
                                e = yfc.h(vebVar.a).e();
                            }
                            int i9 = veb.T1;
                            hx5 I = hx5.I(qebVar, vebVar.H0, view);
                            I.b(2131232054, ue6.M0(2131744434, null), new kva(qebVar, e, (byte) 5), false);
                            I.k();
                            hx5.e(I, fg7.s1(vebVar.a).O1().A(e, true), vebVar.q1, false, null, new vv9(qebVar, I, (byte) 14));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = qebVar.getContext();
                            int i10 = veb.T1;
                            hd hdVar4 = new hd(3, vebVar.H0, context2);
                            hdVar4.q(500L);
                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                            getgroupcallstreamrtmpurl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = vebVar.i1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            getgroupcallstreamrtmpurl.peer = inputPeer2;
                            ConnectionsManager.getInstance(vebVar.a).sendRequest(getgroupcallstreamrtmpurl, new zr8(qebVar, hdVar4, getgroupcallstreamrtmpurl, (byte) 23));
                            return;
                        } else if (b4 == 6) {
                            vebVar.w1 = false;
                            qebVar.h(true);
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
                ((ThemeActivity) obj2).y0((Context) obj, view, i, f);
                return;
            default:
                nhc nhcVar = (nhc) obj;
                cdc G5 = ((qec) obj2).g3.G(i);
                if (G5 != null) {
                    nhcVar.k(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    return;
                }
                return;
        }
    }

    @Override
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                coa coaVar = (coa) obj2;
                e eVar = coaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((gr7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(180, Long.valueOf(coaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().b5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                t4c t4cVar = ((e4c) obj2).b;
                t4cVar.getNotificationCenter().n(t4cVar, 4);
                t4cVar.getNotificationCenter().k(4, new Object[0]);
                t4cVar.finishFragment();
                t4cVar.getNotificationCenter().k(180, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final Object n() {
        byte b = this.a;
        Object obj = this.c;
        la0 la0Var = (la0) this.b;
        switch (b) {
            case 20:
                Iterable iterable = (Iterable) obj;
                tw9 tw9Var = (tw9) la0Var.c;
                tw9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    tw9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(tw9.g(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((tw9) la0Var.i).e(((Integer) entry.getValue()).intValue(), ih6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        zd4.b("wear-auth: /token delivered to " + ((String) ((dn2) this.b).e));
        ((o51) this.c).setLoading(false);
        y1d.d = null;
        yx0 yx0Var = y1d.c;
        if (yx0Var != null) {
            yx0Var.dismiss();
            y1d.c = null;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        boolean z;
        boolean z2;
        wn5 wn5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fk3 fk3Var = (fk3) obj2;
                fk3Var.getClass();
                hdVar.dismiss();
                fk3Var.M0.getDownloadController().j((ArrayList) obj);
                fk3Var.R(false);
                return;
            case 3:
                t6a t6aVar = (t6a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    t6aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    u88 u88Var = new u88(t6aVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = u88Var;
                    S.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 6:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = nv6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(yfc.t0).sendRequest(tL_stickers_deleteStickerSet, new ag2((byte) 9));
                return;
            case 9:
                ((ThemeActivity) obj2).x0((pdb) obj);
                return;
            case 12:
                f0 f0Var = (f0) obj2;
                ysb ysbVar = (ysb) obj;
                f0Var.getClass();
                fg7 s1 = fg7.s1(ysbVar.F);
                if (ysbVar == zsb.J) {
                    z = true;
                } else {
                    z = false;
                }
                s1.I4(ysbVar, null, z, true);
                HashMap hashMap = zsb.H;
                if (ysbVar.b == null) {
                    z2 = false;
                } else {
                    if (zsb.I == ysbVar) {
                        zsb.t(zsb.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (ysbVar == zsb.J) {
                        zsb.J = (ysb) hashMap.get("Dark Blue");
                    }
                    ysbVar.s();
                    zsb.G.remove(ysbVar);
                    hashMap.remove(ysbVar.a);
                    usb usbVar = ysbVar.j0;
                    if (usbVar != null) {
                        usbVar.a();
                    }
                    zsb.F.remove(ysbVar);
                    new File(ysbVar.b).delete();
                    zsb.w1(true, false);
                }
                if (z2) {
                    wn5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) wn5Var).W(true, true);
                }
                kr7.e().k(269, new Object[0]);
                return;
            case 17:
                ((pcc) obj2).x0((byte[]) obj);
                return;
            case 22:
                ppc ppcVar = (ppc) obj2;
                ((boolean[]) obj)[0] = true;
                ppcVar.p0 = 17;
                Intent intent = new Intent(ppcVar.b, VoIPService.class);
                intent.putExtra("user_id", ppcVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", ppcVar.a);
                try {
                    ppcVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    zd4.g(th, true);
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
                hdVar.dismiss();
                iyc iycVar = new iyc();
                iycVar.r = !((Boolean) obj).booleanValue();
                ((oyc) obj2).presentFragment(iycVar);
                return;
            case 25:
                ((ooc) obj2).run();
                ((yx0) obj).dismiss();
                return;
            case 26:
                c cVar = (c) obj;
                x01 g = hdVar.g(i, true, true);
                g.d();
                lyc lycVar = new lyc((oyc) obj2, g, (byte) 1);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.D0(new pa1((Object) cVar, (Object) new gy1(cVar, lycVar, (byte) 29), true, false, (byte) 3));
                return;
            default:
                y01.r((Activity) obj2, Uri.parse((String) obj), true, false);
                return;
        }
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
    public final void g() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void l(float f) {
    }

    @Override
    public final void mo22run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        gl.d3(new oaa((kca) this.b, message, message.id, (byte) 1));
    }

    private final void b(View view, float f, float f2) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void j(View view, float f, float f2) {
    }

    @Override
    public final boolean mo21h(float f, float f2, int i, View view) {
        ohc ohcVar = (ohc) this.c;
        cdc G = ((qec) this.b).g3.G(i);
        if (G == null) {
            return false;
        }
        return ohcVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
