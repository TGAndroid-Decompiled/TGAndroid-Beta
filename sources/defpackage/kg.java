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
public final class kg implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public kg(ov6 ov6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 28;
        this.c = ov6Var;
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
        ysb ysbVar;
        hv8 hv8Var;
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
                if (z4 && ae2.T(chat)) {
                    View c = alertDialog$Builder.a.c(-1);
                    if (c instanceof TextView) {
                        TextView textView = (TextView) c;
                        if (zArr[0]) {
                            if (ae2.V(chat)) {
                                i = 2131752388;
                            } else {
                                i = 2131751487;
                            }
                            textView.setText(ve6.M0(i, null));
                            return;
                        } else if (chat.monoforum) {
                            textView.setText(ve6.M0(2131748741, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(ve6.M0(2131748737, null));
                            return;
                        } else {
                            textView.setText(ve6.M0(2131748750, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                p31 p31Var = (p31) this.d;
                boolean z5 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ysb ysbVar2 = (ysb) this.e;
                if (z5) {
                    M0 = ve6.M0(2131753466, "BoostingGiveawayCreated");
                } else {
                    M0 = ve6.M0(2131753577, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (ae2.V(chat2)) {
                        i3 = 2131753540;
                    } else {
                        i3 = 2131753539;
                    }
                    M02 = ve6.M0(i3, null);
                } else {
                    if (ae2.V(chat2)) {
                        i2 = 2131753542;
                    } else {
                        i2 = 2131753541;
                    }
                    M02 = ve6.M0(i2, null);
                }
                h31 I = p31Var.I(2131624213, M0, gl.O2(M02, ctb.xj, 0, new dn0(chat2), ysbVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                n71 n71Var = (n71) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z6 = this.b;
                HashMap hashMap = n71Var.c;
                if (hashMap != null && (arrayList = (ArrayList) hashMap.get(pair)) != null) {
                    int size = arrayList.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj2 = arrayList.get(i12);
                        i12++;
                        ((shc) obj2).a(obj);
                    }
                    if (z6) {
                        arrayList.clear();
                        n71Var.c.remove(pair);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                btb btbVar = (btb) this.e;
                boolean z7 = this.b;
                atb i13 = btbVar.i(false);
                int i14 = ((atb) this.d).a;
                UndoView undoView = ((ov1) this.c).N3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                ctb.I1(btbVar, false, i14, view);
                if (z7) {
                    ctb.j0(btbVar, i13, true);
                    return;
                }
                return;
            case 5:
                ((ov1) this.c).T8((String) this.d, (a87) this.e, this.b);
                return;
            case 6:
                yu1 yu1Var = (yu1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                a87 a87Var = (a87) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                ov1 ov1Var = yu1Var.a;
                sw6.t(null, null, 2131744039, new Object[]{ov1Var.getMessagesController().A1(bh3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                nj n = nj.n(message.suggested_post.price);
                if (n.a == oj.b) {
                    f = ov1Var.getMessagesController().l4.g.f();
                } else {
                    f = ov1Var.getMessagesController().l4.d.f();
                }
                if (z8) {
                    n = nj.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z8) {
                        sw6.t(null, null, 2131744036, new Object[]{n.g(), bc.I0(f)}, spannableStringBuilder);
                    } else {
                        sw6.t(null, null, 2131744035, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    sw6.t(null, null, 2131744037, new Object[]{n.g(), ka7.A0(message.suggested_post.schedule_date), bc.I0(f)}, spannableStringBuilder);
                } else {
                    sw6.t(null, null, 2131744034, new Object[]{n.g(), ka7.A0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) ov1Var).currentAccount;
                sw6.t(null, null, 2131744038, new Object[]{Long.valueOf(fg7.s1(i4).l4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                h31[] h31VarArr = new h31[1];
                o1 o1Var = new o1(h31VarArr, (byte) 13);
                hd[] hdVarArr = new hd[1];
                String M03 = ve6.M0(2131744019, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747973;
                } else {
                    i5 = 2131744018;
                }
                hd s0 = ij.s0(ov1Var, M03, spannableStringBuilder, ve6.M0(i5, null), false, new wd7(yu1Var, message, hdVarArr, a87Var, o1Var, (byte) 19));
                hdVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z8 && n.a == oj.a) {
                    z11 a = a21.a(ov1Var.getParentActivity());
                    ysbVar = ((e) ov1Var).resourceProvider;
                    h31 G = new p31(a, ysbVar).G(2131624068, 10, ve6.M0(2131744033, null));
                    G.j = 60000;
                    G.k(true);
                    h31VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                mv1 mv1Var = (mv1) this.c;
                mv1Var.r((n04) this.d, (TLRPC.WallPaper) this.e, this.b);
                mv1Var.o(mv1Var.h);
                cu1 cu1Var = mv1Var.G.m1;
                if (cu1Var != null && (hv8Var = cu1Var.M) != null) {
                    hv8Var.invalidate();
                    return;
                }
                return;
            case 8:
                o42 o42Var = (o42) this.c;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                o42Var.getClass();
                String lowerCase = ((String) this.d).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    gl.d3(new sy1(o42Var, new ArrayList(), (byte) 15));
                    return;
                }
                String S0 = ve6.D0().S0(lowerCase, true, false);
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
                        i42 i42Var = (i42) arrayList3.get(i16);
                        File file = i42Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i17 = 0;
                            while (true) {
                                if (i17 < i15) {
                                    String str3 = strArr[i17];
                                    String str4 = i42Var.b;
                                    if (str4 != null) {
                                        z = str4.toLowerCase().contains(str3);
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        arrayList4.add(i42Var);
                                    } else {
                                        i17++;
                                    }
                                }
                            }
                        }
                    }
                }
                gl.d3(new sy1(o42Var, arrayList4, (byte) 15));
                return;
            case 9:
                wa2 wa2Var = (wa2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    wa2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = wa2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z10) {
                        if (wa2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wa2Var.getParentActivity());
                            alertDialog$Builder2.a.U = ve6.M0(2131745744, null);
                            alertDialog$Builder2.a.S = ve6.M0(2131745742, null);
                            alertDialog$Builder2.g(ve6.M0(2131747550, null), null);
                            wa2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                m86 m86Var = wa2Var.H;
                if (m86Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = wa2Var.m0;
                    if (tL_chatInviteExported2 != null) {
                        str = tL_chatInviteExported2.link;
                    }
                    m86Var.setLink(str);
                    wa2Var.H.c(wa2Var.m0, wa2Var.a0);
                    return;
                }
                return;
            case 10:
                lb2 lb2Var = (lb2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z11 = this.b;
                chat3.join_to_send = z11;
                fg7 messagesController = lb2Var.y.d.getMessagesController();
                long j = chat3.id;
                kd7 kd7Var = new kd7(lb2Var, z11, chat3, (byte) 14);
                kb2 kb2Var = new kb2(lb2Var, (pz5) this.e, (byte) 1);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new l95(messagesController, kd7Var, kb2Var, (byte) 22), 64);
                return;
            case 11:
                lb2 lb2Var2 = (lb2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z12 = this.b;
                chat4.join_request = z12;
                lb2Var2.y.d.getMessagesController().q5(chat4.id, 0L, z12, false, false, new jb2(lb2Var2, (byte) 0), new kb2(lb2Var2, (oz5) this.e, (byte) 0));
                return;
            case 12:
                yd2 yd2Var = (yd2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                yd2Var.u = false;
                if (z13) {
                    yd2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    fg7.s1(yd2Var.C.a).j4(groupparticipants.users, false);
                    fg7.s1(yd2Var.C.a).c4(groupparticipants.chats, false);
                    yd2Var.n(groupparticipants.participants, z13, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                dg2 dg2Var = (dg2) this.c;
                boolean z14 = this.b;
                dg2Var.b = new ArrayList((ArrayList) this.d);
                ((ResultCallback) this.e).onComplete(dg2Var.d((z14 ? 1 : 0) | 2));
                return;
            case 14:
                pw2 pw2Var = (pw2) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) pw2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        pw2Var.f0.remove(tL_contact);
                        pw2Var.g0.remove(Long.valueOf(user.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    pw2Var.d(false);
                }
                nr7 notificationCenter = pw2Var.getNotificationCenter();
                int i19 = fg7.s5;
                notificationCenter.k(2, 1);
                pw2Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    nr7.e().k(296, 1, ve6.a0("DeletedFromYourContacts", null, 2131751423, str5));
                    return;
                }
                return;
            case 15:
                ym3 ym3Var = (ym3) this.c;
                boolean z17 = this.b;
                n85 n85Var = (n85) this.d;
                vm3 vm3Var = (vm3) this.e;
                if (!z17) {
                    ym3Var.c = vm3Var;
                    n85Var.setRightText(ym3Var.H(vm3Var));
                    n85Var.setRightTextMargin(6);
                    ym3Var.J.clear();
                    ym3Var.d = true;
                    ym3Var.f();
                    ym3Var.P();
                    return;
                }
                return;
            case 16:
                qx3 qx3Var = (qx3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                sx3 sx3Var = qx3Var.s;
                if (qx3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        jy3 jy3Var = sx3Var.r;
                        ArrayList arrayList6 = sx3Var.n;
                        int i20 = jy3.y1;
                        vi7.a0(jy3Var.a).w1(str6, messages_botresults);
                        qx3Var.h = messages_botresults.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(messages_botresults.results);
                        qx3Var.f();
                    }
                    sx3Var.d.c(false);
                    qx3Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                z74 z74Var = (z74) this.d;
                wk8 wk8Var = (wk8) this.e;
                ax6 b = ax6.b((Context) this.c);
                if (b == null) {
                    ald.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    kb3 kb3Var = z74Var.s;
                    kb3Var.getClass();
                    kb3Var.f.a(b);
                }
                LogSessionId d = b.d();
                synchronized (wk8Var) {
                    vk8 vk8Var = wk8Var.b;
                    vk8Var.getClass();
                    vk8Var.a(d);
                }
                return;
            case 18:
                boolean z20 = this.b;
                ysb ysbVar3 = (ysb) this.e;
                gl.g((String) this.c);
                px0 px0Var = ((yx0) this.d).c;
                if (z20) {
                    new p31(px0Var, ysbVar3).i(ve6.M0(2131747014, null)).j();
                    return;
                } else {
                    new p31(px0Var, ysbVar3).k(false).j();
                    return;
                }
            case 19:
                yx0 yx0Var = (yx0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z21 = this.b;
                hd hdVar = (hd) this.e;
                if (yx0Var != null && !yx0Var.I) {
                    yx0Var.r0(true);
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
                jc5 jc5Var = (jc5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z22 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        jc5Var.j1(null, tL_chatInviteExported3.link, true, z22);
                        return;
                    }
                }
                return;
            case 21:
                dg5 dg5Var = (dg5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    dg5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z23) {
                        if (dg5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(dg5Var.getParentActivity());
                            alertDialog$Builder3.a.U = ve6.M0(2131745744, null);
                            alertDialog$Builder3.a.S = ve6.M0(2131745742, null);
                            alertDialog$Builder3.g(ve6.M0(2131747550, null), null);
                            dg5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                dg5Var.e = false;
                dg5Var.a.f();
                return;
            case 22:
                mz5 mz5Var = (mz5) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = mz5Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            mz5Var.setOnDismissListener(new iz5(mz5Var, z24, (byte) 1));
                        } else {
                            ij.c0(mz5Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        }
                    }
                    mz5Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                qf7 qf7Var = (qf7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = qf7Var.b;
                tL_document.id = qf7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = qf7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                vd4.H(k5Var.a);
                File L = vd4.L(tL_document, null, true, true);
                if (L.exists()) {
                    if (!z25) {
                        gl.d3(new d96(mediaController, L, (byte) 29));
                        return;
                    }
                    return;
                }
                gl.d3(new tq6(k5Var, tL_document, (byte) 0));
                return;
            case 24:
                MediaController mediaController2 = (MediaController) this.c;
                File file2 = (File) this.d;
                boolean z26 = this.b;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mediaController2.getClass();
                if (!file2.exists()) {
                    boolean z27 = r11.a;
                    ae4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController2.l1 + " writedFrames" + mediaController2.m1), true);
                } else {
                    ov6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, jv6.a(mediaController2, file2.getAbsolutePath(), z26));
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
                nr7.f(mediaController2.i1).k(159, new Object[0]);
                nr7.f(mediaController2.i1).k(162, Integer.valueOf(mediaController2.h1), tL_document2, file2.getAbsolutePath());
                mediaController2.b0(false);
                return;
            case 25:
                ov6 ov6Var = (ov6) this.c;
                boolean z28 = this.b;
                ov6Var.getMessagesController().j4((ArrayList) this.d, z28);
                ov6Var.getMessagesController().c4((ArrayList) this.e, z28);
                return;
            case 26:
                ov6 ov6Var2 = (ov6) this.c;
                boolean z29 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                gl6 gl6Var = (gl6) this.e;
                try {
                    ov6Var2.getMessagesStorage().b.beginTransaction();
                    if (z29) {
                        try {
                            executeFast = ov6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e) {
                            e = e;
                            z2 = true;
                            ae4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = ov6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = ov6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i21 = 0;
                    while (i21 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i21);
                        SparseArray sparseArray = (SparseArray) gl6Var.f(a87.B0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            a87.p5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i22 = i11;
                            while (i22 < arrayList2.size()) {
                                a87 a87Var2 = (a87) arrayList2.get(i22);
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
                                        sQLitePreparedStatement2.bindInteger(3, a87Var2.e1());
                                        i8 = i9;
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, a87.B0(a87Var2.k));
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
                    ov6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z2 = true;
                }
                break;
            case 27:
                ov6 ov6Var3 = (ov6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z30 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z30) {
                        ov6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        ov6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 28:
                ov6 ov6Var4 = (ov6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z31 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    ov6Var4.u1(str7, z31, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    ov6Var4.u1(str7, z31, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            default:
                fg7 fg7Var = (fg7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z32 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = fg7Var.x0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    fg7Var.j4(contacts_blocked.users, false);
                    fg7Var.c4(contacts_blocked.chats, false);
                    fg7Var.getMessagesStorage().n1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z32) {
                        longSparseIntArray.clear();
                    }
                    fg7Var.y0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    if (contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    fg7Var.z0 = z3;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i23 = 0; i23 < size3; i23++) {
                        longSparseIntArray.put(a87.B1(contacts_blocked.blocked.get(i23).peer_id), 1);
                    }
                    fg7Var.w0 = false;
                    fg7Var.getNotificationCenter().k(44, new Object[0]);
                    return;
                }
                return;
        }
    }

    public kg(lb2 lb2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = lb2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public kg(p31 p31Var, boolean z, TLRPC.Chat chat, ysb ysbVar) {
        this.a = (byte) 1;
        this.d = p31Var;
        this.b = z;
        this.c = chat;
        this.e = ysbVar;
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

    public kg(String str, int i, yx0 yx0Var, ysb ysbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = yx0Var;
        this.e = ysbVar;
    }

    public kg(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
