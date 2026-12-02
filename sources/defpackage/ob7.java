package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.o;
public final class ob7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ob7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        int[] iArr = (int[]) this.c;
        op3 op3Var = (op3) this.d;
        qe4 qe4Var = (qe4) this.e;
        TLRPC.Document document = (TLRPC.Document) this.f;
        es7 f = es7.f(this.b);
        for (int i = 0; i < 3; i++) {
            f.a(op3Var, iArr[i]);
        }
        qe4Var.Z(document, "speech_model", 3, 1);
    }

    private final void b() {
        jf jfVar = (jf) this.f;
        String str = ((uc4) this.c).a;
        ff ffVar = new ff(jfVar, (byte) 25);
        int k = wc4.k(str, this.b, (TLMethod) this.e, ffVar, 0);
        ((int[]) this.d)[0] = k;
        if (k == 0) {
            wc4.e.postRunnable(new tc4(jfVar, (byte) 2), 0L);
        }
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob7.c():void");
    }

    private final void d() {
        boolean z;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        h15 h15Var = (h15) this.c;
        Context context = (Context) this.d;
        TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
        long j = h15Var.S1;
        n05 n05Var = new n05(h15Var, (qic) this.f, (byte) 2);
        boolean z2 = starGift.limited;
        boolean z3 = true;
        if (z2 && (disallowedGiftsSettings2 = h15Var.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts) {
            z = true;
        } else {
            z = true;
            z3 = false;
        }
        if (!z2 || (disallowedGiftsSettings = h15Var.R1) == null || !disallowedGiftsSettings.disallow_unique_stargifts) {
            z = false;
        }
        new s05(h15Var, context, this.b, starGift, j, n05Var, z3, z).show();
    }

    private final void e() {
        boolean z;
        boolean z2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        pd pdVar = (pd) this.f;
        String str = LaunchActivity.C1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.p0 != null) {
                TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
                Bundle l = wt2.l("onlySelect", true);
                l.putString("importTitle", tL_messages_historyImportParsed.title);
                l.putBoolean("allowSwitchAccount", true);
                if (tL_messages_historyImportParsed.pm) {
                    l.putInt("dialogsType", 12);
                } else if (tL_messages_historyImportParsed.group) {
                    l.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = zg7.s1(i).l4.O3.f.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (uri2.contains((String) it.next())) {
                                l.putInt("dialogsType", 12);
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        Iterator it2 = zg7.s1(i).l4.N3.f.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            } else if (uri2.contains((String) it2.next())) {
                                l.putInt("dialogsType", 11);
                                z = true;
                                break;
                            }
                        }
                        if (!z) {
                            l.putInt("dialogsType", 13);
                        }
                    }
                }
                if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    SecretMediaViewer.d().c(false, false);
                } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
                    PhotoViewer.r0().z(false, true);
                } else if (o.F() && o.u().W) {
                    o.u().l(false, true);
                }
                ohb.w();
                ed5 ed5Var = ed5.o5;
                if (ed5Var != null) {
                    ed5Var.dismiss();
                }
                ow9 ow9Var = ow9.Q0;
                if (ow9Var != null) {
                    ow9Var.dismiss();
                }
                if (ol.P1()) {
                    launchActivity.p0.W(true, true);
                    launchActivity.r0.W(true, true);
                }
                rl3 rl3Var = new rl3(l);
                rl3Var.E2 = launchActivity;
                if (!ol.P1() ? !(launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof fn6)) : !(launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof fn6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.N()).U(rl3Var, z2, false);
            } else {
                ArrayList arrayList = launchActivity.X;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    launchActivity.X = arrayList;
                }
                arrayList.add(0, launchActivity.Y);
                launchActivity.Y = null;
                launchActivity.j0(true);
            }
            try {
                pdVar.dismiss();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    private final void f() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        ok5 ok5Var = (ok5) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.C1;
        ArrayList arrayList = launchActivity.e0;
        if (!launchActivity.isFinishing()) {
            try {
                ok5Var.run();
            } catch (Exception e) {
                ve4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.p0 != null && updates != null && !updates.chats.isEmpty()) {
                    TLRPC.Chat chat = updates.chats.get(0);
                    chat.left = false;
                    chat.kicked = false;
                    int i = this.b;
                    zg7.s1(i).i4(updates.users, false);
                    zg7.s1(i).b4(updates.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (arrayList.isEmpty() || zg7.s1(i).C(bundle, (e) z00.g(1, arrayList), null, null)) {
                        bw1 bw1Var = new bw1(bundle);
                        es7.f(i).k(es7.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.N()).U(bw1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = pf6.M0(2131689472, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                pdVar.U = pf6.M0(2131750639, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                pdVar.U = pf6.M0(2131748822, null);
            } else {
                pdVar.U = pf6.M0(2131748821, null);
            }
            alertDialog$Builder.j(pf6.M0(2131747545, null), null);
            launchActivity.F0(alertDialog$Builder);
        }
    }

    private final void g() {
        b41 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        ok5 ok5Var = (ok5) this.f;
        String str2 = LaunchActivity.C1;
        e eVar = (e) z00.g(1, ((LaunchActivity) this.c).e0);
        try {
            if (tLObject instanceof TL_chatlists.chatlist_ChatlistInvite) {
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = (TL_chatlists.chatlist_ChatlistInvite) tLObject;
                boolean z = chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite;
                if (z) {
                    TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                    arrayList2 = tL_chatlists_chatlistInvite.chats;
                    arrayList = tL_chatlists_chatlistInvite.users;
                } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                    TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                    arrayList2 = tL_chatlists_chatlistInviteAlready.chats;
                    arrayList = tL_chatlists_chatlistInviteAlready.users;
                } else {
                    arrayList = null;
                    arrayList2 = null;
                }
                int i = this.b;
                int i2 = 0;
                zg7.s1(i).b4(arrayList2, false);
                zg7.s1(i).i4(arrayList, false);
                if (z && ((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    b0 = b41.b0(eVar);
                } else {
                    ?? lz0Var = new lz0(eVar, false);
                    lz0Var.P1 = -1;
                    lz0Var.T1 = "";
                    lz0Var.U1 = new ArrayList();
                    lz0Var.W1 = "";
                    lz0Var.Y1 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    lz0Var.Z1 = arrayList3;
                    lz0Var.q2 = -1;
                    lz0Var.t2 = -5;
                    lz0Var.O1 = str;
                    lz0Var.Q1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        lz0Var.T1 = tL_textWithEntities.text;
                        lz0Var.U1 = tL_textWithEntities.entities;
                        lz0Var.V1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        lz0Var.X1 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        lz0Var.X1 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        lz0Var.a2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        lz0Var.P1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().G0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                fg7 fg7Var = (fg7) arrayList4.get(i2);
                                if (fg7Var.a == lz0Var.P1) {
                                    lz0Var.T1 = fg7Var.b;
                                    lz0Var.U1 = fg7Var.c;
                                    lz0Var.V1 = fg7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    lz0Var.V0();
                    eVar.showDialog(lz0Var);
                    ok5Var.run();
                    return;
                }
            } else {
                b0 = b41.b0(eVar);
            }
            ok5Var.run();
            return;
        } catch (Exception e) {
            ve4.g(e, true);
            return;
        }
        utb.x(null, 2131747927, b0, null);
    }

    private final void h() {
        ((ca6) this.c).v((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void i() {
        al6 al6Var = (al6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        obj.b = "inapp";
        obj.a = str;
        arrayList.add(obj.a());
        ve4.b("LoginBilling querying \"" + str + "\" product");
        aj0.h().o(arrayList, new lg(al6Var, str, str2, str3, this.b));
    }

    private final void j() {
        Pair pair = (Pair) this.d;
        ((c47) this.c).b.i.O(((Integer) pair.first).intValue(), (s37) pair.second, (je6) this.e, (gx6) this.f, this.b);
    }

    private final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob7.k():void");
    }

    private final void l() {
        ((View) this.d).removeOnAttachStateChangeListener((xr7) this.e);
        ((es7) this.c).n((wr7) this.f, this.b);
    }

    private final void m() {
        v0a v0aVar = (v0a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == v0aVar.F) {
            v0aVar.d = arrayList;
            v0aVar.e = arrayList2;
            v0aVar.I = arrayList3;
            v0aVar.f.f(arrayList, null);
            v0aVar.E = false;
            v0aVar.f();
            v0aVar.F();
        }
    }

    private final void n() {
        boolean[] zArr = (boolean[]) this.d;
        qic qicVar = (qic) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(((TLObject) this.c) instanceof TLRPC.TL_boolTrue)) {
            if (!zArr[0]) {
                zArr[0] = true;
                qicVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        TLRPC.User f = ygc.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            es7.f(i).k(es7.p5, f);
            zg7.s1(i).w5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            qicVar.a(null);
        }
    }

    private final void o() {
        int i;
        int i2;
        eta etaVar = (eta) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        t87 t87Var = (t87) this.e;
        ld2 ld2Var = (ld2) this.f;
        int[] iArr = etaVar.e;
        RLottieNative[] rLottieNativeArr = etaVar.g1;
        if (etaVar.X0) {
            ol.d3(new cta(etaVar, (byte) 2));
            return;
        }
        boolean z = false;
        int i3 = 0;
        while (true) {
            int length = rLottieNativeArr.length;
            i = this.b;
            if (i3 >= length) {
                break;
            }
            if (rLottieNativeArr[i3] == null) {
                if (i3 == 0) {
                    i2 = 1;
                } else if (i3 == 1) {
                    i2 = 8;
                } else if (i3 == 2) {
                    i2 = 14;
                } else if (i3 == 3) {
                    i2 = 20;
                } else {
                    i2 = 2;
                }
                if (i2 < tL_messages_stickerSet.documents.size()) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i2);
                    qe4.H(ygc.t0);
                    String w2 = ol.w2(qe4.L(document, null, true, true), 0);
                    if (TextUtils.isEmpty(w2)) {
                        ol.d3(new dta(document, i, t87Var, ld2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i3] = RLottieNative.b(w2, iArr, null, null);
                        etaVar.h1[i3] = iArr[0];
                    }
                }
            }
            i3++;
        }
        if (z) {
            ol.d3(new cta(etaVar, (byte) 3));
        } else {
            ol.d3(new q49(etaVar, i, ld2Var, (byte) 12));
        }
    }

    private final void p() {
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        ((a61) this.c).setLoading(false);
        ky0 ky0Var = ((ky0[]) this.d)[0];
        if (ky0Var != null) {
            ky0Var.dismiss();
        }
        c3b.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            b41.b0(S).V(Collections.singletonList(tLObject), pf6.M0(2131744622, null), ol.T2(pf6.a0(null, null, 2131744621, str)), null).k(false);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob7.run():void");
    }

    public ob7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public ob7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public ob7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public ob7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
