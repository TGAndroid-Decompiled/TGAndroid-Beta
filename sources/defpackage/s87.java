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
public final class s87 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public s87(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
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
                Bundle l = ks2.l("onlySelect", true);
                l.putString("importTitle", tL_messages_historyImportParsed.title);
                l.putBoolean("allowSwitchAccount", true);
                if (tL_messages_historyImportParsed.pm) {
                    l.putInt("dialogsType", 12);
                } else if (tL_messages_historyImportParsed.group) {
                    l.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = ce7.s1(i).l4.N3.f.iterator();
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
                        Iterator it2 = ce7.s1(i).l4.M3.f.iterator();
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
                } else if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
                    PhotoViewer.q0().A(false, true);
                } else if (o.F() && o.u().W) {
                    o.u().l(false, true);
                }
                jeb.w();
                ha5 ha5Var = ha5.s5;
                if (ha5Var != null) {
                    ha5Var.dismiss();
                }
                ot9 ot9Var = ot9.Q0;
                if (ot9Var != null) {
                    ot9Var.dismiss();
                }
                if (gl.P1()) {
                    launchActivity.p0.W(true, true);
                    launchActivity.r0.W(true, true);
                }
                dk3 dk3Var = new dk3(l);
                dk3Var.E2 = launchActivity;
                if (!gl.P1() ? !(launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof kk6)) : !(launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof kk6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.N()).U(dk3Var, z2, false);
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
                yc4.g(e, true);
            }
        }
    }

    private final void b() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        sh5 sh5Var = (sh5) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.C1;
        ArrayList arrayList = launchActivity.e0;
        if (!launchActivity.isFinishing()) {
            try {
                sh5Var.run();
            } catch (Exception e) {
                yc4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.p0 != null && updates != null && !updates.chats.isEmpty()) {
                    TLRPC.Chat chat = updates.chats.get(0);
                    chat.left = false;
                    chat.kicked = false;
                    int i = this.b;
                    ce7.s1(i).j4(updates.users, false);
                    ce7.s1(i).c4(updates.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (arrayList.isEmpty() || ce7.s1(i).C(bundle, (e) b00.g(1, arrayList), null, null)) {
                        cv1 cv1Var = new cv1(bundle);
                        ep7.f(i).k(ep7.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.N()).U(cv1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = sc6.M0(2131689472, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                hdVar.U = sc6.M0(2131750639, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                hdVar.U = sc6.M0(2131748822, null);
            } else {
                hdVar.U = sc6.M0(2131748821, null);
            }
            alertDialog$Builder.j(sc6.M0(2131747550, null), null);
            launchActivity.F0(alertDialog$Builder);
        }
    }

    private final void c() {
        e31 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        sh5 sh5Var = (sh5) this.f;
        String str2 = LaunchActivity.C1;
        e eVar = (e) b00.g(1, ((LaunchActivity) this.c).e0);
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
                ce7.s1(i).c4(arrayList2, false);
                ce7.s1(i).j4(arrayList, false);
                if (z && ((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    b0 = e31.b0(eVar);
                } else {
                    ?? oy0Var = new oy0(eVar, false);
                    oy0Var.T1 = -1;
                    oy0Var.X1 = "";
                    oy0Var.Y1 = new ArrayList();
                    oy0Var.a2 = "";
                    oy0Var.c2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    oy0Var.d2 = arrayList3;
                    oy0Var.u2 = -1;
                    oy0Var.x2 = -5;
                    oy0Var.S1 = str;
                    oy0Var.U1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        oy0Var.X1 = tL_textWithEntities.text;
                        oy0Var.Y1 = tL_textWithEntities.entities;
                        oy0Var.Z1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        oy0Var.b2 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        oy0Var.b2 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        oy0Var.e2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        oy0Var.T1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().G0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                id7 id7Var = (id7) arrayList4.get(i2);
                                if (id7Var.a == oy0Var.T1) {
                                    oy0Var.X1 = id7Var.b;
                                    oy0Var.Y1 = id7Var.c;
                                    oy0Var.Z1 = id7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    oy0Var.b1();
                    eVar.showDialog(oy0Var);
                    sh5Var.run();
                    return;
                }
            } else {
                b0 = e31.b0(eVar);
            }
            sh5Var.run();
            return;
        } catch (Exception e) {
            yc4.g(e, true);
            return;
        }
        mqb.x(null, 2131747932, b0, null);
    }

    private final void d() {
        ((h76) this.c).v((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void e() {
        ei6 ei6Var = (ei6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        obj.b = "inapp";
        obj.a = str;
        arrayList.add(obj.a());
        yc4.b("LoginBilling querying \"" + str + "\" product");
        di0.h().o(arrayList, new dg(ei6Var, str, str2, str3, this.b));
    }

    private final void f() {
        Pair pair = (Pair) this.d;
        ((j17) this.c).b.i.O(((Integer) pair.first).intValue(), (z07) pair.second, (nb6) this.e, (nu6) this.f, this.b);
    }

    private final void g() {
        ((View) this.d).removeOnAttachStateChangeListener((xo7) this.e);
        ((ep7) this.c).n((wo7) this.f, this.b);
    }

    private final void h() {
        vx9 vx9Var = (vx9) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == vx9Var.F) {
            vx9Var.d = arrayList;
            vx9Var.e = arrayList2;
            vx9Var.I = arrayList3;
            vx9Var.f.f(arrayList, null);
            vx9Var.E = false;
            vx9Var.f();
            vx9Var.F();
        }
    }

    private final void i() {
        boolean[] zArr = (boolean[]) this.d;
        gfc gfcVar = (gfc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(((TLObject) this.c) instanceof TLRPC.TL_boolTrue)) {
            if (!zArr[0]) {
                zArr[0] = true;
                gfcVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        TLRPC.User f = pdc.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            ep7.f(i).k(ep7.p5, f);
            ce7.s1(i).x5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            gfcVar.a(null);
        }
    }

    private final void j() {
        int i;
        int i2;
        ypa ypaVar = (ypa) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        y57 y57Var = (y57) this.e;
        ec2 ec2Var = (ec2) this.f;
        int[] iArr = ypaVar.e;
        RLottieNative[] rLottieNativeArr = ypaVar.g1;
        if (ypaVar.X0) {
            gl.d3(new wpa(ypaVar, (byte) 2));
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
                    tc4.H(pdc.t0);
                    String w2 = gl.w2(tc4.K(document, null, true, true), 0);
                    if (TextUtils.isEmpty(w2)) {
                        gl.d3(new xpa(document, i, y57Var, ec2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i3] = RLottieNative.b(w2, iArr, null, null);
                        ypaVar.h1[i3] = iArr[0];
                    }
                }
            }
            i3++;
        }
        if (z) {
            gl.d3(new wpa(ypaVar, (byte) 3));
        } else {
            gl.d3(new i59(ypaVar, i, ec2Var, (byte) 11));
        }
    }

    private final void k() {
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        ((d51) this.c).setLoading(false);
        nx0 nx0Var = ((nx0[]) this.d)[0];
        if (nx0Var != null) {
            nx0Var.dismiss();
        }
        wza.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            e31.b0(S).V(Collections.singletonList(tLObject), sc6.M0(2131744628, null), gl.T2(sc6.a0(null, null, 2131744627, str)), null).k(false);
        }
    }

    private final void l() {
        int i;
        int i2;
        a6b a6bVar = (a6b) this.c;
        int i3 = this.b;
        List list = (List) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ec8 ec8Var = (ec8) this.f;
        if (a6bVar.J != null && !a6bVar.E) {
            Matrix matrix = new Matrix();
            matrix.postScale(1.0f / a6bVar.J.getWidth(), 1.0f / a6bVar.J.getHeight());
            matrix.postTranslate(-0.5f, -0.5f);
            matrix.postRotate(i3);
            matrix.postTranslate(0.5f, 0.5f);
            int i4 = (i3 / 90) % 2;
            Bitmap bitmap = a6bVar.J;
            if (i4 != 0) {
                matrix.postScale(bitmap.getHeight(), a6bVar.J.getWidth());
            } else {
                matrix.postScale(bitmap.getWidth(), a6bVar.J.getHeight());
            }
            if (list.isEmpty()) {
                x5b x5bVar = new x5b(a6bVar);
                x5bVar.h.set(0.0f, 0.0f, a6bVar.J.getWidth(), a6bVar.J.getHeight());
                x5bVar.i.set(x5bVar.h);
                matrix.mapRect(x5bVar.i);
                x5bVar.c = i3;
                Bitmap e = a6bVar.e(0, 0, a6bVar.J, false);
                x5bVar.d = e;
                if (e == null) {
                    yc4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                    return;
                }
                x5bVar.f = x5bVar.g();
                a6b.d(x5bVar, a6bVar.U, a6bVar.V);
                a6bVar.P = x5bVar.j;
                a6bVar.Q = x5bVar.k;
                arrayList.add(x5bVar);
                gl.d3(new uua(a6bVar, arrayList, ec8Var, x5bVar, (byte) 5));
                a6bVar.F = x5bVar;
                a6bVar.E = true;
                a6bVar.y = false;
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                z5b z5bVar = (z5b) list.get(i5);
                x5b x5bVar2 = new x5b(a6bVar);
                x5bVar2.h.set(z5bVar.b, z5bVar.c, i + z5bVar.d, i2 + z5bVar.e);
                x5bVar2.i.set(x5bVar2.h);
                matrix.mapRect(x5bVar2.i);
                x5bVar2.c = i3;
                Bitmap e2 = a6bVar.e(z5bVar.b, z5bVar.c, z5bVar.a, false);
                x5bVar2.d = e2;
                if (e2 != null) {
                    x5bVar2.f = x5bVar2.g();
                    a6b.d(x5bVar2, a6bVar.U, a6bVar.V);
                    a6bVar.P = x5bVar2.j;
                    a6bVar.Q = x5bVar2.k;
                    arrayList.add(x5bVar2);
                }
            }
            a6bVar.F = null;
            a6bVar.E = true;
            a6bVar.y = false;
            gl.d3(new h0b(a6bVar, arrayList, (byte) 3));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s87.run():void");
    }

    public s87(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public s87(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public s87(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public s87(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
