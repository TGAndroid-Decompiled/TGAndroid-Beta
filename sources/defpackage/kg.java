package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.metrics.LogSessionId;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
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
public final class kg implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public kg(ot6 ot6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 28;
        this.c = ot6Var;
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
        kqb kqbVar;
        vs8 vs8Var;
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
                if (z4 && fd2.T(chat)) {
                    View c = alertDialog$Builder.a.c(-1);
                    if (c instanceof TextView) {
                        TextView textView = (TextView) c;
                        if (zArr[0]) {
                            if (fd2.V(chat)) {
                                i = 2131752388;
                            } else {
                                i = 2131751487;
                            }
                            textView.setText(sc6.M0(i, null));
                            return;
                        } else if (chat.monoforum) {
                            textView.setText(sc6.M0(2131748741, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(sc6.M0(2131748737, null));
                            return;
                        } else {
                            textView.setText(sc6.M0(2131748750, null));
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
                kqb kqbVar2 = (kqb) this.e;
                if (z5) {
                    M0 = sc6.M0(2131753466, "BoostingGiveawayCreated");
                } else {
                    M0 = sc6.M0(2131753577, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (fd2.V(chat2)) {
                        i3 = 2131753540;
                    } else {
                        i3 = 2131753539;
                    }
                    M02 = sc6.M0(i3, null);
                } else {
                    if (fd2.V(chat2)) {
                        i2 = 2131753542;
                    } else {
                        i2 = 2131753541;
                    }
                    M02 = sc6.M0(i2, null);
                }
                w21 I = e31Var.I(2131624213, M0, gl.O2(M02, pqb.xj, 0, new sm0(chat2), kqbVar2));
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
                        ((gfc) obj2).a(obj);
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
                oqb oqbVar = (oqb) this.e;
                boolean z7 = this.b;
                nqb i13 = oqbVar.i(false);
                int i14 = ((nqb) this.d).a;
                UndoView undoView = ((cv1) this.c).N3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                pqb.I1(oqbVar, false, i14, view);
                if (z7) {
                    pqb.j0(oqbVar, i13, true);
                    return;
                }
                return;
            case 5:
                ((cv1) this.c).U8((String) this.d, (y57) this.e, this.b);
                return;
            case 6:
                mu1 mu1Var = (mu1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                y57 y57Var = (y57) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                cv1 cv1Var = mu1Var.a;
                uv6.s(null, null, 2131744039, new Object[]{cv1Var.getMessagesController().A1(fg3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                nj n = nj.n(message.suggested_post.price);
                if (n.a == oj.b) {
                    f = cv1Var.getMessagesController().l4.g.f();
                } else {
                    f = cv1Var.getMessagesController().l4.d.f();
                }
                if (z8) {
                    n = nj.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z8) {
                        uv6.s(null, null, 2131744036, new Object[]{n.g(), bc.I0(f)}, spannableStringBuilder);
                    } else {
                        uv6.s(null, null, 2131744035, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    uv6.s(null, null, 2131744037, new Object[]{n.g(), h87.G0(message.suggested_post.schedule_date), bc.I0(f)}, spannableStringBuilder);
                } else {
                    uv6.s(null, null, 2131744034, new Object[]{n.g(), h87.G0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) cv1Var).currentAccount;
                uv6.s(null, null, 2131744038, new Object[]{Long.valueOf(ce7.s1(i4).l4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                w21[] w21VarArr = new w21[1];
                o1 o1Var = new o1(w21VarArr, (byte) 13);
                hd[] hdVarArr = new hd[1];
                String M03 = sc6.M0(2131744019, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747973;
                } else {
                    i5 = 2131744018;
                }
                hd s0 = ij.s0(cv1Var, M03, spannableStringBuilder, sc6.M0(i5, null), false, new tb7(mu1Var, message, hdVarArr, y57Var, o1Var, (byte) 19));
                hdVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z8 && n.a == oj.a) {
                    o11 a = p11.a(cv1Var.getParentActivity());
                    kqbVar = ((e) cv1Var).resourceProvider;
                    w21 G = new e31(a, kqbVar).G(2131624068, 10, sc6.M0(2131744033, null));
                    G.j = 60000;
                    G.k(true);
                    w21VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                av1 av1Var = (av1) this.c;
                av1Var.r((nz3) this.d, (TLRPC.WallPaper) this.e, this.b);
                av1Var.o(av1Var.h);
                qt1 qt1Var = av1Var.G.m1;
                if (qt1Var != null && (vs8Var = qt1Var.M) != null) {
                    vs8Var.invalidate();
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
                    gl.d3(new gy1(y32Var, new ArrayList(), (byte) 15));
                    return;
                }
                String S0 = sc6.D0().S0(lowerCase, true, false);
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
                gl.d3(new gy1(y32Var, arrayList4, (byte) 15));
                return;
            case 9:
                ba2 ba2Var = (ba2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    ba2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = ba2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z10) {
                        if (ba2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ba2Var.getParentActivity());
                            alertDialog$Builder2.a.U = sc6.M0(2131745744, null);
                            alertDialog$Builder2.a.S = sc6.M0(2131745742, null);
                            alertDialog$Builder2.g(sc6.M0(2131747550, null), null);
                            ba2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                l66 l66Var = ba2Var.H;
                if (l66Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ba2Var.m0;
                    if (tL_chatInviteExported2 != null) {
                        str = tL_chatInviteExported2.link;
                    }
                    l66Var.setLink(str);
                    ba2Var.H.c(ba2Var.m0, ba2Var.a0);
                    return;
                }
                return;
            case 10:
                qa2 qa2Var = (qa2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z11 = this.b;
                chat3.join_to_send = z11;
                ce7 messagesController = qa2Var.y.d.getMessagesController();
                long j = chat3.id;
                hb7 hb7Var = new hb7(qa2Var, z11, chat3, (byte) 14);
                la2 la2Var = new la2(qa2Var, (nx5) this.e, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new j75(messagesController, hb7Var, la2Var, (byte) 22), 64);
                return;
            case 11:
                qa2 qa2Var2 = (qa2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z12 = this.b;
                chat4.join_request = z12;
                qa2Var2.y.d.getMessagesController().q5(chat4.id, 0L, z12, false, false, new pa2(qa2Var2, (byte) 0), new la2(qa2Var2, (mx5) this.e, (byte) 1));
                return;
            case 12:
                dd2 dd2Var = (dd2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                dd2Var.u = false;
                if (z13) {
                    dd2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    ce7.s1(dd2Var.C.a).j4(groupparticipants.users, false);
                    ce7.s1(dd2Var.C.a).c4(groupparticipants.chats, false);
                    dd2Var.n(groupparticipants.participants, z13, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                jf2 jf2Var = (jf2) this.c;
                boolean z14 = this.b;
                jf2Var.b = new ArrayList((ArrayList) this.d);
                ((ResultCallback) this.e).onComplete(jf2Var.d((z14 ? 1 : 0) | 2));
                return;
            case 14:
                uv2 uv2Var = (uv2) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) uv2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        uv2Var.f0.remove(tL_contact);
                        uv2Var.g0.remove(Long.valueOf(user.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    uv2Var.d(false);
                }
                ep7 notificationCenter = uv2Var.getNotificationCenter();
                int i19 = ce7.s5;
                notificationCenter.k(2, 1);
                uv2Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    ep7.e().k(296, 1, sc6.a0("DeletedFromYourContacts", null, 2131751423, str5));
                    return;
                }
                return;
            case 15:
                dm3 dm3Var = (dm3) this.c;
                boolean z17 = this.b;
                m65 m65Var = (m65) this.d;
                am3 am3Var = (am3) this.e;
                if (!z17) {
                    dm3Var.c = am3Var;
                    m65Var.setRightText(dm3Var.H(am3Var));
                    m65Var.setRightTextMargin(6);
                    dm3Var.J.clear();
                    dm3Var.d = true;
                    dm3Var.f();
                    dm3Var.P();
                    return;
                }
                return;
            case 16:
                ow3 ow3Var = (ow3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                qw3 qw3Var = ow3Var.s;
                if (ow3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        ix3 ix3Var = qw3Var.r;
                        ArrayList arrayList6 = qw3Var.n;
                        int i20 = ix3.C1;
                        rg7.a0(ix3Var.a).w1(str6, messages_botresults);
                        ow3Var.h = messages_botresults.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(messages_botresults.results);
                        ow3Var.f();
                    }
                    qw3Var.d.c(false);
                    ow3Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                b74 b74Var = (b74) this.d;
                ki8 ki8Var = (ki8) this.e;
                zu6 b = zu6.b((Context) this.c);
                if (b == null) {
                    bid.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    na3 na3Var = b74Var.s;
                    na3Var.getClass();
                    na3Var.f.a(b);
                }
                LogSessionId d = b.d();
                synchronized (ki8Var) {
                    ji8 ji8Var = ki8Var.b;
                    ji8Var.getClass();
                    ji8Var.a(d);
                }
                return;
            case 18:
                boolean z20 = this.b;
                kqb kqbVar3 = (kqb) this.e;
                gl.g((String) this.c);
                ex0 ex0Var = ((nx0) this.d).c;
                if (z20) {
                    new e31(ex0Var, kqbVar3).i(sc6.M0(2131747014, null)).j();
                    return;
                } else {
                    new e31(ex0Var, kqbVar3).k(false).j();
                    return;
                }
            case 19:
                nx0 nx0Var = (nx0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z21 = this.b;
                hd hdVar = (hd) this.e;
                if (nx0Var != null && !nx0Var.J) {
                    nx0Var.w0(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        gl.d3(new l(editTextBoldCursor, (byte) 3));
                        return;
                    }
                    return;
                } else if (hdVar != null && hdVar.isShowing()) {
                    hdVar.k(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        gl.d3(new l(editTextBoldCursor, (byte) 4));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                ha5 ha5Var = (ha5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z22 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        ha5Var.p1(null, tL_chatInviteExported3.link, true, z22);
                        return;
                    }
                }
                return;
            case 21:
                be5 be5Var = (be5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    be5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z23) {
                        if (be5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(be5Var.getParentActivity());
                            alertDialog$Builder3.a.U = sc6.M0(2131745744, null);
                            alertDialog$Builder3.a.S = sc6.M0(2131745742, null);
                            alertDialog$Builder3.g(sc6.M0(2131747550, null), null);
                            be5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                be5Var.e = false;
                be5Var.a.f();
                return;
            case 22:
                kx5 kx5Var = (kx5) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = kx5Var.n1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            kx5Var.setOnDismissListener(new gx5(kx5Var, z24, (byte) 1));
                        } else {
                            ij.c0(kx5Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        }
                    }
                    kx5Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                nd7 nd7Var = (nd7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z25 = this.b;
                String[] strArr2 = MediaController.W1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = nd7Var.b;
                tL_document.id = nd7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = nd7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                tc4.H(k5Var.a);
                File K = tc4.K(tL_document, null, true, true);
                if (K.exists()) {
                    if (!z25) {
                        gl.d3(new c76(mediaController, K, (byte) 29));
                        return;
                    }
                    return;
                }
                gl.d3(new ro6(k5Var, tL_document, (byte) 0));
                return;
            case 24:
                MediaController mediaController2 = (MediaController) this.c;
                File file2 = (File) this.d;
                boolean z26 = this.b;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) this.e;
                String[] strArr3 = MediaController.W1;
                mediaController2.getClass();
                if (!file2.exists()) {
                    boolean z27 = g11.a;
                    yc4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController2.l1 + " writedFrames" + mediaController2.m1), true);
                } else {
                    ot6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, jt6.a(mediaController2, file2.getAbsolutePath(), z26));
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
                ep7.f(mediaController2.i1).k(159, new Object[0]);
                ep7.f(mediaController2.i1).k(163, Integer.valueOf(mediaController2.h1), tL_document2, file2.getAbsolutePath());
                mediaController2.c0(false);
                return;
            case 25:
                ot6 ot6Var = (ot6) this.c;
                boolean z28 = this.b;
                ot6Var.getMessagesController().j4((ArrayList) this.d, z28);
                ot6Var.getMessagesController().c4((ArrayList) this.e, z28);
                return;
            case 26:
                ot6 ot6Var2 = (ot6) this.c;
                boolean z29 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ej6 ej6Var = (ej6) this.e;
                try {
                    ot6Var2.getMessagesStorage().b.beginTransaction();
                    if (z29) {
                        try {
                            executeFast = ot6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e) {
                            e = e;
                            z2 = true;
                            yc4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = ot6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = ot6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i21 = 0;
                    while (i21 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i21);
                        SparseArray sparseArray = (SparseArray) ej6Var.f(y57.B0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            y57.p5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i22 = i11;
                            while (i22 < arrayList2.size()) {
                                y57 y57Var2 = (y57) arrayList2.get(i22);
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
                                        sQLitePreparedStatement2.bindInteger(3, y57Var2.e1());
                                        i8 = i9;
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, y57.B0(y57Var2.k));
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
                    ot6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z2 = true;
                }
                break;
            case 27:
                ot6 ot6Var3 = (ot6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z30 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z30) {
                        ot6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        ot6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 28:
                ot6 ot6Var4 = (ot6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z31 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    ot6Var4.u1(str7, z31, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    ot6Var4.u1(str7, z31, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            default:
                ce7 ce7Var = (ce7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z32 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = ce7Var.x0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    ce7Var.j4(contacts_blocked.users, false);
                    ce7Var.c4(contacts_blocked.chats, false);
                    ce7Var.getMessagesStorage().n1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z32) {
                        longSparseIntArray.clear();
                    }
                    ce7Var.y0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    if (contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ce7Var.z0 = z3;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i23 = 0; i23 < size3; i23++) {
                        longSparseIntArray.put(y57.B1(contacts_blocked.blocked.get(i23).peer_id), 1);
                    }
                    ce7Var.w0 = false;
                    ce7Var.getNotificationCenter().k(44, new Object[0]);
                    return;
                }
                return;
        }
    }

    public kg(qa2 qa2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = qa2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public kg(e31 e31Var, boolean z, TLRPC.Chat chat, kqb kqbVar) {
        this.a = (byte) 1;
        this.d = e31Var;
        this.b = z;
        this.c = chat;
        this.e = kqbVar;
    }

    public kg(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public kg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public kg(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    public kg(String str, int i, nx0 nx0Var, kqb kqbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = nx0Var;
        this.e = kqbVar;
    }

    public kg(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
