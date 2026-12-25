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
import org.telegram.tlgen.TLMethod_channels_toggleJoinToSend;
import org.telegram.tlgen.TLMethod_contacts_getBlocked;
import org.telegram.tlgen.TLMethod_messages_importChatInvite;
import org.telegram.tlgen.TLMethod_phone_getGroupParticipants;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class gi implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public gi(i57 i57Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = i57Var;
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
        z6c z6cVar;
        g5b g5bVar;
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
                if (z4 && fh2.T(chat)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            if (fh2.V(chat)) {
                                i = 2131752355;
                            } else {
                                i = 2131751453;
                            }
                            textView.setText(uo6.M0(i, null));
                            return;
                        } else if (chat.monoforum) {
                            textView.setText(uo6.M0(2131748634, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(uo6.M0(2131748630, null));
                            return;
                        } else {
                            textView.setText(uo6.M0(2131748643, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                b61 b61Var = (b61) this.d;
                boolean z5 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                z6c z6cVar2 = (z6c) this.e;
                if (z5) {
                    M0 = uo6.M0(2131753436, "BoostingGiveawayCreated");
                } else {
                    M0 = uo6.M0(2131753547, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (fh2.V(chat2)) {
                        i3 = 2131753510;
                    } else {
                        i3 = 2131753509;
                    }
                    M02 = uo6.M0(i3, null);
                } else {
                    if (fh2.V(chat2)) {
                        i2 = 2131753512;
                    } else {
                        i2 = 2131753511;
                    }
                    M02 = uo6.M0(i2, null);
                }
                u51 I = b61Var.I(2131624228, M0, cn.R2(M02, d7c.pj, 0, new qp0(chat2), z6cVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                da1 da1Var = (da1) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z6 = this.b;
                HashMap hashMap = da1Var.c;
                if (hashMap != null && (arrayList = (ArrayList) hashMap.get(pair)) != null) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        ((cxc) obj2).a(obj);
                    }
                    if (z6) {
                        arrayList.clear();
                        da1Var.c.remove(pair);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                c7c c7cVar = (c7c) this.e;
                boolean z7 = this.b;
                b7c i11 = c7cVar.i(false);
                int i12 = ((b7c) this.d).a;
                UndoView undoView = ((wx1) this.c).R3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                d7c.K1(c7cVar, false, i12, view);
                if (z7) {
                    d7c.i0(c7cVar, i11, true);
                    return;
                }
                return;
            case 5:
                ((wx1) this.c).c9((String) this.d, (qh7) this.e, this.b);
                return;
            case 6:
                gx1 gx1Var = (gx1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                qh7 qh7Var = (qh7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                wx1 wx1Var = gx1Var.a;
                jz6.u(null, null, 2131743843, new Object[]{wx1Var.getMessagesController().E1(im3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                jl n = jl.n(message.suggested_post.price);
                if (n.a == kl.b) {
                    f = wx1Var.getMessagesController().r4.g.f();
                } else {
                    f = wx1Var.getMessagesController().r4.d.f();
                }
                if (z8) {
                    n = jl.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z8) {
                        jz6.u(null, null, 2131743840, new Object[]{n.g(), fc.R0(f)}, spannableStringBuilder);
                    } else {
                        jz6.u(null, null, 2131743839, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    jz6.u(null, null, 2131743841, new Object[]{n.g(), ek7.B0(message.suggested_post.schedule_date), fc.R0(f)}, spannableStringBuilder);
                } else {
                    jz6.u(null, null, 2131743838, new Object[]{n.g(), ek7.B0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) wx1Var).currentAccount;
                jz6.u(null, null, 2131743842, new Object[]{Long.valueOf(cq7.w1(i4).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                u51[] u51VarArr = new u51[1];
                n1 n1Var = new n1(u51VarArr, (byte) 13);
                ef[] efVarArr = new ef[1];
                String M03 = uo6.M0(2131743823, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747819;
                } else {
                    i5 = 2131743822;
                }
                ef s0 = el.s0(wx1Var, M03, spannableStringBuilder, uo6.M0(i5, null), false, new rn7(gx1Var, message, efVarArr, qh7Var, n1Var, (byte) 19));
                efVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z8 && n.a == kl.a) {
                    m41 a = n41.a(wx1Var.getParentActivity());
                    z6cVar = ((e) wx1Var).resourceProvider;
                    u51 G = new b61(a, z6cVar).G(2131624084, 10, uo6.M0(2131743837, null));
                    G.j = 60000;
                    G.k(true);
                    u51VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                ux1 ux1Var = (ux1) this.c;
                ux1Var.t((f64) this.d, (TLRPC.WallPaper) this.e, this.b);
                ux1Var.p(ux1Var.h);
                jw1 jw1Var = ux1Var.B.q1;
                if (jw1Var != null && (g5bVar = jw1Var.P) != null) {
                    g5bVar.invalidate();
                    return;
                }
                return;
            case 8:
                d72 d72Var = (d72) this.c;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                d72Var.getClass();
                String lowerCase = ((String) this.d).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    cn.g3(new a12(d72Var, new ArrayList(), (byte) 16));
                    return;
                }
                String S0 = uo6.D0().S0(lowerCase, true, false);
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
                        x62 x62Var = (x62) arrayList3.get(i14);
                        File file = x62Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i15 = 0;
                            while (true) {
                                if (i15 < i13) {
                                    String str3 = strArr[i15];
                                    String str4 = x62Var.b;
                                    if (str4 != null) {
                                        z = str4.toLowerCase().contains(str3);
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        arrayList4.add(x62Var);
                                    } else {
                                        i15++;
                                    }
                                }
                            }
                        }
                    }
                }
                cn.g3(new a12(d72Var, arrayList4, (byte) 16));
                return;
            case 9:
                xd2 xd2Var = (xd2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    xd2Var.p0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = xd2Var.c0;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z10) {
                        if (xd2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xd2Var.getParentActivity());
                            alertDialog$Builder2.a.X = uo6.M0(2131745586, null);
                            alertDialog$Builder2.a.V = uo6.M0(2131745584, null);
                            alertDialog$Builder2.g(uo6.M0(2131747396, null), null);
                            xd2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                ni6 ni6Var = xd2Var.K;
                if (ni6Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = xd2Var.p0;
                    if (tL_chatInviteExported2 != null) {
                        str = tL_chatInviteExported2.link;
                    }
                    ni6Var.setLink(str);
                    xd2Var.K.c(xd2Var.p0, xd2Var.d0);
                    return;
                }
                return;
            case 10:
                oe2 oe2Var = (oe2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z11 = this.b;
                chat3.join_to_send = z11;
                cq7 messagesController = oe2Var.y.d.getMessagesController();
                long j = chat3.id;
                jn7 jn7Var = new jn7(oe2Var, z11, chat3, (byte) 15);
                je2 je2Var = new je2(oe2Var, (l96) this.e, (byte) 2);
                messagesController.getClass();
                TLMethod_channels_toggleJoinToSend tLMethod_channels_toggleJoinToSend = new TLMethod_channels_toggleJoinToSend();
                tLMethod_channels_toggleJoinToSend.channel = messagesController.j1(j);
                tLMethod_channels_toggleJoinToSend.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tLMethod_channels_toggleJoinToSend, new vi5(messagesController, jn7Var, je2Var, (byte) 22), 64);
                return;
            case 11:
                oe2 oe2Var2 = (oe2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z12 = this.b;
                chat4.join_request = z12;
                oe2Var2.y.d.getMessagesController().w5(chat4.id, 0L, z12, false, false, new ne2(oe2Var2, (byte) 0), new je2(oe2Var2, (k96) this.e, (byte) 1));
                return;
            case 12:
                dh2 dh2Var = (dh2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLMethod_phone_getGroupParticipants tLMethod_phone_getGroupParticipants = (TLMethod_phone_getGroupParticipants) this.e;
                dh2Var.u = false;
                if (z13) {
                    dh2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    cq7.w1(dh2Var.C.a).p4(groupparticipants.users, false);
                    cq7.w1(dh2Var.C.a).i4(groupparticipants.chats, false);
                    dh2Var.n(groupparticipants.participants, z13, tLMethod_phone_getGroupParticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                mj2 mj2Var = (mj2) this.c;
                boolean z14 = this.b;
                mj2Var.b = new ArrayList((ArrayList) this.d);
                ((ResultCallback) this.e).onComplete(mj2Var.d((z14 ? 1 : 0) | 2));
                return;
            case 14:
                h03 h03Var = (h03) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) h03Var.j0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        h03Var.i0.remove(tL_contact);
                        h03Var.j0.remove(Long.valueOf(user.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    h03Var.d(false);
                }
                v28 notificationCenter = h03Var.getNotificationCenter();
                int i17 = cq7.A5;
                notificationCenter.k(2, 1);
                h03Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    v28.e().k(302, 1, uo6.a0("DeletedFromYourContacts", null, 2131751389, str5));
                    return;
                }
                return;
            case 15:
                cs3 cs3Var = (cs3) this.c;
                boolean z17 = this.b;
                rh5 rh5Var = (rh5) this.d;
                zr3 zr3Var = (zr3) this.e;
                if (!z17) {
                    cs3Var.c = zr3Var;
                    rh5Var.setRightText(cs3Var.H(zr3Var));
                    rh5Var.setRightTextMargin(6);
                    cs3Var.M.clear();
                    cs3Var.d = true;
                    cs3Var.f();
                    cs3Var.P();
                    return;
                }
                return;
            case 16:
                i34 i34Var = (i34) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                k34 k34Var = i34Var.s;
                if (i34Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        b44 b44Var = k34Var.r;
                        ArrayList arrayList6 = k34Var.n;
                        int i18 = b44.B1;
                        qs7.a0(b44Var.a).z1(str6, messages_botresults);
                        i34Var.h = messages_botresults.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(messages_botresults.results);
                        i34Var.f();
                    }
                    k34Var.d.c(false);
                    i34Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                yd4 yd4Var = (yd4) this.d;
                jw8 jw8Var = (jw8) this.e;
                s67 c = s67.c((Context) this.c);
                if (c == null) {
                    b2e.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    lf3 lf3Var = yd4Var.s;
                    lf3Var.getClass();
                    lf3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (jw8Var) {
                    iw8 iw8Var = jw8Var.b;
                    iw8Var.getClass();
                    iw8Var.a(e);
                }
                return;
            case 18:
                boolean z20 = this.b;
                z6c z6cVar3 = (z6c) this.e;
                cn.g((String) this.c);
                yz0 yz0Var = ((h01) this.d).c;
                if (z20) {
                    new b61(yz0Var, z6cVar3).i(uo6.M0(2131746860, null)).j();
                    return;
                } else {
                    new b61(yz0Var, z6cVar3).k(false).j();
                    return;
                }
            case 19:
                h01 h01Var = (h01) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z21 = this.b;
                ef efVar = (ef) this.e;
                if (h01Var != null && !h01Var.L) {
                    h01Var.r0(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        cn.g3(new k(editTextBoldCursor, (byte) 3));
                        return;
                    }
                    return;
                } else if (efVar != null && efVar.isShowing()) {
                    efVar.l(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        cn.g3(new k(editTextBoldCursor, (byte) 4));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                ul5 ul5Var = (ul5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z22 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        ul5Var.k1(null, tL_chatInviteExported3.link, true, z22);
                        return;
                    }
                }
                return;
            case 21:
                kp5 kp5Var = (kp5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    kp5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z23) {
                        if (kp5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(kp5Var.getParentActivity());
                            alertDialog$Builder3.a.X = uo6.M0(2131745586, null);
                            alertDialog$Builder3.a.V = uo6.M0(2131745584, null);
                            alertDialog$Builder3.g(uo6.M0(2131747396, null), null);
                            kp5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                kp5Var.e = false;
                kp5Var.a.f();
                return;
            case 22:
                i96 i96Var = (i96) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = (TLMethod_messages_importChatInvite) this.e;
                e eVar = i96Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            i96Var.setOnDismissListener(new e96(i96Var, z24, (byte) 0));
                        } else {
                            el.c0(i96Var.a, tL_error3, eVar, tLMethod_messages_importChatInvite, new Object[0]);
                        }
                    }
                    i96Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                np7 np7Var = (np7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = np7Var.b;
                tL_document.id = np7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = np7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                mk4.I(k5Var.a);
                File M = mk4.M(tL_document, null, true, true);
                if (M.exists()) {
                    if (!z25) {
                        cn.g3(new ht6(mediaController, M, (byte) 13));
                        return;
                    }
                    return;
                }
                cn.g3(new ht6(k5Var, tL_document, (byte) 14));
                return;
            case 24:
                i57 i57Var = (i57) this.c;
                boolean z26 = this.b;
                i57Var.getMessagesController().p4((ArrayList) this.d, z26);
                i57Var.getMessagesController().i4((ArrayList) this.e, z26);
                return;
            case 25:
                i57 i57Var2 = (i57) this.c;
                boolean z27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                jv6 jv6Var = (jv6) this.e;
                try {
                    i57Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = i57Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            rk4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = i57Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = i57Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i19 = 0;
                    while (i19 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i19);
                        SparseArray sparseArray = (SparseArray) jv6Var.f(qh7.E0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            qh7.E5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i20 = i9;
                            while (i20 < arrayList2.size()) {
                                qh7 qh7Var2 = (qh7) arrayList2.get(i20);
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
                                        sQLitePreparedStatement2.bindInteger(3, qh7Var2.i1());
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, qh7.E0(qh7Var2.k));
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
                    i57Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z2 = true;
                }
                break;
            case 26:
                i57 i57Var3 = (i57) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        i57Var3.P1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        i57Var3.Q1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                i57 i57Var4 = (i57) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    i57Var4.v1(str7, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    i57Var4.v1(str7, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                cq7 cq7Var = (cq7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                TLMethod_contacts_getBlocked tLMethod_contacts_getBlocked = (TLMethod_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = cq7Var.C0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    cq7Var.p4(contacts_blocked.users, false);
                    cq7Var.i4(contacts_blocked.chats, false);
                    cq7Var.getMessagesStorage().q1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    cq7Var.D0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    if (contacts_blocked.blocked.size() < tLMethod_contacts_getBlocked.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    cq7Var.E0 = z3;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i21 = 0; i21 < size3; i21++) {
                        longSparseIntArray.put(qh7.F1(contacts_blocked.blocked.get(i21).peer_id), 1);
                    }
                    cq7Var.B0 = false;
                    cq7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                cq7 cq7Var2 = (cq7) this.c;
                boolean z31 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                if (z31) {
                    cq7Var2.getNotificationCenter().k(2, 64);
                }
                cq7Var2.F5(0, -updates.chat_id, arrayList8);
                cq7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public gi(oe2 oe2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = oe2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public gi(b61 b61Var, boolean z, TLRPC.Chat chat, z6c z6cVar) {
        this.a = (byte) 1;
        this.d = b61Var;
        this.b = z;
        this.c = chat;
        this.e = z6cVar;
    }

    public gi(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public gi(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public gi(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    public gi(String str, int i, h01 h01Var, z6c z6cVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = h01Var;
        this.e = z6cVar;
    }

    public gi(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
