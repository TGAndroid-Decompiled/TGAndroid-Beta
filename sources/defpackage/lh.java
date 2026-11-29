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
public final class lh implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public lh(iu6 iu6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 28;
        this.c = iu6Var;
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
        wqb wqbVar;
        fi9 fi9Var;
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
                if (z4 && de2.T(chat)) {
                    View c = alertDialog$Builder.a.c(-1);
                    if (c instanceof TextView) {
                        TextView textView = (TextView) c;
                        if (zArr[0]) {
                            if (de2.V(chat)) {
                                i = 2131752364;
                            } else {
                                i = 2131751463;
                            }
                            textView.setText(nd6.M0(i, null));
                            return;
                        } else if (chat.monoforum) {
                            textView.setText(nd6.M0(2131748717, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(nd6.M0(2131748713, null));
                            return;
                        } else {
                            textView.setText(nd6.M0(2131748726, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                d41 d41Var = (d41) this.d;
                boolean z5 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                wqb wqbVar2 = (wqb) this.e;
                if (z5) {
                    M0 = nd6.M0(2131753442, "BoostingGiveawayCreated");
                } else {
                    M0 = nd6.M0(2131753553, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (de2.V(chat2)) {
                        i3 = 2131753516;
                    } else {
                        i3 = 2131753515;
                    }
                    M02 = nd6.M0(i3, null);
                } else {
                    if (de2.V(chat2)) {
                        i2 = 2131753518;
                    } else {
                        i2 = 2131753517;
                    }
                    M02 = nd6.M0(i2, null);
                }
                v31 I = d41Var.I(2131624211, M0, hm.N2(M02, brb.xj, 0, new sn0(chat2), wqbVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                b81 b81Var = (b81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z6 = this.b;
                HashMap hashMap = b81Var.c;
                if (hashMap != null && (arrayList = (ArrayList) hashMap.get(pair)) != null) {
                    int size = arrayList.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj2 = arrayList.get(i12);
                        i12++;
                        ((rfc) obj2).a(obj);
                    }
                    if (z6) {
                        arrayList.clear();
                        b81Var.c.remove(pair);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                arb arbVar = (arb) this.e;
                boolean z7 = this.b;
                zqb i13 = arbVar.i(false);
                int i14 = ((zqb) this.d).a;
                UndoView undoView = ((zv1) this.c).N3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                brb.I1(arbVar, false, i14, view);
                if (z7) {
                    brb.j0(arbVar, i13, true);
                    return;
                }
                return;
            case 5:
                ((zv1) this.c).V8((String) this.d, (s67) this.e, this.b);
                return;
            case 6:
                jv1 jv1Var = (jv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                s67 s67Var = (s67) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                zv1 zv1Var = jv1Var.a;
                ow6.s(null, null, 2131744015, new Object[]{zv1Var.getMessagesController().B1(fh3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                ok n = ok.n(message.suggested_post.price);
                if (n.a == pk.b) {
                    f = zv1Var.getMessagesController().m4.g.f();
                } else {
                    f = zv1Var.getMessagesController().m4.d.f();
                }
                if (z8) {
                    n = ok.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z8) {
                        ow6.s(null, null, 2131744012, new Object[]{n.g(), cc.J0(f)}, spannableStringBuilder);
                    } else {
                        ow6.s(null, null, 2131744011, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    ow6.s(null, null, 2131744013, new Object[]{n.g(), d97.G0(message.suggested_post.schedule_date), cc.J0(f)}, spannableStringBuilder);
                } else {
                    ow6.s(null, null, 2131744010, new Object[]{n.g(), d97.G0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) zv1Var).currentAccount;
                ow6.s(null, null, 2131744014, new Object[]{Long.valueOf(ye7.t1(i4).m4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                v31[] v31VarArr = new v31[1];
                o1 o1Var = new o1(v31VarArr, (byte) 13);
                ie[] ieVarArr = new ie[1];
                String M03 = nd6.M0(2131743995, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747949;
                } else {
                    i5 = 2131743994;
                }
                ie s0 = jk.s0(zv1Var, M03, spannableStringBuilder, nd6.M0(i5, null), false, new pc7(jv1Var, message, ieVarArr, s67Var, o1Var, (byte) 19));
                ieVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z8 && n.a == pk.a) {
                    n21 a = o21.a(zv1Var.getParentActivity());
                    wqbVar = ((e) zv1Var).resourceProvider;
                    v31 G = new d41(a, wqbVar).G(2131624068, 10, nd6.M0(2131744009, null));
                    G.j = 60000;
                    G.k(true);
                    v31VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                xv1 xv1Var = (xv1) this.c;
                xv1Var.r((j04) this.d, (TLRPC.WallPaper) this.e, this.b);
                xv1Var.o(xv1Var.h);
                nu1 nu1Var = xv1Var.G.m1;
                if (nu1Var != null && (fi9Var = nu1Var.M) != null) {
                    fi9Var.invalidate();
                    return;
                }
                return;
            case 8:
                u42 u42Var = (u42) this.c;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                u42Var.getClass();
                String lowerCase = ((String) this.d).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    hm.c3(new zy1(u42Var, new ArrayList(), (byte) 16));
                    return;
                }
                String S0 = nd6.D0().S0(lowerCase, true, false);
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
                        o42 o42Var = (o42) arrayList3.get(i16);
                        File file = o42Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i17 = 0;
                            while (true) {
                                if (i17 < i15) {
                                    String str3 = strArr[i17];
                                    String str4 = o42Var.b;
                                    if (str4 != null) {
                                        z = str4.toLowerCase().contains(str3);
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        arrayList4.add(o42Var);
                                    } else {
                                        i17++;
                                    }
                                }
                            }
                        }
                    }
                }
                hm.c3(new zy1(u42Var, arrayList4, (byte) 16));
                return;
            case 9:
                ya2 ya2Var = (ya2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    ya2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = ya2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z10) {
                        if (ya2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ya2Var.getParentActivity());
                            alertDialog$Builder2.a.U = nd6.M0(2131745720, null);
                            alertDialog$Builder2.a.S = nd6.M0(2131745718, null);
                            alertDialog$Builder2.g(nd6.M0(2131747526, null), null);
                            ya2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                g76 g76Var = ya2Var.H;
                if (g76Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ya2Var.m0;
                    if (tL_chatInviteExported2 != null) {
                        str = tL_chatInviteExported2.link;
                    }
                    g76Var.setLink(str);
                    ya2Var.H.c(ya2Var.m0, ya2Var.a0);
                    return;
                }
                return;
            case 10:
                nb2 nb2Var = (nb2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z11 = this.b;
                chat3.join_to_send = z11;
                ye7 messagesController = nb2Var.y.d.getMessagesController();
                long j = chat3.id;
                ec7 ec7Var = new ec7(nb2Var, z11, chat3, (byte) 14);
                hb2 hb2Var = new hb2(nb2Var, (iy5) this.e, (byte) 3);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.i1(j);
                tL_channels_toggleJoinToSend.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new e85(messagesController, ec7Var, hb2Var, (byte) 22), 64);
                return;
            case 11:
                nb2 nb2Var2 = (nb2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z12 = this.b;
                chat4.join_request = z12;
                nb2Var2.y.d.getMessagesController().r5(chat4.id, 0L, z12, false, false, new mb2(nb2Var2, (byte) 0), new hb2(nb2Var2, (hy5) this.e, (byte) 2));
                return;
            case 12:
                be2 be2Var = (be2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                be2Var.u = false;
                if (z13) {
                    be2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    ye7.t1(be2Var.C.a).k4(groupparticipants.users, false);
                    ye7.t1(be2Var.C.a).d4(groupparticipants.chats, false);
                    be2Var.n(groupparticipants.participants, z13, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                gg2 gg2Var = (gg2) this.c;
                boolean z14 = this.b;
                gg2Var.b = new ArrayList((ArrayList) this.d);
                ((ResultCallback) this.e).onComplete(gg2Var.d((z14 ? 1 : 0) | 2));
                return;
            case 14:
                rw2 rw2Var = (rw2) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) rw2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        rw2Var.f0.remove(tL_contact);
                        rw2Var.g0.remove(Long.valueOf(user.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    rw2Var.d(false);
                }
                op7 notificationCenter = rw2Var.getNotificationCenter();
                int i19 = ye7.t5;
                notificationCenter.k(2, 1);
                rw2Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    op7.e().k(296, 1, nd6.a0("DeletedFromYourContacts", null, 2131751399, str5));
                    return;
                }
                return;
            case 15:
                an3 an3Var = (an3) this.c;
                boolean z17 = this.b;
                h75 h75Var = (h75) this.d;
                xm3 xm3Var = (xm3) this.e;
                if (!z17) {
                    an3Var.c = xm3Var;
                    h75Var.setRightText(an3Var.H(xm3Var));
                    h75Var.setRightTextMargin(6);
                    an3Var.J.clear();
                    an3Var.d = true;
                    an3Var.f();
                    an3Var.P();
                    return;
                }
                return;
            case 16:
                mx3 mx3Var = (mx3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                ox3 ox3Var = mx3Var.s;
                if (mx3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        fy3 fy3Var = ox3Var.r;
                        ArrayList arrayList6 = ox3Var.n;
                        int i20 = fy3.C1;
                        nh7.a0(fy3Var.a).w1(str6, messages_botresults);
                        mx3Var.h = messages_botresults.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(messages_botresults.results);
                        mx3Var.f();
                    }
                    ox3Var.d.c(false);
                    mx3Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                v74 v74Var = (v74) this.d;
                ti8 ti8Var = (ti8) this.e;
                tv6 b = tv6.b((Context) this.c);
                if (b == null) {
                    rid.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    mb3 mb3Var = v74Var.s;
                    mb3Var.getClass();
                    mb3Var.f.a(b);
                }
                LogSessionId d = b.d();
                synchronized (ti8Var) {
                    si8 si8Var = ti8Var.b;
                    si8Var.getClass();
                    si8Var.a(d);
                }
                return;
            case 18:
                boolean z20 = this.b;
                wqb wqbVar3 = (wqb) this.e;
                hm.g((String) this.c);
                dy0 dy0Var = ((my0) this.d).c;
                if (z20) {
                    new d41(dy0Var, wqbVar3).i(nd6.M0(2131746990, null)).j();
                    return;
                } else {
                    new d41(dy0Var, wqbVar3).k(false).j();
                    return;
                }
            case 19:
                my0 my0Var = (my0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z21 = this.b;
                ie ieVar = (ie) this.e;
                if (my0Var != null && !my0Var.J) {
                    my0Var.w0(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        hm.c3(new l(editTextBoldCursor, (byte) 3));
                        return;
                    }
                    return;
                } else if (ieVar != null && ieVar.isShowing()) {
                    ieVar.k(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        hm.c3(new l(editTextBoldCursor, (byte) 4));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                db5 db5Var = (db5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z22 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        db5Var.p1(null, tL_chatInviteExported3.link, true, z22);
                        return;
                    }
                }
                return;
            case 21:
                we5 we5Var = (we5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    we5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z23) {
                        if (we5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(we5Var.getParentActivity());
                            alertDialog$Builder3.a.U = nd6.M0(2131745720, null);
                            alertDialog$Builder3.a.S = nd6.M0(2131745718, null);
                            alertDialog$Builder3.g(nd6.M0(2131747526, null), null);
                            we5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                we5Var.e = false;
                we5Var.a.f();
                return;
            case 22:
                fy5 fy5Var = (fy5) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = fy5Var.n1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            fy5Var.setOnDismissListener(new by5(fy5Var, z24, (byte) 1));
                        } else {
                            jk.c0(fy5Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        }
                    }
                    fy5Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                je7 je7Var = (je7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = je7Var.b;
                tL_document.id = je7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = je7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                ad4.G(k5Var.a);
                File J = ad4.J(tL_document, null, true, true);
                if (J.exists()) {
                    if (!z25) {
                        hm.c3(new mp6(mediaController, J, (byte) 0));
                        return;
                    }
                    return;
                }
                hm.c3(new mp6(k5Var, tL_document, (byte) 1));
                return;
            case 24:
                MediaController mediaController2 = (MediaController) this.c;
                File file2 = (File) this.d;
                boolean z26 = this.b;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mediaController2.getClass();
                if (!file2.exists()) {
                    boolean z27 = f21.a;
                    fd4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController2.l1 + " writedFrames" + mediaController2.m1), true);
                } else {
                    iu6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, du6.a(mediaController2, file2.getAbsolutePath(), z26));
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
                op7.f(mediaController2.i1).k(159, new Object[0]);
                op7.f(mediaController2.i1).k(162, Integer.valueOf(mediaController2.h1), tL_document2, file2.getAbsolutePath());
                mediaController2.b0(false);
                return;
            case 25:
                iu6 iu6Var = (iu6) this.c;
                boolean z28 = this.b;
                iu6Var.getMessagesController().k4((ArrayList) this.d, z28);
                iu6Var.getMessagesController().d4((ArrayList) this.e, z28);
                return;
            case 26:
                iu6 iu6Var2 = (iu6) this.c;
                boolean z29 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                zj6 zj6Var = (zj6) this.e;
                try {
                    iu6Var2.getMessagesStorage().b.beginTransaction();
                    if (z29) {
                        try {
                            executeFast = iu6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e) {
                            e = e;
                            z2 = true;
                            fd4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = iu6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = iu6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i21 = 0;
                    while (i21 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i21);
                        SparseArray sparseArray = (SparseArray) zj6Var.f(s67.B0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            s67.p5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i22 = i11;
                            while (i22 < arrayList2.size()) {
                                s67 s67Var2 = (s67) arrayList2.get(i22);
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
                                        sQLitePreparedStatement2.bindInteger(3, s67Var2.e1());
                                        i8 = i9;
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, s67.B0(s67Var2.k));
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
                    iu6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z2 = true;
                }
                break;
            case 27:
                iu6 iu6Var3 = (iu6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z30 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z30) {
                        iu6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        iu6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 28:
                iu6 iu6Var4 = (iu6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z31 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    iu6Var4.u1(str7, z31, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    iu6Var4.u1(str7, z31, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            default:
                ye7 ye7Var = (ye7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z32 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = ye7Var.x0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    ye7Var.k4(contacts_blocked.users, false);
                    ye7Var.d4(contacts_blocked.chats, false);
                    ye7Var.getMessagesStorage().n1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z32) {
                        longSparseIntArray.clear();
                    }
                    ye7Var.y0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    if (contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ye7Var.z0 = z3;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i23 = 0; i23 < size3; i23++) {
                        longSparseIntArray.put(s67.B1(contacts_blocked.blocked.get(i23).peer_id), 1);
                    }
                    ye7Var.w0 = false;
                    ye7Var.getNotificationCenter().k(44, new Object[0]);
                    return;
                }
                return;
        }
    }

    public lh(nb2 nb2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = nb2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public lh(d41 d41Var, boolean z, TLRPC.Chat chat, wqb wqbVar) {
        this.a = (byte) 1;
        this.d = d41Var;
        this.b = z;
        this.c = chat;
        this.e = wqbVar;
    }

    public lh(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public lh(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public lh(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    public lh(String str, int i, my0 my0Var, wqb wqbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = my0Var;
        this.e = wqbVar;
    }

    public lh(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
