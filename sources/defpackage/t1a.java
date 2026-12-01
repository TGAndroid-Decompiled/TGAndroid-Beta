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
public final class t1a implements ed, lv6, QuickAckDelegate, ni7, ib9, ru2, jb9, km8, qz8, kb9, ulb, OnSuccessListener, f6d {
    public final byte a;
    public final Object b;
    public final Object c;

    public t1a(Object obj, Object obj2, byte b) {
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
        oyb oybVar = (oyb) this.b;
        ov1 ov1Var = (ov1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = oybVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        oybVar.H.k.media = messageMedia;
        ov1Var.getSendMessagesHelper().s(oybVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        pjb pjbVar = (pjb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        v53 v53Var = (v53) obj;
        ojb ojbVar = new ojb(v53Var.b, qcf.l3(v53Var.a, v53Var.c));
        pjbVar.c.add(ojbVar);
        long j = v53Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = pjbVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        pjbVar.g(ojbVar);
    }

    @Override
    public final boolean c(int i, View view) {
        String str;
        o6c o6cVar;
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
                atb atbVar = (atb) g0Var.e.get(i);
                if (atbVar.a < 100 || atbVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = ve6.M0(2131747516, "OpenInEditor");
                String M02 = ve6.M0(2131745146, "ShareTheme");
                TLRPC.TL_theme tL_theme = atbVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = ve6.M0(2131743790, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, ve6.M0(2131751443, "DeleteTheme")};
                uq5 uq5Var = new uq5(f0Var, atbVar, g0Var, (byte) 1);
                hd hdVar = alertDialog$Builder.a;
                hdVar.Q = charSequenceArr;
                hdVar.R = new int[]{2131232124, 2131232371, 2131232211, 2131232116};
                hdVar.N = uq5Var;
                themeActivity.showDialog(hdVar);
                hdVar.l(hdVar.O0.size() - 1, ctb.w0(null, ctb.q7, false), ctb.w0(null, ctb.p7, false));
                return true;
            default:
                ps1 ps1Var = (ps1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((m5c) ((q5c) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (o6cVar = ps1Var.a.g2) == null || !o6cVar.l(tL_forumTopic, view, true)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void e(cu7 cu7Var) {
        c5c c5cVar = ((z4c) this.b).a;
        c5cVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        c5cVar.Z();
    }

    @Override
    public final void f(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((kv6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = zw3.c(((kv6) arrayList.get(i)).a);
                    if (zw3.g(c) != null) {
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
                teb tebVar = (teb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = tebVar.M;
                gl6 gl6Var = tebVar.b;
                meb mebVar = tebVar.y;
                HashMap hashMap = tebVar.d;
                ArrayList arrayList3 = tebVar.c;
                yeb yebVar = tebVar.a0;
                px0 px0Var = yebVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    ieb iebVar = (ieb) arrayList2.get(i);
                    int i6 = iebVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (iebVar.n && yebVar.v1) {
                            new eeb(context, yebVar.a, yebVar.A1, yebVar.i1, new keb(tebVar, (byte) 0), yebVar.H0).show();
                            return;
                        }
                        byte b2 = iebVar.i;
                        if (b2 == 1) {
                            if (yebVar.D1 == 1 || yebVar.C0().isEmpty()) {
                                yebVar.C1 = 1;
                                yebVar.h1.E(1);
                            }
                            yebVar.D1 = 1;
                            tebVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (yebVar.D1 == 3 || (yebVar.n1.isEmpty() && yebVar.o1.isEmpty())) {
                                yebVar.C1 = 3;
                                yebVar.h1.E(1);
                            }
                            yebVar.D1 = 3;
                            tebVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (yebVar.D1 == 2) {
                                yebVar.C1 = 2;
                                yebVar.h1.E(1);
                            }
                            yebVar.D1 = 2;
                            tebVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (yebVar.D1 == 4) {
                                yebVar.C1 = 4;
                                yebVar.h1.E(1);
                            }
                            yebVar.D1 = 4;
                            tebVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                yebVar.D1 = iebVar.i;
                                mebVar.d.a();
                            } else {
                                TLRPC.Chat chat = iebVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = yeb.T1;
                                    if (yebVar.E0(chat) > 200) {
                                        try {
                                            tebVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yebVar.H0, tebVar.getContext());
                                        String M0 = ve6.M0(2131749140, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M0;
                                        hdVar.U = ve6.M0(2131749139, null);
                                        m00.u(null, 2131747550, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                gl6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        tebVar.j(true);
                                    } else {
                                        TLRPC.Chat M02 = fg7.s1(yebVar.a).M0(Long.valueOf(j));
                                        TLRPC.ChatFull N0 = fg7.s1(yebVar.a).N0(j);
                                        if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && N0.participants.participants.size() >= N0.participants_count - 1) {
                                            tebVar.e(j, N0.participants);
                                        } else {
                                            hd hdVar2 = tebVar.H;
                                            if (hdVar2 != null) {
                                                hdVar2.dismiss();
                                                tebVar.H = null;
                                            }
                                            tebVar.I = j;
                                            hd hdVar3 = new hd(3, yebVar.H0, tebVar.getContext());
                                            tebVar.H = hdVar3;
                                            hdVar3.q(50L);
                                            vi7 a0 = vi7.a0(yebVar.a);
                                            a0.a.c(new p59(tebVar, M02, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(tebVar.J)) {
                                            mebVar.setText("");
                                            tebVar.J = null;
                                            tebVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = iebVar.g;
                                    if (user != null) {
                                        if (tebVar.a == 0) {
                                            yebVar.D1 = 0;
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
                                            gl6Var.k(j2, Boolean.FALSE);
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
                                            if (!TextUtils.isEmpty(tebVar.J)) {
                                                mebVar.setText("");
                                                tebVar.J = null;
                                                tebVar.h(false);
                                            }
                                            gl6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        tebVar.j(true);
                                    }
                                }
                            }
                            tebVar.g(true);
                            tebVar.f(true);
                            mebVar.M = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof vpb) {
                            vpb vpbVar = (vpb) view;
                            vpbVar.setChecked(!vpbVar.d());
                            iebVar.k = vpbVar.d();
                            byte b3 = iebVar.c;
                            if (b3 == 0) {
                                boolean d = vpbVar.d();
                                yebVar.s1 = d;
                                if (yebVar.D1 == 4) {
                                    i7 = 1;
                                }
                                ysb ysbVar = yebVar.H0;
                                if (d) {
                                    p31 p31Var = new p31(px0Var, ysbVar);
                                    if (i7 != 0) {
                                        i5 = 2131744315;
                                    } else {
                                        i5 = 2131744316;
                                    }
                                    h31 G = p31Var.G(2131624056, 4, ve6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                p31 p31Var2 = new p31(px0Var, ysbVar);
                                if (i7 != 0) {
                                    i4 = 2131744329;
                                } else {
                                    i4 = 2131744330;
                                }
                                h31 G2 = p31Var2.G(2131624115, 4, ve6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = vpbVar.d();
                                yebVar.t1 = d2;
                                boolean z = yebVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                ysb ysbVar2 = yebVar.H0;
                                if (d2) {
                                    p31 p31Var3 = new p31(px0Var, ysbVar2);
                                    if (z) {
                                        i3 = 2131744353;
                                    } else {
                                        i3 = 2131744317;
                                    }
                                    h31 G3 = p31Var3.G(2131624103, 4, ve6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    p31 p31Var4 = new p31(px0Var, ysbVar2);
                                    if (z) {
                                        i2 = 2131744354;
                                    } else {
                                        i2 = 2131744331;
                                    }
                                    h31 G4 = p31Var4.G(2131624021, 4, ve6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                tebVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                yebVar.r1 = vpbVar.d();
                                tebVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = iebVar.q;
                        if (b4 == 0) {
                            dfb dfbVar = yebVar.S1;
                            if (dfbVar != null) {
                                dfbVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = yebVar.i1;
                            if (inputPeer != null) {
                                e = bh3.m(inputPeer);
                            } else {
                                e = bgc.h(yebVar.a).e();
                            }
                            int i9 = yeb.T1;
                            ix5 I = ix5.I(tebVar, yebVar.H0, view);
                            I.b(2131232054, ve6.M0(2131744434, null), new nva(tebVar, e, (byte) 5), false);
                            I.k();
                            ix5.e(I, fg7.s1(yebVar.a).O1().A(e, true), yebVar.q1, false, null, new yv9(tebVar, I, (byte) 14));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = tebVar.getContext();
                            int i10 = yeb.T1;
                            hd hdVar4 = new hd(3, yebVar.H0, context2);
                            hdVar4.q(500L);
                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                            getgroupcallstreamrtmpurl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = yebVar.i1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            getgroupcallstreamrtmpurl.peer = inputPeer2;
                            ConnectionsManager.getInstance(yebVar.a).sendRequest(getgroupcallstreamrtmpurl, new cs8(tebVar, hdVar4, getgroupcallstreamrtmpurl, (byte) 23));
                            return;
                        } else if (b4 == 6) {
                            yebVar.w1 = false;
                            tebVar.h(true);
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
                qhc qhcVar = (qhc) obj;
                fdc G5 = ((tec) obj2).g3.G(i);
                if (G5 != null) {
                    qhcVar.k(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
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
                eoa eoaVar = (eoa) obj2;
                e eVar = eoaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((jr7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(180, Long.valueOf(eoaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().b5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                w4c w4cVar = ((h4c) obj2).b;
                w4cVar.getNotificationCenter().n(w4cVar, 4);
                w4cVar.getNotificationCenter().k(4, new Object[0]);
                w4cVar.finishFragment();
                w4cVar.getNotificationCenter().k(180, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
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
                ww9 ww9Var = (ww9) la0Var.c;
                ww9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    ww9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(ww9.g(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((ww9) la0Var.i).e(((Integer) entry.getValue()).intValue(), jh6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        ae4.b("wear-auth: /token delivered to " + ((String) ((dn2) this.b).e));
        ((o51) this.c).setLoading(false);
        b2d.d = null;
        yx0 yx0Var = b2d.c;
        if (yx0Var != null) {
            yx0Var.dismiss();
            b2d.c = null;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        boolean z;
        boolean z2;
        xn5 xn5Var;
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
                w6a w6aVar = (w6a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    w6aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    x88 x88Var = new x88(w6aVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = x88Var;
                    S.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 6:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = ov6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(bgc.t0).sendRequest(tL_stickers_deleteStickerSet, new ag2((byte) 9));
                return;
            case 9:
                ((ThemeActivity) obj2).x0((sdb) obj);
                return;
            case 12:
                f0 f0Var = (f0) obj2;
                btb btbVar = (btb) obj;
                f0Var.getClass();
                fg7 s1 = fg7.s1(btbVar.F);
                if (btbVar == ctb.J) {
                    z = true;
                } else {
                    z = false;
                }
                s1.I4(btbVar, null, z, true);
                HashMap hashMap = ctb.H;
                if (btbVar.b == null) {
                    z2 = false;
                } else {
                    if (ctb.I == btbVar) {
                        ctb.t(ctb.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (btbVar == ctb.J) {
                        ctb.J = (btb) hashMap.get("Dark Blue");
                    }
                    btbVar.s();
                    ctb.G.remove(btbVar);
                    hashMap.remove(btbVar.a);
                    xsb xsbVar = btbVar.j0;
                    if (xsbVar != null) {
                        xsbVar.a();
                    }
                    ctb.F.remove(btbVar);
                    new File(btbVar.b).delete();
                    ctb.w1(true, false);
                }
                if (z2) {
                    xn5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) xn5Var).W(true, true);
                }
                nr7.e().k(269, new Object[0]);
                return;
            case 17:
                ((scc) obj2).x0((byte[]) obj);
                return;
            case 22:
                spc spcVar = (spc) obj2;
                ((boolean[]) obj)[0] = true;
                spcVar.p0 = 17;
                Intent intent = new Intent(spcVar.b, VoIPService.class);
                intent.putExtra("user_id", spcVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", spcVar.a);
                try {
                    spcVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    ae4.g(th, true);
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
                lyc lycVar = new lyc();
                lycVar.r = !((Boolean) obj).booleanValue();
                ((ryc) obj2).presentFragment(lycVar);
                return;
            case 25:
                ((roc) obj2).run();
                ((yx0) obj).dismiss();
                return;
            case 26:
                c cVar = (c) obj;
                x01 g = hdVar.g(i, true, true);
                g.d();
                oyc oycVar = new oyc((ryc) obj2, g, (byte) 1);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.D0(new pa1((Object) cVar, (Object) new gy1(cVar, oycVar, (byte) 29), true, false, (byte) 3));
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
    public final void l(float f) {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void mo24run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        gl.d3(new raa((nca) this.b, message, message.id, (byte) 1));
    }

    private final void b(View view, float f, float f2) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void j(View view, float f, float f2) {
    }

    @Override
    public final boolean mo23h(float f, float f2, int i, View view) {
        rhc rhcVar = (rhc) this.c;
        fdc G = ((tec) this.b).g3.G(i);
        if (G == null) {
            return false;
        }
        return rhcVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
