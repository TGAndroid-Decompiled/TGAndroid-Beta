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
public final class va7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public va7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        int[] iArr = (int[]) this.c;
        uo3 uo3Var = (uo3) this.d;
        ud4 ud4Var = (ud4) this.e;
        TLRPC.Document document = (TLRPC.Document) this.f;
        or7 f = or7.f(this.b);
        for (int i = 0; i < 3; i++) {
            f.a(uo3Var, iArr[i]);
        }
        ud4Var.Z(document, "speech_model", 3, 1);
    }

    private final void b() {
        af afVar = (af) this.f;
        String str = ((zb4) this.c).a;
        xe xeVar = new xe(afVar, (byte) 25);
        int k = bc4.k(str, this.b, (TLMethod) this.e, xeVar, 0);
        ((int[]) this.d)[0] = k;
        if (k == 0) {
            bc4.e.postRunnable(new yb4(afVar, (byte) 2), 0L);
        }
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va7.c():void");
    }

    private final void d() {
        boolean z;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        m05 m05Var = (m05) this.c;
        Context context = (Context) this.d;
        TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
        long j = m05Var.S1;
        sz4 sz4Var = new sz4(m05Var, (vhc) this.f, (byte) 2);
        boolean z2 = starGift.limited;
        boolean z3 = true;
        if (z2 && (disallowedGiftsSettings2 = m05Var.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts) {
            z = true;
        } else {
            z = true;
            z3 = false;
        }
        if (!z2 || (disallowedGiftsSettings = m05Var.R1) == null || !disallowedGiftsSettings.disallow_unique_stargifts) {
            z = false;
        }
        new xz4(m05Var, context, this.b, starGift, j, sz4Var, z3, z).show();
    }

    private final void e() {
        boolean z;
        boolean z2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        hd hdVar = (hd) this.f;
        String str = LaunchActivity.C1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.p0 != null) {
                TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
                Bundle l = et2.l("onlySelect", true);
                l.putString("importTitle", tL_messages_historyImportParsed.title);
                l.putBoolean("allowSwitchAccount", true);
                if (tL_messages_historyImportParsed.pm) {
                    l.putInt("dialogsType", 12);
                } else if (tL_messages_historyImportParsed.group) {
                    l.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = fg7.s1(i).l4.O3.f.iterator();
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
                        Iterator it2 = fg7.s1(i).l4.N3.f.iterator();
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
                    PhotoViewer.r0().A(false, true);
                } else if (o.F() && o.u().W) {
                    o.u().l(false, true);
                }
                vgb.w();
                jc5 jc5Var = jc5.o5;
                if (jc5Var != null) {
                    jc5Var.dismiss();
                }
                yv9 yv9Var = yv9.Q0;
                if (yv9Var != null) {
                    yv9Var.dismiss();
                }
                if (gl.P1()) {
                    launchActivity.p0.W(true, true);
                    launchActivity.r0.W(true, true);
                }
                yk3 yk3Var = new yk3(l);
                yk3Var.E2 = launchActivity;
                if (!gl.P1() ? !(launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof lm6)) : !(launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof lm6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.N()).U(yk3Var, z2, false);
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
                hdVar.dismiss();
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    private final void f() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        tj5 tj5Var = (tj5) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.C1;
        ArrayList arrayList = launchActivity.e0;
        if (!launchActivity.isFinishing()) {
            try {
                tj5Var.run();
            } catch (Exception e) {
                zd4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.p0 != null && updates != null && !updates.chats.isEmpty()) {
                    TLRPC.Chat chat = updates.chats.get(0);
                    chat.left = false;
                    chat.kicked = false;
                    int i = this.b;
                    fg7.s1(i).j4(updates.users, false);
                    fg7.s1(i).c4(updates.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (arrayList.isEmpty() || fg7.s1(i).C(bundle, (e) m00.g(1, arrayList), null, null)) {
                        ov1 ov1Var = new ov1(bundle);
                        or7.f(i).k(or7.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.N()).U(ov1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = ue6.M0(2131689472, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                hdVar.U = ue6.M0(2131750639, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                hdVar.U = ue6.M0(2131748822, null);
            } else {
                hdVar.U = ue6.M0(2131748821, null);
            }
            alertDialog$Builder.j(ue6.M0(2131747548, null), null);
            launchActivity.F0(alertDialog$Builder);
        }
    }

    private final void g() {
        p31 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        tj5 tj5Var = (tj5) this.f;
        String str2 = LaunchActivity.C1;
        e eVar = (e) m00.g(1, ((LaunchActivity) this.c).e0);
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
                fg7.s1(i).c4(arrayList2, false);
                fg7.s1(i).j4(arrayList, false);
                if (z && ((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    b0 = p31.b0(eVar);
                } else {
                    ?? zy0Var = new zy0(eVar, false);
                    zy0Var.P1 = -1;
                    zy0Var.T1 = "";
                    zy0Var.U1 = new ArrayList();
                    zy0Var.W1 = "";
                    zy0Var.Y1 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    zy0Var.Z1 = arrayList3;
                    zy0Var.q2 = -1;
                    zy0Var.t2 = -5;
                    zy0Var.O1 = str;
                    zy0Var.Q1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        zy0Var.T1 = tL_textWithEntities.text;
                        zy0Var.U1 = tL_textWithEntities.entities;
                        zy0Var.V1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        zy0Var.X1 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        zy0Var.X1 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        zy0Var.a2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        zy0Var.P1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().G0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                lf7 lf7Var = (lf7) arrayList4.get(i2);
                                if (lf7Var.a == zy0Var.P1) {
                                    zy0Var.T1 = lf7Var.b;
                                    zy0Var.U1 = lf7Var.c;
                                    zy0Var.V1 = lf7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    zy0Var.V0();
                    eVar.showDialog(zy0Var);
                    tj5Var.run();
                    return;
                }
            } else {
                b0 = p31.b0(eVar);
            }
            tj5Var.run();
            return;
        } catch (Exception e) {
            zd4.g(e, true);
            return;
        }
        psb.y(null, 2131747930, b0, null);
    }

    private final void h() {
        ((i96) this.c).v((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void i() {
        fk6 fk6Var = (fk6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        obj.b = "inapp";
        obj.a = str;
        arrayList.add(obj.a());
        zd4.b("LoginBilling querying \"" + str + "\" product");
        ni0.h().o(arrayList, new dg(fk6Var, str, str2, str3, this.b));
    }

    private final void j() {
        Pair pair = (Pair) this.d;
        ((i37) this.c).b.i.O(((Integer) pair.first).intValue(), (y27) pair.second, (od6) this.e, (mw6) this.f, this.b);
    }

    private final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va7.k():void");
    }

    private final void l() {
        ((View) this.d).removeOnAttachStateChangeListener((hr7) this.e);
        ((or7) this.c).n((gr7) this.f, this.b);
    }

    private final void m() {
        f0a f0aVar = (f0a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == f0aVar.F) {
            f0aVar.d = arrayList;
            f0aVar.e = arrayList2;
            f0aVar.I = arrayList3;
            f0aVar.f.f(arrayList, null);
            f0aVar.E = false;
            f0aVar.f();
            f0aVar.F();
        }
    }

    private final void n() {
        boolean[] zArr = (boolean[]) this.d;
        vhc vhcVar = (vhc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(((TLObject) this.c) instanceof TLRPC.TL_boolTrue)) {
            if (!zArr[0]) {
                zArr[0] = true;
                vhcVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        TLRPC.User f = dgc.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            or7.f(i).k(or7.p5, f);
            fg7.s1(i).x5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            vhcVar.a(null);
        }
    }

    private final void o() {
        int i;
        int i2;
        lsa lsaVar = (lsa) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        z77 z77Var = (z77) this.e;
        yc2 yc2Var = (yc2) this.f;
        int[] iArr = lsaVar.e;
        RLottieNative[] rLottieNativeArr = lsaVar.g1;
        if (lsaVar.X0) {
            gl.d3(new jsa(lsaVar, (byte) 2));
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
                    ud4.H(dgc.t0);
                    String w2 = gl.w2(ud4.L(document, null, true, true), 0);
                    if (TextUtils.isEmpty(w2)) {
                        gl.d3(new ksa(document, i, z77Var, yc2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i3] = RLottieNative.b(w2, iArr, null, null);
                        lsaVar.h1[i3] = iArr[0];
                    }
                }
            }
            i3++;
        }
        if (z) {
            gl.d3(new jsa(lsaVar, (byte) 3));
        } else {
            gl.d3(new z39(lsaVar, i, yc2Var, (byte) 12));
        }
    }

    private final void p() {
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        ((o51) this.c).setLoading(false);
        yx0 yx0Var = ((yx0[]) this.d)[0];
        if (yx0Var != null) {
            yx0Var.dismiss();
        }
        j2b.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            p31.b0(S).V(Collections.singletonList(tLObject), ue6.M0(2131744626, null), gl.T2(ue6.a0(null, null, 2131744625, str)), null).k(false);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va7.run():void");
    }

    public va7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public va7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public va7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public va7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
