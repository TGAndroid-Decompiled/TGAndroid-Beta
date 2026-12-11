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
public final class ad7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ad7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        int[] iArr = (int[]) this.c;
        wp3 wp3Var = (wp3) this.d;
        gf4 gf4Var = (gf4) this.e;
        TLRPC.Document document = (TLRPC.Document) this.f;
        ru7 f = ru7.f(this.b);
        for (int i = 0; i < 3; i++) {
            f.a(wp3Var, iArr[i]);
        }
        gf4Var.Z(document, "speech_model", 3, 1);
    }

    private final void b() {
        vf vfVar = (vf) this.f;
        String str = ((ld4) this.c).a;
        sf sfVar = new sf(vfVar, (byte) 25);
        int k = nd4.k(str, this.b, (TLMethod) this.e, sfVar, 0);
        ((int[]) this.d)[0] = k;
        if (k == 0) {
            nd4.e.postRunnable(new kd4(vfVar, (byte) 2), 0L);
        }
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad7.c():void");
    }

    private final void d() {
        boolean z;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        a35 a35Var = (a35) this.c;
        Context context = (Context) this.d;
        TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
        long j = a35Var.S1;
        g25 g25Var = new g25(a35Var, (xkc) this.f, (byte) 2);
        boolean z2 = starGift.limited;
        boolean z3 = true;
        if (z2 && (disallowedGiftsSettings2 = a35Var.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts) {
            z = true;
        } else {
            z = true;
            z3 = false;
        }
        if (!z2 || (disallowedGiftsSettings = a35Var.R1) == null || !disallowedGiftsSettings.disallow_unique_stargifts) {
            z = false;
        }
        new l25(a35Var, context, this.b, starGift, j, g25Var, z3, z).show();
    }

    private final void e() {
        boolean z;
        boolean z2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        ce ceVar = (ce) this.f;
        String str = LaunchActivity.D1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.p0 != null) {
                TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
                Bundle k = ku2.k("onlySelect", true);
                k.putString("importTitle", tL_messages_historyImportParsed.title);
                k.putBoolean("allowSwitchAccount", true);
                if (tL_messages_historyImportParsed.pm) {
                    k.putInt("dialogsType", 12);
                } else if (tL_messages_historyImportParsed.group) {
                    k.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = li7.s1(i).n4.P3.f.iterator();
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
                        Iterator it2 = li7.s1(i).n4.O3.f.iterator();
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
                    PhotoViewer.r0().A(false, true);
                } else if (o.F() && o.u().W) {
                    o.u().l(false, true);
                }
                bkb.w();
                xe5 xe5Var = xe5.o5;
                if (xe5Var != null) {
                    xe5Var.dismiss();
                }
                uy9 uy9Var = uy9.Q0;
                if (uy9Var != null) {
                    uy9Var.dismiss();
                }
                if (am.R1()) {
                    launchActivity.p0.V(true, true);
                    launchActivity.r0.V(true, true);
                }
                am3 am3Var = new am3(k);
                am3Var.E2 = launchActivity;
                if (!am.R1() ? !(launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof bp6)) : !(launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof bp6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.N()).T(am3Var, z2, false);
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
                ceVar.dismiss();
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    private final void f() {
        m41 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        b76 b76Var = (b76) this.f;
        String str2 = LaunchActivity.D1;
        e eVar = (e) j10.g(1, ((LaunchActivity) this.c).e0);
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
                li7.s1(i).d4(arrayList2, false);
                li7.s1(i).k4(arrayList, false);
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
                                qh7 qh7Var = (qh7) arrayList4.get(i2);
                                if (qh7Var.a == wz0Var.P1) {
                                    wz0Var.T1 = qh7Var.b;
                                    wz0Var.U1 = qh7Var.c;
                                    wz0Var.V1 = qh7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    wz0Var.V0();
                    eVar.showDialog(wz0Var);
                    b76Var.run();
                    return;
                }
            } else {
                b0 = m41.b0(eVar);
            }
            b76Var.run();
            return;
        } catch (Exception e) {
            lf4.g(e, true);
            return;
        }
        gwb.x(null, 2131747871, b0, null);
    }

    private final void g() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        b76 b76Var = (b76) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.D1;
        ArrayList arrayList = launchActivity.e0;
        if (!launchActivity.isFinishing()) {
            try {
                b76Var.run();
            } catch (Exception e) {
                lf4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.p0 != null && updates != null && !updates.chats.isEmpty()) {
                    TLRPC.Chat chat = updates.chats.get(0);
                    chat.left = false;
                    chat.kicked = false;
                    int i = this.b;
                    li7.s1(i).k4(updates.users, false);
                    li7.s1(i).d4(updates.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (arrayList.isEmpty() || li7.s1(i).C(bundle, (e) j10.g(1, arrayList), null, null)) {
                        hw1 hw1Var = new hw1(bundle);
                        ru7.f(i).k(ru7.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.N()).T(hw1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = jh6.M0(2131689472, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                ceVar.U = jh6.M0(2131750641, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                ceVar.U = jh6.M0(2131748806, null);
            } else {
                ceVar.U = jh6.M0(2131748805, null);
            }
            alertDialog$Builder.j(jh6.M0(2131747489, null), null);
            launchActivity.F0(alertDialog$Builder);
        }
    }

    private final void h() {
        ((wb6) this.c).w((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void i() {
        wm6 wm6Var = (wm6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        obj.b = "inapp";
        obj.a = str;
        arrayList.add(obj.a());
        lf4.b("LoginBilling querying \"" + str + "\" product");
        mj0.h().o(arrayList, new xg(wm6Var, str, str2, str3, this.b));
    }

    private final void j() {
        Pair pair = (Pair) this.d;
        ((l57) this.c).b.i.O(((Integer) pair.first).intValue(), (b57) pair.second, (dg6) this.e, (qy6) this.f, this.b);
    }

    private final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad7.k():void");
    }

    private final void l() {
        ((View) this.d).removeOnAttachStateChangeListener((ku7) this.e);
        ((ru7) this.c).n((ju7) this.f, this.b);
    }

    private final void m() {
        z2a z2aVar = (z2a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == z2aVar.F) {
            z2aVar.d = arrayList;
            z2aVar.e = arrayList2;
            z2aVar.I = arrayList3;
            z2aVar.f.f(arrayList, null);
            z2aVar.E = false;
            z2aVar.f();
            z2aVar.F();
        }
    }

    private final void n() {
        boolean[] zArr = (boolean[]) this.d;
        xkc xkcVar = (xkc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(((TLObject) this.c) instanceof TLRPC.TL_boolTrue)) {
            if (!zArr[0]) {
                zArr[0] = true;
                xkcVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        TLRPC.User f = djc.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            ru7.f(i).k(ru7.r5, f);
            li7.s1(i).y5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            xkcVar.a(null);
        }
    }

    private final void o() {
        int i;
        pva pvaVar = (pva) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        ca7 ca7Var = (ca7) this.e;
        td2 td2Var = (td2) this.f;
        int[] iArr = pvaVar.e;
        RLottieNative[] rLottieNativeArr = pvaVar.g1;
        if (pvaVar.X0) {
            am.f3(new nva(pvaVar, (byte) 2));
            return;
        }
        boolean z = false;
        int i2 = 0;
        while (true) {
            int length = rLottieNativeArr.length;
            int i3 = 14;
            i = this.b;
            if (i2 >= length) {
                break;
            }
            if (rLottieNativeArr[i2] == null) {
                if (i2 == 0) {
                    i3 = 1;
                } else if (i2 == 1) {
                    i3 = 8;
                } else if (i2 != 2) {
                    if (i2 == 3) {
                        i3 = 20;
                    } else {
                        i3 = 2;
                    }
                }
                if (i3 < tL_messages_stickerSet.documents.size()) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                    gf4.H(djc.t0);
                    String y2 = am.y2(gf4.L(document, null, true, true), 0);
                    if (TextUtils.isEmpty(y2)) {
                        am.f3(new ova(document, i, ca7Var, td2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(y2, iArr, null, null);
                        pvaVar.h1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            am.f3(new nva(pvaVar, (byte) 3));
        } else {
            am.f3(new hz8(pvaVar, i, td2Var, (byte) 14));
        }
    }

    private final void p() {
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        ((l61) this.c).setLoading(false);
        vy0 vy0Var = ((vy0[]) this.d)[0];
        if (vy0Var != null) {
            vy0Var.dismiss();
        }
        o5b.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            m41.b0(S).V(Collections.singletonList(tLObject), jh6.M0(2131744555, null), am.V2(jh6.a0(null, null, 2131744554, str)), null).k(false);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad7.run():void");
    }

    public ad7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public ad7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public ad7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public ad7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
