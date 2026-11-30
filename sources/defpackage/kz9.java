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
public final class kz9 implements ed, lt6, QuickAckDelegate, jg7, a99, xt2, b99, xj8, ex8, c99, ijb, OnSuccessListener, j3d {
    public final byte a;
    public final Object b;
    public final Object c;

    public kz9(Object obj, Object obj2, byte b) {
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
                sla slaVar = (sla) obj2;
                e eVar = slaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((ap7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(181, Long.valueOf(slaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().b5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                k2c k2cVar = ((u1c) obj2).b;
                k2cVar.getNotificationCenter().n(k2cVar, 4);
                k2cVar.getNotificationCenter().k(4, new Object[0]);
                k2cVar.finishFragment();
                k2cVar.getNotificationCenter().k(181, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final boolean C(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        bwb bwbVar = (bwb) this.b;
        cv1 cv1Var = (cv1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = bwbVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        bwbVar.H.k.media = messageMedia;
        cv1Var.getSendMessagesHelper().s(bwbVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        dhb dhbVar = (dhb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        y43 y43Var = (y43) obj;
        chb chbVar = new chb(y43Var.b, w9f.l3(y43Var.a, y43Var.c));
        dhbVar.c.add(chbVar);
        long j = y43Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = dhbVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        dhbVar.g(chbVar);
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((kt6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = yv3.c(((kt6) arrayList.get(i)).a);
                    if (yv3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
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
                jcb jcbVar = (jcb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = jcbVar.M;
                ej6 ej6Var = jcbVar.b;
                dcb dcbVar = jcbVar.y;
                HashMap hashMap = jcbVar.d;
                ArrayList arrayList3 = jcbVar.c;
                ocb ocbVar = jcbVar.a0;
                ex0 ex0Var = ocbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    zbb zbbVar = (zbb) arrayList2.get(i);
                    int i6 = zbbVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (zbbVar.n && ocbVar.z1) {
                            new vbb(context, ocbVar.a, ocbVar.E1, ocbVar.m1, new bcb(jcbVar, (byte) 0), ocbVar.J0).show();
                            return;
                        }
                        byte b2 = zbbVar.i;
                        if (b2 == 1) {
                            if (ocbVar.H1 == 1 || ocbVar.I0().isEmpty()) {
                                ocbVar.G1 = 1;
                                ocbVar.l1.F(1);
                            }
                            ocbVar.H1 = 1;
                            jcbVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (ocbVar.H1 == 3 || (ocbVar.r1.isEmpty() && ocbVar.s1.isEmpty())) {
                                ocbVar.G1 = 3;
                                ocbVar.l1.F(1);
                            }
                            ocbVar.H1 = 3;
                            jcbVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (ocbVar.H1 == 2) {
                                ocbVar.G1 = 2;
                                ocbVar.l1.F(1);
                            }
                            ocbVar.H1 = 2;
                            jcbVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (ocbVar.H1 == 4) {
                                ocbVar.G1 = 4;
                                ocbVar.l1.F(1);
                            }
                            ocbVar.H1 = 4;
                            jcbVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                ocbVar.H1 = zbbVar.i;
                                dcbVar.d.a();
                            } else {
                                TLRPC.Chat chat = zbbVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = ocb.X1;
                                    if (ocbVar.K0(chat) > 200) {
                                        try {
                                            jcbVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ocbVar.J0, jcbVar.getContext());
                                        String M0 = sc6.M0(2131749140, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M0;
                                        hdVar.U = sc6.M0(2131749139, null);
                                        b00.u(null, 2131747550, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                ej6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        jcbVar.j(true);
                                    } else {
                                        TLRPC.Chat M02 = ce7.s1(ocbVar.a).M0(Long.valueOf(j));
                                        TLRPC.ChatFull N0 = ce7.s1(ocbVar.a).N0(j);
                                        if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && N0.participants.participants.size() >= N0.participants_count - 1) {
                                            jcbVar.e(j, N0.participants);
                                        } else {
                                            hd hdVar2 = jcbVar.H;
                                            if (hdVar2 != null) {
                                                hdVar2.dismiss();
                                                jcbVar.H = null;
                                            }
                                            jcbVar.I = j;
                                            hd hdVar3 = new hd(3, ocbVar.J0, jcbVar.getContext());
                                            jcbVar.H = hdVar3;
                                            hdVar3.q(50L);
                                            rg7 a0 = rg7.a0(ocbVar.a);
                                            a0.a.c(new h39(jcbVar, M02, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(jcbVar.J)) {
                                            dcbVar.setText("");
                                            jcbVar.J = null;
                                            jcbVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = zbbVar.g;
                                    if (user != null) {
                                        if (jcbVar.a == 0) {
                                            ocbVar.H1 = 0;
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
                                            ej6Var.k(j2, Boolean.FALSE);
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
                                            if (!TextUtils.isEmpty(jcbVar.J)) {
                                                dcbVar.setText("");
                                                jcbVar.J = null;
                                                jcbVar.h(false);
                                            }
                                            ej6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        jcbVar.j(true);
                                    }
                                }
                            }
                            jcbVar.g(true);
                            jcbVar.f(true);
                            dcbVar.M = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof hnb) {
                            hnb hnbVar = (hnb) view;
                            hnbVar.setChecked(!hnbVar.d());
                            zbbVar.k = hnbVar.d();
                            byte b3 = zbbVar.c;
                            if (b3 == 0) {
                                boolean d = hnbVar.d();
                                ocbVar.w1 = d;
                                if (ocbVar.H1 == 4) {
                                    i7 = 1;
                                }
                                kqb kqbVar = ocbVar.J0;
                                if (d) {
                                    e31 e31Var = new e31(ex0Var, kqbVar);
                                    if (i7 != 0) {
                                        i5 = 2131744315;
                                    } else {
                                        i5 = 2131744316;
                                    }
                                    w21 G = e31Var.G(2131624056, 4, sc6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                e31 e31Var2 = new e31(ex0Var, kqbVar);
                                if (i7 != 0) {
                                    i4 = 2131744329;
                                } else {
                                    i4 = 2131744330;
                                }
                                w21 G2 = e31Var2.G(2131624115, 4, sc6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = hnbVar.d();
                                ocbVar.x1 = d2;
                                boolean z = ocbVar.m1 instanceof TLRPC.TL_inputPeerChannel;
                                kqb kqbVar2 = ocbVar.J0;
                                if (d2) {
                                    e31 e31Var3 = new e31(ex0Var, kqbVar2);
                                    if (z) {
                                        i3 = 2131744353;
                                    } else {
                                        i3 = 2131744317;
                                    }
                                    w21 G3 = e31Var3.G(2131624103, 4, sc6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    e31 e31Var4 = new e31(ex0Var, kqbVar2);
                                    if (z) {
                                        i2 = 2131744354;
                                    } else {
                                        i2 = 2131744331;
                                    }
                                    w21 G4 = e31Var4.G(2131624021, 4, sc6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                jcbVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                ocbVar.v1 = hnbVar.d();
                                jcbVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = zbbVar.q;
                        if (b4 == 0) {
                            tcb tcbVar = ocbVar.W1;
                            if (tcbVar != null) {
                                tcbVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = ocbVar.m1;
                            if (inputPeer != null) {
                                e = fg3.m(inputPeer);
                            } else {
                                e = pdc.h(ocbVar.a).e();
                            }
                            int i9 = ocb.X1;
                            gv5 I = gv5.I(jcbVar, ocbVar.J0, view);
                            I.b(2131232054, sc6.M0(2131744434, null), new bta(jcbVar, e, (byte) 5), false);
                            I.k();
                            gv5.e(I, ce7.s1(ocbVar.a).O1().A(e, true), ocbVar.u1, false, null, new tw9(jcbVar, I, (byte) 13));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = jcbVar.getContext();
                            int i10 = ocb.X1;
                            hd hdVar4 = new hd(3, ocbVar.J0, context2);
                            hdVar4.q(500L);
                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                            getgroupcallstreamrtmpurl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = ocbVar.m1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            getgroupcallstreamrtmpurl.peer = inputPeer2;
                            ConnectionsManager.getInstance(ocbVar.a).sendRequest(getgroupcallstreamrtmpurl, new qp8(jcbVar, hdVar4, getgroupcallstreamrtmpurl, (byte) 23));
                            return;
                        } else if (b4 == 6) {
                            ocbVar.A1 = false;
                            jcbVar.h(true);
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
                efc efcVar = (efc) obj;
                tac G5 = ((hcc) obj2).g3.G(i);
                if (G5 != null) {
                    efcVar.i(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean e(int i, View view) {
        String str;
        c4c c4cVar;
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
                nqb nqbVar = (nqb) g0Var.e.get(i);
                if (nqbVar.a < 100 || nqbVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = sc6.M0(2131747516, "OpenInEditor");
                String M02 = sc6.M0(2131745146, "ShareTheme");
                TLRPC.TL_theme tL_theme = nqbVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = sc6.M0(2131743790, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, sc6.M0(2131751443, "DeleteTheme")};
                to5 to5Var = new to5(f0Var, nqbVar, g0Var, (byte) 1);
                hd hdVar = alertDialog$Builder.a;
                hdVar.Q = charSequenceArr;
                hdVar.R = new int[]{2131232124, 2131232371, 2131232211, 2131232116};
                hdVar.N = to5Var;
                themeActivity.showDialog(hdVar);
                hdVar.l(hdVar.O0.size() - 1, pqb.w0(null, pqb.q7, false), pqb.w0(null, pqb.p7, false));
                return true;
            default:
                es1 es1Var = (es1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((a3c) ((e3c) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (c4cVar = es1Var.a.g2) == null || !c4cVar.l(tL_forumTopic, view, true)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void i(qr7 qr7Var) {
        q2c q2cVar = ((n2c) this.b).a;
        q2cVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        q2cVar.Y();
    }

    @Override
    public final Object j() {
        byte b = this.a;
        Object obj = this.c;
        ba0 ba0Var = (ba0) this.b;
        switch (b) {
            case 20:
                Iterable iterable = (Iterable) obj;
                mu9 mu9Var = (mu9) ba0Var.c;
                mu9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    mu9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(mu9.g(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((mu9) ba0Var.i).e(((Integer) entry.getValue()).intValue(), gf6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        yc4.b("wear-auth: /token delivered to " + ((String) ((jm2) this.b).e));
        ((d51) this.c).setLoading(false);
        izc.d = null;
        nx0 nx0Var = izc.c;
        if (nx0Var != null) {
            nx0Var.dismiss();
            izc.c = null;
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
    public final void u(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void w(hd hdVar, int i) {
        boolean z;
        boolean z2;
        vl5 vl5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                kj3 kj3Var = (kj3) obj2;
                kj3Var.getClass();
                hdVar.dismiss();
                kj3Var.M0.getDownloadController().j((ArrayList) obj);
                kj3Var.S(false);
                return;
            case 3:
                m4a m4aVar = (m4a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    m4aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    n68 n68Var = new n68(m4aVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = n68Var;
                    S.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 6:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = ot6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(pdc.t0).sendRequest(tL_stickers_deleteStickerSet, new gf2((byte) 9));
                return;
            case 9:
                ((ThemeActivity) obj2).x0((pbb) obj);
                return;
            case 12:
                f0 f0Var = (f0) obj2;
                oqb oqbVar = (oqb) obj;
                f0Var.getClass();
                ce7 s1 = ce7.s1(oqbVar.F);
                if (oqbVar == pqb.J) {
                    z = true;
                } else {
                    z = false;
                }
                s1.I4(oqbVar, null, z, true);
                HashMap hashMap = pqb.H;
                if (oqbVar.b == null) {
                    z2 = false;
                } else {
                    if (pqb.I == oqbVar) {
                        pqb.t(pqb.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (oqbVar == pqb.J) {
                        pqb.J = (oqb) hashMap.get("Dark Blue");
                    }
                    oqbVar.s();
                    pqb.G.remove(oqbVar);
                    hashMap.remove(oqbVar.a);
                    jqb jqbVar = oqbVar.j0;
                    if (jqbVar != null) {
                        jqbVar.a();
                    }
                    pqb.F.remove(oqbVar);
                    new File(oqbVar.b).delete();
                    pqb.w1(true, false);
                }
                if (z2) {
                    vl5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) vl5Var).W(true, true);
                }
                ep7.e().k(269, new Object[0]);
                return;
            case 17:
                ((gac) obj2).x0((byte[]) obj);
                return;
            case 22:
                enc encVar = (enc) obj2;
                ((boolean[]) obj)[0] = true;
                encVar.p0 = 17;
                Intent intent = new Intent(encVar.b, VoIPService.class);
                intent.putExtra("user_id", encVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", encVar.a);
                try {
                    encVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    yc4.g(th, true);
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
                wvc wvcVar = new wvc();
                wvcVar.r = !((Boolean) obj).booleanValue();
                ((cwc) obj2).presentFragment(wvcVar);
                return;
            case 25:
                ((fmc) obj2).run();
                ((nx0) obj).dismiss();
                return;
            case 26:
                c cVar = (c) obj;
                m01 g = hdVar.g(i, true, true);
                g.d();
                zvc zvcVar = new zvc((cwc) obj2, g, (byte) 1);
                c.P("disableBackupWithoutUpdatingPhrase");
                cVar.A0(new da1((Object) cVar, (Object) new ux1(cVar, zvcVar, (byte) 29), true, false, (byte) 3));
                return;
            default:
                n01.r((Activity) obj2, Uri.parse((String) obj), true, false);
                return;
        }
    }

    @Override
    public final void f() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void mo14run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        gl.d3(new h8a((eaa) this.b, message, message.id, (byte) 1));
    }

    private final void b(View view, float f, float f2) {
    }

    private final void g(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override
    public final boolean mo8d(float f, float f2, int i, View view) {
        ffc ffcVar = (ffc) this.c;
        tac G = ((hcc) this.b).g3.G(i);
        if (G == null) {
            return false;
        }
        return ffcVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
