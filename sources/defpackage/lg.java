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
public final class lg implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public lg(qu6 qu6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 28;
        this.c = qu6Var;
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
        trb trbVar;
        eu8 eu8Var;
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
                if (z4 && gd2.T(chat)) {
                    View c = alertDialog$Builder.a.c(-1);
                    if (c instanceof TextView) {
                        TextView textView = (TextView) c;
                        if (zArr[0]) {
                            if (gd2.V(chat)) {
                                i = 2131752388;
                            } else {
                                i = 2131751487;
                            }
                            textView.setText(xd6.M0(i, null));
                            return;
                        } else if (chat.monoforum) {
                            textView.setText(xd6.M0(2131748741, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(xd6.M0(2131748737, null));
                            return;
                        } else {
                            textView.setText(xd6.M0(2131748750, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                e31 e31Var = (e31) this.d;
                boolean z5 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                trb trbVar2 = (trb) this.e;
                if (z5) {
                    M0 = xd6.M0(2131753466, "BoostingGiveawayCreated");
                } else {
                    M0 = xd6.M0(2131753577, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (gd2.V(chat2)) {
                        i3 = 2131753540;
                    } else {
                        i3 = 2131753539;
                    }
                    M02 = xd6.M0(i3, null);
                } else {
                    if (gd2.V(chat2)) {
                        i2 = 2131753542;
                    } else {
                        i2 = 2131753541;
                    }
                    M02 = xd6.M0(i2, null);
                }
                w21 I = e31Var.I(2131624213, M0, hl.O2(M02, xrb.xj, 0, new sm0(chat2), trbVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                c71 c71Var = (c71) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z6 = this.b;
                HashMap hashMap = c71Var.c;
                if (hashMap != null && (arrayList = (ArrayList) hashMap.get(pair)) != null) {
                    int size = arrayList.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj2 = arrayList.get(i12);
                        i12++;
                        ((ngc) obj2).a(obj);
                    }
                    if (z6) {
                        arrayList.clear();
                        c71Var.c.remove(pair);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                wrb wrbVar = (wrb) this.e;
                boolean z7 = this.b;
                vrb i13 = wrbVar.i(false);
                int i14 = ((vrb) this.d).a;
                UndoView undoView = ((cv1) this.c).N3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                xrb.I1(wrbVar, false, i14, view);
                if (z7) {
                    xrb.j0(wrbVar, i13, true);
                    return;
                }
                return;
            case 5:
                ((cv1) this.c).T8((String) this.d, (a77) this.e, this.b);
                return;
            case 6:
                mu1 mu1Var = (mu1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                a77 a77Var = (a77) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                cv1 cv1Var = mu1Var.a;
                uv6.t(null, null, 2131744039, new Object[]{cv1Var.getMessagesController().A1(ig3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                oj n = oj.n(message.suggested_post.price);
                if (n.a == pj.b) {
                    f = cv1Var.getMessagesController().l4.g.f();
                } else {
                    f = cv1Var.getMessagesController().l4.d.f();
                }
                if (z8) {
                    n = oj.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z8) {
                        uv6.t(null, null, 2131744036, new Object[]{n.g(), cc.I0(f)}, spannableStringBuilder);
                    } else {
                        uv6.t(null, null, 2131744035, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    uv6.t(null, null, 2131744037, new Object[]{n.g(), j97.G0(message.suggested_post.schedule_date), cc.I0(f)}, spannableStringBuilder);
                } else {
                    uv6.t(null, null, 2131744034, new Object[]{n.g(), j97.G0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) cv1Var).currentAccount;
                uv6.t(null, null, 2131744038, new Object[]{Long.valueOf(ef7.s1(i4).l4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                w21[] w21VarArr = new w21[1];
                o1 o1Var = new o1(w21VarArr, (byte) 13);
                id[] idVarArr = new id[1];
                String M03 = xd6.M0(2131744019, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747973;
                } else {
                    i5 = 2131744018;
                }
                id s0 = jj.s0(cv1Var, M03, spannableStringBuilder, xd6.M0(i5, null), false, new vc7(mu1Var, message, idVarArr, a77Var, o1Var, (byte) 19));
                idVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z8 && n.a == pj.a) {
                    o11 a = p11.a(cv1Var.getParentActivity());
                    trbVar = ((e) cv1Var).resourceProvider;
                    w21 G = new e31(a, trbVar).G(2131624068, 10, xd6.M0(2131744033, null));
                    G.j = 60000;
                    G.k(true);
                    w21VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                av1 av1Var = (av1) this.c;
                av1Var.r((qz3) this.d, (TLRPC.WallPaper) this.e, this.b);
                av1Var.o(av1Var.h);
                qt1 qt1Var = av1Var.G.m1;
                if (qt1Var != null && (eu8Var = qt1Var.M) != null) {
                    eu8Var.invalidate();
                    return;
                }
                return;
            case 8:
                y32 y32Var = (y32) this.c;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                y32Var.getClass();
                String lowerCase = ((String) this.d).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    hl.d3(new gy1(y32Var, new ArrayList(), (byte) 15));
                    return;
                }
                String S0 = xd6.D0().S0(lowerCase, true, false);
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
                        s32 s32Var = (s32) arrayList3.get(i16);
                        File file = s32Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i17 = 0;
                            while (true) {
                                if (i17 < i15) {
                                    String str3 = strArr[i17];
                                    String str4 = s32Var.b;
                                    if (str4 != null) {
                                        z = str4.toLowerCase().contains(str3);
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        arrayList4.add(s32Var);
                                    } else {
                                        i17++;
                                    }
                                }
                            }
                        }
                    }
                }
                hl.d3(new gy1(y32Var, arrayList4, (byte) 15));
                return;
            case 9:
                ca2 ca2Var = (ca2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    ca2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = ca2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z10) {
                        if (ca2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ca2Var.getParentActivity());
                            alertDialog$Builder2.a.U = xd6.M0(2131745744, null);
                            alertDialog$Builder2.a.S = xd6.M0(2131745742, null);
                            alertDialog$Builder2.g(xd6.M0(2131747550, null), null);
                            ca2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                p76 p76Var = ca2Var.H;
                if (p76Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ca2Var.m0;
                    if (tL_chatInviteExported2 != null) {
                        str = tL_chatInviteExported2.link;
                    }
                    p76Var.setLink(str);
                    ca2Var.H.c(ca2Var.m0, ca2Var.a0);
                    return;
                }
                return;
            case 10:
                ra2 ra2Var = (ra2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z11 = this.b;
                chat3.join_to_send = z11;
                ef7 messagesController = ra2Var.y.d.getMessagesController();
                long j = chat3.id;
                jc7 jc7Var = new jc7(ra2Var, z11, chat3, (byte) 14);
                ma2 ma2Var = new ma2(ra2Var, (qy5) this.e, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new n85(messagesController, jc7Var, ma2Var, (byte) 22), 64);
                return;
            case 11:
                ra2 ra2Var2 = (ra2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z12 = this.b;
                chat4.join_request = z12;
                ra2Var2.y.d.getMessagesController().q5(chat4.id, 0L, z12, false, false, new qa2(ra2Var2, (byte) 0), new ma2(ra2Var2, (py5) this.e, (byte) 1));
                return;
            case 12:
                ed2 ed2Var = (ed2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                ed2Var.u = false;
                if (z13) {
                    ed2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    ef7.s1(ed2Var.C.a).j4(groupparticipants.users, false);
                    ef7.s1(ed2Var.C.a).c4(groupparticipants.chats, false);
                    ed2Var.n(groupparticipants.participants, z13, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                kf2 kf2Var = (kf2) this.c;
                boolean z14 = this.b;
                kf2Var.b = new ArrayList((ArrayList) this.d);
                ((ResultCallback) this.e).onComplete(kf2Var.d((z14 ? 1 : 0) | 2));
                return;
            case 14:
                wv2 wv2Var = (wv2) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) wv2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        wv2Var.f0.remove(tL_contact);
                        wv2Var.g0.remove(Long.valueOf(user.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    wv2Var.d(false);
                }
                lq7 notificationCenter = wv2Var.getNotificationCenter();
                int i19 = ef7.s5;
                notificationCenter.k(2, 1);
                wv2Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    lq7.e().k(296, 1, xd6.a0("DeletedFromYourContacts", null, 2131751423, str5));
                    return;
                }
                return;
            case 15:
                fm3 fm3Var = (fm3) this.c;
                boolean z17 = this.b;
                p75 p75Var = (p75) this.d;
                cm3 cm3Var = (cm3) this.e;
                if (!z17) {
                    fm3Var.c = cm3Var;
                    p75Var.setRightText(fm3Var.H(cm3Var));
                    p75Var.setRightTextMargin(6);
                    fm3Var.J.clear();
                    fm3Var.d = true;
                    fm3Var.f();
                    fm3Var.P();
                    return;
                }
                return;
            case 16:
                rw3 rw3Var = (rw3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                tw3 tw3Var = rw3Var.s;
                if (rw3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        lx3 lx3Var = tw3Var.r;
                        ArrayList arrayList6 = tw3Var.n;
                        int i20 = lx3.C1;
                        uh7.a0(lx3Var.a).w1(str6, messages_botresults);
                        rw3Var.h = messages_botresults.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(messages_botresults.results);
                        rw3Var.f();
                    }
                    tw3Var.d.c(false);
                    rw3Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                d74 d74Var = (d74) this.d;
                sj8 sj8Var = (sj8) this.e;
                cw6 b = cw6.b((Context) this.c);
                if (b == null) {
                    xjd.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    qa3 qa3Var = d74Var.s;
                    qa3Var.getClass();
                    qa3Var.f.a(b);
                }
                LogSessionId d = b.d();
                synchronized (sj8Var) {
                    rj8 rj8Var = sj8Var.b;
                    rj8Var.getClass();
                    rj8Var.a(d);
                }
                return;
            case 18:
                boolean z20 = this.b;
                trb trbVar3 = (trb) this.e;
                hl.g((String) this.c);
                ex0 ex0Var = ((nx0) this.d).c;
                if (z20) {
                    new e31(ex0Var, trbVar3).i(xd6.M0(2131747014, null)).j();
                    return;
                } else {
                    new e31(ex0Var, trbVar3).k(false).j();
                    return;
                }
            case 19:
                nx0 nx0Var = (nx0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z21 = this.b;
                id idVar = (id) this.e;
                if (nx0Var != null && !nx0Var.J) {
                    nx0Var.w0(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        hl.d3(new l(editTextBoldCursor, (byte) 3));
                        return;
                    }
                    return;
                } else if (idVar != null && idVar.isShowing()) {
                    idVar.k(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        hl.d3(new l(editTextBoldCursor, (byte) 4));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                lb5 lb5Var = (lb5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z22 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        lb5Var.p1(null, tL_chatInviteExported3.link, true, z22);
                        return;
                    }
                }
                return;
            case 21:
                ff5 ff5Var = (ff5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    ff5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z23) {
                        if (ff5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ff5Var.getParentActivity());
                            alertDialog$Builder3.a.U = xd6.M0(2131745744, null);
                            alertDialog$Builder3.a.S = xd6.M0(2131745742, null);
                            alertDialog$Builder3.g(xd6.M0(2131747550, null), null);
                            ff5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                ff5Var.e = false;
                ff5Var.a.f();
                return;
            case 22:
                ny5 ny5Var = (ny5) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = ny5Var.n1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            ny5Var.setOnDismissListener(new jy5(ny5Var, z24, (byte) 1));
                        } else {
                            jj.c0(ny5Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        }
                    }
                    ny5Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                pe7 pe7Var = (pe7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = pe7Var.b;
                tL_document.id = pe7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = pe7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                zc4.H(k5Var.a);
                File K = zc4.K(tL_document, null, true, true);
                if (K.exists()) {
                    if (!z25) {
                        hl.d3(new vp6(mediaController, K, (byte) 0));
                        return;
                    }
                    return;
                }
                hl.d3(new vp6(k5Var, tL_document, (byte) 1));
                return;
            case 24:
                MediaController mediaController2 = (MediaController) this.c;
                File file2 = (File) this.d;
                boolean z26 = this.b;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mediaController2.getClass();
                if (!file2.exists()) {
                    boolean z27 = g11.a;
                    ed4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController2.l1 + " writedFrames" + mediaController2.m1), true);
                } else {
                    qu6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, lu6.a(mediaController2, file2.getAbsolutePath(), z26));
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
                lq7.f(mediaController2.i1).k(159, new Object[0]);
                lq7.f(mediaController2.i1).k(162, Integer.valueOf(mediaController2.h1), tL_document2, file2.getAbsolutePath());
                mediaController2.b0(false);
                return;
            case 25:
                qu6 qu6Var = (qu6) this.c;
                boolean z28 = this.b;
                qu6Var.getMessagesController().j4((ArrayList) this.d, z28);
                qu6Var.getMessagesController().c4((ArrayList) this.e, z28);
                return;
            case 26:
                qu6 qu6Var2 = (qu6) this.c;
                boolean z29 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ik6 ik6Var = (ik6) this.e;
                try {
                    qu6Var2.getMessagesStorage().b.beginTransaction();
                    if (z29) {
                        try {
                            executeFast = qu6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e) {
                            e = e;
                            z2 = true;
                            ed4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = qu6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = qu6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i21 = 0;
                    while (i21 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i21);
                        SparseArray sparseArray = (SparseArray) ik6Var.f(a77.B0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            a77.p5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i22 = i11;
                            while (i22 < arrayList2.size()) {
                                a77 a77Var2 = (a77) arrayList2.get(i22);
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
                                        sQLitePreparedStatement2.bindInteger(3, a77Var2.e1());
                                        i8 = i9;
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, a77.B0(a77Var2.k));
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
                    qu6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z2 = true;
                }
                break;
            case 27:
                qu6 qu6Var3 = (qu6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z30 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z30) {
                        qu6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        qu6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 28:
                qu6 qu6Var4 = (qu6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z31 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    qu6Var4.u1(str7, z31, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    qu6Var4.u1(str7, z31, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            default:
                ef7 ef7Var = (ef7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z32 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = ef7Var.x0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    ef7Var.j4(contacts_blocked.users, false);
                    ef7Var.c4(contacts_blocked.chats, false);
                    ef7Var.getMessagesStorage().n1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z32) {
                        longSparseIntArray.clear();
                    }
                    ef7Var.y0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    if (contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ef7Var.z0 = z3;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i23 = 0; i23 < size3; i23++) {
                        longSparseIntArray.put(a77.B1(contacts_blocked.blocked.get(i23).peer_id), 1);
                    }
                    ef7Var.w0 = false;
                    ef7Var.getNotificationCenter().k(44, new Object[0]);
                    return;
                }
                return;
        }
    }

    public lg(ra2 ra2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = ra2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public lg(e31 e31Var, boolean z, TLRPC.Chat chat, trb trbVar) {
        this.a = (byte) 1;
        this.d = e31Var;
        this.b = z;
        this.c = chat;
        this.e = trbVar;
    }

    public lg(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public lg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public lg(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    public lg(String str, int i, nx0 nx0Var, trb trbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = nx0Var;
        this.e = trbVar;
    }

    public lg(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
