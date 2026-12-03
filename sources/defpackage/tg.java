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
public final class tg implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public tg(iw6 iw6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 28;
        this.c = iw6Var;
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
        stb stbVar;
        jsa jsaVar;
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
                if (z4 && oe2.T(chat)) {
                    View c = alertDialog$Builder.a.c(-1);
                    if (c instanceof TextView) {
                        TextView textView = (TextView) c;
                        if (zArr[0]) {
                            if (oe2.V(chat)) {
                                i = 2131752388;
                            } else {
                                i = 2131751487;
                            }
                            textView.setText(qf6.M0(i, null));
                            return;
                        } else if (chat.monoforum) {
                            textView.setText(qf6.M0(2131748738, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(qf6.M0(2131748734, null));
                            return;
                        } else {
                            textView.setText(qf6.M0(2131748747, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                c41 c41Var = (c41) this.d;
                boolean z5 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                stb stbVar2 = (stb) this.e;
                if (z5) {
                    M0 = qf6.M0(2131753466, "BoostingGiveawayCreated");
                } else {
                    M0 = qf6.M0(2131753577, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (oe2.V(chat2)) {
                        i3 = 2131753540;
                    } else {
                        i3 = 2131753539;
                    }
                    M02 = qf6.M0(i3, null);
                } else {
                    if (oe2.V(chat2)) {
                        i2 = 2131753542;
                    } else {
                        i2 = 2131753541;
                    }
                    M02 = qf6.M0(i2, null);
                }
                u31 I = c41Var.I(2131624213, M0, pl.P2(M02, wtb.xj, 0, new qn0(chat2), stbVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                a81 a81Var = (a81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z6 = this.b;
                HashMap hashMap = a81Var.c;
                if (hashMap != null && (arrayList = (ArrayList) hashMap.get(pair)) != null) {
                    int size = arrayList.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj2 = arrayList.get(i12);
                        i12++;
                        ((qic) obj2).a(obj);
                    }
                    if (z6) {
                        arrayList.clear();
                        a81Var.c.remove(pair);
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
                UndoView undoView = ((cw1) this.c).N3;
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
                ((cw1) this.c).U8((String) this.d, (u87) this.e, this.b);
                return;
            case 6:
                mv1 mv1Var = (mv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                u87 u87Var = (u87) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                cw1 cw1Var = mv1Var.a;
                x07.s(null, null, 2131744031, new Object[]{cw1Var.getMessagesController().A1(vh3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                wj n = wj.n(message.suggested_post.price);
                if (n.a == xj.b) {
                    f = cw1Var.getMessagesController().n4.g.f();
                } else {
                    f = cw1Var.getMessagesController().n4.d.f();
                }
                if (z8) {
                    n = wj.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z8) {
                        x07.s(null, null, 2131744028, new Object[]{n.g(), cc.J0(f)}, spannableStringBuilder);
                    } else {
                        x07.s(null, null, 2131744027, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    x07.s(null, null, 2131744029, new Object[]{n.g(), eb7.A0(message.suggested_post.schedule_date), cc.J0(f)}, spannableStringBuilder);
                } else {
                    x07.s(null, null, 2131744026, new Object[]{n.g(), eb7.A0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) cw1Var).currentAccount;
                x07.s(null, null, 2131744030, new Object[]{Long.valueOf(ah7.s1(i4).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                u31[] u31VarArr = new u31[1];
                o1 o1Var = new o1(u31VarArr, (byte) 13);
                qd[] qdVarArr = new qd[1];
                String M03 = qf6.M0(2131744011, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747968;
                } else {
                    i5 = 2131744010;
                }
                qd s0 = rj.s0(cw1Var, M03, spannableStringBuilder, qf6.M0(i5, null), false, new pe7(mv1Var, message, qdVarArr, u87Var, o1Var, (byte) 19));
                qdVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z8 && n.a == xj.a) {
                    m21 a = n21.a(cw1Var.getParentActivity());
                    stbVar = ((e) cw1Var).resourceProvider;
                    u31 G = new c41(a, stbVar).G(2131624068, 10, qf6.M0(2131744025, null));
                    G.j = 60000;
                    G.k(true);
                    u31VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                aw1 aw1Var = (aw1) this.c;
                aw1Var.r((i14) this.d, (TLRPC.WallPaper) this.e, this.b);
                aw1Var.o(aw1Var.h);
                qu1 qu1Var = aw1Var.G.m1;
                if (qu1Var != null && (jsaVar = qu1Var.M) != null) {
                    jsaVar.invalidate();
                    return;
                }
                return;
            case 8:
                c52 c52Var = (c52) this.c;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                c52Var.getClass();
                String lowerCase = ((String) this.d).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pl.e3(new gz1(c52Var, new ArrayList(), (byte) 15));
                    return;
                }
                String S0 = qf6.D0().S0(lowerCase, true, false);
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
                        w42 w42Var = (w42) arrayList3.get(i16);
                        File file = w42Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i17 = 0;
                            while (true) {
                                if (i17 < i15) {
                                    String str3 = strArr[i17];
                                    String str4 = w42Var.b;
                                    if (str4 != null) {
                                        z = str4.toLowerCase().contains(str3);
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        arrayList4.add(w42Var);
                                    } else {
                                        i17++;
                                    }
                                }
                            }
                        }
                    }
                }
                pl.e3(new gz1(c52Var, arrayList4, (byte) 15));
                return;
            case 9:
                kb2 kb2Var = (kb2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    kb2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = kb2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z10) {
                        if (kb2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kb2Var.getParentActivity());
                            alertDialog$Builder2.a.U = qf6.M0(2131745737, null);
                            alertDialog$Builder2.a.S = qf6.M0(2131745735, null);
                            alertDialog$Builder2.g(qf6.M0(2131747545, null), null);
                            kb2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                h96 h96Var = kb2Var.H;
                if (h96Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = kb2Var.m0;
                    if (tL_chatInviteExported2 != null) {
                        str = tL_chatInviteExported2.link;
                    }
                    h96Var.setLink(str);
                    kb2Var.H.c(kb2Var.m0, kb2Var.a0);
                    return;
                }
                return;
            case 10:
                zb2 zb2Var = (zb2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z11 = this.b;
                chat3.join_to_send = z11;
                ah7 messagesController = zb2Var.y.d.getMessagesController();
                long j = chat3.id;
                ie7 ie7Var = new ie7(zb2Var, z11, chat3, (byte) 14);
                yb2 yb2Var = new yb2(zb2Var, (k06) this.e, (byte) 1);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new ga5(messagesController, ie7Var, yb2Var, (byte) 22), 64);
                return;
            case 11:
                zb2 zb2Var2 = (zb2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z12 = this.b;
                chat4.join_request = z12;
                zb2Var2.y.d.getMessagesController().r5(chat4.id, 0L, z12, false, false, new xb2(zb2Var2, (byte) 0), new yb2(zb2Var2, (j06) this.e, (byte) 0));
                return;
            case 12:
                me2 me2Var = (me2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                me2Var.u = false;
                if (z13) {
                    me2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    ah7.s1(me2Var.C.a).k4(groupparticipants.users, false);
                    ah7.s1(me2Var.C.a).d4(groupparticipants.chats, false);
                    me2Var.n(groupparticipants.participants, z13, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                rg2 rg2Var = (rg2) this.c;
                boolean z14 = this.b;
                rg2Var.b = new ArrayList((ArrayList) this.d);
                ((ResultCallback) this.e).onComplete(rg2Var.d((z14 ? 1 : 0) | 2));
                return;
            case 14:
                jx2 jx2Var = (jx2) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) jx2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        jx2Var.f0.remove(tL_contact);
                        jx2Var.g0.remove(Long.valueOf(user.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    jx2Var.d(false);
                }
                es7 notificationCenter = jx2Var.getNotificationCenter();
                int i19 = ah7.u5;
                notificationCenter.k(2, 1);
                jx2Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    es7.e().k(296, 1, qf6.a0("DeletedFromYourContacts", null, 2131751423, str5));
                    return;
                }
                return;
            case 15:
                rn3 rn3Var = (rn3) this.c;
                boolean z17 = this.b;
                i95 i95Var = (i95) this.d;
                on3 on3Var = (on3) this.e;
                if (!z17) {
                    rn3Var.c = on3Var;
                    i95Var.setRightText(rn3Var.H(on3Var));
                    i95Var.setRightTextMargin(6);
                    rn3Var.J.clear();
                    rn3Var.d = true;
                    rn3Var.f();
                    rn3Var.P();
                    return;
                }
                return;
            case 16:
                ky3 ky3Var = (ky3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                my3 my3Var = ky3Var.s;
                if (ky3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        dz3 dz3Var = my3Var.r;
                        ArrayList arrayList6 = my3Var.n;
                        int i20 = dz3.y1;
                        pj7.a0(dz3Var.a).x1(str6, messages_botresults);
                        ky3Var.h = messages_botresults.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(messages_botresults.results);
                        ky3Var.f();
                    }
                    my3Var.d.c(false);
                    ky3Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                u84 u84Var = (u84) this.d;
                ol8 ol8Var = (ol8) this.e;
                tx6 b = tx6.b((Context) this.c);
                if (b == null) {
                    amd.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    ec3 ec3Var = u84Var.s;
                    ec3Var.getClass();
                    ec3Var.f.a(b);
                }
                LogSessionId d = b.d();
                synchronized (ol8Var) {
                    nl8 nl8Var = ol8Var.b;
                    nl8Var.getClass();
                    nl8Var.a(d);
                }
                return;
            case 18:
                boolean z20 = this.b;
                stb stbVar3 = (stb) this.e;
                pl.g((String) this.c);
                cy0 cy0Var = ((ly0) this.d).c;
                if (z20) {
                    new c41(cy0Var, stbVar3).i(qf6.M0(2131747009, null)).j();
                    return;
                } else {
                    new c41(cy0Var, stbVar3).k(false).j();
                    return;
                }
            case 19:
                ly0 ly0Var = (ly0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z21 = this.b;
                qd qdVar = (qd) this.e;
                if (ly0Var != null && !ly0Var.I) {
                    ly0Var.r0(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        pl.e3(new l(editTextBoldCursor, (byte) 3));
                        return;
                    }
                    return;
                } else if (qdVar != null && qdVar.isShowing()) {
                    qdVar.k(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        pl.e3(new l(editTextBoldCursor, (byte) 4));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                fd5 fd5Var = (fd5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z22 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        fd5Var.j1(null, tL_chatInviteExported3.link, true, z22);
                        return;
                    }
                }
                return;
            case 21:
                yg5 yg5Var = (yg5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    yg5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z23) {
                        if (yg5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(yg5Var.getParentActivity());
                            alertDialog$Builder3.a.U = qf6.M0(2131745737, null);
                            alertDialog$Builder3.a.S = qf6.M0(2131745735, null);
                            alertDialog$Builder3.g(qf6.M0(2131747545, null), null);
                            yg5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                yg5Var.e = false;
                yg5Var.a.f();
                return;
            case 22:
                h06 h06Var = (h06) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = h06Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            h06Var.setOnDismissListener(new d06(h06Var, z24, (byte) 1));
                        } else {
                            rj.c0(h06Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        }
                    }
                    h06Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                lg7 lg7Var = (lg7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = lg7Var.b;
                tL_document.id = lg7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = lg7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                qe4.H(k5Var.a);
                File L = qe4.L(tL_document, null, true, true);
                if (L.exists()) {
                    if (!z25) {
                        pl.e3(new y96(mediaController, L, (byte) 29));
                        return;
                    }
                    return;
                }
                pl.e3(new nr6(k5Var, tL_document, (byte) 0));
                return;
            case 24:
                MediaController mediaController2 = (MediaController) this.c;
                File file2 = (File) this.d;
                boolean z26 = this.b;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mediaController2.getClass();
                if (!file2.exists()) {
                    boolean z27 = e21.a;
                    ve4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController2.l1 + " writedFrames" + mediaController2.m1), true);
                } else {
                    iw6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, dw6.a(mediaController2, file2.getAbsolutePath(), z26));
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
                es7.f(mediaController2.i1).k(159, new Object[0]);
                es7.f(mediaController2.i1).k(162, Integer.valueOf(mediaController2.h1), tL_document2, file2.getAbsolutePath());
                mediaController2.b0(false);
                return;
            case 25:
                iw6 iw6Var = (iw6) this.c;
                boolean z28 = this.b;
                iw6Var.getMessagesController().k4((ArrayList) this.d, z28);
                iw6Var.getMessagesController().d4((ArrayList) this.e, z28);
                return;
            case 26:
                iw6 iw6Var2 = (iw6) this.c;
                boolean z29 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                bm6 bm6Var = (bm6) this.e;
                try {
                    iw6Var2.getMessagesStorage().b.beginTransaction();
                    if (z29) {
                        try {
                            executeFast = iw6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e) {
                            e = e;
                            z2 = true;
                            ve4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = iw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = iw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i21 = 0;
                    while (i21 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i21);
                        SparseArray sparseArray = (SparseArray) bm6Var.f(u87.B0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            u87.r5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i22 = i11;
                            while (i22 < arrayList2.size()) {
                                u87 u87Var2 = (u87) arrayList2.get(i22);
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
                                        sQLitePreparedStatement2.bindInteger(3, u87Var2.f1());
                                        i8 = i9;
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, u87.B0(u87Var2.k));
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
                    iw6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z2 = true;
                }
                break;
            case 27:
                iw6 iw6Var3 = (iw6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z30 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z30) {
                        iw6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        iw6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 28:
                iw6 iw6Var4 = (iw6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z31 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    iw6Var4.u1(str7, z31, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    iw6Var4.u1(str7, z31, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            default:
                ah7 ah7Var = (ah7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z32 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = ah7Var.z0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    ah7Var.k4(contacts_blocked.users, false);
                    ah7Var.d4(contacts_blocked.chats, false);
                    ah7Var.getMessagesStorage().o1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z32) {
                        longSparseIntArray.clear();
                    }
                    ah7Var.A0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    if (contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ah7Var.B0 = z3;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i23 = 0; i23 < size3; i23++) {
                        longSparseIntArray.put(u87.C1(contacts_blocked.blocked.get(i23).peer_id), 1);
                    }
                    ah7Var.y0 = false;
                    ah7Var.getNotificationCenter().k(44, new Object[0]);
                    return;
                }
                return;
        }
    }

    public tg(zb2 zb2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = zb2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public tg(c41 c41Var, boolean z, TLRPC.Chat chat, stb stbVar) {
        this.a = (byte) 1;
        this.d = c41Var;
        this.b = z;
        this.c = chat;
        this.e = stbVar;
    }

    public tg(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public tg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public tg(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    public tg(String str, int i, ly0 ly0Var, stb stbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = ly0Var;
        this.e = stbVar;
    }

    public tg(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
