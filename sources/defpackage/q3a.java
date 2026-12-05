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
public final class q3a implements nd, pw6, QuickAckDelegate, rj7, id9, kv2, jd9, io8, q19, kd9, bob, OnSuccessListener, v8d {
    public final byte a;
    public final Object b;
    public final Object c;

    public q3a(Object obj, Object obj2, byte b) {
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
        y0c y0cVar = (y0c) this.b;
        bw1 bw1Var = (bw1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = y0cVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        y0cVar.H.k.media = messageMedia;
        bw1Var.getSendMessagesHelper().s(y0cVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        wlb wlbVar = (wlb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        o63 o63Var = (o63) obj;
        vlb vlbVar = new vlb(o63Var.b, fff.l3(o63Var.a, o63Var.c));
        wlbVar.c.add(vlbVar);
        long j = o63Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = wlbVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        wlbVar.g(vlbVar);
    }

    @Override
    public final void b(dw7 dw7Var) {
        l7c l7cVar = ((i7c) this.b).a;
        l7cVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        l7cVar.a0();
    }

    @Override
    public final boolean c(int i, View view) {
        String str;
        x8c x8cVar;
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
                jvb jvbVar = (jvb) g0Var.e.get(i);
                if (jvbVar.a < 100 || jvbVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = ag6.M0(2131747471, "OpenInEditor");
                String M02 = ag6.M0(2131745098, "ShareTheme");
                TLRPC.TL_theme tL_theme = jvbVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = ag6.M0(2131743739, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, ag6.M0(2131751443, "DeleteTheme")};
                wr5 wr5Var = new wr5(f0Var, jvbVar, g0Var, (byte) 1);
                qd qdVar = alertDialog$Builder.a;
                qdVar.Q = charSequenceArr;
                qdVar.R = new int[]{2131232124, 2131232371, 2131232211, 2131232116};
                qdVar.N = wr5Var;
                themeActivity.showDialog(qdVar);
                qdVar.l(qdVar.O0.size() - 1, lvb.w0(null, lvb.q7, false), lvb.w0(null, lvb.p7, false));
                return true;
            default:
                ct1 ct1Var = (ct1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((v7c) ((z7c) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (x8cVar = ct1Var.a.g2) == null || !x8cVar.l(tL_forumTopic, view, true)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void e(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((ow6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = ux3.c(((ow6) arrayList.get(i)).a);
                    if (ux3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final boolean e0(View view) {
        byte b = this.a;
        return false;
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
            case 7:
                ahb ahbVar = (ahb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = ahbVar.M;
                lm6 lm6Var = ahbVar.b;
                ugb ugbVar = ahbVar.y;
                HashMap hashMap = ahbVar.d;
                ArrayList arrayList3 = ahbVar.c;
                fhb fhbVar = ahbVar.a0;
                cy0 cy0Var = fhbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    qgb qgbVar = (qgb) arrayList2.get(i);
                    int i6 = qgbVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (qgbVar.n && fhbVar.v1) {
                            new mgb(context, fhbVar.a, fhbVar.A1, fhbVar.i1, new sgb(ahbVar, (byte) 0), fhbVar.H0).show();
                            return;
                        }
                        byte b2 = qgbVar.i;
                        if (b2 == 1) {
                            if (fhbVar.D1 == 1 || fhbVar.C0().isEmpty()) {
                                fhbVar.C1 = 1;
                                fhbVar.h1.D(1);
                            }
                            fhbVar.D1 = 1;
                            ahbVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (fhbVar.D1 == 3 || (fhbVar.n1.isEmpty() && fhbVar.o1.isEmpty())) {
                                fhbVar.C1 = 3;
                                fhbVar.h1.D(1);
                            }
                            fhbVar.D1 = 3;
                            ahbVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (fhbVar.D1 == 2) {
                                fhbVar.C1 = 2;
                                fhbVar.h1.D(1);
                            }
                            fhbVar.D1 = 2;
                            ahbVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (fhbVar.D1 == 4) {
                                fhbVar.C1 = 4;
                                fhbVar.h1.D(1);
                            }
                            fhbVar.D1 = 4;
                            ahbVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                fhbVar.D1 = qgbVar.i;
                                ugbVar.d.a();
                            } else {
                                TLRPC.Chat chat = qgbVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = fhb.T1;
                                    if (fhbVar.E0(chat) > 200) {
                                        try {
                                            ahbVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fhbVar.H0, ahbVar.getContext());
                                        String M0 = ag6.M0(2131749140, null);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.S = M0;
                                        qdVar.U = ag6.M0(2131749139, null);
                                        a10.u(null, 2131747505, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                lm6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        ahbVar.j(true);
                                    } else {
                                        TLRPC.Chat M02 = kh7.s1(fhbVar.a).M0(Long.valueOf(j));
                                        TLRPC.ChatFull N0 = kh7.s1(fhbVar.a).N0(j);
                                        if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && N0.participants.participants.size() >= N0.participants_count - 1) {
                                            ahbVar.e(j, N0.participants);
                                        } else {
                                            qd qdVar2 = ahbVar.H;
                                            if (qdVar2 != null) {
                                                qdVar2.dismiss();
                                                ahbVar.H = null;
                                            }
                                            ahbVar.I = j;
                                            qd qdVar3 = new qd(3, fhbVar.H0, ahbVar.getContext());
                                            ahbVar.H = qdVar3;
                                            qdVar3.q(50L);
                                            ak7 a0 = ak7.a0(fhbVar.a);
                                            a0.a.b(new s79(ahbVar, M02, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(ahbVar.J)) {
                                            ugbVar.setText("");
                                            ahbVar.J = null;
                                            ahbVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = qgbVar.g;
                                    if (user != null) {
                                        if (ahbVar.a == 0) {
                                            fhbVar.D1 = 0;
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
                                            lm6Var.k(j2, Boolean.FALSE);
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
                                            if (!TextUtils.isEmpty(ahbVar.J)) {
                                                ugbVar.setText("");
                                                ahbVar.J = null;
                                                ahbVar.h(false);
                                            }
                                            lm6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        ahbVar.j(true);
                                    }
                                }
                            }
                            ahbVar.g(true);
                            ahbVar.f(true);
                            ugbVar.M = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof dsb) {
                            dsb dsbVar = (dsb) view;
                            dsbVar.setChecked(!dsbVar.d());
                            qgbVar.k = dsbVar.d();
                            byte b3 = qgbVar.c;
                            if (b3 == 0) {
                                boolean d = dsbVar.d();
                                fhbVar.s1 = d;
                                if (fhbVar.D1 == 4) {
                                    i7 = 1;
                                }
                                hvb hvbVar = fhbVar.H0;
                                if (d) {
                                    c41 c41Var = new c41(cy0Var, hvbVar);
                                    if (i7 != 0) {
                                        i5 = 2131744264;
                                    } else {
                                        i5 = 2131744265;
                                    }
                                    u31 G = c41Var.G(2131624056, 4, ag6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                c41 c41Var2 = new c41(cy0Var, hvbVar);
                                if (i7 != 0) {
                                    i4 = 2131744278;
                                } else {
                                    i4 = 2131744279;
                                }
                                u31 G2 = c41Var2.G(2131624115, 4, ag6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = dsbVar.d();
                                fhbVar.t1 = d2;
                                boolean z = fhbVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                hvb hvbVar2 = fhbVar.H0;
                                if (d2) {
                                    c41 c41Var3 = new c41(cy0Var, hvbVar2);
                                    if (z) {
                                        i3 = 2131744302;
                                    } else {
                                        i3 = 2131744266;
                                    }
                                    u31 G3 = c41Var3.G(2131624103, 4, ag6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    c41 c41Var4 = new c41(cy0Var, hvbVar2);
                                    if (z) {
                                        i2 = 2131744303;
                                    } else {
                                        i2 = 2131744280;
                                    }
                                    u31 G4 = c41Var4.G(2131624021, 4, ag6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                ahbVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                fhbVar.r1 = dsbVar.d();
                                ahbVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = qgbVar.q;
                        if (b4 == 0) {
                            khb khbVar = fhbVar.S1;
                            if (khbVar != null) {
                                khbVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = fhbVar.i1;
                            if (inputPeer != null) {
                                e = uh3.m(inputPeer);
                            } else {
                                e = nic.h(fhbVar.a).e();
                            }
                            int i9 = fhb.T1;
                            ny5 I = ny5.I(ahbVar, fhbVar.H0, view);
                            I.b(2131232054, ag6.M0(2131744383, null), new uxa(ahbVar, e, (byte) 5), false);
                            I.k();
                            ny5.e(I, kh7.s1(fhbVar.a).O1().A(e, true), fhbVar.q1, false, null, new xx9(ahbVar, I, (byte) 14));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = ahbVar.getContext();
                            int i10 = fhb.T1;
                            qd qdVar4 = new qd(3, fhbVar.H0, context2);
                            qdVar4.q(500L);
                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                            getgroupcallstreamrtmpurl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = fhbVar.i1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            getgroupcallstreamrtmpurl.peer = inputPeer2;
                            ConnectionsManager.getInstance(fhbVar.a).sendRequest(getgroupcallstreamrtmpurl, new du8(ahbVar, qdVar4, getgroupcallstreamrtmpurl, (byte) 24));
                            return;
                        } else if (b4 == 6) {
                            fhbVar.w1 = false;
                            ahbVar.h(true);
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
                dkc dkcVar = (dkc) obj;
                rfc G5 = ((fhc) obj2).g3.G(i);
                if (G5 != null) {
                    dkcVar.j(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    return;
                }
                return;
        }
    }

    @Override
    public final void g(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                bqa bqaVar = (bqa) obj2;
                e eVar = bqaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((nt7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(182, Long.valueOf(bqaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().c5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                f7c f7cVar = ((q6c) obj2).b;
                f7cVar.getNotificationCenter().n(f7cVar, 4);
                f7cVar.getNotificationCenter().k(4, new Object[0]);
                f7cVar.finishFragment();
                f7cVar.getNotificationCenter().k(182, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final Object i() {
        byte b = this.a;
        Object obj = this.c;
        za0 za0Var = (za0) this.b;
        switch (b) {
            case 20:
                Iterable iterable = (Iterable) obj;
                uy9 uy9Var = (uy9) za0Var.c;
                uy9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    uy9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(uy9.g(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((uy9) za0Var.i).e(((Integer) entry.getValue()).intValue(), oi6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        boolean z;
        boolean z2;
        zo5 zo5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yk3 yk3Var = (yk3) obj2;
                yk3Var.getClass();
                qdVar.dismiss();
                yk3Var.M0.getDownloadController().j((ArrayList) obj);
                yk3Var.Q(false);
                return;
            case 3:
                u8a u8aVar = (u8a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    u8aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    wa8 wa8Var = new wa8(u8aVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = wa8Var;
                    S.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 6:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = sw6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(nic.t0).sendRequest(tL_stickers_deleteStickerSet, new ng2((byte) 9));
                return;
            case 9:
                ((ThemeActivity) obj2).y0((xdb) obj);
                return;
            case 12:
                f0 f0Var = (f0) obj2;
                kvb kvbVar = (kvb) obj;
                f0Var.getClass();
                kh7 s1 = kh7.s1(kvbVar.F);
                if (kvbVar == lvb.J) {
                    z = true;
                } else {
                    z = false;
                }
                s1.J4(kvbVar, null, z, true);
                HashMap hashMap = lvb.H;
                if (kvbVar.b == null) {
                    z2 = false;
                } else {
                    if (lvb.I == kvbVar) {
                        lvb.t(lvb.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (kvbVar == lvb.J) {
                        lvb.J = (kvb) hashMap.get("Dark Blue");
                    }
                    kvbVar.s();
                    lvb.G.remove(kvbVar);
                    hashMap.remove(kvbVar.a);
                    gvb gvbVar = kvbVar.j0;
                    if (gvbVar != null) {
                        gvbVar.a();
                    }
                    lvb.F.remove(kvbVar);
                    new File(kvbVar.b).delete();
                    lvb.w1(true, false);
                }
                if (z2) {
                    zo5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) zo5Var).W(true, true);
                }
                rt7.e().k(271, new Object[0]);
                return;
            case 17:
                ((efc) obj2).y0((byte[]) obj);
                return;
            case 22:
                esc escVar = (esc) obj2;
                ((boolean[]) obj)[0] = true;
                escVar.p0 = 17;
                Intent intent = new Intent(escVar.b, VoIPService.class);
                intent.putExtra("user_id", escVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", escVar.a);
                try {
                    escVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    ef4.g(th, true);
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
                qdVar.dismiss();
                w0d w0dVar = new w0d();
                w0dVar.r = !((Boolean) obj).booleanValue();
                ((c1d) obj2).presentFragment(w0dVar);
                return;
            case 25:
                ((ixc) obj2).run();
                ((ly0) obj).dismiss();
                return;
            case 26:
                c cVar = (c) obj;
                k11 g = qdVar.g(i, true, true);
                g.d();
                z0d z0dVar = new z0d((c1d) obj2, g, (byte) 1);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.D0(new cb1((Object) cVar, (Object) new ty1(cVar, z0dVar, (byte) 29), true, false, (byte) 3));
                return;
            default:
                l11.r((Activity) obj2, Uri.parse((String) obj), true, false);
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        ef4.b("wear-auth: /token delivered to " + ((String) ((rn2) this.b).e));
        ((b61) this.c).setLoading(false);
        q4d.d = null;
        ly0 ly0Var = q4d.c;
        if (ly0Var != null) {
            ly0Var.dismiss();
            q4d.c = null;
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
    public final void d() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void l(float f) {
    }

    @Override
    public final void mo23run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        pl.e3(new pca((kea) this.b, message, message.id, (byte) 1));
    }

    private final void h(View view, float f, float f2) {
    }

    private final void j(View view, float f, float f2) {
    }

    private final void m(View view, float f, float f2) {
    }

    @Override
    public final boolean mo11f(float f, float f2, int i, View view) {
        ekc ekcVar = (ekc) this.c;
        rfc G = ((fhc) this.b).g3.G(i);
        if (G == null) {
            return false;
        }
        return ekcVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
