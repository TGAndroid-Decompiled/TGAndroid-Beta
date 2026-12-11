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

    public du0(meb mebVar, TLRPC.TL_error tL_error, boolean z, long j, xkc xkcVar, ewb ewbVar) {
        this.a = (byte) 9;
        this.d = mebVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = xkcVar;
        this.h = ewbVar;
    }

    @Override
    public final void run() {
        an anVar;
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
                hw3 hw3Var = (hw3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j3 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ((xz1) this.d).a;
                if (hw3Var != null) {
                    int selectionEnd = hw3Var.getSelectionEnd();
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
                                anVar = new an(document, hw3Var.getPaint().getFontMetricsInt());
                            } else {
                                anVar = new an(j3, hw3Var.getPaint().getFontMetricsInt());
                            }
                            if (!z2) {
                                anVar.fromEmojiKeyboard = true;
                            }
                            anVar.cacheType = pm.f();
                            spannableString.setSpan(anVar, 0, spannableString.length(), 33);
                            hw3Var.setText(hw3Var.getText().insert(selectionEnd, spannableString));
                            hw3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            lf4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.H3 = (byte) 0;
                    }
                }
                return;
            case 2:
                xe5 xe5Var = (xe5) this.d;
                ce[] ceVarArr = (ce[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.b;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) this.h;
                try {
                    ceVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                ceVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    xe5Var.m1(null, j4, 3);
                    return;
                } else {
                    ck.c0(xe5Var.a, tL_error2, (e) xe5Var.X1.N().getFragmentStack().get(xe5Var.X1.N().getFragmentStack().size() - 1), invitetogroupcall, new Object[0]);
                    return;
                }
            case 3:
                wb6 wb6Var = (wb6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j5 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = wb6Var.b;
                wb6Var.c();
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    li7.s1(i2).k4(tL_contacts_resolvedPeer.users, false);
                    li7.s1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                    if (X1 != null) {
                        p2d p2dVar = new p2d(X1);
                        p2dVar.s = j5;
                        p2dVar.h0 = str2;
                        p2dVar.i0 = z4;
                        p2dVar.g0 = true;
                        wb6Var.v(p2dVar, false);
                        return;
                    }
                    return;
                } else if (tL_error3 != null) {
                    wb6.d().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 4:
                li7 li7Var = (li7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                vn6 vn6Var = (vn6) this.f;
                long j6 = this.b;
                hi7 hi7Var = (hi7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    vn6Var.l(j6);
                    return;
                }
                SystemClock.elapsedRealtime();
                hi7Var.a = tL_channels_sendAsPeers;
                li7Var.getNotificationCenter().k(16, Long.valueOf(j6), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                zd8 zd8Var = (zd8) this.d;
                final li7 li7Var2 = (li7) this.e;
                final long j7 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                li7Var2.O1().l0(j7, z6, false);
                w27 w27Var = new w27((byte) 9, false);
                w27Var.b = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        li7 li7Var3 = li7Var2;
                        switch (b2) {
                            case 0:
                                li7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                li7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                w27Var.c = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        li7 li7Var3 = li7Var2;
                        switch (b2) {
                            case 0:
                                li7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                li7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                if (!z6) {
                    V2 = am.V2(jh6.a0(null, null, 2131744334, px2.m(10, str3, null)));
                } else {
                    V2 = am.V2(jh6.a0(null, null, 2131744335, px2.m(10, str3, null)));
                }
                e41 V = new m41(zd8Var.D0, zd8Var.b0).V(Arrays.asList(tLObject3), V2, null, w27Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                zy8 zy8Var = (zy8) this.d;
                long j8 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                ProfileActivity profileActivity = zy8Var.b;
                of2 of2Var = new of2(profileActivity.e1, -j8, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                of2Var.Y0 = new yy8(zy8Var, (am3) this.h);
                profileActivity.presentFragment(of2Var);
                return;
            case 7:
                d3b d3bVar = (d3b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                j15 j15Var = (j15) this.h;
                g5b g5bVar = d3bVar.A2;
                if (j15Var != null) {
                    j = new m41(j15Var.c, d3bVar.H0);
                } else {
                    j = d3bVar.j();
                }
                q08.e(d3bVar.getContext(), d3bVar.a, tL_starGiftUnique, j9, tL_textWithEntities, !z8, d3bVar.H0, new zza(d3bVar, j15Var, (byte) 1), j, new a0b(d3bVar, j15Var, (byte) 1), new b0b(g5bVar, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                o5b o5bVar = (o5b) this.d;
                xkc xkcVar = (xkc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j10 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (!o5bVar.e) {
                    o5b.c("NO_BALANCE");
                    xkcVar.a(null);
                    return;
                }
                o5bVar.E(starGift, j10, tL_textWithEntities2, z9, xkcVar);
                return;
            case 9:
                meb mebVar = (meb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j11 = this.b;
                xkc xkcVar2 = (xkc) this.f;
                ewb ewbVar = (ewb) this.h;
                if (tL_error4 != null) {
                    if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                        if (z10) {
                            li7 s1 = li7.s1(mebVar.a);
                            s1.G0().a(j11, new xcc(mebVar, xkcVar2, s1, j11, (byte) 9));
                            return;
                        }
                        xkcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                        e Q = LaunchActivity.Q();
                        if (z10 && Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, Q.getContext());
                            alertDialog$Builder.a.S = jh6.M0(2131748553, null);
                            alertDialog$Builder.a.U = jh6.M0(2131748554, null);
                            j10.u(null, 2131747489, alertDialog$Builder, null);
                        }
                        xkcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                        e Q2 = LaunchActivity.Q();
                        if (z10 && Q2 != null) {
                            Q2.showDialog(new os8(Q2, 14, true));
                        }
                        xkcVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        m41 Y = m41.Y();
                        if (Y != null) {
                            Y.g0(tL_error4, false);
                        }
                        xkcVar2.a(Boolean.FALSE);
                        return;
                    }
                }
                xkcVar2.a(Boolean.TRUE);
                return;
            case 10:
                z6c z6cVar = (z6c) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j12 = this.b;
                HashSet hashSet = (HashSet) this.e;
                v40 v40Var = (v40) this.h;
                if (tLObject4 != null) {
                    if (z11) {
                        vn6 vn6Var2 = new vn6();
                        TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                        ArrayList m = zr4.m(tL_messages_savedDialogs.dialogs);
                        for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                            vn6Var2.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                        }
                        am.f3(new av6(z6cVar, tL_messages_savedDialogs, j12, m, vn6Var2, hashSet, v40Var));
                        return;
                    }
                    vn6 vn6Var3 = new vn6();
                    TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                    while (b < tL_messages_forumTopics.messages.size()) {
                        vn6Var3.k(tL_messages_forumTopics.messages.get(b).id, tL_messages_forumTopics.messages.get(b));
                        b++;
                    }
                    am.f3(new wn1(z6cVar, tLObject4, j12, tL_messages_forumTopics, vn6Var3, v40Var, (byte) 7));
                    return;
                }
                return;
            default:
                hdc hdcVar = (hdc) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j13 = this.b;
                ddc ddcVar = (ddc) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (hdcVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j13));
                    if (arrayList != null) {
                        arrayList.remove(ddcVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j13));
                        }
                    }
                }
                String str5 = hdcVar.getMessagesController().n4.U2.f;
                if (!"alternative".equals(str5) && !"system".equals(str5)) {
                    TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                    int i4 = tL_messages_translateText.flags;
                    if (z12) {
                        tL_messages_translateText.flags = i4 | 2;
                        tL_messages_translateText.text.addAll(ddcVar.c);
                    } else {
                        tL_messages_translateText.flags = i4 | 1;
                        tL_messages_translateText.peer = hdcVar.getMessagesController().j1(j13);
                        tL_messages_translateText.id = ddcVar.b;
                    }
                    tL_messages_translateText.to_lang = hdc.E(ddcVar.e);
                    int sendRequest = hdcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new au0(hdcVar, ddcVar, z12, j13, hashSet2, (byte) 6));
                    synchronized (hdcVar) {
                        ddcVar.h = sendRequest;
                    }
                    return;
                }
                String str6 = ddcVar.e;
                while (i < ddcVar.b.size()) {
                    String str7 = str6;
                    xbc.y0(((TLRPC.TL_textWithEntities) ddcVar.c.get(i)).text, null, str7, new tcc(hdcVar, (ukc) ddcVar.d.get(i), z12, ((Integer) ddcVar.b.get(i)).intValue(), str6, j13, (byte) 0));
                    i++;
                    str6 = str7;
                }
                return;
        }
    }

    public du0(xz1 xz1Var, hw3 hw3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = xz1Var;
        this.e = hw3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public du0(xe5 xe5Var, ce[] ceVarArr, boolean z, TLRPC.TL_error tL_error, long j, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.a = (byte) 2;
        this.d = xe5Var;
        this.f = ceVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = invitetogroupcall;
    }

    public du0(wb6 wb6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = wb6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public du0(zd8 zd8Var, li7 li7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = zd8Var;
        this.e = li7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public du0(zy8 zy8Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, am3 am3Var) {
        this.a = (byte) 6;
        this.d = zy8Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = am3Var;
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

    public du0(z6c z6cVar, TLObject tLObject, boolean z, long j, HashSet hashSet, v40 v40Var) {
        this.a = (byte) 10;
        this.d = z6cVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = v40Var;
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
