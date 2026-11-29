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
public final class o97 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public o97(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o97.a():void");
    }

    private final void b() {
        boolean z;
        boolean z2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        ie ieVar = (ie) this.f;
        String str = LaunchActivity.C1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.p0 != null) {
                TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
                Bundle l = ht2.l("onlySelect", true);
                l.putString("importTitle", tL_messages_historyImportParsed.title);
                l.putBoolean("allowSwitchAccount", true);
                if (tL_messages_historyImportParsed.pm) {
                    l.putInt("dialogsType", 12);
                } else if (tL_messages_historyImportParsed.group) {
                    l.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = ye7.t1(i).m4.N3.f.iterator();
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
                        Iterator it2 = ye7.t1(i).m4.M3.f.iterator();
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
                seb.w();
                db5 db5Var = db5.s5;
                if (db5Var != null) {
                    db5Var.dismiss();
                }
                wt9 wt9Var = wt9.Q0;
                if (wt9Var != null) {
                    wt9Var.dismiss();
                }
                if (hm.O1()) {
                    launchActivity.p0.W(true, true);
                    launchActivity.r0.W(true, true);
                }
                bl3 bl3Var = new bl3(l);
                bl3Var.E2 = launchActivity;
                if (!hm.O1() ? !(launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof fl6)) : !(launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof fl6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.N()).U(bl3Var, z2, false);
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
                ieVar.dismiss();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    private final void c() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        hi5 hi5Var = (hi5) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.C1;
        ArrayList arrayList = launchActivity.e0;
        if (!launchActivity.isFinishing()) {
            try {
                hi5Var.run();
            } catch (Exception e) {
                fd4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.p0 != null && updates != null && !updates.chats.isEmpty()) {
                    TLRPC.Chat chat = updates.chats.get(0);
                    chat.left = false;
                    chat.kicked = false;
                    int i = this.b;
                    ye7.t1(i).k4(updates.users, false);
                    ye7.t1(i).d4(updates.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (arrayList.isEmpty() || ye7.t1(i).C(bundle, (e) b10.g(1, arrayList), null, null)) {
                        zv1 zv1Var = new zv1(bundle);
                        op7.f(i).k(op7.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.N()).U(zv1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = nd6.M0(2131689472, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                ieVar.U = nd6.M0(2131750615, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                ieVar.U = nd6.M0(2131748798, null);
            } else {
                ieVar.U = nd6.M0(2131748797, null);
            }
            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
            launchActivity.F0(alertDialog$Builder);
        }
    }

    private final void d() {
        d41 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        hi5 hi5Var = (hi5) this.f;
        String str2 = LaunchActivity.C1;
        e eVar = (e) b10.g(1, ((LaunchActivity) this.c).e0);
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
                ye7.t1(i).d4(arrayList2, false);
                ye7.t1(i).k4(arrayList, false);
                if (z && ((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    b0 = d41.b0(eVar);
                } else {
                    ?? nz0Var = new nz0(eVar, false);
                    nz0Var.T1 = -1;
                    nz0Var.X1 = "";
                    nz0Var.Y1 = new ArrayList();
                    nz0Var.a2 = "";
                    nz0Var.c2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    nz0Var.d2 = arrayList3;
                    nz0Var.u2 = -1;
                    nz0Var.x2 = -5;
                    nz0Var.S1 = str;
                    nz0Var.U1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        nz0Var.X1 = tL_textWithEntities.text;
                        nz0Var.Y1 = tL_textWithEntities.entities;
                        nz0Var.Z1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        nz0Var.b2 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        nz0Var.b2 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        nz0Var.e2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        nz0Var.T1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().G0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                ee7 ee7Var = (ee7) arrayList4.get(i2);
                                if (ee7Var.a == nz0Var.T1) {
                                    nz0Var.X1 = ee7Var.b;
                                    nz0Var.Y1 = ee7Var.c;
                                    nz0Var.Z1 = ee7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    nz0Var.b1();
                    eVar.showDialog(nz0Var);
                    hi5Var.run();
                    return;
                }
            } else {
                b0 = d41.b0(eVar);
            }
            hi5Var.run();
            return;
        } catch (Exception e) {
            fd4.g(e, true);
            return;
        }
        yqb.x(null, 2131747908, b0, null);
    }

    private final void e() {
        ((c86) this.c).v((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void f() {
        bj6 bj6Var = (bj6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        obj.b = "inapp";
        obj.a = str;
        arrayList.add(obj.a());
        fd4.b("LoginBilling querying \"" + str + "\" product");
        dj0.h().o(arrayList, new eh(bj6Var, str, str2, str3, this.b));
    }

    private final void g() {
        Pair pair = (Pair) this.d;
        ((c27) this.c).b.i.O(((Integer) pair.first).intValue(), (s17) pair.second, (ic6) this.e, (hv6) this.f, this.b);
    }

    private final void h() {
        ((View) this.d).removeOnAttachStateChangeListener((hp7) this.e);
        ((op7) this.c).n((gp7) this.f, this.b);
    }

    private final void i() {
        dy9 dy9Var = (dy9) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == dy9Var.F) {
            dy9Var.d = arrayList;
            dy9Var.e = arrayList2;
            dy9Var.I = arrayList3;
            dy9Var.f.f(arrayList, null);
            dy9Var.E = false;
            dy9Var.f();
            dy9Var.F();
        }
    }

    private final void j() {
        boolean[] zArr = (boolean[]) this.d;
        rfc rfcVar = (rfc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(((TLObject) this.c) instanceof TLRPC.TL_boolTrue)) {
            if (!zArr[0]) {
                zArr[0] = true;
                rfcVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        TLRPC.User f = aec.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            op7.f(i).k(op7.p5, f);
            ye7.t1(i).y5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            rfcVar.a(null);
        }
    }

    private final void k() {
        int i;
        int i2;
        hqa hqaVar = (hqa) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        s67 s67Var = (s67) this.e;
        bd2 bd2Var = (bd2) this.f;
        int[] iArr = hqaVar.e;
        RLottieNative[] rLottieNativeArr = hqaVar.g1;
        if (hqaVar.X0) {
            hm.c3(new fqa(hqaVar, (byte) 2));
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
                    ad4.G(aec.t0);
                    String v2 = hm.v2(ad4.J(document, null, true, true), 0);
                    if (TextUtils.isEmpty(v2)) {
                        hm.c3(new gqa(document, i, s67Var, bd2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i3] = RLottieNative.b(v2, iArr, null, null);
                        hqaVar.h1[i3] = iArr[0];
                    }
                }
            }
            i3++;
        }
        if (z) {
            hm.c3(new fqa(hqaVar, (byte) 3));
        } else {
            hm.c3(new p59(hqaVar, i, bd2Var, (byte) 11));
        }
    }

    private final void l() {
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        ((c61) this.c).setLoading(false);
        my0 my0Var = ((my0[]) this.d)[0];
        if (my0Var != null) {
            my0Var.dismiss();
        }
        e0b.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            d41.b0(S).V(Collections.singletonList(tLObject), nd6.M0(2131744604, null), hm.S2(nd6.a0(null, null, 2131744603, str)), null).k(false);
        }
    }

    private final void m() {
        int i;
        int i2;
        h6b h6bVar = (h6b) this.c;
        int i3 = this.b;
        List list = (List) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        nc8 nc8Var = (nc8) this.f;
        if (h6bVar.J != null && !h6bVar.E) {
            Matrix matrix = new Matrix();
            matrix.postScale(1.0f / h6bVar.J.getWidth(), 1.0f / h6bVar.J.getHeight());
            matrix.postTranslate(-0.5f, -0.5f);
            matrix.postRotate(i3);
            matrix.postTranslate(0.5f, 0.5f);
            int i4 = (i3 / 90) % 2;
            Bitmap bitmap = h6bVar.J;
            if (i4 != 0) {
                matrix.postScale(bitmap.getHeight(), h6bVar.J.getWidth());
            } else {
                matrix.postScale(bitmap.getWidth(), h6bVar.J.getHeight());
            }
            if (list.isEmpty()) {
                e6b e6bVar = new e6b(h6bVar);
                e6bVar.h.set(0.0f, 0.0f, h6bVar.J.getWidth(), h6bVar.J.getHeight());
                e6bVar.i.set(e6bVar.h);
                matrix.mapRect(e6bVar.i);
                e6bVar.c = i3;
                Bitmap e = h6bVar.e(0, 0, h6bVar.J, false);
                e6bVar.d = e;
                if (e == null) {
                    fd4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                    return;
                }
                e6bVar.f = e6bVar.g();
                h6b.d(e6bVar, h6bVar.U, h6bVar.V);
                h6bVar.P = e6bVar.j;
                h6bVar.Q = e6bVar.k;
                arrayList.add(e6bVar);
                hm.c3(new gwa((Object) h6bVar, arrayList, (Object) nc8Var, (Object) e6bVar, (byte) 4));
                h6bVar.F = e6bVar;
                h6bVar.E = true;
                h6bVar.y = false;
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                g6b g6bVar = (g6b) list.get(i5);
                e6b e6bVar2 = new e6b(h6bVar);
                e6bVar2.h.set(g6bVar.b, g6bVar.c, i + g6bVar.d, i2 + g6bVar.e);
                e6bVar2.i.set(e6bVar2.h);
                matrix.mapRect(e6bVar2.i);
                e6bVar2.c = i3;
                Bitmap e2 = h6bVar.e(g6bVar.b, g6bVar.c, g6bVar.a, false);
                e6bVar2.d = e2;
                if (e2 != null) {
                    e6bVar2.f = e6bVar2.g();
                    h6b.d(e6bVar2, h6bVar.U, h6bVar.V);
                    h6bVar.P = e6bVar2.j;
                    h6bVar.Q = e6bVar2.k;
                    arrayList.add(e6bVar2);
                }
            }
            h6bVar.F = null;
            h6bVar.E = true;
            h6bVar.y = false;
            hm.c3(new e5b(h6bVar, arrayList, (byte) 1));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o97.run():void");
    }

    public o97(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public o97(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public o97(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public o97(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
