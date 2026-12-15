package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.metrics.LogSessionId;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class fh implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fh(qy6 qy6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = qy6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        String M0;
        int i2;
        String M02;
        int i3;
        ArrayList arrayList;
        int f;
        int i4;
        int i5;
        ayb aybVar;
        kwa kwaVar;
        int i6;
        boolean z;
        boolean z2;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement;
        ArrayList arrayList2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        SQLitePreparedStatement sQLitePreparedStatement3;
        boolean z3;
        int i7 = 2;
        View view = null;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        String str = null;
        r12 = null;
        String str2 = null;
        int i8 = 1;
        int i9 = 0;
        switch (this.a) {
            case 0:
                boolean z4 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z4 && bf2.T(chat)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            if (bf2.V(chat)) {
                                i = 2131752390;
                            } else {
                                i = 2131751489;
                            }
                            textView.setText(ii6.M0(i, null));
                            return;
                        } else if (chat.monoforum) {
                            textView.setText(ii6.M0(2131748713, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(ii6.M0(2131748709, null));
                            return;
                        } else {
                            textView.setText(ii6.M0(2131748722, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                m41 m41Var = (m41) this.d;
                boolean z5 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ayb aybVar2 = (ayb) this.e;
                if (z5) {
                    M0 = ii6.M0(2131753468, "BoostingGiveawayCreated");
                } else {
                    M0 = ii6.M0(2131753579, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (bf2.V(chat2)) {
                        i3 = 2131753542;
                    } else {
                        i3 = 2131753541;
                    }
                    M02 = ii6.M0(i3, null);
                } else {
                    if (bf2.V(chat2)) {
                        i2 = 2131753544;
                    } else {
                        i2 = 2131753543;
                    }
                    M02 = ii6.M0(i2, null);
                }
                e41 I = m41Var.I(2131624214, M0, bm.Q2(M02, eyb.pj, 0, new bo0(chat2), aybVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                n81 n81Var = (n81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z6 = this.b;
                HashMap hashMap = n81Var.c;
                if (hashMap != null && (arrayList = (ArrayList) hashMap.get(pair)) != null) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        ((zmc) obj2).a(obj);
                    }
                    if (z6) {
                        arrayList.clear();
                        n81Var.c.remove(pair);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                dyb dybVar = (dyb) this.e;
                boolean z7 = this.b;
                cyb i11 = dybVar.i(false);
                int i12 = ((cyb) this.d).a;
                UndoView undoView = ((gw1) this.c).N3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                eyb.J1(dybVar, false, i12, view);
                if (z7) {
                    eyb.h0(dybVar, i11, true);
                    return;
                }
                return;
            case 5:
                ((gw1) this.c).R8((String) this.d, (bb7) this.e, this.b);
                return;
            case 6:
                qv1 qv1Var = (qv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                bb7 bb7Var = (bb7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                gw1 gw1Var = qv1Var.a;
                e37.s(null, null, 2131743950, new Object[]{gw1Var.getMessagesController().A1(si3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                ik n = ik.n(message.suggested_post.price);
                if (n.a == jk.b) {
                    f = gw1Var.getMessagesController().n4.g.f();
                } else {
                    f = gw1Var.getMessagesController().n4.d.f();
                }
                if (z8) {
                    n = ik.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z8) {
                        e37.s(null, null, 2131743947, new Object[]{n.g(), fc.K0(f)}, spannableStringBuilder);
                    } else {
                        e37.s(null, null, 2131743946, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    e37.s(null, null, 2131743948, new Object[]{n.g(), pd7.A0(message.suggested_post.schedule_date), fc.K0(f)}, spannableStringBuilder);
                } else {
                    e37.s(null, null, 2131743945, new Object[]{n.g(), pd7.A0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) gw1Var).currentAccount;
                e37.s(null, null, 2131743949, new Object[]{Long.valueOf(mj7.s1(i4).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                e41[] e41VarArr = new e41[1];
                o1 o1Var = new o1(e41VarArr, (byte) 13);
                de[] deVarArr = new de[1];
                String M03 = ii6.M0(2131743930, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747896;
                } else {
                    i5 = 2131743929;
                }
                de s0 = dk.s0(gw1Var, M03, spannableStringBuilder, ii6.M0(i5, null), false, new wg7(qv1Var, message, deVarArr, bb7Var, o1Var, (byte) 19));
                deVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z8 && n.a == jk.a) {
                    w21 a = x21.a(gw1Var.getParentActivity());
                    aybVar = ((e) gw1Var).resourceProvider;
                    e41 G = new m41(a, aybVar).G(2131624069, 10, ii6.M0(2131743944, null));
                    G.j = 60000;
                    G.k(true);
                    e41VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                ew1 ew1Var = (ew1) this.c;
                ew1Var.s((f24) this.d, (TLRPC.WallPaper) this.e, this.b);
                ew1Var.p(ew1Var.h);
                uu1 uu1Var = ew1Var.z.m1;
                if (uu1Var != null && (kwaVar = uu1Var.M) != null) {
                    kwaVar.invalidate();
                    return;
                }
                return;
            case 8:
                g52 g52Var = (g52) this.c;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                g52Var.getClass();
                String lowerCase = ((String) this.d).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    bm.f3(new kz1(g52Var, new ArrayList(), (byte) 14));
                    return;
                }
                String S0 = ii6.D0().S0(lowerCase, true, false);
                if (!lowerCase.equals(S0) && S0.length() != 0) {
                    str2 = S0;
                }
                if (str2 != null) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
                int i13 = i6 + 1;
                String[] strArr = new String[i13];
                strArr[0] = lowerCase;
                if (str2 != null) {
                    strArr[1] = str2;
                }
                ArrayList arrayList4 = new ArrayList();
                if (!z9) {
                    for (int i14 = 0; i14 < arrayList3.size(); i14++) {
                        a52 a52Var = (a52) arrayList3.get(i14);
                        File file = a52Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i15 = 0;
                            while (true) {
                                if (i15 < i13) {
                                    String str3 = strArr[i15];
                                    String str4 = a52Var.b;
                                    if (str4 != null) {
                                        z = str4.toLowerCase().contains(str3);
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        arrayList4.add(a52Var);
                                    } else {
                                        i15++;
                                    }
                                }
                            }
                        }
                    }
                }
                bm.f3(new kz1(g52Var, arrayList4, (byte) 14));
                return;
            case 9:
                ub2 ub2Var = (ub2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    ub2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = ub2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z10) {
                        if (ub2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ub2Var.getParentActivity());
                            alertDialog$Builder2.a.U = ii6.M0(2131745664, null);
                            alertDialog$Builder2.a.S = ii6.M0(2131745662, null);
                            alertDialog$Builder2.g(ii6.M0(2131747473, null), null);
                            ub2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                ac6 ac6Var = ub2Var.H;
                if (ac6Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ub2Var.m0;
                    if (tL_chatInviteExported2 != null) {
                        str = tL_chatInviteExported2.link;
                    }
                    ac6Var.setLink(str);
                    ub2Var.H.c(ub2Var.m0, ub2Var.a0);
                    return;
                }
                return;
            case 10:
                lc2 lc2Var = (lc2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z11 = this.b;
                chat3.join_to_send = z11;
                mj7 messagesController = lc2Var.y.d.getMessagesController();
                long j = chat3.id;
                qg7 qg7Var = new qg7(lc2Var, z11, chat3, (byte) 14);
                kc2 kc2Var = new kc2(lc2Var, (z26) this.e, (byte) 0);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new xc5(messagesController, qg7Var, kc2Var, (byte) 22), 64);
                return;
            case 11:
                lc2 lc2Var2 = (lc2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z12 = this.b;
                chat4.join_request = z12;
                lc2Var2.y.d.getMessagesController().r5(chat4.id, 0L, z12, false, false, new jc2(lc2Var2, (byte) 0), new kz1(lc2Var2, (y26) this.e, (byte) 29));
                return;
            case 12:
                ze2 ze2Var = (ze2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                ze2Var.u = false;
                if (z13) {
                    ze2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    mj7.s1(ze2Var.C.a).k4(groupparticipants.users, false);
                    mj7.s1(ze2Var.C.a).d4(groupparticipants.chats, false);
                    ze2Var.n(groupparticipants.participants, z13, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                hh2 hh2Var = (hh2) this.c;
                boolean z14 = this.b;
                hh2Var.b = new ArrayList((ArrayList) this.d);
                ((ResultCallback) this.e).onComplete(hh2Var.d((z14 ? 1 : 0) | 2));
                return;
            case 14:
                by2 by2Var = (by2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                boolean z15 = this.b;
                String str5 = (String) this.e;
                int size2 = arrayList5.size();
                boolean z16 = false;
                int i16 = 0;
                while (i16 < size2) {
                    Object obj3 = arrayList5.get(i16);
                    i16++;
                    TLRPC.User user = (TLRPC.User) obj3;
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) by2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        by2Var.f0.remove(tL_contact);
                        by2Var.g0.remove(Long.valueOf(user.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    by2Var.d(false);
                }
                sv7 notificationCenter = by2Var.getNotificationCenter();
                int i17 = mj7.w5;
                notificationCenter.k(2, 1);
                by2Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    sv7.e().k(298, 1, ii6.a0("DeletedFromYourContacts", null, 2131751425, str5));
                    return;
                }
                return;
            case 15:
                lo3 lo3Var = (lo3) this.c;
                boolean z17 = this.b;
                vb5 vb5Var = (vb5) this.d;
                io3 io3Var = (io3) this.e;
                if (!z17) {
                    lo3Var.c = io3Var;
                    vb5Var.setRightText(lo3Var.H(io3Var));
                    vb5Var.setRightTextMargin(6);
                    lo3Var.J.clear();
                    lo3Var.d = true;
                    lo3Var.f();
                    lo3Var.P();
                    return;
                }
                return;
            case 16:
                iz3 iz3Var = (iz3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                kz3 kz3Var = iz3Var.s;
                if (iz3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        b04 b04Var = kz3Var.r;
                        ArrayList arrayList6 = kz3Var.n;
                        int i18 = b04.y1;
                        am7.a0(b04Var.a).z1(str6, messages_botresults);
                        iz3Var.h = messages_botresults.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(messages_botresults.results);
                        iz3Var.f();
                    }
                    kz3Var.d.c(false);
                    iz3Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                r94 r94Var = (r94) this.d;
                dp8 dp8Var = (dp8) this.e;
                b07 c = b07.c((Context) this.c);
                if (c == null) {
                    lqd.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    zc3 zc3Var = r94Var.s;
                    zc3Var.getClass();
                    zc3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (dp8Var) {
                    cp8 cp8Var = dp8Var.b;
                    cp8Var.getClass();
                    cp8Var.a(e);
                }
                return;
            case 18:
                boolean z20 = this.b;
                ayb aybVar3 = (ayb) this.e;
                bm.g((String) this.c);
                my0 my0Var = ((vy0) this.d).c;
                if (z20) {
                    new m41(my0Var, aybVar3).i(ii6.M0(2131746937, null)).j();
                    return;
                } else {
                    new m41(my0Var, aybVar3).k(false).j();
                    return;
                }
            case 19:
                vy0 vy0Var = (vy0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z21 = this.b;
                de deVar = (de) this.e;
                if (vy0Var != null && !vy0Var.I) {
                    vy0Var.r0(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        bm.f3(new l(editTextBoldCursor, (byte) 3));
                        return;
                    }
                    return;
                } else if (deVar != null && deVar.isShowing()) {
                    deVar.l(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        bm.f3(new l(editTextBoldCursor, (byte) 4));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                vf5 vf5Var = (vf5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z22 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        vf5Var.j1(null, tL_chatInviteExported3.link, true, z22);
                        return;
                    }
                }
                return;
            case 21:
                mj5 mj5Var = (mj5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    mj5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z23) {
                        if (mj5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(mj5Var.getParentActivity());
                            alertDialog$Builder3.a.U = ii6.M0(2131745664, null);
                            alertDialog$Builder3.a.S = ii6.M0(2131745662, null);
                            alertDialog$Builder3.g(ii6.M0(2131747473, null), null);
                            mj5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                mj5Var.e = false;
                mj5Var.a.f();
                return;
            case 22:
                w26 w26Var = (w26) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = w26Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            w26Var.setOnDismissListener(new s26(w26Var, z24, (byte) 1));
                        } else {
                            dk.c0(w26Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        }
                    }
                    w26Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                wi7 wi7Var = (wi7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = wi7Var.b;
                tL_document.id = wi7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = wi7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                xf4.H(k5Var.a);
                File L = xf4.L(tL_document, null, true, true);
                if (L.exists()) {
                    if (!z25) {
                        bm.f3(new oo6(mediaController, L, (byte) 4));
                        return;
                    }
                    return;
                }
                bm.f3(new oo6(k5Var, tL_document, (byte) 5));
                return;
            case 24:
                qy6 qy6Var = (qy6) this.c;
                boolean z26 = this.b;
                qy6Var.getMessagesController().k4((ArrayList) this.d, z26);
                qy6Var.getMessagesController().d4((ArrayList) this.e, z26);
                return;
            case 25:
                qy6 qy6Var2 = (qy6) this.c;
                boolean z27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                uo6 uo6Var = (uo6) this.e;
                try {
                    qy6Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = qy6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            cg4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = qy6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = qy6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i19 = 0;
                    while (i19 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i19);
                        SparseArray sparseArray = (SparseArray) uo6Var.f(bb7.B0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            bb7.u5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i20 = i9;
                            while (i20 < arrayList2.size()) {
                                bb7 bb7Var2 = (bb7) arrayList2.get(i20);
                                while (i9 < i7) {
                                    if (i9 == 0) {
                                        sQLitePreparedStatement2 = executeFast;
                                    } else {
                                        sQLitePreparedStatement2 = sQLitePreparedStatement4;
                                    }
                                    if (sQLitePreparedStatement2 == null) {
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                    } else {
                                        sQLitePreparedStatement2.requery();
                                        sQLitePreparedStatement2.bindByteBuffer(i8, nativeByteBuffer);
                                        sQLitePreparedStatement2.bindInteger(i7, message2.id);
                                        sQLitePreparedStatement2.bindInteger(3, bb7Var2.f1());
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, bb7.B0(bb7Var2.k));
                                        sQLitePreparedStatement2.step();
                                    }
                                    i9++;
                                    i7 = 2;
                                    sQLitePreparedStatement4 = sQLitePreparedStatement3;
                                    i8 = 1;
                                }
                                i20++;
                                i7 = 2;
                                i9 = 0;
                                i8 = 1;
                            }
                            sQLitePreparedStatement = sQLitePreparedStatement4;
                            nativeByteBuffer.reuse();
                        } else {
                            sQLitePreparedStatement = sQLitePreparedStatement4;
                        }
                        i19++;
                        i7 = 2;
                        i9 = 0;
                        sQLitePreparedStatement4 = sQLitePreparedStatement;
                        i8 = 1;
                    }
                    SQLitePreparedStatement sQLitePreparedStatement5 = sQLitePreparedStatement4;
                    executeFast.dispose();
                    if (sQLitePreparedStatement5 != null) {
                        sQLitePreparedStatement5.dispose();
                    }
                    qy6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z2 = true;
                }
                break;
            case 26:
                qy6 qy6Var3 = (qy6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        qy6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        qy6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                qy6 qy6Var4 = (qy6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    qy6Var4.u1(str7, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    qy6Var4.u1(str7, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                mj7 mj7Var = (mj7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = mj7Var.z0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    mj7Var.k4(contacts_blocked.users, false);
                    mj7Var.d4(contacts_blocked.chats, false);
                    mj7Var.getMessagesStorage().q1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    mj7Var.A0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    if (contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    mj7Var.B0 = z3;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i21 = 0; i21 < size3; i21++) {
                        longSparseIntArray.put(bb7.C1(contacts_blocked.blocked.get(i21).peer_id), 1);
                    }
                    mj7Var.y0 = false;
                    mj7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                mj7 mj7Var2 = (mj7) this.c;
                boolean z31 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                if (z31) {
                    mj7Var2.getNotificationCenter().k(2, 64);
                }
                mj7Var2.A5(0, -updates.chat_id, arrayList8);
                mj7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public fh(lc2 lc2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = lc2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public fh(m41 m41Var, boolean z, TLRPC.Chat chat, ayb aybVar) {
        this.a = (byte) 1;
        this.d = m41Var;
        this.b = z;
        this.c = chat;
        this.e = aybVar;
    }

    public fh(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public fh(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public fh(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    public fh(String str, int i, vy0 vy0Var, ayb aybVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = vy0Var;
        this.e = aybVar;
    }

    public fh(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
