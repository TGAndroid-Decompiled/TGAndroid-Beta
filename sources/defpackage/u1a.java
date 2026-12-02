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
public final class u1a implements ed, kv6, QuickAckDelegate, mi7, jb9, ru2, kb9, lm8, rz8, lb9, vlb, OnSuccessListener, g6d {
    public final byte a;
    public final Object b;
    public final Object c;

    public u1a(Object obj, Object obj2, byte b) {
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
        qyb qybVar = (qyb) this.b;
        ov1 ov1Var = (ov1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = qybVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        qybVar.H.k.media = messageMedia;
        ov1Var.getSendMessagesHelper().s(qybVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        qjb qjbVar = (qjb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        v53 v53Var = (v53) obj;
        pjb pjbVar = new pjb(v53Var.b, rcf.l3(v53Var.a, v53Var.c));
        qjbVar.c.add(pjbVar);
        long j = v53Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = qjbVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        qjbVar.g(pjbVar);
    }

    @Override
    public final void b(String str, ArrayList arrayList) {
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
    public final boolean c(int i, View view) {
        String str;
        q6c q6cVar;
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
                ctb ctbVar = (ctb) g0Var.e.get(i);
                if (ctbVar.a < 100 || ctbVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = ue6.M0(2131747511, "OpenInEditor");
                String M02 = ue6.M0(2131745141, "ShareTheme");
                TLRPC.TL_theme tL_theme = ctbVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = ue6.M0(2131743785, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, ue6.M0(2131751443, "DeleteTheme")};
                tq5 tq5Var = new tq5(f0Var, ctbVar, g0Var, (byte) 1);
                hd hdVar = alertDialog$Builder.a;
                hdVar.Q = charSequenceArr;
                hdVar.R = new int[]{2131232124, 2131232371, 2131232211, 2131232116};
                hdVar.N = tq5Var;
                themeActivity.showDialog(hdVar);
                hdVar.l(hdVar.O0.size() - 1, etb.w0(null, etb.q7, false), etb.w0(null, etb.p7, false));
                return true;
            default:
                ps1 ps1Var = (ps1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((o5c) ((s5c) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (q6cVar = ps1Var.a.g2) == null || !q6cVar.l(tL_forumTopic, view, true)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void e(du7 du7Var) {
        e5c e5cVar = ((b5c) this.b).a;
        e5cVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        e5cVar.a0();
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
                ueb uebVar = (ueb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = uebVar.M;
                fl6 fl6Var = uebVar.b;
                neb nebVar = uebVar.y;
                HashMap hashMap = uebVar.d;
                ArrayList arrayList3 = uebVar.c;
                zeb zebVar = uebVar.a0;
                px0 px0Var = zebVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    jeb jebVar = (jeb) arrayList2.get(i);
                    int i6 = jebVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (jebVar.n && zebVar.v1) {
                            new feb(context, zebVar.a, zebVar.A1, zebVar.i1, new leb(uebVar, (byte) 0), zebVar.H0).show();
                            return;
                        }
                        byte b2 = jebVar.i;
                        if (b2 == 1) {
                            if (zebVar.D1 == 1 || zebVar.C0().isEmpty()) {
                                zebVar.C1 = 1;
                                zebVar.h1.E(1);
                            }
                            zebVar.D1 = 1;
                            uebVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (zebVar.D1 == 3 || (zebVar.n1.isEmpty() && zebVar.o1.isEmpty())) {
                                zebVar.C1 = 3;
                                zebVar.h1.E(1);
                            }
                            zebVar.D1 = 3;
                            uebVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (zebVar.D1 == 2) {
                                zebVar.C1 = 2;
                                zebVar.h1.E(1);
                            }
                            zebVar.D1 = 2;
                            uebVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (zebVar.D1 == 4) {
                                zebVar.C1 = 4;
                                zebVar.h1.E(1);
                            }
                            zebVar.D1 = 4;
                            uebVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                zebVar.D1 = jebVar.i;
                                nebVar.d.a();
                            } else {
                                TLRPC.Chat chat = jebVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = zeb.T1;
                                    if (zebVar.E0(chat) > 200) {
                                        try {
                                            uebVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zebVar.H0, uebVar.getContext());
                                        String M0 = ue6.M0(2131749140, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M0;
                                        hdVar.U = ue6.M0(2131749139, null);
                                        m00.u(null, 2131747545, alertDialog$Builder, null);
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
                                        uebVar.j(true);
                                    } else {
                                        TLRPC.Chat M02 = fg7.s1(zebVar.a).M0(Long.valueOf(j));
                                        TLRPC.ChatFull N0 = fg7.s1(zebVar.a).N0(j);
                                        if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && N0.participants.participants.size() >= N0.participants_count - 1) {
                                            uebVar.e(j, N0.participants);
                                        } else {
                                            hd hdVar2 = uebVar.H;
                                            if (hdVar2 != null) {
                                                hdVar2.dismiss();
                                                uebVar.H = null;
                                            }
                                            uebVar.I = j;
                                            hd hdVar3 = new hd(3, zebVar.H0, uebVar.getContext());
                                            uebVar.H = hdVar3;
                                            hdVar3.q(50L);
                                            vi7 a0 = vi7.a0(zebVar.a);
                                            a0.a.c(new r59(uebVar, M02, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(uebVar.J)) {
                                            nebVar.setText("");
                                            uebVar.J = null;
                                            uebVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = jebVar.g;
                                    if (user != null) {
                                        if (uebVar.a == 0) {
                                            zebVar.D1 = 0;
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
                                            if (!TextUtils.isEmpty(uebVar.J)) {
                                                nebVar.setText("");
                                                uebVar.J = null;
                                                uebVar.h(false);
                                            }
                                            fl6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        uebVar.j(true);
                                    }
                                }
                            }
                            uebVar.g(true);
                            uebVar.f(true);
                            nebVar.M = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof xpb) {
                            xpb xpbVar = (xpb) view;
                            xpbVar.setChecked(!xpbVar.d());
                            jebVar.k = xpbVar.d();
                            byte b3 = jebVar.c;
                            if (b3 == 0) {
                                boolean d = xpbVar.d();
                                zebVar.s1 = d;
                                if (zebVar.D1 == 4) {
                                    i7 = 1;
                                }
                                atb atbVar = zebVar.H0;
                                if (d) {
                                    p31 p31Var = new p31(px0Var, atbVar);
                                    if (i7 != 0) {
                                        i5 = 2131744310;
                                    } else {
                                        i5 = 2131744311;
                                    }
                                    h31 G = p31Var.G(2131624056, 4, ue6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                p31 p31Var2 = new p31(px0Var, atbVar);
                                if (i7 != 0) {
                                    i4 = 2131744324;
                                } else {
                                    i4 = 2131744325;
                                }
                                h31 G2 = p31Var2.G(2131624115, 4, ue6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = xpbVar.d();
                                zebVar.t1 = d2;
                                boolean z = zebVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                atb atbVar2 = zebVar.H0;
                                if (d2) {
                                    p31 p31Var3 = new p31(px0Var, atbVar2);
                                    if (z) {
                                        i3 = 2131744348;
                                    } else {
                                        i3 = 2131744312;
                                    }
                                    h31 G3 = p31Var3.G(2131624103, 4, ue6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    p31 p31Var4 = new p31(px0Var, atbVar2);
                                    if (z) {
                                        i2 = 2131744349;
                                    } else {
                                        i2 = 2131744326;
                                    }
                                    h31 G4 = p31Var4.G(2131624021, 4, ue6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                uebVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                zebVar.r1 = xpbVar.d();
                                uebVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = jebVar.q;
                        if (b4 == 0) {
                            efb efbVar = zebVar.S1;
                            if (efbVar != null) {
                                efbVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = zebVar.i1;
                            if (inputPeer != null) {
                                e = bh3.m(inputPeer);
                            } else {
                                e = dgc.h(zebVar.a).e();
                            }
                            int i9 = zeb.T1;
                            hx5 I = hx5.I(uebVar, zebVar.H0, view);
                            I.b(2131232054, ue6.M0(2131744429, null), new ova(uebVar, e, (byte) 5), false);
                            I.k();
                            hx5.e(I, fg7.s1(zebVar.a).O1().A(e, true), zebVar.q1, false, null, new zv9(uebVar, I, (byte) 14));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = uebVar.getContext();
                            int i10 = zeb.T1;
                            hd hdVar4 = new hd(3, zebVar.H0, context2);
                            hdVar4.q(500L);
                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                            getgroupcallstreamrtmpurl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = zebVar.i1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            getgroupcallstreamrtmpurl.peer = inputPeer2;
                            ConnectionsManager.getInstance(zebVar.a).sendRequest(getgroupcallstreamrtmpurl, new es8(uebVar, hdVar4, getgroupcallstreamrtmpurl, (byte) 23));
                            return;
                        } else if (b4 == 6) {
                            zebVar.w1 = false;
                            uebVar.h(true);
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
                thc thcVar = (thc) obj;
                hdc G5 = ((vec) obj2).g3.G(i);
                if (G5 != null) {
                    thcVar.f(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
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
                foa foaVar = (foa) obj2;
                e eVar = foaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((kr7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(180, Long.valueOf(foaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().b5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                y4c y4cVar = ((j4c) obj2).b;
                y4cVar.getNotificationCenter().n(y4cVar, 4);
                y4cVar.getNotificationCenter().k(4, new Object[0]);
                y4cVar.finishFragment();
                y4cVar.getNotificationCenter().k(180, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final Object j() {
        byte b = this.a;
        Object obj = this.c;
        la0 la0Var = (la0) this.b;
        switch (b) {
            case 20:
                Iterable iterable = (Iterable) obj;
                xw9 xw9Var = (xw9) la0Var.c;
                xw9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    xw9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(xw9.g(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((xw9) la0Var.i).e(((Integer) entry.getValue()).intValue(), ih6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        zd4.b("wear-auth: /token delivered to " + ((String) ((dn2) this.b).e));
        ((o51) this.c).setLoading(false);
        c2d.d = null;
        yx0 yx0Var = c2d.c;
        if (yx0Var != null) {
            yx0Var.dismiss();
            c2d.c = null;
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
                x6a x6aVar = (x6a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    x6aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    y88 y88Var = new y88(x6aVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = y88Var;
                    S.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 6:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = nv6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(dgc.t0).sendRequest(tL_stickers_deleteStickerSet, new ag2((byte) 9));
                return;
            case 9:
                ((ThemeActivity) obj2).y0((pdb) obj);
                return;
            case 12:
                f0 f0Var = (f0) obj2;
                dtb dtbVar = (dtb) obj;
                f0Var.getClass();
                fg7 s1 = fg7.s1(dtbVar.F);
                if (dtbVar == etb.J) {
                    z = true;
                } else {
                    z = false;
                }
                s1.I4(dtbVar, null, z, true);
                HashMap hashMap = etb.H;
                if (dtbVar.b == null) {
                    z2 = false;
                } else {
                    if (etb.I == dtbVar) {
                        etb.t(etb.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (dtbVar == etb.J) {
                        etb.J = (dtb) hashMap.get("Dark Blue");
                    }
                    dtbVar.s();
                    etb.G.remove(dtbVar);
                    hashMap.remove(dtbVar.a);
                    zsb zsbVar = dtbVar.j0;
                    if (zsbVar != null) {
                        zsbVar.a();
                    }
                    etb.F.remove(dtbVar);
                    new File(dtbVar.b).delete();
                    etb.w1(true, false);
                }
                if (z2) {
                    wn5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) wn5Var).W(true, true);
                }
                or7.e().k(269, new Object[0]);
                return;
            case 17:
                ((ucc) obj2).y0((byte[]) obj);
                return;
            case 22:
                vpc vpcVar = (vpc) obj2;
                ((boolean[]) obj)[0] = true;
                vpcVar.p0 = 17;
                Intent intent = new Intent(vpcVar.b, VoIPService.class);
                intent.putExtra("user_id", vpcVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", vpcVar.a);
                try {
                    vpcVar.b.startService(intent);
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
                myc mycVar = new myc();
                mycVar.r = !((Boolean) obj).booleanValue();
                ((syc) obj2).presentFragment(mycVar);
                return;
            case 25:
                ((olc) obj2).run();
                ((yx0) obj).dismiss();
                return;
            case 26:
                c cVar = (c) obj;
                x01 g = hdVar.g(i, true, true);
                g.d();
                pyc pycVar = new pyc((syc) obj2, g, (byte) 1);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.D0(new pa1((Object) cVar, (Object) new gy1(cVar, pycVar, (byte) 29), true, false, (byte) 3));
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
    public final void mo24run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        gl.d3(new saa((oca) this.b, message, message.id, (byte) 1));
    }

    private final void d(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override
    public final boolean mo23h(float f, float f2, int i, View view) {
        uhc uhcVar = (uhc) this.c;
        hdc G = ((vec) this.b).g3.G(i);
        if (G == null) {
            return false;
        }
        return uhcVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
