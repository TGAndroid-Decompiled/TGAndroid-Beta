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

    public fh(my6 my6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = my6Var;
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
        rxb rxbVar;
        gwa gwaVar;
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
                            textView.setText(fi6.M0(i, null));
                            return;
                        } else if (chat.monoforum) {
                            textView.setText(fi6.M0(2131748713, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(fi6.M0(2131748709, null));
                            return;
                        } else {
                            textView.setText(fi6.M0(2131748722, null));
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
                rxb rxbVar2 = (rxb) this.e;
                if (z5) {
                    M0 = fi6.M0(2131753468, "BoostingGiveawayCreated");
                } else {
                    M0 = fi6.M0(2131753579, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (bf2.V(chat2)) {
                        i3 = 2131753542;
                    } else {
                        i3 = 2131753541;
                    }
                    M02 = fi6.M0(i3, null);
                } else {
                    if (bf2.V(chat2)) {
                        i2 = 2131753544;
                    } else {
                        i2 = 2131753543;
                    }
                    M02 = fi6.M0(i2, null);
                }
                e41 I = m41Var.I(2131624214, M0, bm.Q2(M02, vxb.pj, 0, new bo0(chat2), rxbVar2));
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
                        ((qmc) obj2).a(obj);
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
                uxb uxbVar = (uxb) this.e;
                boolean z7 = this.b;
                txb i11 = uxbVar.i(false);
                int i12 = ((txb) this.d).a;
                UndoView undoView = ((gw1) this.c).N3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                vxb.J1(uxbVar, false, i12, view);
                if (z7) {
                    vxb.h0(uxbVar, i11, true);
                    return;
                }
                return;
            case 5:
                ((gw1) this.c).R8((String) this.d, (xa7) this.e, this.b);
                return;
            case 6:
                qv1 qv1Var = (qv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                xa7 xa7Var = (xa7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                gw1 gw1Var = qv1Var.a;
                a37.s(null, null, 2131743950, new Object[]{gw1Var.getMessagesController().A1(ri3.n(message.from_id), false)}, spannableStringBuilder);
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
                        a37.s(null, null, 2131743947, new Object[]{n.g(), fc.K0(f)}, spannableStringBuilder);
                    } else {
                        a37.s(null, null, 2131743946, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    a37.s(null, null, 2131743948, new Object[]{n.g(), ld7.A0(message.suggested_post.schedule_date), fc.K0(f)}, spannableStringBuilder);
                } else {
                    a37.s(null, null, 2131743945, new Object[]{n.g(), ld7.A0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) gw1Var).currentAccount;
                a37.s(null, null, 2131743949, new Object[]{Long.valueOf(ij7.s1(i4).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                e41[] e41VarArr = new e41[1];
                o1 o1Var = new o1(e41VarArr, (byte) 13);
                de[] deVarArr = new de[1];
                String M03 = fi6.M0(2131743930, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747896;
                } else {
                    i5 = 2131743929;
                }
                de s0 = dk.s0(gw1Var, M03, spannableStringBuilder, fi6.M0(i5, null), false, new sg7(qv1Var, message, deVarArr, xa7Var, o1Var, (byte) 19));
                deVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z8 && n.a == jk.a) {
                    w21 a = x21.a(gw1Var.getParentActivity());
                    rxbVar = ((e) gw1Var).resourceProvider;
                    e41 G = new m41(a, rxbVar).G(2131624069, 10, fi6.M0(2131743944, null));
                    G.j = 60000;
                    G.k(true);
                    e41VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                ew1 ew1Var = (ew1) this.c;
                ew1Var.s((c24) this.d, (TLRPC.WallPaper) this.e, this.b);
                ew1Var.p(ew1Var.h);
                uu1 uu1Var = ew1Var.z.m1;
                if (uu1Var != null && (gwaVar = uu1Var.M) != null) {
                    gwaVar.invalidate();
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
                String S0 = fi6.D0().S0(lowerCase, true, false);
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
                            alertDialog$Builder2.a.U = fi6.M0(2131745664, null);
                            alertDialog$Builder2.a.S = fi6.M0(2131745662, null);
                            alertDialog$Builder2.g(fi6.M0(2131747473, null), null);
                            ub2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                xb6 xb6Var = ub2Var.H;
                if (xb6Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ub2Var.m0;
                    if (tL_chatInviteExported2 != null) {
                        str = tL_chatInviteExported2.link;
                    }
                    xb6Var.setLink(str);
                    ub2Var.H.c(ub2Var.m0, ub2Var.a0);
                    return;
                }
                return;
            case 10:
                lc2 lc2Var = (lc2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z11 = this.b;
                chat3.join_to_send = z11;
                ij7 messagesController = lc2Var.y.d.getMessagesController();
                long j = chat3.id;
                mg7 mg7Var = new mg7(lc2Var, z11, chat3, (byte) 14);
                kc2 kc2Var = new kc2(lc2Var, (w26) this.e, (byte) 0);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new uc5(messagesController, mg7Var, kc2Var, (byte) 22), 64);
                return;
            case 11:
                lc2 lc2Var2 = (lc2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z12 = this.b;
                chat4.join_request = z12;
                lc2Var2.y.d.getMessagesController().r5(chat4.id, 0L, z12, false, false, new jc2(lc2Var2, (byte) 0), new kz1(lc2Var2, (v26) this.e, (byte) 29));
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
                    ij7.s1(ze2Var.C.a).k4(groupparticipants.users, false);
                    ij7.s1(ze2Var.C.a).d4(groupparticipants.chats, false);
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
                ov7 notificationCenter = by2Var.getNotificationCenter();
                int i17 = ij7.w5;
                notificationCenter.k(2, 1);
                by2Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    ov7.e().k(298, 1, fi6.a0("DeletedFromYourContacts", null, 2131751425, str5));
                    return;
                }
                return;
            case 15:
                lo3 lo3Var = (lo3) this.c;
                boolean z17 = this.b;
                sb5 sb5Var = (sb5) this.d;
                io3 io3Var = (io3) this.e;
                if (!z17) {
                    lo3Var.c = io3Var;
                    sb5Var.setRightText(lo3Var.H(io3Var));
                    sb5Var.setRightTextMargin(6);
                    lo3Var.J.clear();
                    lo3Var.d = true;
                    lo3Var.f();
                    lo3Var.P();
                    return;
                }
                return;
            case 16:
                fz3 fz3Var = (fz3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                hz3 hz3Var = fz3Var.s;
                if (fz3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        yz3 yz3Var = hz3Var.r;
                        ArrayList arrayList6 = hz3Var.n;
                        int i18 = yz3.y1;
                        wl7.a0(yz3Var.a).y1(str6, messages_botresults);
                        fz3Var.h = messages_botresults.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(messages_botresults.results);
                        fz3Var.f();
                    }
                    hz3Var.d.c(false);
                    fz3Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                o94 o94Var = (o94) this.d;
                zo8 zo8Var = (zo8) this.e;
                xz6 c = xz6.c((Context) this.c);
                if (c == null) {
                    zpd.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    zc3 zc3Var = o94Var.s;
                    zc3Var.getClass();
                    zc3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (zo8Var) {
                    yo8 yo8Var = zo8Var.b;
                    yo8Var.getClass();
                    yo8Var.a(e);
                }
                return;
            case 18:
                boolean z20 = this.b;
                rxb rxbVar3 = (rxb) this.e;
                bm.g((String) this.c);
                my0 my0Var = ((vy0) this.d).c;
                if (z20) {
                    new m41(my0Var, rxbVar3).i(fi6.M0(2131746937, null)).j();
                    return;
                } else {
                    new m41(my0Var, rxbVar3).k(false).j();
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
                sf5 sf5Var = (sf5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z22 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        sf5Var.j1(null, tL_chatInviteExported3.link, true, z22);
                        return;
                    }
                }
                return;
            case 21:
                jj5 jj5Var = (jj5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    jj5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z23) {
                        if (jj5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(jj5Var.getParentActivity());
                            alertDialog$Builder3.a.U = fi6.M0(2131745664, null);
                            alertDialog$Builder3.a.S = fi6.M0(2131745662, null);
                            alertDialog$Builder3.g(fi6.M0(2131747473, null), null);
                            jj5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                jj5Var.e = false;
                jj5Var.a.f();
                return;
            case 22:
                t26 t26Var = (t26) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = t26Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            t26Var.setOnDismissListener(new p26(t26Var, z24, (byte) 1));
                        } else {
                            dk.c0(t26Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        }
                    }
                    t26Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                si7 si7Var = (si7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = si7Var.b;
                tL_document.id = si7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = si7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                uf4.H(k5Var.a);
                File L = uf4.L(tL_document, null, true, true);
                if (L.exists()) {
                    if (!z25) {
                        bm.f3(new lo6(mediaController, L, (byte) 4));
                        return;
                    }
                    return;
                }
                bm.f3(new lo6(k5Var, tL_document, (byte) 5));
                return;
            case 24:
                my6 my6Var = (my6) this.c;
                boolean z26 = this.b;
                my6Var.getMessagesController().k4((ArrayList) this.d, z26);
                my6Var.getMessagesController().d4((ArrayList) this.e, z26);
                return;
            case 25:
                my6 my6Var2 = (my6) this.c;
                boolean z27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ro6 ro6Var = (ro6) this.e;
                try {
                    my6Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = my6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            zf4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = my6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = my6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i19 = 0;
                    while (i19 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i19);
                        SparseArray sparseArray = (SparseArray) ro6Var.f(xa7.B0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            xa7.u5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i20 = i9;
                            while (i20 < arrayList2.size()) {
                                xa7 xa7Var2 = (xa7) arrayList2.get(i20);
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
                                        sQLitePreparedStatement2.bindInteger(3, xa7Var2.f1());
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, xa7.B0(xa7Var2.k));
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
                    my6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z2 = true;
                }
                break;
            case 26:
                my6 my6Var3 = (my6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        my6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        my6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                my6 my6Var4 = (my6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    my6Var4.u1(str7, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    my6Var4.u1(str7, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                ij7 ij7Var = (ij7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = ij7Var.z0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    ij7Var.k4(contacts_blocked.users, false);
                    ij7Var.d4(contacts_blocked.chats, false);
                    ij7Var.getMessagesStorage().p1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    ij7Var.A0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    if (contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ij7Var.B0 = z3;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i21 = 0; i21 < size3; i21++) {
                        longSparseIntArray.put(xa7.C1(contacts_blocked.blocked.get(i21).peer_id), 1);
                    }
                    ij7Var.y0 = false;
                    ij7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                ij7 ij7Var2 = (ij7) this.c;
                boolean z31 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                if (z31) {
                    ij7Var2.getNotificationCenter().k(2, 64);
                }
                ij7Var2.A5(0, -updates.chat_id, arrayList8);
                ij7Var2.getNotificationCenter().k(3, new Object[0]);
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

    public fh(m41 m41Var, boolean z, TLRPC.Chat chat, rxb rxbVar) {
        this.a = (byte) 1;
        this.d = m41Var;
        this.b = z;
        this.c = chat;
        this.e = rxbVar;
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

    public fh(String str, int i, vy0 vy0Var, rxb rxbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = vy0Var;
        this.e = rxbVar;
    }

    public fh(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
