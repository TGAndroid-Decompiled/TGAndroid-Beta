package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va7.a():void");
    }

    private final void b() {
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
                rgb.w();
                jc5 jc5Var = jc5.o5;
                if (jc5Var != null) {
                    jc5Var.dismiss();
                }
                uv9 uv9Var = uv9.Q0;
                if (uv9Var != null) {
                    uv9Var.dismiss();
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

    private final void c() {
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
                        kr7.f(i).k(kr7.s, new Object[0]);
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
            alertDialog$Builder.j(ue6.M0(2131747550, null), null);
            launchActivity.F0(alertDialog$Builder);
        }
    }

    private final void d() {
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
        ksb.y(null, 2131747932, b0, null);
    }

    private final void e() {
        ((i96) this.c).v((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void f() {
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

    private final void g() {
        Pair pair = (Pair) this.d;
        ((i37) this.c).b.i.O(((Integer) pair.first).intValue(), (y27) pair.second, (od6) this.e, (mw6) this.f, this.b);
    }

    private final void h() {
        ((View) this.d).removeOnAttachStateChangeListener((dr7) this.e);
        ((kr7) this.c).n((cr7) this.f, this.b);
    }

    private final void i() {
        b0a b0aVar = (b0a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == b0aVar.F) {
            b0aVar.d = arrayList;
            b0aVar.e = arrayList2;
            b0aVar.I = arrayList3;
            b0aVar.f.f(arrayList, null);
            b0aVar.E = false;
            b0aVar.f();
            b0aVar.F();
        }
    }

    private final void j() {
        boolean[] zArr = (boolean[]) this.d;
        phc phcVar = (phc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(((TLObject) this.c) instanceof TLRPC.TL_boolTrue)) {
            if (!zArr[0]) {
                zArr[0] = true;
                phcVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        TLRPC.User f = yfc.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            kr7.f(i).k(kr7.p5, f);
            fg7.s1(i).x5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            phcVar.a(null);
        }
    }

    private final void k() {
        int i;
        int i2;
        hsa hsaVar = (hsa) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        z77 z77Var = (z77) this.e;
        yc2 yc2Var = (yc2) this.f;
        int[] iArr = hsaVar.e;
        RLottieNative[] rLottieNativeArr = hsaVar.g1;
        if (hsaVar.X0) {
            gl.d3(new fsa(hsaVar, (byte) 2));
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
                    ud4.H(yfc.t0);
                    String w2 = gl.w2(ud4.L(document, null, true, true), 0);
                    if (TextUtils.isEmpty(w2)) {
                        gl.d3(new gsa(document, i, z77Var, yc2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i3] = RLottieNative.b(w2, iArr, null, null);
                        hsaVar.h1[i3] = iArr[0];
                    }
                }
            }
            i3++;
        }
        if (z) {
            gl.d3(new fsa(hsaVar, (byte) 3));
        } else {
            gl.d3(new n79(hsaVar, i, yc2Var, (byte) 11));
        }
    }

    private final void l() {
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        ((o51) this.c).setLoading(false);
        yx0 yx0Var = ((yx0[]) this.d)[0];
        if (yx0Var != null) {
            yx0Var.dismiss();
        }
        f2b.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            p31.b0(S).V(Collections.singletonList(tLObject), ue6.M0(2131744628, null), gl.T2(ue6.a0(null, null, 2131744627, str)), null).k(false);
        }
    }

    private final void m() {
        int i;
        int i2;
        i8b i8bVar = (i8b) this.c;
        int i3 = this.b;
        List list = (List) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        le8 le8Var = (le8) this.f;
        if (i8bVar.J != null && !i8bVar.E) {
            Matrix matrix = new Matrix();
            matrix.postScale(1.0f / i8bVar.J.getWidth(), 1.0f / i8bVar.J.getHeight());
            matrix.postTranslate(-0.5f, -0.5f);
            matrix.postRotate(i3);
            matrix.postTranslate(0.5f, 0.5f);
            int i4 = (i3 / 90) % 2;
            Bitmap bitmap = i8bVar.J;
            if (i4 != 0) {
                matrix.postScale(bitmap.getHeight(), i8bVar.J.getWidth());
            } else {
                matrix.postScale(bitmap.getWidth(), i8bVar.J.getHeight());
            }
            if (list.isEmpty()) {
                f8b f8bVar = new f8b(i8bVar);
                f8bVar.h.set(0.0f, 0.0f, i8bVar.J.getWidth(), i8bVar.J.getHeight());
                f8bVar.i.set(f8bVar.h);
                matrix.mapRect(f8bVar.i);
                f8bVar.c = i3;
                Bitmap e = i8bVar.e(0, 0, i8bVar.J, false);
                f8bVar.d = e;
                if (e == null) {
                    zd4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                    return;
                }
                f8bVar.f = f8bVar.g();
                i8b.d(f8bVar, i8bVar.U, i8bVar.V);
                i8bVar.P = f8bVar.j;
                i8bVar.Q = f8bVar.k;
                arrayList.add(f8bVar);
                gl.d3(new dxa(i8bVar, arrayList, le8Var, f8bVar, (byte) 5));
                i8bVar.F = f8bVar;
                i8bVar.E = true;
                i8bVar.y = false;
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                h8b h8bVar = (h8b) list.get(i5);
                f8b f8bVar2 = new f8b(i8bVar);
                f8bVar2.h.set(h8bVar.b, h8bVar.c, i + h8bVar.d, i2 + h8bVar.e);
                f8bVar2.i.set(f8bVar2.h);
                matrix.mapRect(f8bVar2.i);
                f8bVar2.c = i3;
                Bitmap e2 = i8bVar.e(h8bVar.b, h8bVar.c, h8bVar.a, false);
                f8bVar2.d = e2;
                if (e2 != null) {
                    f8bVar2.f = f8bVar2.g();
                    i8b.d(f8bVar2, i8bVar.U, i8bVar.V);
                    i8bVar.P = f8bVar2.j;
                    i8bVar.Q = f8bVar2.k;
                    arrayList.add(f8bVar2);
                }
            }
            i8bVar.F = null;
            i8bVar.E = true;
            i8bVar.y = false;
            gl.d3(new v1b(i8bVar, arrayList, (byte) 4));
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
