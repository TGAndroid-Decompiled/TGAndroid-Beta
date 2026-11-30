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
public final class r0a implements fd, nu6, QuickAckDelegate, mh7, ga9, xt2, ha9, gl8, ny8, ia9, pkb, OnSuccessListener, b5d {
    public final byte a;
    public final Object b;
    public final Object c;

    public r0a(Object obj, Object obj2, byte b) {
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
                yma ymaVar = (yma) obj2;
                e eVar = ymaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((hq7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(180, Long.valueOf(ymaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().b5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                r3c r3cVar = ((b3c) obj2).b;
                r3cVar.getNotificationCenter().n(r3cVar, 4);
                r3cVar.getNotificationCenter().k(4, new Object[0]);
                r3cVar.finishFragment();
                r3cVar.getNotificationCenter().k(180, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        ixb ixbVar = (ixb) this.b;
        cv1 cv1Var = (cv1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = ixbVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        ixbVar.H.k.media = messageMedia;
        cv1Var.getSendMessagesHelper().s(ixbVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        kib kibVar = (kib) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        a53 a53Var = (a53) obj;
        jib jibVar = new jib(a53Var.b, obf.l3(a53Var.a, a53Var.c));
        kibVar.c.add(jibVar);
        long j = a53Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = kibVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        kibVar.g(jibVar);
    }

    @Override
    public final void b(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((mu6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = bw3.c(((mu6) arrayList.get(i)).a);
                    if (bw3.g(c) != null) {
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
        j5c j5cVar;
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
                vrb vrbVar = (vrb) g0Var.e.get(i);
                if (vrbVar.a < 100 || vrbVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = xd6.M0(2131747516, "OpenInEditor");
                String M02 = xd6.M0(2131745146, "ShareTheme");
                TLRPC.TL_theme tL_theme = vrbVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = xd6.M0(2131743790, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, xd6.M0(2131751443, "DeleteTheme")};
                xp5 xp5Var = new xp5(f0Var, vrbVar, g0Var, (byte) 1);
                id idVar = alertDialog$Builder.a;
                idVar.Q = charSequenceArr;
                idVar.R = new int[]{2131232124, 2131232371, 2131232211, 2131232116};
                idVar.N = xp5Var;
                themeActivity.showDialog(idVar);
                idVar.l(idVar.O0.size() - 1, xrb.w0(null, xrb.q7, false), xrb.w0(null, xrb.p7, false));
                return true;
            default:
                es1 es1Var = (es1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((h4c) ((l4c) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (j5cVar = es1Var.a.g2) == null || !j5cVar.l(tL_forumTopic, view, true)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void e(ys7 ys7Var) {
        x3c x3cVar = ((u3c) this.b).a;
        x3cVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        x3cVar.Z();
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
                pdb pdbVar = (pdb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = pdbVar.M;
                ik6 ik6Var = pdbVar.b;
                jdb jdbVar = pdbVar.y;
                HashMap hashMap = pdbVar.d;
                ArrayList arrayList3 = pdbVar.c;
                udb udbVar = pdbVar.a0;
                ex0 ex0Var = udbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    fdb fdbVar = (fdb) arrayList2.get(i);
                    int i6 = fdbVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (fdbVar.n && udbVar.z1) {
                            new bdb(context, udbVar.a, udbVar.E1, udbVar.m1, new hdb(pdbVar, (byte) 0), udbVar.J0).show();
                            return;
                        }
                        byte b2 = fdbVar.i;
                        if (b2 == 1) {
                            if (udbVar.H1 == 1 || udbVar.I0().isEmpty()) {
                                udbVar.G1 = 1;
                                udbVar.l1.F(1);
                            }
                            udbVar.H1 = 1;
                            pdbVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (udbVar.H1 == 3 || (udbVar.r1.isEmpty() && udbVar.s1.isEmpty())) {
                                udbVar.G1 = 3;
                                udbVar.l1.F(1);
                            }
                            udbVar.H1 = 3;
                            pdbVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (udbVar.H1 == 2) {
                                udbVar.G1 = 2;
                                udbVar.l1.F(1);
                            }
                            udbVar.H1 = 2;
                            pdbVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (udbVar.H1 == 4) {
                                udbVar.G1 = 4;
                                udbVar.l1.F(1);
                            }
                            udbVar.H1 = 4;
                            pdbVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                udbVar.H1 = fdbVar.i;
                                jdbVar.d.a();
                            } else {
                                TLRPC.Chat chat = fdbVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = udb.X1;
                                    if (udbVar.K0(chat) > 200) {
                                        try {
                                            pdbVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, udbVar.J0, pdbVar.getContext());
                                        String M0 = xd6.M0(2131749140, null);
                                        id idVar = alertDialog$Builder.a;
                                        idVar.S = M0;
                                        idVar.U = xd6.M0(2131749139, null);
                                        b00.u(null, 2131747550, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                ik6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        pdbVar.j(true);
                                    } else {
                                        TLRPC.Chat M02 = ef7.s1(udbVar.a).M0(Long.valueOf(j));
                                        TLRPC.ChatFull N0 = ef7.s1(udbVar.a).N0(j);
                                        if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && N0.participants.participants.size() >= N0.participants_count - 1) {
                                            pdbVar.e(j, N0.participants);
                                        } else {
                                            id idVar2 = pdbVar.H;
                                            if (idVar2 != null) {
                                                idVar2.dismiss();
                                                pdbVar.H = null;
                                            }
                                            pdbVar.I = j;
                                            id idVar3 = new id(3, udbVar.J0, pdbVar.getContext());
                                            pdbVar.H = idVar3;
                                            idVar3.q(50L);
                                            uh7 a0 = uh7.a0(udbVar.a);
                                            a0.a.c(new n49(pdbVar, M02, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(pdbVar.J)) {
                                            jdbVar.setText("");
                                            pdbVar.J = null;
                                            pdbVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = fdbVar.g;
                                    if (user != null) {
                                        if (pdbVar.a == 0) {
                                            udbVar.H1 = 0;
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
                                            ik6Var.k(j2, Boolean.FALSE);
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
                                            if (!TextUtils.isEmpty(pdbVar.J)) {
                                                jdbVar.setText("");
                                                pdbVar.J = null;
                                                pdbVar.h(false);
                                            }
                                            ik6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        pdbVar.j(true);
                                    }
                                }
                            }
                            pdbVar.g(true);
                            pdbVar.f(true);
                            jdbVar.M = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof pob) {
                            pob pobVar = (pob) view;
                            pobVar.setChecked(!pobVar.d());
                            fdbVar.k = pobVar.d();
                            byte b3 = fdbVar.c;
                            if (b3 == 0) {
                                boolean d = pobVar.d();
                                udbVar.w1 = d;
                                if (udbVar.H1 == 4) {
                                    i7 = 1;
                                }
                                trb trbVar = udbVar.J0;
                                if (d) {
                                    e31 e31Var = new e31(ex0Var, trbVar);
                                    if (i7 != 0) {
                                        i5 = 2131744315;
                                    } else {
                                        i5 = 2131744316;
                                    }
                                    w21 G = e31Var.G(2131624056, 4, xd6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                e31 e31Var2 = new e31(ex0Var, trbVar);
                                if (i7 != 0) {
                                    i4 = 2131744329;
                                } else {
                                    i4 = 2131744330;
                                }
                                w21 G2 = e31Var2.G(2131624115, 4, xd6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = pobVar.d();
                                udbVar.x1 = d2;
                                boolean z = udbVar.m1 instanceof TLRPC.TL_inputPeerChannel;
                                trb trbVar2 = udbVar.J0;
                                if (d2) {
                                    e31 e31Var3 = new e31(ex0Var, trbVar2);
                                    if (z) {
                                        i3 = 2131744353;
                                    } else {
                                        i3 = 2131744317;
                                    }
                                    w21 G3 = e31Var3.G(2131624103, 4, xd6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    e31 e31Var4 = new e31(ex0Var, trbVar2);
                                    if (z) {
                                        i2 = 2131744354;
                                    } else {
                                        i2 = 2131744331;
                                    }
                                    w21 G4 = e31Var4.G(2131624021, 4, xd6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                pdbVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                udbVar.v1 = pobVar.d();
                                pdbVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = fdbVar.q;
                        if (b4 == 0) {
                            zdb zdbVar = udbVar.W1;
                            if (zdbVar != null) {
                                zdbVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = udbVar.m1;
                            if (inputPeer != null) {
                                e = ig3.m(inputPeer);
                            } else {
                                e = wec.h(udbVar.a).e();
                            }
                            int i9 = udb.X1;
                            jw5 I = jw5.I(pdbVar, udbVar.J0, view);
                            I.b(2131232054, xd6.M0(2131744434, null), new jua(pdbVar, e, (byte) 5), false);
                            I.k();
                            jw5.e(I, ef7.s1(udbVar.a).O1().A(e, true), udbVar.u1, false, null, new wu9(pdbVar, I, (byte) 14));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = pdbVar.getContext();
                            int i10 = udb.X1;
                            id idVar4 = new id(3, udbVar.J0, context2);
                            idVar4.q(500L);
                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                            getgroupcallstreamrtmpurl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = udbVar.m1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            getgroupcallstreamrtmpurl.peer = inputPeer2;
                            ConnectionsManager.getInstance(udbVar.a).sendRequest(getgroupcallstreamrtmpurl, new yq8(pdbVar, idVar4, getgroupcallstreamrtmpurl, (byte) 23));
                            return;
                        } else if (b4 == 6) {
                            udbVar.A1 = false;
                            pdbVar.h(true);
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
                lgc lgcVar = (lgc) obj;
                acc G5 = ((odc) obj2).g3.G(i);
                if (G5 != null) {
                    lgcVar.f(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object n() {
        byte b = this.a;
        Object obj = this.c;
        ba0 ba0Var = (ba0) this.b;
        switch (b) {
            case 20:
                Iterable iterable = (Iterable) obj;
                uv9 uv9Var = (uv9) ba0Var.c;
                uv9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    uv9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(uv9.g(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((uv9) ba0Var.i).e(((Integer) entry.getValue()).intValue(), lg6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        ed4.b("wear-auth: /token delivered to " + ((String) ((km2) this.b).e));
        ((d51) this.c).setLoading(false);
        y0d.d = null;
        nx0 nx0Var = y0d.c;
        if (nx0Var != null) {
            nx0Var.dismiss();
            y0d.c = null;
        }
    }

    @Override
    public final boolean r(View view) {
        byte b = this.a;
        return false;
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
    public final void u(id idVar, int i) {
        boolean z;
        boolean z2;
        zm5 zm5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                mj3 mj3Var = (mj3) obj2;
                mj3Var.getClass();
                idVar.dismiss();
                mj3Var.M0.getDownloadController().j((ArrayList) obj);
                mj3Var.S(false);
                return;
            case 3:
                u5a u5aVar = (u5a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    u5aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    u78 u78Var = new u78(u5aVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = u78Var;
                    S.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 6:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = qu6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(wec.t0).sendRequest(tL_stickers_deleteStickerSet, new hf2((byte) 9));
                return;
            case 9:
                ((ThemeActivity) obj2).x0((pcb) obj);
                return;
            case 12:
                f0 f0Var = (f0) obj2;
                wrb wrbVar = (wrb) obj;
                f0Var.getClass();
                ef7 s1 = ef7.s1(wrbVar.F);
                if (wrbVar == xrb.J) {
                    z = true;
                } else {
                    z = false;
                }
                s1.I4(wrbVar, null, z, true);
                HashMap hashMap = xrb.H;
                if (wrbVar.b == null) {
                    z2 = false;
                } else {
                    if (xrb.I == wrbVar) {
                        xrb.t(xrb.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (wrbVar == xrb.J) {
                        xrb.J = (wrb) hashMap.get("Dark Blue");
                    }
                    wrbVar.s();
                    xrb.G.remove(wrbVar);
                    hashMap.remove(wrbVar.a);
                    srb srbVar = wrbVar.j0;
                    if (srbVar != null) {
                        srbVar.a();
                    }
                    xrb.F.remove(wrbVar);
                    new File(wrbVar.b).delete();
                    xrb.w1(true, false);
                }
                if (z2) {
                    zm5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) zm5Var).W(true, true);
                }
                lq7.e().k(269, new Object[0]);
                return;
            case 17:
                ((nbc) obj2).x0((byte[]) obj);
                return;
            case 22:
                noc nocVar = (noc) obj2;
                ((boolean[]) obj)[0] = true;
                nocVar.p0 = 17;
                Intent intent = new Intent(nocVar.b, VoIPService.class);
                intent.putExtra("user_id", nocVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", nocVar.a);
                try {
                    nocVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    ed4.g(th, true);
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
                idVar.dismiss();
                hxc hxcVar = new hxc();
                hxcVar.r = !((Boolean) obj).booleanValue();
                ((nxc) obj2).presentFragment(hxcVar);
                return;
            case 25:
                ((nnc) obj2).run();
                ((nx0) obj).dismiss();
                return;
            case 26:
                c cVar = (c) obj;
                m01 g = idVar.g(i, true, true);
                g.d();
                kxc kxcVar = new kxc((nxc) obj2, g, (byte) 1);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.D0(new da1((Object) cVar, (Object) new ux1(cVar, kxcVar, (byte) 29), true, false, (byte) 3));
                return;
            default:
                n01.r((Activity) obj2, Uri.parse((String) obj), true, false);
                return;
        }
    }

    @Override
    public final void g() {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void mo21run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        hl.d3(new o9a((kba) this.b, message, message.id, (byte) 1));
    }

    private final void c(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override
    public final boolean mo20h(float f, float f2, int i, View view) {
        mgc mgcVar = (mgc) this.c;
        acc G = ((odc) this.b).g3.G(i);
        if (G == null) {
            return false;
        }
        return mgcVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
