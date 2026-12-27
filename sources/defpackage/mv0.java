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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class mv0 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public mv0(npb npbVar, TLRPC.TL_error tL_error, boolean z, long j, qhe qheVar, krd krdVar) {
        this.a = (byte) 9;
        this.d = npbVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = qheVar;
        this.h = krdVar;
    }

    @Override
    public final void run() {
        ao aoVar;
        SpannableStringBuilder X2;
        x51 j;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                rv0 rv0Var = (rv0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j2 = this.b;
                rv0Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.n0(password);
                    rv0Var.x0(z, j2, twoStepVerificationActivity.m0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                o04 o04Var = (o04) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j3 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ((n12) this.d).a;
                if (o04Var != null) {
                    int selectionEnd = o04Var.getSelectionEnd();
                    if (selectionEnd < 0) {
                        selectionEnd = 0;
                    }
                    try {
                        try {
                            chatActivityEnterView.K3 = (byte) 2;
                            if (str == null) {
                                str = "😀";
                            }
                            SpannableString spannableString = new SpannableString(str);
                            if (document != null) {
                                aoVar = new ao(document, o04Var.getPaint().getFontMetricsInt());
                            } else {
                                aoVar = new ao(j3, o04Var.getPaint().getFontMetricsInt());
                            }
                            if (!z2) {
                                aoVar.fromEmojiKeyboard = true;
                            }
                            aoVar.cacheType = pn.f();
                            spannableString.setSpan(aoVar, 0, spannableString.length(), 33);
                            o04Var.setText(o04Var.getText().insert(selectionEnd, spannableString));
                            o04Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.K3 = (byte) 0;
                    }
                }
                return;
            case 2:
                pl5 pl5Var = (pl5) this.d;
                df[] dfVarArr = (df[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.b;
                igd igdVar = (igd) this.h;
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                dfVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    pl5Var.n1(null, j4, 3);
                    return;
                } else {
                    dl.c0(pl5Var.a, tL_error2, (e) pl5Var.a2.O().getFragmentStack().get(pl5Var.a2.O().getFragmentStack().size() - 1), igdVar, new Object[0]);
                    return;
                }
            case 3:
                ej6 ej6Var = (ej6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j5 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = ej6Var.b;
                ej6Var.c();
                if (tLObject2 instanceof ijc) {
                    ijc ijcVar = (ijc) tLObject2;
                    kq7.w1(i2).q4(ijcVar.users, false);
                    kq7.w1(i2).j4(ijcVar.chats, false);
                    TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(ijcVar.peer.user_id));
                    if (b2 != null) {
                        c1f c1fVar = new c1f(b2);
                        c1fVar.s = j5;
                        c1fVar.k0 = str2;
                        c1fVar.l0 = z4;
                        c1fVar.j0 = true;
                        ej6Var.v(c1fVar, false);
                        return;
                    }
                    return;
                } else if (tL_error3 != null) {
                    ej6.d().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 4:
                kq7 kq7Var = (kq7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                fv6 fv6Var = (fv6) this.f;
                long j6 = this.b;
                gq7 gq7Var = (gq7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    fv6Var.l(j6);
                    return;
                }
                SystemClock.elapsedRealtime();
                gq7Var.a = tL_channels_sendAsPeers;
                kq7Var.getNotificationCenter().k(16, Long.valueOf(j6), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                fn8 fn8Var = (fn8) this.d;
                final kq7 kq7Var2 = (kq7) this.e;
                final long j7 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                kq7Var2.S1().l0(j7, z6, false);
                sa7 sa7Var = new sa7((byte) 10);
                sa7Var.b = new Runnable() {
                    @Override
                    public final void run() {
                        byte b3 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        kq7 kq7Var3 = kq7Var2;
                        switch (b3) {
                            case 0:
                                kq7Var3.S1().l0(j8, !z7, false);
                                return;
                            default:
                                kq7Var3.S1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                sa7Var.c = new Runnable() {
                    @Override
                    public final void run() {
                        byte b3 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        kq7 kq7Var3 = kq7Var2;
                        switch (b3) {
                            case 0:
                                kq7Var3.S1().l0(j8, !z7, false);
                                return;
                            default:
                                kq7Var3.S1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                if (!z6) {
                    X2 = an.X2(qo6.a0(null, null, 2131744211, b03.m(10, str3, null)));
                } else {
                    X2 = an.X2(qo6.a0(null, null, 2131744212, b03.m(10, str3, null)));
                }
                q51 V = new x51(fn8Var.H0, fn8Var.f0).V(Arrays.asList(tLObject3), X2, null, sa7Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                i89 i89Var = (i89) this.d;
                long j8 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                ProfileActivity profileActivity = i89Var.b;
                uh2 uh2Var = new uh2(profileActivity.h1, -j8, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                uh2Var.b1 = new h89(i89Var, (zp3) this.h);
                profileActivity.presentFragment(uh2Var);
                return;
            case 7:
                geb gebVar = (geb) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                g75 g75Var = (g75) this.h;
                kgb kgbVar = gebVar.D2;
                if (g75Var != null) {
                    j = new x51(g75Var.c, gebVar.K0);
                } else {
                    j = gebVar.j();
                }
                u98.e(gebVar.getContext(), gebVar.a, tL_starGiftUnique, j9, tL_textWithEntities, !z8, gebVar.K0, new zab(gebVar, g75Var, (byte) 1), j, new abb(gebVar, g75Var, (byte) 1), new bbb(kgbVar, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                sgb sgbVar = (sgb) this.d;
                qhe qheVar = (qhe) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j10 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (!sgbVar.e) {
                    sgb.c("NO_BALANCE");
                    qheVar.a(null);
                    return;
                }
                sgbVar.E(starGift, j10, tL_textWithEntities2, z9, qheVar);
                return;
            case 9:
                npb npbVar = (npb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j11 = this.b;
                qhe qheVar2 = (qhe) this.f;
                krd krdVar = (krd) this.h;
                if (tL_error4 != null) {
                    if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                        if (z10) {
                            kq7 w1 = kq7.w1(npbVar.a);
                            w1.I0().a(j11, new b9e(npbVar, qheVar2, w1, j11, (byte) 9));
                            return;
                        }
                        qheVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                        e R = LaunchActivity.R();
                        if (z10 && R != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, R.getContext());
                            alertDialog$Builder.a.V = qo6.M0(2131748465, null);
                            alertDialog$Builder.a.X = qo6.M0(2131748466, null);
                            w50.v(null, 2131747396, alertDialog$Builder, null);
                        }
                        qheVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                        e R2 = LaunchActivity.R();
                        if (z10 && R2 != null) {
                            R2.showDialog(new w19(R2, 14, true));
                        }
                        qheVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        x51 Y = x51.Y();
                        if (Y != null) {
                            Y.g0(tL_error4, false);
                        }
                        qheVar2.a(Boolean.FALSE);
                        return;
                    }
                }
                qheVar2.a(Boolean.TRUE);
                return;
            case 10:
                u2e u2eVar = (u2e) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j12 = this.b;
                HashSet hashSet = (HashSet) this.e;
                e60 e60Var = (e60) this.h;
                if (tLObject4 != null) {
                    if (z11) {
                        fv6 fv6Var2 = new fv6();
                        anc ancVar = (anc) tLObject4;
                        ArrayList l = jx4.l(ancVar.dialogs);
                        for (int i3 = 0; i3 < ancVar.messages.size(); i3++) {
                            fv6Var2.k(ancVar.messages.get(i3).id, ancVar.messages.get(i3));
                        }
                        an.h3(new w27(u2eVar, ancVar, j12, l, fv6Var2, hashSet, e60Var));
                        return;
                    }
                    fv6 fv6Var3 = new fv6();
                    TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                    while (b < tL_messages_forumTopics.messages.size()) {
                        fv6Var3.k(tL_messages_forumTopics.messages.get(b).id, tL_messages_forumTopics.messages.get(b));
                        b++;
                    }
                    an.h3(new ip1(u2eVar, tLObject4, j12, tL_messages_forumTopics, fv6Var3, e60Var, (byte) 7));
                    return;
                }
                return;
            default:
                l9e l9eVar = (l9e) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j13 = this.b;
                h9e h9eVar = (h9e) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (l9eVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j13));
                    if (arrayList != null) {
                        arrayList.remove(h9eVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j13));
                        }
                    }
                }
                String str5 = l9eVar.getMessagesController().r4.b3.f;
                if (!"alternative".equals(str5) && !"system".equals(str5)) {
                    ecd ecdVar = new ecd();
                    int i4 = ecdVar.flags;
                    if (z12) {
                        ecdVar.flags = i4 | 2;
                        ecdVar.text.addAll(h9eVar.c);
                    } else {
                        ecdVar.flags = i4 | 1;
                        ecdVar.peer = l9eVar.getMessagesController().n1(j13);
                        ecdVar.id = h9eVar.b;
                    }
                    if (l9eVar.x.contains(Long.valueOf(j13))) {
                        ecdVar.ref = "news";
                    }
                    ecdVar.to_lang = l9e.F(h9eVar.e);
                    int sendRequest = l9eVar.getConnectionsManager().sendRequest(ecdVar, new jv0(l9eVar, h9eVar, z12, j13, hashSet2, (byte) 6));
                    synchronized (l9eVar) {
                        h9eVar.h = sendRequest;
                    }
                    return;
                }
                String str6 = h9eVar.e;
                while (i < h9eVar.b.size()) {
                    String str7 = str6;
                    a8e.z0(((TLRPC.TL_textWithEntities) h9eVar.c.get(i)).text, null, str7, new x8e(l9eVar, (nhe) h9eVar.d.get(i), z12, ((Integer) h9eVar.b.get(i)).intValue(), str6, j13, (byte) 0));
                    i++;
                    str6 = str7;
                }
                return;
        }
    }

    public mv0(n12 n12Var, o04 o04Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = n12Var;
        this.e = o04Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public mv0(pl5 pl5Var, df[] dfVarArr, boolean z, TLRPC.TL_error tL_error, long j, igd igdVar) {
        this.a = (byte) 2;
        this.d = pl5Var;
        this.f = dfVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = igdVar;
    }

    public mv0(ej6 ej6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = ej6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public mv0(fn8 fn8Var, kq7 kq7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = fn8Var;
        this.e = kq7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public mv0(i89 i89Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, zp3 zp3Var) {
        this.a = (byte) 6;
        this.d = i89Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = zp3Var;
    }

    public mv0(rv0 rv0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = rv0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public mv0(u2e u2eVar, TLObject tLObject, boolean z, long j, HashSet hashSet, e60 e60Var) {
        this.a = (byte) 10;
        this.d = u2eVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = e60Var;
    }

    public mv0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public mv0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
