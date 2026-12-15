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
public final class ae7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ae7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        int[] iArr = (int[]) this.c;
        lq3 lq3Var = (lq3) this.d;
        wf4 wf4Var = (wf4) this.e;
        TLRPC.Document document = (TLRPC.Document) this.f;
        rv7 f = rv7.f(this.b);
        for (int i = 0; i < 3; i++) {
            f.a(lq3Var, iArr[i]);
        }
        wf4Var.Z(document, "speech_model", 3, 1);
    }

    private final void b() {
        wf wfVar = (wf) this.f;
        String str = ((be4) this.c).a;
        tf tfVar = new tf(wfVar, (byte) 25);
        int k = de4.k(str, this.b, (TLMethod) this.e, tfVar, 0);
        ((int[]) this.d)[0] = k;
        if (k == 0) {
            de4.e.postRunnable(new ae4(wfVar, (byte) 2), 0L);
        }
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae7.c():void");
    }

    private final void d() {
        boolean z;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        p35 p35Var = (p35) this.c;
        Context context = (Context) this.d;
        TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
        long j = p35Var.S1;
        v25 v25Var = new v25(p35Var, (xmc) this.f, (byte) 2);
        boolean z2 = starGift.limited;
        boolean z3 = true;
        if (z2 && (disallowedGiftsSettings2 = p35Var.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts) {
            z = true;
        } else {
            z = true;
            z3 = false;
        }
        if (!z2 || (disallowedGiftsSettings = p35Var.R1) == null || !disallowedGiftsSettings.disallow_unique_stargifts) {
            z = false;
        }
        new a35(p35Var, context, this.b, starGift, j, v25Var, z3, z).show();
    }

    private final void e() {
        boolean z;
        boolean z2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        de deVar = (de) this.f;
        String str = LaunchActivity.D1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.p0 != null) {
                TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
                Bundle j = zu2.j("onlySelect", true);
                j.putString("importTitle", tL_messages_historyImportParsed.title);
                j.putBoolean("allowSwitchAccount", true);
                if (tL_messages_historyImportParsed.pm) {
                    j.putInt("dialogsType", 12);
                } else if (tL_messages_historyImportParsed.group) {
                    j.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = lj7.s1(i).n4.O3.f.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (uri2.contains((String) it.next())) {
                                j.putInt("dialogsType", 12);
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        Iterator it2 = lj7.s1(i).n4.N3.f.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            } else if (uri2.contains((String) it2.next())) {
                                j.putInt("dialogsType", 11);
                                z = true;
                                break;
                            }
                        }
                        if (!z) {
                            j.putInt("dialogsType", 13);
                        }
                    }
                }
                if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    SecretMediaViewer.d().c(false, false);
                } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
                    PhotoViewer.r0().A(false, true);
                } else if (o.F() && o.u().W) {
                    o.u().l(false, true);
                }
                ulb.w();
                uf5 uf5Var = uf5.o5;
                if (uf5Var != null) {
                    uf5Var.dismiss();
                }
                c0a c0aVar = c0a.Q0;
                if (c0aVar != null) {
                    c0aVar.dismiss();
                }
                if (bm.R1()) {
                    launchActivity.p0.V(true, true);
                    launchActivity.r0.V(true, true);
                }
                om3 om3Var = new om3(j);
                om3Var.E2 = launchActivity;
                if (!bm.R1() ? !(launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof yp6)) : !(launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof yp6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.N()).T(om3Var, z2, false);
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
                deVar.dismiss();
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    private final void f() {
        m41 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        z76 z76Var = (z76) this.f;
        String str2 = LaunchActivity.D1;
        e eVar = (e) o40.h(1, ((LaunchActivity) this.c).e0);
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
                lj7.s1(i).d4(arrayList2, false);
                lj7.s1(i).k4(arrayList, false);
                if (z && ((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    b0 = m41.b0(eVar);
                } else {
                    ?? wz0Var = new wz0(eVar, false);
                    wz0Var.P1 = -1;
                    wz0Var.T1 = "";
                    wz0Var.U1 = new ArrayList();
                    wz0Var.W1 = "";
                    wz0Var.Y1 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    wz0Var.Z1 = arrayList3;
                    wz0Var.q2 = -1;
                    wz0Var.t2 = -5;
                    wz0Var.O1 = str;
                    wz0Var.Q1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        wz0Var.T1 = tL_textWithEntities.text;
                        wz0Var.U1 = tL_textWithEntities.entities;
                        wz0Var.V1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        wz0Var.X1 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        wz0Var.X1 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        wz0Var.a2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        wz0Var.P1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().I0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                qi7 qi7Var = (qi7) arrayList4.get(i2);
                                if (qi7Var.a == wz0Var.P1) {
                                    wz0Var.T1 = qi7Var.b;
                                    wz0Var.U1 = qi7Var.c;
                                    wz0Var.V1 = qi7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    wz0Var.V0();
                    eVar.showDialog(wz0Var);
                    z76Var.run();
                    return;
                }
            } else {
                b0 = m41.b0(eVar);
            }
            z76Var.run();
            return;
        } catch (Exception e) {
            bg4.g(e, true);
            return;
        }
        j4c.x(null, 2131747855, b0, null);
    }

    private final void g() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        z76 z76Var = (z76) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.D1;
        ArrayList arrayList = launchActivity.e0;
        if (!launchActivity.isFinishing()) {
            try {
                z76Var.run();
            } catch (Exception e) {
                bg4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.p0 != null && updates != null && !updates.chats.isEmpty()) {
                    TLRPC.Chat chat = updates.chats.get(0);
                    chat.left = false;
                    chat.kicked = false;
                    int i = this.b;
                    lj7.s1(i).k4(updates.users, false);
                    lj7.s1(i).d4(updates.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (arrayList.isEmpty() || lj7.s1(i).C(bundle, (e) o40.h(1, arrayList), null, null)) {
                        gw1 gw1Var = new gw1(bundle);
                        rv7.f(i).k(rv7.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.N()).T(gw1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = hi6.M0(2131689472, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                deVar.U = hi6.M0(2131750641, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                deVar.U = hi6.M0(2131748797, null);
            } else {
                deVar.U = hi6.M0(2131748796, null);
            }
            alertDialog$Builder.j(hi6.M0(2131747473, null), null);
            launchActivity.F0(alertDialog$Builder);
        }
    }

    private final void h() {
        ((uc6) this.c).w((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void i() {
        un6 un6Var = (un6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        obj.b = "inapp";
        obj.a = str;
        arrayList.add(obj.a());
        bg4.b("LoginBilling querying \"" + str + "\" product");
        mj0.h().o(arrayList, new yg(un6Var, str, str2, str3, this.b));
    }

    private final void j() {
        Pair pair = (Pair) this.d;
        ((j67) this.c).b.i.O(((Integer) pair.first).intValue(), (z57) pair.second, (bh6) this.e, (oz6) this.f, this.b);
    }

    private final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae7.k():void");
    }

    private final void l() {
        ((View) this.d).removeOnAttachStateChangeListener((kv7) this.e);
        ((rv7) this.c).n((jv7) this.f, this.b);
    }

    private final void m() {
        i4a i4aVar = (i4a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == i4aVar.F) {
            i4aVar.d = arrayList;
            i4aVar.e = arrayList2;
            i4aVar.I = arrayList3;
            i4aVar.f.f(arrayList, null);
            i4aVar.E = false;
            i4aVar.f();
            i4aVar.F();
        }
    }

    private final void n() {
        boolean[] zArr = (boolean[]) this.d;
        xmc xmcVar = (xmc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(((TLObject) this.c) instanceof TLRPC.TL_boolTrue)) {
            if (!zArr[0]) {
                zArr[0] = true;
                xmcVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        TLRPC.User f = dlc.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            rv7.f(i).k(rv7.r5, f);
            lj7.s1(i).y5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            xmcVar.a(null);
        }
    }

    private final void o() {
        int i;
        int i2;
        axa axaVar = (axa) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        ab7 ab7Var = (ab7) this.e;
        yd2 yd2Var = (yd2) this.f;
        int[] iArr = axaVar.e;
        RLottieNative[] rLottieNativeArr = axaVar.g1;
        if (axaVar.X0) {
            bm.f3(new ywa(axaVar, (byte) 2));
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
                    wf4.H(dlc.t0);
                    String y2 = bm.y2(wf4.L(document, null, true, true), 0);
                    if (TextUtils.isEmpty(y2)) {
                        bm.f3(new zwa(document, i, ab7Var, yd2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i3] = RLottieNative.b(y2, iArr, null, null);
                        axaVar.h1[i3] = iArr[0];
                    }
                }
            }
            i3++;
        }
        if (z) {
            bm.f3(new ywa(axaVar, (byte) 3));
        } else {
            bm.f3(new iy8(axaVar, i, yd2Var, (byte) 15));
        }
    }

    private final void p() {
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        ((o61) this.c).setLoading(false);
        vy0 vy0Var = ((vy0[]) this.d)[0];
        if (vy0Var != null) {
            vy0Var.dismiss();
        }
        d7b.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            m41.b0(S).V(Collections.singletonList(tLObject), hi6.M0(2131744539, null), bm.V2(hi6.a0(null, null, 2131744538, str)), null).k(false);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae7.run():void");
    }

    public ae7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public ae7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public ae7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public ae7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
