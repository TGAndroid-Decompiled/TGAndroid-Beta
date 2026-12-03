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
public final class sg implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public sg(gw6 gw6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 28;
        this.c = gw6Var;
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
        rtb rtbVar;
        isa isaVar;
        int i6;
        boolean z;
        boolean z2;
        SQLitePreparedStatement executeFast;
        int i7;
        SQLitePreparedStatement sQLitePreparedStatement;
        ArrayList arrayList2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        int i8;
        SQLitePreparedStatement sQLitePreparedStatement3;
        boolean z3;
        int i9 = 2;
        View view = null;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        String str = null;
        r10 = null;
        String str2 = null;
        int i10 = 1;
        int i11 = 0;
        switch (this.a) {
            case 0:
                boolean z4 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z4 && ne2.T(chat)) {
                    View c = alertDialog$Builder.a.c(-1);
                    if (c instanceof TextView) {
                        TextView textView = (TextView) c;
                        if (zArr[0]) {
                            if (ne2.V(chat)) {
                                i = 2131752388;
                            } else {
                                i = 2131751487;
                            }
                            textView.setText(of6.M0(i, null));
                            return;
                        } else if (chat.monoforum) {
                            textView.setText(of6.M0(2131748738, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(of6.M0(2131748734, null));
                            return;
                        } else {
                            textView.setText(of6.M0(2131748747, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                b41 b41Var = (b41) this.d;
                boolean z5 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                rtb rtbVar2 = (rtb) this.e;
                if (z5) {
                    M0 = of6.M0(2131753466, "BoostingGiveawayCreated");
                } else {
                    M0 = of6.M0(2131753577, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (ne2.V(chat2)) {
                        i3 = 2131753540;
                    } else {
                        i3 = 2131753539;
                    }
                    M02 = of6.M0(i3, null);
                } else {
                    if (ne2.V(chat2)) {
                        i2 = 2131753542;
                    } else {
                        i2 = 2131753541;
                    }
                    M02 = of6.M0(i2, null);
                }
                t31 I = b41Var.I(2131624213, M0, ol.O2(M02, wtb.xj, 0, new pn0(chat2), rtbVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                z71 z71Var = (z71) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z6 = this.b;
                HashMap hashMap = z71Var.c;
                if (hashMap != null && (arrayList = (ArrayList) hashMap.get(pair)) != null) {
                    int size = arrayList.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj2 = arrayList.get(i12);
                        i12++;
                        ((pic) obj2).a(obj);
                    }
                    if (z6) {
                        arrayList.clear();
                        z71Var.c.remove(pair);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                vtb vtbVar = (vtb) this.e;
                boolean z7 = this.b;
                utb i13 = vtbVar.i(false);
                int i14 = ((utb) this.d).a;
                UndoView undoView = ((bw1) this.c).N3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                wtb.I1(vtbVar, false, i14, view);
                if (z7) {
                    wtb.j0(vtbVar, i13, true);
                    return;
                }
                return;
            case 5:
                ((bw1) this.c).U8((String) this.d, (s87) this.e, this.b);
                return;
            case 6:
                lv1 lv1Var = (lv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                s87 s87Var = (s87) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                bw1 bw1Var = lv1Var.a;
                my6.s(null, null, 2131744033, new Object[]{bw1Var.getMessagesController().A1(uh3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                vj n = vj.n(message.suggested_post.price);
                if (n.a == wj.b) {
                    f = bw1Var.getMessagesController().l4.g.f();
                } else {
                    f = bw1Var.getMessagesController().l4.d.f();
                }
                if (z8) {
                    n = vj.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z8) {
                        my6.s(null, null, 2131744030, new Object[]{n.g(), cc.J0(f)}, spannableStringBuilder);
                    } else {
                        my6.s(null, null, 2131744029, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    my6.s(null, null, 2131744031, new Object[]{n.g(), cb7.A0(message.suggested_post.schedule_date), cc.J0(f)}, spannableStringBuilder);
                } else {
                    my6.s(null, null, 2131744028, new Object[]{n.g(), cb7.A0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) bw1Var).currentAccount;
                my6.s(null, null, 2131744032, new Object[]{Long.valueOf(yg7.s1(i4).l4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                t31[] t31VarArr = new t31[1];
                o1 o1Var = new o1(t31VarArr, (byte) 13);
                pd[] pdVarArr = new pd[1];
                String M03 = of6.M0(2131744013, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747968;
                } else {
                    i5 = 2131744012;
                }
                pd s0 = qj.s0(bw1Var, M03, spannableStringBuilder, of6.M0(i5, null), false, new oe7(lv1Var, message, pdVarArr, s87Var, o1Var, (byte) 19));
                pdVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z8 && n.a == wj.a) {
                    l21 a = m21.a(bw1Var.getParentActivity());
                    rtbVar = ((e) bw1Var).resourceProvider;
                    t31 G = new b41(a, rtbVar).G(2131624068, 10, of6.M0(2131744027, null));
                    G.j = 60000;
                    G.k(true);
                    t31VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                zv1 zv1Var = (zv1) this.c;
                zv1Var.r((h14) this.d, (TLRPC.WallPaper) this.e, this.b);
                zv1Var.o(zv1Var.h);
                pu1 pu1Var = zv1Var.G.m1;
                if (pu1Var != null && (isaVar = pu1Var.M) != null) {
                    isaVar.invalidate();
                    return;
                }
                return;
            case 8:
                b52 b52Var = (b52) this.c;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                b52Var.getClass();
                String lowerCase = ((String) this.d).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    ol.d3(new fz1(b52Var, new ArrayList(), (byte) 15));
                    return;
                }
                String S0 = of6.D0().S0(lowerCase, true, false);
                if (!lowerCase.equals(S0) && S0.length() != 0) {
                    str2 = S0;
                }
                if (str2 != null) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
                int i15 = i6 + 1;
                String[] strArr = new String[i15];
                strArr[0] = lowerCase;
                if (str2 != null) {
                    strArr[1] = str2;
                }
                ArrayList arrayList4 = new ArrayList();
                if (!z9) {
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        v42 v42Var = (v42) arrayList3.get(i16);
                        File file = v42Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i17 = 0;
                            while (true) {
                                if (i17 < i15) {
                                    String str3 = strArr[i17];
                                    String str4 = v42Var.b;
                                    if (str4 != null) {
                                        z = str4.toLowerCase().contains(str3);
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        arrayList4.add(v42Var);
                                    } else {
                                        i17++;
                                    }
                                }
                            }
                        }
                    }
                }
                ol.d3(new fz1(b52Var, arrayList4, (byte) 15));
                return;
            case 9:
                jb2 jb2Var = (jb2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    jb2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = jb2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z10) {
                        if (jb2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(jb2Var.getParentActivity());
                            alertDialog$Builder2.a.U = of6.M0(2131745739, null);
                            alertDialog$Builder2.a.S = of6.M0(2131745737, null);
                            alertDialog$Builder2.g(of6.M0(2131747545, null), null);
                            jb2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                f96 f96Var = jb2Var.H;
                if (f96Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = jb2Var.m0;
                    if (tL_chatInviteExported2 != null) {
                        str = tL_chatInviteExported2.link;
                    }
                    f96Var.setLink(str);
                    jb2Var.H.c(jb2Var.m0, jb2Var.a0);
                    return;
                }
                return;
            case 10:
                yb2 yb2Var = (yb2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z11 = this.b;
                chat3.join_to_send = z11;
                yg7 messagesController = yb2Var.y.d.getMessagesController();
                long j = chat3.id;
                ce7 ce7Var = new ce7(yb2Var, z11, chat3, (byte) 14);
                xb2 xb2Var = new xb2(yb2Var, (i06) this.e, (byte) 1);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new ea5(messagesController, ce7Var, xb2Var, (byte) 22), 64);
                return;
            case 11:
                yb2 yb2Var2 = (yb2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z12 = this.b;
                chat4.join_request = z12;
                yb2Var2.y.d.getMessagesController().p5(chat4.id, 0L, z12, false, false, new wb2(yb2Var2, (byte) 0), new xb2(yb2Var2, (h06) this.e, (byte) 0));
                return;
            case 12:
                le2 le2Var = (le2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                le2Var.u = false;
                if (z13) {
                    le2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    yg7.s1(le2Var.C.a).i4(groupparticipants.users, false);
                    yg7.s1(le2Var.C.a).b4(groupparticipants.chats, false);
                    le2Var.n(groupparticipants.participants, z13, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                qg2 qg2Var = (qg2) this.c;
                boolean z14 = this.b;
                qg2Var.b = new ArrayList((ArrayList) this.d);
                ((ResultCallback) this.e).onComplete(qg2Var.d((z14 ? 1 : 0) | 2));
                return;
            case 14:
                ix2 ix2Var = (ix2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                boolean z15 = this.b;
                String str5 = (String) this.e;
                int size2 = arrayList5.size();
                boolean z16 = false;
                int i18 = 0;
                while (i18 < size2) {
                    Object obj3 = arrayList5.get(i18);
                    i18++;
                    TLRPC.User user = (TLRPC.User) obj3;
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) ix2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        ix2Var.f0.remove(tL_contact);
                        ix2Var.g0.remove(Long.valueOf(user.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    ix2Var.d(false);
                }
                ds7 notificationCenter = ix2Var.getNotificationCenter();
                int i19 = yg7.s5;
                notificationCenter.k(2, 1);
                ix2Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    ds7.e().k(296, 1, of6.a0("DeletedFromYourContacts", null, 2131751423, str5));
                    return;
                }
                return;
            case 15:
                qn3 qn3Var = (qn3) this.c;
                boolean z17 = this.b;
                g95 g95Var = (g95) this.d;
                nn3 nn3Var = (nn3) this.e;
                if (!z17) {
                    qn3Var.c = nn3Var;
                    g95Var.setRightText(qn3Var.H(nn3Var));
                    g95Var.setRightTextMargin(6);
                    qn3Var.J.clear();
                    qn3Var.d = true;
                    qn3Var.f();
                    qn3Var.P();
                    return;
                }
                return;
            case 16:
                jy3 jy3Var = (jy3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                ly3 ly3Var = jy3Var.s;
                if (jy3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        cz3 cz3Var = ly3Var.r;
                        ArrayList arrayList6 = ly3Var.n;
                        int i20 = cz3.y1;
                        oj7.a0(cz3Var.a).w1(str6, messages_botresults);
                        jy3Var.h = messages_botresults.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(messages_botresults.results);
                        jy3Var.f();
                    }
                    ly3Var.d.c(false);
                    jy3Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                t84 t84Var = (t84) this.d;
                nl8 nl8Var = (nl8) this.e;
                rx6 b = rx6.b((Context) this.c);
                if (b == null) {
                    amd.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    dc3 dc3Var = t84Var.s;
                    dc3Var.getClass();
                    dc3Var.f.a(b);
                }
                LogSessionId d = b.d();
                synchronized (nl8Var) {
                    ml8 ml8Var = nl8Var.b;
                    ml8Var.getClass();
                    ml8Var.a(d);
                }
                return;
            case 18:
                boolean z20 = this.b;
                rtb rtbVar3 = (rtb) this.e;
                ol.g((String) this.c);
                by0 by0Var = ((ky0) this.d).c;
                if (z20) {
                    new b41(by0Var, rtbVar3).i(of6.M0(2131747009, null)).j();
                    return;
                } else {
                    new b41(by0Var, rtbVar3).k(false).j();
                    return;
                }
            case 19:
                ky0 ky0Var = (ky0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z21 = this.b;
                pd pdVar = (pd) this.e;
                if (ky0Var != null && !ky0Var.I) {
                    ky0Var.r0(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        ol.d3(new l(editTextBoldCursor, (byte) 3));
                        return;
                    }
                    return;
                } else if (pdVar != null && pdVar.isShowing()) {
                    pdVar.k(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        ol.d3(new l(editTextBoldCursor, (byte) 4));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                dd5 dd5Var = (dd5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z22 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        dd5Var.j1(null, tL_chatInviteExported3.link, true, z22);
                        return;
                    }
                }
                return;
            case 21:
                wg5 wg5Var = (wg5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    wg5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z23) {
                        if (wg5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(wg5Var.getParentActivity());
                            alertDialog$Builder3.a.U = of6.M0(2131745739, null);
                            alertDialog$Builder3.a.S = of6.M0(2131745737, null);
                            alertDialog$Builder3.g(of6.M0(2131747545, null), null);
                            wg5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                wg5Var.e = false;
                wg5Var.a.f();
                return;
            case 22:
                f06 f06Var = (f06) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = f06Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            f06Var.setOnDismissListener(new b06(f06Var, z24, (byte) 1));
                        } else {
                            qj.c0(f06Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        }
                    }
                    f06Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                jg7 jg7Var = (jg7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = jg7Var.b;
                tL_document.id = jg7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = jg7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                pe4.H(k5Var.a);
                File L = pe4.L(tL_document, null, true, true);
                if (L.exists()) {
                    if (!z25) {
                        ol.d3(new w96(mediaController, L, (byte) 29));
                        return;
                    }
                    return;
                }
                ol.d3(new lr6(k5Var, tL_document, (byte) 0));
                return;
            case 24:
                MediaController mediaController2 = (MediaController) this.c;
                File file2 = (File) this.d;
                boolean z26 = this.b;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mediaController2.getClass();
                if (!file2.exists()) {
                    boolean z27 = d21.a;
                    ue4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController2.l1 + " writedFrames" + mediaController2.m1), true);
                } else {
                    gw6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, bw6.a(mediaController2, file2.getAbsolutePath(), z26));
                }
                tL_document2.date = ConnectionsManager.getInstance(mediaController2.i1).getCurrentTime();
                tL_document2.size = (int) file2.length();
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                tL_documentAttributeAudio.voice = true;
                byte[] waveform = MediaController.getWaveform(file2.getAbsolutePath());
                tL_documentAttributeAudio.waveform = waveform;
                if (waveform != null) {
                    tL_documentAttributeAudio.flags |= 4;
                }
                tL_documentAttributeAudio.duration = mediaController2.l1 / 1000.0d;
                tL_document2.attributes.clear();
                tL_document2.attributes.add(tL_documentAttributeAudio);
                ds7.f(mediaController2.i1).k(159, new Object[0]);
                ds7.f(mediaController2.i1).k(162, Integer.valueOf(mediaController2.h1), tL_document2, file2.getAbsolutePath());
                mediaController2.a0(false);
                return;
            case 25:
                gw6 gw6Var = (gw6) this.c;
                boolean z28 = this.b;
                gw6Var.getMessagesController().i4((ArrayList) this.d, z28);
                gw6Var.getMessagesController().b4((ArrayList) this.e, z28);
                return;
            case 26:
                gw6 gw6Var2 = (gw6) this.c;
                boolean z29 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                zl6 zl6Var = (zl6) this.e;
                try {
                    gw6Var2.getMessagesStorage().b.beginTransaction();
                    if (z29) {
                        try {
                            executeFast = gw6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e) {
                            e = e;
                            z2 = true;
                            ue4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = gw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = gw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i21 = 0;
                    while (i21 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i21);
                        SparseArray sparseArray = (SparseArray) zl6Var.f(s87.B0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            s87.q5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i22 = i11;
                            while (i22 < arrayList2.size()) {
                                s87 s87Var2 = (s87) arrayList2.get(i22);
                                while (i11 < i9) {
                                    if (i11 == 0) {
                                        sQLitePreparedStatement2 = executeFast;
                                    } else {
                                        sQLitePreparedStatement2 = sQLitePreparedStatement4;
                                    }
                                    if (sQLitePreparedStatement2 == null) {
                                        i8 = i9;
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                    } else {
                                        sQLitePreparedStatement2.requery();
                                        sQLitePreparedStatement2.bindByteBuffer(i10, nativeByteBuffer);
                                        sQLitePreparedStatement2.bindInteger(i9, message2.id);
                                        sQLitePreparedStatement2.bindInteger(3, s87Var2.e1());
                                        i8 = i9;
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, s87.B0(s87Var2.k));
                                        sQLitePreparedStatement2.step();
                                    }
                                    i11++;
                                    sQLitePreparedStatement4 = sQLitePreparedStatement3;
                                    i9 = i8;
                                    i10 = 1;
                                }
                                i22++;
                                i10 = 1;
                                i11 = 0;
                            }
                            i7 = i9;
                            sQLitePreparedStatement = sQLitePreparedStatement4;
                            nativeByteBuffer.reuse();
                        } else {
                            i7 = i9;
                            sQLitePreparedStatement = sQLitePreparedStatement4;
                        }
                        i21++;
                        sQLitePreparedStatement4 = sQLitePreparedStatement;
                        i9 = i7;
                        i10 = 1;
                        i11 = 0;
                    }
                    SQLitePreparedStatement sQLitePreparedStatement5 = sQLitePreparedStatement4;
                    executeFast.dispose();
                    if (sQLitePreparedStatement5 != null) {
                        sQLitePreparedStatement5.dispose();
                    }
                    gw6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z2 = true;
                }
                break;
            case 27:
                gw6 gw6Var3 = (gw6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z30 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z30) {
                        gw6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        gw6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 28:
                gw6 gw6Var4 = (gw6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z31 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    gw6Var4.u1(str7, z31, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    gw6Var4.u1(str7, z31, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            default:
                yg7 yg7Var = (yg7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z32 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = yg7Var.x0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    yg7Var.i4(contacts_blocked.users, false);
                    yg7Var.b4(contacts_blocked.chats, false);
                    yg7Var.getMessagesStorage().n1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z32) {
                        longSparseIntArray.clear();
                    }
                    yg7Var.y0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    if (contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    yg7Var.z0 = z3;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i23 = 0; i23 < size3; i23++) {
                        longSparseIntArray.put(s87.B1(contacts_blocked.blocked.get(i23).peer_id), 1);
                    }
                    yg7Var.w0 = false;
                    yg7Var.getNotificationCenter().k(44, new Object[0]);
                    return;
                }
                return;
        }
    }

    public sg(yb2 yb2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = yb2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public sg(b41 b41Var, boolean z, TLRPC.Chat chat, rtb rtbVar) {
        this.a = (byte) 1;
        this.d = b41Var;
        this.b = z;
        this.c = chat;
        this.e = rtbVar;
    }

    public sg(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public sg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public sg(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    public sg(String str, int i, ky0 ky0Var, rtb rtbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = ky0Var;
        this.e = rtbVar;
    }

    public sg(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
