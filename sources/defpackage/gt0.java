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
public final class gt0 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public gt0(abb abbVar, TLRPC.TL_error tL_error, boolean z, long j, phc phcVar, vsb vsbVar) {
        this.a = (byte) 9;
        this.d = abbVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = phcVar;
        this.h = vsbVar;
    }

    @Override
    public final void run() {
        gm gmVar;
        SpannableStringBuilder T2;
        p31 j;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                mt0 mt0Var = (mt0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j2 = this.b;
                mt0Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.e0(password);
                    mt0Var.o0(z, j2, twoStepVerificationActivity.d0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                fv3 fv3Var = (fv3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j3 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ((fz1) this.d).a;
                if (fv3Var != null) {
                    int selectionEnd = fv3Var.getSelectionEnd();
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
                                gmVar = new gm(document, fv3Var.getPaint().getFontMetricsInt());
                            } else {
                                gmVar = new gm(j3, fv3Var.getPaint().getFontMetricsInt());
                            }
                            if (!z2) {
                                gmVar.fromEmojiKeyboard = true;
                            }
                            gmVar.cacheType = vl.f();
                            spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
                            fv3Var.setText(fv3Var.getText().insert(selectionEnd, spannableString));
                            fv3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.H3 = (byte) 0;
                    }
                }
                return;
            case 2:
                jc5 jc5Var = (jc5) this.d;
                hd[] hdVarArr = (hd[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.b;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) this.h;
                try {
                    hdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                hdVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    jc5Var.m1(null, j4, 3);
                    return;
                } else {
                    ij.c0(jc5Var.a, tL_error2, (e) jc5Var.X1.N().getFragmentStack().get(jc5Var.X1.N().getFragmentStack().size() - 1), invitetogroupcall, new Object[0]);
                    return;
                }
            case 3:
                i96 i96Var = (i96) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j5 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = i96Var.b;
                i96Var.c();
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    fg7.s1(i2).j4(tL_contacts_resolvedPeer.users, false);
                    fg7.s1(i2).c4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                    if (X1 != null) {
                        kzc kzcVar = new kzc(X1);
                        kzcVar.s = j5;
                        kzcVar.h0 = str2;
                        kzcVar.i0 = z4;
                        kzcVar.g0 = true;
                        i96Var.u(kzcVar, false);
                        return;
                    }
                    return;
                } else if (tL_error3 != null) {
                    i96.d().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 4:
                fg7 fg7Var = (fg7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                fl6 fl6Var = (fl6) this.f;
                long j6 = this.b;
                bg7 bg7Var = (bg7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    fl6Var.l(j6);
                    return;
                }
                SystemClock.elapsedRealtime();
                bg7Var.a = tL_channels_sendAsPeers;
                fg7Var.getNotificationCenter().k(16, Long.valueOf(j6), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                ua8 ua8Var = (ua8) this.d;
                final fg7 fg7Var2 = (fg7) this.e;
                final long j7 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                fg7Var2.O1().l0(j7, z6, false);
                t07 t07Var = new t07((byte) 10, false);
                t07Var.b = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        fg7 fg7Var3 = fg7Var2;
                        switch (b2) {
                            case 0:
                                fg7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                fg7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                t07Var.c = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        fg7 fg7Var3 = fg7Var2;
                        switch (b2) {
                            case 0:
                                fg7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                fg7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                if (!z6) {
                    T2 = gl.T2(ue6.a0(null, null, 2131744407, pw2.m(10, str3, null)));
                } else {
                    T2 = gl.T2(ue6.a0(null, null, 2131744408, pw2.m(10, str3, null)));
                }
                h31 V = new p31(ua8Var.T0, ua8Var.r0).V(Arrays.asList(tLObject3), T2, null, t07Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                rv8 rv8Var = (rv8) this.d;
                long j8 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                ProfileActivity profileActivity = rv8Var.b;
                te2 te2Var = new te2(profileActivity.e1, -j8, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                te2Var.Y0 = new qv8(rv8Var, (yk3) this.h);
                profileActivity.presentFragment(te2Var);
                return;
            case 7:
                tza tzaVar = (tza) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                vy4 vy4Var = (vy4) this.h;
                x1b x1bVar = tzaVar.x2;
                if (vy4Var != null) {
                    j = new p31(vy4Var.c, tzaVar.H0);
                } else {
                    j = tzaVar.j();
                }
                mx7.e(tzaVar.getContext(), tzaVar.a, tL_starGiftUnique, j9, tL_textWithEntities, !z8, tzaVar.H0, new qwa(tzaVar, vy4Var, (byte) 1), j, new rwa(tzaVar, vy4Var, (byte) 1), new swa(x1bVar, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                f2b f2bVar = (f2b) this.d;
                phc phcVar = (phc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j10 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (!f2bVar.e) {
                    f2b.c("NO_BALANCE");
                    phcVar.a(null);
                    return;
                }
                f2bVar.E(starGift, j10, tL_textWithEntities2, z9, phcVar);
                return;
            case 9:
                abb abbVar = (abb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j11 = this.b;
                phc phcVar2 = (phc) this.f;
                vsb vsbVar = (vsb) this.h;
                if (tL_error4 != null) {
                    if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                        if (z10) {
                            fg7 s1 = fg7.s1(abbVar.a);
                            s1.G0().a(j11, new r9c(abbVar, phcVar2, s1, j11, (byte) 9));
                            return;
                        }
                        phcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                        e Q = LaunchActivity.Q();
                        if (z10 && Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, Q.getContext());
                            alertDialog$Builder.a.S = ue6.M0(2131748572, null);
                            alertDialog$Builder.a.U = ue6.M0(2131748573, null);
                            m00.u(null, 2131747550, alertDialog$Builder, null);
                        }
                        phcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                        e Q2 = LaunchActivity.Q();
                        if (z10 && Q2 != null) {
                            Q2.showDialog(new kp8(Q2, 14, true));
                        }
                        phcVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        p31 Y = p31.Y();
                        if (Y != null) {
                            Y.g0(tL_error4, false);
                        }
                        phcVar2.a(Boolean.FALSE);
                        return;
                    }
                }
                phcVar2.a(Boolean.TRUE);
                return;
            case 10:
                s3c s3cVar = (s3c) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j12 = this.b;
                HashSet hashSet = (HashSet) this.e;
                x30 x30Var = (x30) this.h;
                if (tLObject4 != null) {
                    if (z11) {
                        fl6 fl6Var2 = new fl6();
                        TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                        ArrayList m = qq4.m(tL_messages_savedDialogs.dialogs);
                        for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                            fl6Var2.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                        }
                        gl.d3(new ws6(s3cVar, tL_messages_savedDialogs, j12, m, fl6Var2, hashSet, x30Var));
                        return;
                    }
                    fl6 fl6Var3 = new fl6();
                    TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                    while (b < tL_messages_forumTopics.messages.size()) {
                        fl6Var3.k(tL_messages_forumTopics.messages.get(b).id, tL_messages_forumTopics.messages.get(b));
                        b++;
                    }
                    gl.d3(new bn1(s3cVar, tLObject4, j12, tL_messages_forumTopics, fl6Var3, x30Var, (byte) 7));
                    return;
                }
                return;
            default:
                aac aacVar = (aac) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j13 = this.b;
                w9c w9cVar = (w9c) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (aacVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j13));
                    if (arrayList != null) {
                        arrayList.remove(w9cVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j13));
                        }
                    }
                }
                String str5 = aacVar.getMessagesController().l4.T2.f;
                if (!"alternative".equals(str5) && !"system".equals(str5)) {
                    TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                    int i4 = tL_messages_translateText.flags;
                    if (z12) {
                        tL_messages_translateText.flags = i4 | 2;
                        tL_messages_translateText.text.addAll(w9cVar.c);
                    } else {
                        tL_messages_translateText.flags = i4 | 1;
                        tL_messages_translateText.peer = aacVar.getMessagesController().j1(j13);
                        tL_messages_translateText.id = w9cVar.b;
                    }
                    tL_messages_translateText.to_lang = aac.D(w9cVar.e);
                    int sendRequest = aacVar.getConnectionsManager().sendRequest(tL_messages_translateText, new dt0(aacVar, w9cVar, z12, j13, hashSet2, (byte) 6));
                    synchronized (aacVar) {
                        w9cVar.h = sendRequest;
                    }
                    return;
                }
                String str6 = w9cVar.e;
                while (i < w9cVar.b.size()) {
                    String str7 = str6;
                    r8c.y0(((TLRPC.TL_textWithEntities) w9cVar.c.get(i)).text, null, str7, new n9c(aacVar, (mhc) w9cVar.d.get(i), z12, ((Integer) w9cVar.b.get(i)).intValue(), str6, j13, (byte) 0));
                    i++;
                    str6 = str7;
                }
                return;
        }
    }

    public gt0(fz1 fz1Var, fv3 fv3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = fz1Var;
        this.e = fv3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public gt0(jc5 jc5Var, hd[] hdVarArr, boolean z, TLRPC.TL_error tL_error, long j, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.a = (byte) 2;
        this.d = jc5Var;
        this.f = hdVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = invitetogroupcall;
    }

    public gt0(i96 i96Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = i96Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public gt0(ua8 ua8Var, fg7 fg7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = ua8Var;
        this.e = fg7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public gt0(rv8 rv8Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, yk3 yk3Var) {
        this.a = (byte) 6;
        this.d = rv8Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = yk3Var;
    }

    public gt0(mt0 mt0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = mt0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public gt0(s3c s3cVar, TLObject tLObject, boolean z, long j, HashSet hashSet, x30 x30Var) {
        this.a = (byte) 10;
        this.d = s3cVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = x30Var;
    }

    public gt0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public gt0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
