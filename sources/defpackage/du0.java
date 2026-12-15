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

    public du0(cgb cgbVar, TLRPC.TL_error tL_error, boolean z, long j, zmc zmcVar, ayb aybVar) {
        this.a = (byte) 9;
        this.d = cgbVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = zmcVar;
        this.h = aybVar;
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
                yw3 yw3Var = (yw3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j3 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ((xz1) this.d).a;
                if (yw3Var != null) {
                    int selectionEnd = yw3Var.getSelectionEnd();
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
                                bnVar = new bn(document, yw3Var.getPaint().getFontMetricsInt());
                            } else {
                                bnVar = new bn(j3, yw3Var.getPaint().getFontMetricsInt());
                            }
                            if (!z2) {
                                bnVar.fromEmojiKeyboard = true;
                            }
                            bnVar.cacheType = qm.f();
                            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                            yw3Var.setText(yw3Var.getText().insert(selectionEnd, spannableString));
                            yw3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.H3 = (byte) 0;
                    }
                }
                return;
            case 2:
                vf5 vf5Var = (vf5) this.d;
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
                    vf5Var.m1(null, j4, 3);
                    return;
                } else {
                    dk.c0(vf5Var.a, tL_error2, (e) vf5Var.X1.N().getFragmentStack().get(vf5Var.X1.N().getFragmentStack().size() - 1), invitetogroupcall, new Object[0]);
                    return;
                }
            case 3:
                vc6 vc6Var = (vc6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j5 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = vc6Var.b;
                vc6Var.c();
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    mj7.s1(i2).k4(tL_contacts_resolvedPeer.users, false);
                    mj7.s1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = mj7.s1(i2).X1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                    if (X1 != null) {
                        v4d v4dVar = new v4d(X1);
                        v4dVar.s = j5;
                        v4dVar.h0 = str2;
                        v4dVar.i0 = z4;
                        v4dVar.g0 = true;
                        vc6Var.v(v4dVar, false);
                        return;
                    }
                    return;
                } else if (tL_error3 != null) {
                    vc6.d().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 4:
                mj7 mj7Var = (mj7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                uo6 uo6Var = (uo6) this.f;
                long j6 = this.b;
                ij7 ij7Var = (ij7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    uo6Var.l(j6);
                    return;
                }
                SystemClock.elapsedRealtime();
                ij7Var.a = tL_channels_sendAsPeers;
                mj7Var.getNotificationCenter().k(16, Long.valueOf(j6), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                ff8 ff8Var = (ff8) this.d;
                final mj7 mj7Var2 = (mj7) this.e;
                final long j7 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                mj7Var2.O1().l0(j7, z6, false);
                v37 v37Var = new v37((byte) 9, false);
                v37Var.b = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        mj7 mj7Var3 = mj7Var2;
                        switch (b2) {
                            case 0:
                                mj7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                mj7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                v37Var.c = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        mj7 mj7Var3 = mj7Var2;
                        switch (b2) {
                            case 0:
                                mj7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                mj7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                if (!z6) {
                    V2 = bm.V2(ii6.a0(null, null, 2131744318, by2.m(10, str3, null)));
                } else {
                    V2 = bm.V2(ii6.a0(null, null, 2131744319, by2.m(10, str3, null)));
                }
                e41 V = new m41(ff8Var.E0, ff8Var.c0).V(Arrays.asList(tLObject3), V2, null, v37Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                g09 g09Var = (g09) this.d;
                long j8 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                ProfileActivity profileActivity = g09Var.b;
                xf2 xf2Var = new xf2(profileActivity.e1, -j8, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                xf2Var.Y0 = new f09(g09Var, (om3) this.h);
                profileActivity.presentFragment(xf2Var);
                return;
            case 7:
                t4b t4bVar = (t4b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                b25 b25Var = (b25) this.h;
                w6b w6bVar = t4bVar.A2;
                if (b25Var != null) {
                    j = new m41(b25Var.c, t4bVar.H0);
                } else {
                    j = t4bVar.j();
                }
                w18.e(t4bVar.getContext(), t4bVar.a, tL_starGiftUnique, j9, tL_textWithEntities, !z8, t4bVar.H0, new o1b(t4bVar, b25Var, (byte) 1), j, new p1b(t4bVar, b25Var, (byte) 1), new q1b(w6bVar, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                e7b e7bVar = (e7b) this.d;
                zmc zmcVar = (zmc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j10 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (!e7bVar.e) {
                    e7b.c("NO_BALANCE");
                    zmcVar.a(null);
                    return;
                }
                e7bVar.E(starGift, j10, tL_textWithEntities2, z9, zmcVar);
                return;
            case 9:
                cgb cgbVar = (cgb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j11 = this.b;
                zmc zmcVar2 = (zmc) this.f;
                ayb aybVar = (ayb) this.h;
                if (tL_error4 != null) {
                    if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                        if (z10) {
                            mj7 s1 = mj7.s1(cgbVar.a);
                            s1.G0().a(j11, new zec(cgbVar, zmcVar2, s1, j11, (byte) 9));
                            return;
                        }
                        zmcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                        e Q = LaunchActivity.Q();
                        if (z10 && Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, Q.getContext());
                            alertDialog$Builder.a.S = ii6.M0(2131748544, null);
                            alertDialog$Builder.a.U = ii6.M0(2131748545, null);
                            o40.v(null, 2131747473, alertDialog$Builder, null);
                        }
                        zmcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                        e Q2 = LaunchActivity.Q();
                        if (z10 && Q2 != null) {
                            Q2.showDialog(new st8(Q2, 14, true));
                        }
                        zmcVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        m41 Y = m41.Y();
                        if (Y != null) {
                            Y.g0(tL_error4, false);
                        }
                        zmcVar2.a(Boolean.FALSE);
                        return;
                    }
                }
                zmcVar2.a(Boolean.TRUE);
                return;
            case 10:
                b9c b9cVar = (b9c) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j12 = this.b;
                HashSet hashSet = (HashSet) this.e;
                w40 w40Var = (w40) this.h;
                if (tLObject4 != null) {
                    if (z11) {
                        uo6 uo6Var2 = new uo6();
                        TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                        ArrayList l = ps4.l(tL_messages_savedDialogs.dialogs);
                        for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                            uo6Var2.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                        }
                        bm.f3(new zv6(b9cVar, tL_messages_savedDialogs, j12, l, uo6Var2, hashSet, w40Var));
                        return;
                    }
                    uo6 uo6Var3 = new uo6();
                    TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                    while (b < tL_messages_forumTopics.messages.size()) {
                        uo6Var3.k(tL_messages_forumTopics.messages.get(b).id, tL_messages_forumTopics.messages.get(b));
                        b++;
                    }
                    bm.f3(new vn1(b9cVar, tLObject4, j12, tL_messages_forumTopics, uo6Var3, w40Var, (byte) 7));
                    return;
                }
                return;
            default:
                jfc jfcVar = (jfc) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j13 = this.b;
                ffc ffcVar = (ffc) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (jfcVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j13));
                    if (arrayList != null) {
                        arrayList.remove(ffcVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j13));
                        }
                    }
                }
                String str5 = jfcVar.getMessagesController().n4.T2.f;
                if (!"alternative".equals(str5) && !"system".equals(str5)) {
                    TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                    int i4 = tL_messages_translateText.flags;
                    if (z12) {
                        tL_messages_translateText.flags = i4 | 2;
                        tL_messages_translateText.text.addAll(ffcVar.c);
                    } else {
                        tL_messages_translateText.flags = i4 | 1;
                        tL_messages_translateText.peer = jfcVar.getMessagesController().j1(j13);
                        tL_messages_translateText.id = ffcVar.b;
                    }
                    tL_messages_translateText.to_lang = jfc.E(ffcVar.e);
                    int sendRequest = jfcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new au0(jfcVar, ffcVar, z12, j13, hashSet2, (byte) 6));
                    synchronized (jfcVar) {
                        ffcVar.h = sendRequest;
                    }
                    return;
                }
                String str6 = ffcVar.e;
                while (i < ffcVar.b.size()) {
                    String str7 = str6;
                    zdc.y0(((TLRPC.TL_textWithEntities) ffcVar.c.get(i)).text, null, str7, new vec(jfcVar, (wmc) ffcVar.d.get(i), z12, ((Integer) ffcVar.b.get(i)).intValue(), str6, j13, (byte) 0));
                    i++;
                    str6 = str7;
                }
                return;
        }
    }

    public du0(xz1 xz1Var, yw3 yw3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = xz1Var;
        this.e = yw3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public du0(vf5 vf5Var, de[] deVarArr, boolean z, TLRPC.TL_error tL_error, long j, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.a = (byte) 2;
        this.d = vf5Var;
        this.f = deVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = invitetogroupcall;
    }

    public du0(vc6 vc6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = vc6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public du0(ff8 ff8Var, mj7 mj7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = ff8Var;
        this.e = mj7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public du0(g09 g09Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, om3 om3Var) {
        this.a = (byte) 6;
        this.d = g09Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = om3Var;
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

    public du0(b9c b9cVar, TLObject tLObject, boolean z, long j, HashSet hashSet, w40 w40Var) {
        this.a = (byte) 10;
        this.d = b9cVar;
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
