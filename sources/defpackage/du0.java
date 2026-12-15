package defpackage;

import android.os.SystemClock;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class du0 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public du0(yfb yfbVar, TLRPC.TL_error tL_error, boolean z, long j, qmc qmcVar, rxb rxbVar) {
        this.a = (byte) 9;
        this.d = yfbVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = qmcVar;
        this.h = rxbVar;
    }

    @Override
    public final void run() {
        bn bnVar;
        SpannableStringBuilder V2;
        m41 j;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ju0 ju0Var = (ju0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j2 = this.b;
                ju0Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.E = password;
                    TwoStepVerificationActivity.g0(password);
                    ju0Var.q0(z, j2, twoStepVerificationActivity.f0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                vw3 vw3Var = (vw3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j3 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ((xz1) this.d).a;
                if (vw3Var != null) {
                    int selectionEnd = vw3Var.getSelectionEnd();
                    if (selectionEnd < 0) {
                        selectionEnd = 0;
                    }
                    try {
                        try {
                            chatActivityEnterView.H3 = (byte) 2;
                            if (str == null) {
                                str = "😀";
                            }
                            SpannableString spannableString = new SpannableString(str);
                            if (document != null) {
                                bnVar = new bn(document, vw3Var.getPaint().getFontMetricsInt());
                            } else {
                                bnVar = new bn(j3, vw3Var.getPaint().getFontMetricsInt());
                            }
                            if (!z2) {
                                bnVar.fromEmojiKeyboard = true;
                            }
                            bnVar.cacheType = qm.f();
                            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                            vw3Var.setText(vw3Var.getText().insert(selectionEnd, spannableString));
                            vw3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.H3 = (byte) 0;
                    }
                }
                return;
            case 2:
                sf5 sf5Var = (sf5) this.d;
                de[] deVarArr = (de[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.b;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) this.h;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    sf5Var.m1(null, j4, 3);
                    return;
                } else {
                    dk.c0(sf5Var.a, tL_error2, (e) sf5Var.X1.N().getFragmentStack().get(sf5Var.X1.N().getFragmentStack().size() - 1), invitetogroupcall, new Object[0]);
                    return;
                }
            case 3:
                sc6 sc6Var = (sc6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j5 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = sc6Var.b;
                sc6Var.c();
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    ij7.s1(i2).k4(tL_contacts_resolvedPeer.users, false);
                    ij7.s1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = ij7.s1(i2).X1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                    if (X1 != null) {
                        j4d j4dVar = new j4d(X1);
                        j4dVar.s = j5;
                        j4dVar.h0 = str2;
                        j4dVar.i0 = z4;
                        j4dVar.g0 = true;
                        sc6Var.v(j4dVar, false);
                        return;
                    }
                    return;
                } else if (tL_error3 != null) {
                    sc6.d().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 4:
                ij7 ij7Var = (ij7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                ro6 ro6Var = (ro6) this.f;
                long j6 = this.b;
                ej7 ej7Var = (ej7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    ro6Var.l(j6);
                    return;
                }
                SystemClock.elapsedRealtime();
                ej7Var.a = tL_channels_sendAsPeers;
                ij7Var.getNotificationCenter().k(16, Long.valueOf(j6), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                bf8 bf8Var = (bf8) this.d;
                final ij7 ij7Var2 = (ij7) this.e;
                final long j7 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                ij7Var2.O1().l0(j7, z6, false);
                r37 r37Var = new r37((byte) 9, false);
                r37Var.b = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        ij7 ij7Var3 = ij7Var2;
                        switch (b2) {
                            case 0:
                                ij7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                ij7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                r37Var.c = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        ij7 ij7Var3 = ij7Var2;
                        switch (b2) {
                            case 0:
                                ij7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                ij7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                if (!z6) {
                    V2 = bm.V2(fi6.a0(null, null, 2131744318, by2.m(10, str3, null)));
                } else {
                    V2 = bm.V2(fi6.a0(null, null, 2131744319, by2.m(10, str3, null)));
                }
                e41 V = new m41(bf8Var.E0, bf8Var.c0).V(Arrays.asList(tLObject3), V2, null, r37Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                a09 a09Var = (a09) this.d;
                long j8 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                ProfileActivity profileActivity = a09Var.b;
                xf2 xf2Var = new xf2(profileActivity.e1, -j8, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                xf2Var.Y0 = new zz8(a09Var, (nm3) this.h);
                profileActivity.presentFragment(xf2Var);
                return;
            case 7:
                p4b p4bVar = (p4b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                y15 y15Var = (y15) this.h;
                s6b s6bVar = p4bVar.A2;
                if (y15Var != null) {
                    j = new m41(y15Var.c, p4bVar.H0);
                } else {
                    j = p4bVar.j();
                }
                s18.e(p4bVar.getContext(), p4bVar.a, tL_starGiftUnique, j9, tL_textWithEntities, !z8, p4bVar.H0, new k1b(p4bVar, y15Var, (byte) 1), j, new l1b(p4bVar, y15Var, (byte) 1), new m1b(s6bVar, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                a7b a7bVar = (a7b) this.d;
                qmc qmcVar = (qmc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j10 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (!a7bVar.e) {
                    a7b.c("NO_BALANCE");
                    qmcVar.a(null);
                    return;
                }
                a7bVar.E(starGift, j10, tL_textWithEntities2, z9, qmcVar);
                return;
            case 9:
                yfb yfbVar = (yfb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j11 = this.b;
                qmc qmcVar2 = (qmc) this.f;
                rxb rxbVar = (rxb) this.h;
                if (tL_error4 != null) {
                    if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                        if (z10) {
                            ij7 s1 = ij7.s1(yfbVar.a);
                            s1.G0().a(j11, new qec(yfbVar, qmcVar2, s1, j11, (byte) 9));
                            return;
                        }
                        qmcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                        e Q = LaunchActivity.Q();
                        if (z10 && Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, Q.getContext());
                            alertDialog$Builder.a.S = fi6.M0(2131748544, null);
                            alertDialog$Builder.a.U = fi6.M0(2131748545, null);
                            o40.v(null, 2131747473, alertDialog$Builder, null);
                        }
                        qmcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                        e Q2 = LaunchActivity.Q();
                        if (z10 && Q2 != null) {
                            Q2.showDialog(new ot8(Q2, 14, true));
                        }
                        qmcVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        m41 Y = m41.Y();
                        if (Y != null) {
                            Y.g0(tL_error4, false);
                        }
                        qmcVar2.a(Boolean.FALSE);
                        return;
                    }
                }
                qmcVar2.a(Boolean.TRUE);
                return;
            case 10:
                s8c s8cVar = (s8c) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j12 = this.b;
                HashSet hashSet = (HashSet) this.e;
                w40 w40Var = (w40) this.h;
                if (tLObject4 != null) {
                    if (z11) {
                        ro6 ro6Var2 = new ro6();
                        TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                        ArrayList l = ms4.l(tL_messages_savedDialogs.dialogs);
                        for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                            ro6Var2.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                        }
                        bm.f3(new vv6(s8cVar, tL_messages_savedDialogs, j12, l, ro6Var2, hashSet, w40Var));
                        return;
                    }
                    ro6 ro6Var3 = new ro6();
                    TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                    while (b < tL_messages_forumTopics.messages.size()) {
                        ro6Var3.k(tL_messages_forumTopics.messages.get(b).id, tL_messages_forumTopics.messages.get(b));
                        b++;
                    }
                    bm.f3(new vn1(s8cVar, tLObject4, j12, tL_messages_forumTopics, ro6Var3, w40Var, (byte) 7));
                    return;
                }
                return;
            default:
                afc afcVar = (afc) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j13 = this.b;
                wec wecVar = (wec) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (afcVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j13));
                    if (arrayList != null) {
                        arrayList.remove(wecVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j13));
                        }
                    }
                }
                String str5 = afcVar.getMessagesController().n4.T2.f;
                if (!"alternative".equals(str5) && !"system".equals(str5)) {
                    TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                    int i4 = tL_messages_translateText.flags;
                    if (z12) {
                        tL_messages_translateText.flags = i4 | 2;
                        tL_messages_translateText.text.addAll(wecVar.c);
                    } else {
                        tL_messages_translateText.flags = i4 | 1;
                        tL_messages_translateText.peer = afcVar.getMessagesController().j1(j13);
                        tL_messages_translateText.id = wecVar.b;
                    }
                    tL_messages_translateText.to_lang = afc.E(wecVar.e);
                    int sendRequest = afcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new au0(afcVar, wecVar, z12, j13, hashSet2, (byte) 6));
                    synchronized (afcVar) {
                        wecVar.h = sendRequest;
                    }
                    return;
                }
                String str6 = wecVar.e;
                while (i < wecVar.b.size()) {
                    String str7 = str6;
                    qdc.y0(((TLRPC.TL_textWithEntities) wecVar.c.get(i)).text, null, str7, new mec(afcVar, (nmc) wecVar.d.get(i), z12, ((Integer) wecVar.b.get(i)).intValue(), str6, j13, (byte) 0));
                    i++;
                    str6 = str7;
                }
                return;
        }
    }

    public du0(xz1 xz1Var, vw3 vw3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = xz1Var;
        this.e = vw3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public du0(sf5 sf5Var, de[] deVarArr, boolean z, TLRPC.TL_error tL_error, long j, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.a = (byte) 2;
        this.d = sf5Var;
        this.f = deVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = invitetogroupcall;
    }

    public du0(sc6 sc6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = sc6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public du0(bf8 bf8Var, ij7 ij7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = bf8Var;
        this.e = ij7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public du0(a09 a09Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, nm3 nm3Var) {
        this.a = (byte) 6;
        this.d = a09Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = nm3Var;
    }

    public du0(ju0 ju0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = ju0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public du0(s8c s8cVar, TLObject tLObject, boolean z, long j, HashSet hashSet, w40 w40Var) {
        this.a = (byte) 10;
        this.d = s8cVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = w40Var;
    }

    public du0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public du0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
