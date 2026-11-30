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
public final class u97 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public u97(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u97.a():void");
    }

    private final void b() {
        boolean z;
        boolean z2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        id idVar = (id) this.f;
        String str = LaunchActivity.C1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.p0 != null) {
                TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
                Bundle l = ls2.l("onlySelect", true);
                l.putString("importTitle", tL_messages_historyImportParsed.title);
                l.putBoolean("allowSwitchAccount", true);
                if (tL_messages_historyImportParsed.pm) {
                    l.putInt("dialogsType", 12);
                } else if (tL_messages_historyImportParsed.group) {
                    l.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = ef7.s1(i).l4.O3.f.iterator();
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
                        Iterator it2 = ef7.s1(i).l4.N3.f.iterator();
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
                qfb.w();
                lb5 lb5Var = lb5.s5;
                if (lb5Var != null) {
                    lb5Var.dismiss();
                }
                vu9 vu9Var = vu9.Q0;
                if (vu9Var != null) {
                    vu9Var.dismiss();
                }
                if (hl.P1()) {
                    launchActivity.p0.W(true, true);
                    launchActivity.r0.W(true, true);
                }
                gk3 gk3Var = new gk3(l);
                gk3Var.E2 = launchActivity;
                if (!hl.P1() ? !(launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof ol6)) : !(launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof ol6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.N()).U(gk3Var, z2, false);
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
                idVar.dismiss();
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    private final void c() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        qi5 qi5Var = (qi5) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.C1;
        ArrayList arrayList = launchActivity.e0;
        if (!launchActivity.isFinishing()) {
            try {
                qi5Var.run();
            } catch (Exception e) {
                ed4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.p0 != null && updates != null && !updates.chats.isEmpty()) {
                    TLRPC.Chat chat = updates.chats.get(0);
                    chat.left = false;
                    chat.kicked = false;
                    int i = this.b;
                    ef7.s1(i).j4(updates.users, false);
                    ef7.s1(i).c4(updates.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (arrayList.isEmpty() || ef7.s1(i).C(bundle, (e) b00.g(1, arrayList), null, null)) {
                        cv1 cv1Var = new cv1(bundle);
                        lq7.f(i).k(lq7.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.N()).U(cv1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = xd6.M0(2131689472, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                idVar.U = xd6.M0(2131750639, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                idVar.U = xd6.M0(2131748822, null);
            } else {
                idVar.U = xd6.M0(2131748821, null);
            }
            alertDialog$Builder.j(xd6.M0(2131747550, null), null);
            launchActivity.F0(alertDialog$Builder);
        }
    }

    private final void d() {
        e31 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        qi5 qi5Var = (qi5) this.f;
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
                ef7.s1(i).c4(arrayList2, false);
                ef7.s1(i).j4(arrayList, false);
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
                                ke7 ke7Var = (ke7) arrayList4.get(i2);
                                if (ke7Var.a == oy0Var.T1) {
                                    oy0Var.X1 = ke7Var.b;
                                    oy0Var.Y1 = ke7Var.c;
                                    oy0Var.Z1 = ke7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    oy0Var.b1();
                    eVar.showDialog(oy0Var);
                    qi5Var.run();
                    return;
                }
            } else {
                b0 = e31.b0(eVar);
            }
            qi5Var.run();
            return;
        } catch (Exception e) {
            ed4.g(e, true);
            return;
        }
        irb.y(null, 2131747932, b0, null);
    }

    private final void e() {
        ((k86) this.c).v((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void f() {
        jj6 jj6Var = (jj6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        obj.b = "inapp";
        obj.a = str;
        arrayList.add(obj.a());
        ed4.b("LoginBilling querying \"" + str + "\" product");
        di0.h().o(arrayList, new eg(jj6Var, str, str2, str3, this.b));
    }

    private final void g() {
        Pair pair = (Pair) this.d;
        ((k27) this.c).b.i.O(((Integer) pair.first).intValue(), (a27) pair.second, (rc6) this.e, (pv6) this.f, this.b);
    }

    private final void h() {
        ((View) this.d).removeOnAttachStateChangeListener((eq7) this.e);
        ((lq7) this.c).n((dq7) this.f, this.b);
    }

    private final void i() {
        cz9 cz9Var = (cz9) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == cz9Var.F) {
            cz9Var.d = arrayList;
            cz9Var.e = arrayList2;
            cz9Var.I = arrayList3;
            cz9Var.f.f(arrayList, null);
            cz9Var.E = false;
            cz9Var.f();
            cz9Var.F();
        }
    }

    private final void j() {
        boolean[] zArr = (boolean[]) this.d;
        ngc ngcVar = (ngc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(((TLObject) this.c) instanceof TLRPC.TL_boolTrue)) {
            if (!zArr[0]) {
                zArr[0] = true;
                ngcVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        TLRPC.User f = wec.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            lq7.f(i).k(lq7.p5, f);
            ef7.s1(i).x5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            ngcVar.a(null);
        }
    }

    private final void k() {
        int i;
        int i2;
        gra graVar = (gra) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        a77 a77Var = (a77) this.e;
        fc2 fc2Var = (fc2) this.f;
        int[] iArr = graVar.e;
        RLottieNative[] rLottieNativeArr = graVar.g1;
        if (graVar.X0) {
            hl.d3(new era(graVar, (byte) 2));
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
                    zc4.H(wec.t0);
                    String w2 = hl.w2(zc4.K(document, null, true, true), 0);
                    if (TextUtils.isEmpty(w2)) {
                        hl.d3(new fra(document, i, a77Var, fc2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i3] = RLottieNative.b(w2, iArr, null, null);
                        graVar.h1[i3] = iArr[0];
                    }
                }
            }
            i3++;
        }
        if (z) {
            hl.d3(new era(graVar, (byte) 3));
        } else {
            hl.d3(new o69(graVar, i, fc2Var, (byte) 11));
        }
    }

    private final void l() {
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        ((d51) this.c).setLoading(false);
        nx0 nx0Var = ((nx0[]) this.d)[0];
        if (nx0Var != null) {
            nx0Var.dismiss();
        }
        e1b.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            e31.b0(S).V(Collections.singletonList(tLObject), xd6.M0(2131744628, null), hl.T2(xd6.a0(null, null, 2131744627, str)), null).k(false);
        }
    }

    private final void m() {
        int i;
        int i2;
        g7b g7bVar = (g7b) this.c;
        int i3 = this.b;
        List list = (List) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ld8 ld8Var = (ld8) this.f;
        if (g7bVar.J != null && !g7bVar.E) {
            Matrix matrix = new Matrix();
            matrix.postScale(1.0f / g7bVar.J.getWidth(), 1.0f / g7bVar.J.getHeight());
            matrix.postTranslate(-0.5f, -0.5f);
            matrix.postRotate(i3);
            matrix.postTranslate(0.5f, 0.5f);
            int i4 = (i3 / 90) % 2;
            Bitmap bitmap = g7bVar.J;
            if (i4 != 0) {
                matrix.postScale(bitmap.getHeight(), g7bVar.J.getWidth());
            } else {
                matrix.postScale(bitmap.getWidth(), g7bVar.J.getHeight());
            }
            if (list.isEmpty()) {
                d7b d7bVar = new d7b(g7bVar);
                d7bVar.h.set(0.0f, 0.0f, g7bVar.J.getWidth(), g7bVar.J.getHeight());
                d7bVar.i.set(d7bVar.h);
                matrix.mapRect(d7bVar.i);
                d7bVar.c = i3;
                Bitmap e = g7bVar.e(0, 0, g7bVar.J, false);
                d7bVar.d = e;
                if (e == null) {
                    ed4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                    return;
                }
                d7bVar.f = d7bVar.g();
                g7b.d(d7bVar, g7bVar.U, g7bVar.V);
                g7bVar.P = d7bVar.j;
                g7bVar.Q = d7bVar.k;
                arrayList.add(d7bVar);
                hl.d3(new cwa(g7bVar, arrayList, ld8Var, d7bVar, (byte) 5));
                g7bVar.F = d7bVar;
                g7bVar.E = true;
                g7bVar.y = false;
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                f7b f7bVar = (f7b) list.get(i5);
                d7b d7bVar2 = new d7b(g7bVar);
                d7bVar2.h.set(f7bVar.b, f7bVar.c, i + f7bVar.d, i2 + f7bVar.e);
                d7bVar2.i.set(d7bVar2.h);
                matrix.mapRect(d7bVar2.i);
                d7bVar2.c = i3;
                Bitmap e2 = g7bVar.e(f7bVar.b, f7bVar.c, f7bVar.a, false);
                d7bVar2.d = e2;
                if (e2 != null) {
                    d7bVar2.f = d7bVar2.g();
                    g7b.d(d7bVar2, g7bVar.U, g7bVar.V);
                    g7bVar.P = d7bVar2.j;
                    g7bVar.Q = d7bVar2.k;
                    arrayList.add(d7bVar2);
                }
            }
            g7bVar.F = null;
            g7bVar.E = true;
            g7bVar.y = false;
            hl.d3(new u0b(g7bVar, arrayList, (byte) 4));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u97.run():void");
    }

    public u97(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public u97(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public u97(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public u97(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
