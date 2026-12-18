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
public final class tj7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public tj7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        int[] iArr = (int[]) this.c;
        at3 at3Var = (at3) this.d;
        kj4 kj4Var = (kj4) this.e;
        TLRPC.Document document = (TLRPC.Document) this.f;
        v18 f = v18.f(this.b);
        for (int i = 0; i < 3; i++) {
            f.a(at3Var, iArr[i]);
        }
        kj4Var.Z(document, "speech_model", 3, 1);
    }

    private final void b() {
        xf xfVar = (xf) this.f;
        String str = ((oh4) this.c).a;
        uf ufVar = new uf(xfVar, (byte) 25);
        int k = qh4.k(str, this.b, (TLMethod) this.e, ufVar, 0);
        ((int[]) this.d)[0] = k;
        if (k == 0) {
            qh4.e.postRunnable(new nh4(xfVar, (byte) 2), 0L);
        }
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj7.c():void");
    }

    private final void d() {
        boolean z;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        u75 u75Var = (u75) this.c;
        Context context = (Context) this.d;
        TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
        long j = u75Var.V1;
        a75 a75Var = new a75(u75Var, (yvc) this.f, (byte) 2);
        boolean z2 = starGift.limited;
        boolean z3 = true;
        if (z2 && (disallowedGiftsSettings2 = u75Var.U1) != null && disallowedGiftsSettings2.disallow_limited_stargifts) {
            z = true;
        } else {
            z = true;
            z3 = false;
        }
        if (!z2 || (disallowedGiftsSettings = u75Var.U1) == null || !disallowedGiftsSettings.disallow_unique_stargifts) {
            z = false;
        }
        new f75(u75Var, context, this.b, starGift, j, a75Var, z3, z).show();
    }

    private final void e() {
        boolean z;
        boolean z2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        ee eeVar = (ee) this.f;
        String str = LaunchActivity.G1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.s0 != null) {
                TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
                Bundle m = xv2.m("onlySelect", true);
                m.putString("importTitle", tL_messages_historyImportParsed.title);
                m.putBoolean("allowSwitchAccount", true);
                if (tL_messages_historyImportParsed.pm) {
                    m.putInt("dialogsType", 12);
                } else if (tL_messages_historyImportParsed.group) {
                    m.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = ep7.s1(i).q4.P3.f.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (uri2.contains((String) it.next())) {
                                m.putInt("dialogsType", 12);
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        Iterator it2 = ep7.s1(i).q4.O3.f.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            } else if (uri2.contains((String) it2.next())) {
                                m.putInt("dialogsType", 11);
                                z = true;
                                break;
                            }
                        }
                        if (!z) {
                            m.putInt("dialogsType", 13);
                        }
                    }
                }
                if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    SecretMediaViewer.d().c(false, false);
                } else if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
                    PhotoViewer.q0().A(false, true);
                } else if (o.F() && o.u().Z) {
                    o.u().l(false, true);
                }
                qtb.w();
                rk5 rk5Var = rk5.r5;
                if (rk5Var != null) {
                    rk5Var.dismiss();
                }
                r7a r7aVar = r7a.T0;
                if (r7aVar != null) {
                    r7aVar.dismiss();
                }
                if (cm.R1()) {
                    launchActivity.s0.V(true, true);
                    launchActivity.u0.V(true, true);
                }
                bp3 bp3Var = new bp3(m);
                bp3Var.H2 = launchActivity;
                if (!cm.R1() ? !(launchActivity.s0.getFragmentStack().size() <= 1 || !(launchActivity.s0.getFragmentStack().get(launchActivity.s0.getFragmentStack().size() - 1) instanceof iv6)) : !(launchActivity.t0.getFragmentStack().isEmpty() || !(launchActivity.t0.getFragmentStack().get(launchActivity.t0.getFragmentStack().size() - 1) instanceof iv6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.N()).T(bp3Var, z2, false);
            } else {
                ArrayList arrayList = launchActivity.a0;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    launchActivity.a0 = arrayList;
                }
                arrayList.add(0, launchActivity.b0);
                launchActivity.b0 = null;
                launchActivity.j0(true);
            }
            try {
                eeVar.dismiss();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    private final void f() {
        d51 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        xb6 xb6Var = (xb6) this.f;
        String str2 = LaunchActivity.G1;
        e eVar = (e) y40.g(1, ((LaunchActivity) this.c).h0);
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
                ep7.s1(i).d4(arrayList2, false);
                ep7.s1(i).k4(arrayList, false);
                if (z && ((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    b0 = d51.b0(eVar);
                } else {
                    ?? k01Var = new k01(eVar, false);
                    k01Var.S1 = -1;
                    k01Var.W1 = "";
                    k01Var.X1 = new ArrayList();
                    k01Var.Z1 = "";
                    k01Var.b2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    k01Var.c2 = arrayList3;
                    k01Var.t2 = -1;
                    k01Var.w2 = -5;
                    k01Var.R1 = str;
                    k01Var.T1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        k01Var.W1 = tL_textWithEntities.text;
                        k01Var.X1 = tL_textWithEntities.entities;
                        k01Var.Y1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        k01Var.a2 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        k01Var.a2 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        k01Var.d2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        k01Var.S1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().L0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                ko7 ko7Var = (ko7) arrayList4.get(i2);
                                if (ko7Var.a == k01Var.S1) {
                                    k01Var.W1 = ko7Var.b;
                                    k01Var.X1 = ko7Var.c;
                                    k01Var.Y1 = ko7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    k01Var.V0();
                    eVar.showDialog(k01Var);
                    xb6Var.run();
                    return;
                }
            } else {
                b0 = d51.b0(eVar);
            }
            xb6Var.run();
            return;
        } catch (Exception e) {
            pj4.g(e, true);
            return;
        }
        cyb.v(null, 2131747819, b0, null);
    }

    private final void g() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        xb6 xb6Var = (xb6) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.G1;
        ArrayList arrayList = launchActivity.h0;
        if (!launchActivity.isFinishing()) {
            try {
                xb6Var.run();
            } catch (Exception e) {
                pj4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.s0 != null && updates != null && !updates.chats.isEmpty()) {
                    TLRPC.Chat chat = updates.chats.get(0);
                    chat.left = false;
                    chat.kicked = false;
                    int i = this.b;
                    ep7.s1(i).k4(updates.users, false);
                    ep7.s1(i).d4(updates.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (arrayList.isEmpty() || ep7.s1(i).C(bundle, (e) y40.g(1, arrayList), null, null)) {
                        zw1 zw1Var = new zw1(bundle);
                        v18.f(i).k(v18.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.N()).T(zw1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = on6.M0(2131689472, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                eeVar.X = on6.M0(2131750641, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                eeVar.X = on6.M0(2131748761, null);
            } else {
                eeVar.X = on6.M0(2131748760, null);
            }
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
            launchActivity.F0(alertDialog$Builder);
        }
    }

    private final void h() {
        ((bi6) this.c).w((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void i() {
        dt6 dt6Var = (dt6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        pa5 pa5Var = new pa5();
        pa5Var.c = "inapp";
        pa5Var.b = str;
        arrayList.add(pa5Var.a());
        pj4.b("LoginBilling querying \"" + str + "\" product");
        yj0.h().o(arrayList, new zg(dt6Var, str, str2, str3, this.b));
    }

    private final void j() {
        Pair pair = (Pair) this.d;
        ((cc7) this.c).b.i.O(((Integer) pair.first).intValue(), (sb7) pair.second, (im6) this.e, (k57) this.f, this.b);
    }

    private final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj7.k():void");
    }

    private final void l() {
        ((View) this.d).removeOnAttachStateChangeListener((o18) this.e);
        ((v18) this.c).n((n18) this.f, this.b);
    }

    private final void m() {
        bca bcaVar = (bca) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == bcaVar.I) {
            bcaVar.d = arrayList;
            bcaVar.e = arrayList2;
            bcaVar.L = arrayList3;
            bcaVar.f.f(arrayList, null);
            bcaVar.H = false;
            bcaVar.f();
            bcaVar.F();
        }
    }

    private final void n() {
        boolean[] zArr = (boolean[]) this.d;
        yvc yvcVar = (yvc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(((TLObject) this.c) instanceof TLRPC.TL_boolTrue)) {
            if (!zArr[0]) {
                zArr[0] = true;
                yvcVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        TLRPC.User f = ztc.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            v18.f(i).k(v18.r5, f);
            ep7.s1(i).y5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            yvcVar.a(null);
        }
    }

    private final void o() {
        int i;
        int i2;
        z4b z4bVar = (z4b) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        ug7 ug7Var = (ug7) this.e;
        bf2 bf2Var = (bf2) this.f;
        int[] iArr = z4bVar.e;
        RLottieNative[] rLottieNativeArr = z4bVar.h1;
        if (z4bVar.Y0) {
            cm.f3(new x4b(z4bVar, (byte) 2));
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
                    kj4.H(ztc.w0);
                    String y2 = cm.y2(kj4.L(document, null, true, true), 0);
                    if (TextUtils.isEmpty(y2)) {
                        cm.f3(new y4b(document, i, ug7Var, bf2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i3] = RLottieNative.b(y2, iArr, null, null);
                        z4bVar.i1[i3] = iArr[0];
                    }
                }
            }
            i3++;
        }
        if (z) {
            cm.f3(new x4b(z4bVar, (byte) 3));
        } else {
            cm.f3(new e59(z4bVar, i, bf2Var, (byte) 15));
        }
    }

    private final void p() {
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        ((f71) this.c).setLoading(false);
        jz0 jz0Var = ((jz0[]) this.d)[0];
        if (jz0Var != null) {
            jz0Var.dismiss();
        }
        afb.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            d51.b0(S).V(Collections.singletonList(tLObject), on6.M0(2131744503, null), cm.V2(on6.a0(null, null, 2131744502, str)), null).k(false);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj7.run():void");
    }

    public tj7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public tj7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public tj7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public tj7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
