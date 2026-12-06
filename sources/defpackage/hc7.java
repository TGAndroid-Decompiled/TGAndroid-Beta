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
public final class hc7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public hc7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        int[] iArr = (int[]) this.c;
        up3 up3Var = (up3) this.d;
        df4 df4Var = (df4) this.e;
        TLRPC.Document document = (TLRPC.Document) this.f;
        yt7 f = yt7.f(this.b);
        for (int i = 0; i < 3; i++) {
            f.a(up3Var, iArr[i]);
        }
        df4Var.Z(document, "speech_model", 3, 1);
    }

    private final void b() {
        qf qfVar = (qf) this.f;
        String str = ((id4) this.c).a;
        nf nfVar = new nf(qfVar, (byte) 25);
        int k = kd4.k(str, this.b, (TLMethod) this.e, nfVar, 0);
        ((int[]) this.d)[0] = k;
        if (k == 0) {
            kd4.e.postRunnable(new hd4(qfVar, (byte) 2), 0L);
        }
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc7.c():void");
    }

    private final void d() {
        boolean z;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        w15 w15Var = (w15) this.c;
        Context context = (Context) this.d;
        TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
        long j = w15Var.S1;
        c15 c15Var = new c15(w15Var, (mkc) this.f, (byte) 2);
        boolean z2 = starGift.limited;
        boolean z3 = true;
        if (z2 && (disallowedGiftsSettings2 = w15Var.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts) {
            z = true;
        } else {
            z = true;
            z3 = false;
        }
        if (!z2 || (disallowedGiftsSettings = w15Var.R1) == null || !disallowedGiftsSettings.disallow_unique_stargifts) {
            z = false;
        }
        new h15(w15Var, context, this.b, starGift, j, c15Var, z3, z).show();
    }

    private final void e() {
        boolean z;
        boolean z2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        wd wdVar = (wd) this.f;
        String str = LaunchActivity.C1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.p0 != null) {
                TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
                Bundle k = gu2.k("onlySelect", true);
                k.putString("importTitle", tL_messages_historyImportParsed.title);
                k.putBoolean("allowSwitchAccount", true);
                if (tL_messages_historyImportParsed.pm) {
                    k.putInt("dialogsType", 12);
                } else if (tL_messages_historyImportParsed.group) {
                    k.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = qh7.s1(i).n4.Q3.f.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (uri2.contains((String) it.next())) {
                                k.putInt("dialogsType", 12);
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        Iterator it2 = qh7.s1(i).n4.P3.f.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            } else if (uri2.contains((String) it2.next())) {
                                k.putInt("dialogsType", 11);
                                z = true;
                                break;
                            }
                        }
                        if (!z) {
                            k.putInt("dialogsType", 13);
                        }
                    }
                }
                if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    SecretMediaViewer.d().c(false, false);
                } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
                    PhotoViewer.r0().B(false, true);
                } else if (o.F() && o.u().W) {
                    o.u().l(false, true);
                }
                kjb.w();
                td5 td5Var = td5.o5;
                if (td5Var != null) {
                    td5Var.dismiss();
                }
                hy9 hy9Var = hy9.Q0;
                if (hy9Var != null) {
                    hy9Var.dismiss();
                }
                if (ul.Q1()) {
                    launchActivity.p0.W(true, true);
                    launchActivity.r0.W(true, true);
                }
                xl3 xl3Var = new xl3(k);
                xl3Var.E2 = launchActivity;
                if (!ul.Q1() ? !(launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof wn6)) : !(launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof wn6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.N()).U(xl3Var, z2, false);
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
                wdVar.dismiss();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    private final void f() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        uh5 uh5Var = (uh5) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.C1;
        ArrayList arrayList = launchActivity.e0;
        if (!launchActivity.isFinishing()) {
            try {
                uh5Var.run();
            } catch (Exception e) {
                if4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.p0 != null && updates != null && !updates.chats.isEmpty()) {
                    TLRPC.Chat chat = updates.chats.get(0);
                    chat.left = false;
                    chat.kicked = false;
                    int i = this.b;
                    qh7.s1(i).k4(updates.users, false);
                    qh7.s1(i).d4(updates.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (arrayList.isEmpty() || qh7.s1(i).C(bundle, (e) f10.g(1, arrayList), null, null)) {
                        gw1 gw1Var = new gw1(bundle);
                        yt7.f(i).k(yt7.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.N()).U(gw1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = fg6.M0(2131689472, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                wdVar.U = fg6.M0(2131750640, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                wdVar.U = fg6.M0(2131748823, null);
            } else {
                wdVar.U = fg6.M0(2131748822, null);
            }
            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
            launchActivity.F0(alertDialog$Builder);
        }
    }

    private final void g() {
        h41 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        uh5 uh5Var = (uh5) this.f;
        String str2 = LaunchActivity.C1;
        e eVar = (e) f10.g(1, ((LaunchActivity) this.c).e0);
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
                qh7.s1(i).d4(arrayList2, false);
                qh7.s1(i).k4(arrayList, false);
                if (z && ((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    b0 = h41.b0(eVar);
                } else {
                    ?? rz0Var = new rz0(eVar, false);
                    rz0Var.P1 = -1;
                    rz0Var.T1 = "";
                    rz0Var.U1 = new ArrayList();
                    rz0Var.W1 = "";
                    rz0Var.Y1 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    rz0Var.Z1 = arrayList3;
                    rz0Var.q2 = -1;
                    rz0Var.t2 = -5;
                    rz0Var.O1 = str;
                    rz0Var.Q1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        rz0Var.T1 = tL_textWithEntities.text;
                        rz0Var.U1 = tL_textWithEntities.entities;
                        rz0Var.V1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        rz0Var.X1 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        rz0Var.X1 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        rz0Var.a2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        rz0Var.P1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().I0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                wg7 wg7Var = (wg7) arrayList4.get(i2);
                                if (wg7Var.a == rz0Var.P1) {
                                    rz0Var.T1 = wg7Var.b;
                                    rz0Var.U1 = wg7Var.c;
                                    rz0Var.V1 = wg7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    rz0Var.V0();
                    eVar.showDialog(rz0Var);
                    uh5Var.run();
                    return;
                }
            } else {
                b0 = h41.b0(eVar);
            }
            uh5Var.run();
            return;
        } catch (Exception e) {
            if4.g(e, true);
            return;
        }
        pvb.x(null, 2131747888, b0, null);
    }

    private final void h() {
        ((sa6) this.c).v((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void i() {
        rl6 rl6Var = (rl6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        obj.b = "inapp";
        obj.a = str;
        arrayList.add(obj.a());
        if4.b("LoginBilling querying \"" + str + "\" product");
        gj0.h().o(arrayList, new sg(rl6Var, str, str2, str3, this.b));
    }

    private final void j() {
        Pair pair = (Pair) this.d;
        ((t47) this.c).b.i.O(((Integer) pair.first).intValue(), (j47) pair.second, (ze6) this.e, (xx6) this.f, this.b);
    }

    private final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc7.k():void");
    }

    private final void l() {
        ((View) this.d).removeOnAttachStateChangeListener((rt7) this.e);
        ((yt7) this.c).n((qt7) this.f, this.b);
    }

    private final void m() {
        n2a n2aVar = (n2a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == n2aVar.F) {
            n2aVar.d = arrayList;
            n2aVar.e = arrayList2;
            n2aVar.I = arrayList3;
            n2aVar.f.f(arrayList, null);
            n2aVar.E = false;
            n2aVar.f();
            n2aVar.F();
        }
    }

    private final void n() {
        boolean[] zArr = (boolean[]) this.d;
        mkc mkcVar = (mkc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(((TLObject) this.c) instanceof TLRPC.TL_boolTrue)) {
            if (!zArr[0]) {
                zArr[0] = true;
                mkcVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        TLRPC.User f = uic.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            yt7.f(i).k(yt7.r5, f);
            qh7.s1(i).y5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            mkcVar.a(null);
        }
    }

    private final void o() {
        int i;
        int i2;
        yua yuaVar = (yua) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        k97 k97Var = (k97) this.e;
        qd2 qd2Var = (qd2) this.f;
        int[] iArr = yuaVar.e;
        RLottieNative[] rLottieNativeArr = yuaVar.g1;
        if (yuaVar.X0) {
            ul.e3(new wua(yuaVar, (byte) 2));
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
                    df4.H(uic.t0);
                    String x2 = ul.x2(df4.L(document, null, true, true), 0);
                    if (TextUtils.isEmpty(x2)) {
                        ul.e3(new xua(document, i, k97Var, qd2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i3] = RLottieNative.b(x2, iArr, null, null);
                        yuaVar.h1[i3] = iArr[0];
                    }
                }
            }
            i3++;
        }
        if (z) {
            ul.e3(new wua(yuaVar, (byte) 3));
        } else {
            ul.e3(new j69(yuaVar, i, qd2Var, (byte) 12));
        }
    }

    private final void p() {
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        ((g61) this.c).setLoading(false);
        qy0 qy0Var = ((qy0[]) this.d)[0];
        if (qy0Var != null) {
            qy0Var.dismiss();
        }
        x4b.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            h41.b0(S).V(Collections.singletonList(tLObject), fg6.M0(2131744578, null), ul.U2(fg6.a0(null, null, 2131744577, str)), null).k(false);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc7.run():void");
    }

    public hc7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public hc7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public hc7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public hc7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
