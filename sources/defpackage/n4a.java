package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.io.Serializable;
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
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
public final class n4a implements ud, ox6, QuickAckDelegate, vkc, qk7, ne9, sv2, oe9, mp8, y29, pe9, bpb, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public n4a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void O(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        t1c t1cVar = (t1c) this.b;
        hw1 hw1Var = (hw1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = t1cVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        t1cVar.H.k.media = messageMedia;
        hw1Var.getSendMessagesHelper().s(t1cVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        wmb wmbVar = (wmb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        w63 w63Var = (w63) obj;
        vmb vmbVar = new vmb(w63Var.b, wff.l3(w63Var.a, w63Var.c));
        wmbVar.c.add(vmbVar);
        long j = w63Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = wmbVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        wmbVar.g(vmbVar);
    }

    @Override
    public final void b(cx7 cx7Var) {
        f8c f8cVar = ((c8c) this.b).a;
        f8cVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        f8cVar.b0();
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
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
            case 8:
                zhb zhbVar = (zhb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = zhbVar.M;
                vn6 vn6Var = zhbVar.b;
                thb thbVar = zhbVar.y;
                HashMap hashMap = zhbVar.d;
                ArrayList arrayList3 = zhbVar.c;
                eib eibVar = zhbVar.a0;
                my0 my0Var = eibVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    phb phbVar = (phb) arrayList2.get(i);
                    int i6 = phbVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (phbVar.n && eibVar.v1) {
                            new lhb(context, eibVar.a, eibVar.A1, eibVar.i1, new rhb(zhbVar, (byte) 0), eibVar.H0).show();
                            return;
                        }
                        byte b2 = phbVar.i;
                        if (b2 == 1) {
                            if (eibVar.D1 == 1 || eibVar.C0().isEmpty()) {
                                eibVar.C1 = 1;
                                eibVar.h1.C(1);
                            }
                            eibVar.D1 = 1;
                            zhbVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (eibVar.D1 == 3 || (eibVar.n1.isEmpty() && eibVar.o1.isEmpty())) {
                                eibVar.C1 = 3;
                                eibVar.h1.C(1);
                            }
                            eibVar.D1 = 3;
                            zhbVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (eibVar.D1 == 2) {
                                eibVar.C1 = 2;
                                eibVar.h1.C(1);
                            }
                            eibVar.D1 = 2;
                            zhbVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (eibVar.D1 == 4) {
                                eibVar.C1 = 4;
                                eibVar.h1.C(1);
                            }
                            eibVar.D1 = 4;
                            zhbVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                eibVar.D1 = phbVar.i;
                                thbVar.d.a();
                            } else {
                                TLRPC.Chat chat = phbVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = eib.T1;
                                    if (eibVar.E0(chat) > 200) {
                                        try {
                                            zhbVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eibVar.H0, zhbVar.getContext());
                                        String M0 = jh6.M0(2131749124, null);
                                        ce ceVar = alertDialog$Builder.a;
                                        ceVar.S = M0;
                                        ceVar.U = jh6.M0(2131749123, null);
                                        j10.u(null, 2131747489, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                vn6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        zhbVar.j(true);
                                    } else {
                                        TLRPC.Chat M02 = li7.s1(eibVar.a).M0(Long.valueOf(j));
                                        TLRPC.ChatFull N0 = li7.s1(eibVar.a).N0(j);
                                        if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && N0.participants.participants.size() >= N0.participants_count - 1) {
                                            zhbVar.e(j, N0.participants);
                                        } else {
                                            ce ceVar2 = zhbVar.H;
                                            if (ceVar2 != null) {
                                                ceVar2.dismiss();
                                                zhbVar.H = null;
                                            }
                                            zhbVar.I = j;
                                            ce ceVar3 = new ce(3, eibVar.H0, zhbVar.getContext());
                                            zhbVar.H = ceVar3;
                                            ceVar3.r(50L);
                                            zk7 a0 = zk7.a0(eibVar.a);
                                            a0.a.b(new x89(zhbVar, M02, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(zhbVar.J)) {
                                            thbVar.setText("");
                                            zhbVar.J = null;
                                            zhbVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = phbVar.g;
                                    if (user != null) {
                                        if (zhbVar.a == 0) {
                                            eibVar.D1 = 0;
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
                                            vn6Var.k(j2, Boolean.FALSE);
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
                                            if (!TextUtils.isEmpty(zhbVar.J)) {
                                                thbVar.setText("");
                                                zhbVar.J = null;
                                                zhbVar.h(false);
                                            }
                                            vn6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        zhbVar.j(true);
                                    }
                                }
                            }
                            zhbVar.g(true);
                            zhbVar.f(true);
                            thbVar.M = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof btb) {
                            btb btbVar = (btb) view;
                            btbVar.setChecked(!btbVar.d());
                            phbVar.k = btbVar.d();
                            byte b3 = phbVar.c;
                            if (b3 == 0) {
                                boolean d = btbVar.d();
                                eibVar.s1 = d;
                                if (eibVar.D1 == 4) {
                                    i7 = 1;
                                }
                                ewb ewbVar = eibVar.H0;
                                if (d) {
                                    m41 m41Var = new m41(my0Var, ewbVar);
                                    if (i7 != 0) {
                                        i5 = 2131744242;
                                    } else {
                                        i5 = 2131744243;
                                    }
                                    e41 G = m41Var.G(2131624057, 4, jh6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                m41 m41Var2 = new m41(my0Var, ewbVar);
                                if (i7 != 0) {
                                    i4 = 2131744256;
                                } else {
                                    i4 = 2131744257;
                                }
                                e41 G2 = m41Var2.G(2131624116, 4, jh6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = btbVar.d();
                                eibVar.t1 = d2;
                                boolean z = eibVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                ewb ewbVar2 = eibVar.H0;
                                if (d2) {
                                    m41 m41Var3 = new m41(my0Var, ewbVar2);
                                    if (z) {
                                        i3 = 2131744280;
                                    } else {
                                        i3 = 2131744244;
                                    }
                                    e41 G3 = m41Var3.G(2131624104, 4, jh6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    m41 m41Var4 = new m41(my0Var, ewbVar2);
                                    if (z) {
                                        i2 = 2131744281;
                                    } else {
                                        i2 = 2131744258;
                                    }
                                    e41 G4 = m41Var4.G(2131624021, 4, jh6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                zhbVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                eibVar.r1 = btbVar.d();
                                zhbVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = phbVar.q;
                        if (b4 == 0) {
                            jib jibVar = eibVar.S1;
                            if (jibVar != null) {
                                jibVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = eibVar.i1;
                            if (inputPeer != null) {
                                e = fi3.m(inputPeer);
                            } else {
                                e = djc.h(eibVar.a).e();
                            }
                            int i9 = eib.T1;
                            uz5 I = uz5.I(zhbVar, eibVar.H0, view);
                            I.b(2131232056, jh6.M0(2131744361, null), new tya(zhbVar, e, (byte) 5), false);
                            I.k();
                            uz5.e(I, li7.s1(eibVar.a).O1().A(e, true), eibVar.q1, false, null, new yn9(zhbVar, I, (byte) 15));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = zhbVar.getContext();
                            int i10 = eib.T1;
                            ce ceVar4 = new ce(3, eibVar.H0, context2);
                            ceVar4.r(500L);
                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                            getgroupcallstreamrtmpurl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = eibVar.i1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            getgroupcallstreamrtmpurl.peer = inputPeer2;
                            ConnectionsManager.getInstance(eibVar.a).sendRequest(getgroupcallstreamrtmpurl, new fv8(zhbVar, ceVar4, getgroupcallstreamrtmpurl, (byte) 25));
                            return;
                        } else if (b4 == 6) {
                            eibVar.w1 = false;
                            zhbVar.h(true);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 11:
                ((ThemeActivity) obj2).A0((Context) obj, view, i, f);
                return;
            default:
                vkc vkcVar = (vkc) obj;
                ggc G5 = ((whc) obj2).h3.G(i);
                if (G5 != null) {
                    vkcVar.i(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        String str;
        r9c r9cVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                f0 f0Var = (f0) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (i < 0 || i >= g0Var.e.size()) {
                    return false;
                }
                hwb hwbVar = (hwb) g0Var.e.get(i);
                if (hwbVar.a < 100 || hwbVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = jh6.M0(2131747455, "OpenInEditor");
                String M02 = jh6.M0(2131745076, "ShareTheme");
                TLRPC.TL_theme tL_theme = hwbVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = jh6.M0(2131743717, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, jh6.M0(2131751445, "DeleteTheme")};
                gt5 gt5Var = new gt5(f0Var, hwbVar, g0Var, (byte) 1);
                ce ceVar = alertDialog$Builder.a;
                ceVar.Q = charSequenceArr;
                ceVar.R = new int[]{2131232126, 2131232373, 2131232213, 2131232118};
                ceVar.N = gt5Var;
                themeActivity.showDialog(ceVar);
                ceVar.m(ceVar.L0.size() - 1, jwb.x0(null, jwb.q7, false), jwb.x0(null, jwb.p7, false));
                return true;
            default:
                kt1 kt1Var = (kt1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((o8c) ((s8c) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (r9cVar = kt1Var.a.g2) == null || !r9cVar.l(tL_forumTopic, view, true)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                era eraVar = (era) obj2;
                e eVar = eraVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((nu7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(182, Long.valueOf(eraVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().c5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                z7c z7cVar = ((l7c) obj2).b;
                z7cVar.getNotificationCenter().n(z7cVar, 4);
                z7cVar.getNotificationCenter().k(4, new Object[0]);
                z7cVar.finishFragment();
                z7cVar.getNotificationCenter().k(182, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final void h(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((nx6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = ay3.c(((nx6) arrayList.get(i)).a);
                    if (ay3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        dqa dqaVar = ((era) this.b).e2;
        float floatValue = ((Float) number).floatValue();
        float floatValue2 = ((Float) serializable).floatValue();
        float floatValue3 = ((Float) serializable2).floatValue();
        ProfileActivity profileActivity = (ProfileActivity) ((fu8) dqaVar).b;
        RectF rectF = ProfileActivity.s7;
        profileActivity.X1((Canvas) obj, (hoa) this.c, (RectF) obj2, floatValue, floatValue2, floatValue3);
    }

    @Override
    public final Object j() {
        byte b = this.a;
        Object obj = this.c;
        jb0 jb0Var = (jb0) this.b;
        switch (b) {
            case 21:
                Iterable iterable = (Iterable) obj;
                rz9 rz9Var = (rz9) jb0Var.c;
                rz9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    rz9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(rz9.g(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((rz9) jb0Var.i).e(((Integer) entry.getValue()).intValue(), xj6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final boolean o0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        lf4.b("wear-auth: /token delivered to " + ((String) ((ao2) this.b).e));
        ((l61) this.c).setLoading(false);
        i5d.d = null;
        vy0 vy0Var = i5d.c;
        if (vy0Var != null) {
            vy0Var.dismiss();
            i5d.c = null;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        boolean z;
        boolean z2;
        iq5 iq5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hl3 hl3Var = (hl3) obj2;
                hl3Var.getClass();
                ceVar.dismiss();
                hl3Var.M0.getDownloadController().j((ArrayList) obj);
                hl3Var.Q(false);
                return;
            case 3:
                s9a s9aVar = (s9a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    s9aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    zb8 zb8Var = new zb8(s9aVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.Z = (byte) 0;
                    twoStepVerificationActivity.b0 = zb8Var;
                    S.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 7:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = rx6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(djc.t0).sendRequest(tL_stickers_deleteStickerSet, new vg2((byte) 9));
                return;
            case 10:
                ((ThemeActivity) obj2).z0((nqb) obj);
                return;
            case 13:
                f0 f0Var = (f0) obj2;
                iwb iwbVar = (iwb) obj;
                f0Var.getClass();
                li7 s1 = li7.s1(iwbVar.F);
                if (iwbVar == jwb.J) {
                    z = true;
                } else {
                    z = false;
                }
                s1.J4(iwbVar, null, z, true);
                HashMap hashMap = jwb.H;
                if (iwbVar.b == null) {
                    z2 = false;
                } else {
                    if (jwb.I == iwbVar) {
                        jwb.t(jwb.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (iwbVar == jwb.J) {
                        jwb.J = (iwb) hashMap.get("Dark Blue");
                    }
                    iwbVar.s();
                    jwb.G.remove(iwbVar);
                    hashMap.remove(iwbVar.a);
                    dwb dwbVar = iwbVar.j0;
                    if (dwbVar != null) {
                        dwbVar.a();
                    }
                    jwb.F.remove(iwbVar);
                    new File(iwbVar.b).delete();
                    jwb.y1(true, false);
                }
                if (z2) {
                    iq5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) iq5Var).V(true, true);
                }
                ru7.e().k(271, new Object[0]);
                return;
            case 18:
                ((tfc) obj2).t0((byte[]) obj);
                return;
            case 23:
                vsc vscVar = (vsc) obj2;
                ((boolean[]) obj)[0] = true;
                vscVar.p0 = 17;
                Intent intent = new Intent(vscVar.b, VoIPService.class);
                intent.putExtra("user_id", vscVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", vscVar.a);
                try {
                    vscVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    lf4.g(th, true);
                    return;
                }
            case 24:
                Activity activity = (Activity) obj2;
                Intent intent2 = new Intent(activity, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent2);
                return;
            case 25:
                ceVar.dismiss();
                n1d n1dVar = new n1d();
                n1dVar.r = !((Boolean) obj).booleanValue();
                ((t1d) obj2).presentFragment(n1dVar);
                return;
            case 26:
                ((xvc) obj2).run();
                ((vy0) obj).dismiss();
                return;
            case 27:
                c cVar = (c) obj;
                u11 h = ceVar.h(i, true, true);
                h.d();
                q1d q1dVar = new q1d((t1d) obj2, h, (byte) 1);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.D0(new mb1((Object) cVar, (Object) new t75(cVar, q1dVar, (byte) 0), true, false, (byte) 3));
                return;
            default:
                v11.r((Activity) obj2, Uri.parse((String) obj), true, false);
                return;
        }
    }

    @Override
    public final void run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        am.f3(new nda((ifa) this.b, message, message.id, (byte) 1));
    }

    @Override
    public final void e() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void n(float f) {
    }

    private final void k(View view, float f, float f2) {
    }

    private final void l(View view, float f, float f2) {
    }

    private final void m(View view, float f, float f2) {
    }

    @Override
    public final boolean mo14c(float f, float f2, int i, View view) {
        wkc wkcVar = (wkc) this.c;
        ggc G = ((whc) this.b).h3.G(i);
        if (G == null) {
            return false;
        }
        return wkcVar.h(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
