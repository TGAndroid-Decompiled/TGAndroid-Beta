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

    public gi(x57 x57Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = x57Var;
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
        h8c h8cVar;
        f6b f6bVar;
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
        r13 = null;
        String str2 = null;
        int i8 = 1;
        int i9 = 0;
        switch (this.a) {
            case 0:
                boolean z4 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z4 && hh2.T(chat)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            if (hh2.V(chat)) {
                                i = 2131752355;
                            } else {
                                i = 2131751453;
                            }
                            textView.setText(xo6.M0(i, null));
                            return;
                        } else if (chat.monoforum) {
                            textView.setText(xo6.M0(2131748631, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(xo6.M0(2131748627, null));
                            return;
                        } else {
                            textView.setText(xo6.M0(2131748640, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                d61 d61Var = (d61) this.d;
                boolean z5 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                h8c h8cVar2 = (h8c) this.e;
                if (z5) {
                    M0 = xo6.M0(2131753436, "BoostingGiveawayCreated");
                } else {
                    M0 = xo6.M0(2131753547, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (hh2.V(chat2)) {
                        i3 = 2131753510;
                    } else {
                        i3 = 2131753509;
                    }
                    M02 = xo6.M0(i3, null);
                } else {
                    if (hh2.V(chat2)) {
                        i2 = 2131753512;
                    } else {
                        i2 = 2131753511;
                    }
                    M02 = xo6.M0(i2, null);
                }
                w51 I = d61Var.I(2131624228, M0, cn.R2(M02, l8c.pj, 0, new rp0(chat2), h8cVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                fa1 fa1Var = (fa1) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z6 = this.b;
                HashMap hashMap = fa1Var.c;
                if (hashMap != null && (arrayList = (ArrayList) hashMap.get(pair)) != null) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        ((kyc) obj2).a(obj);
                    }
                    if (z6) {
                        arrayList.clear();
                        fa1Var.c.remove(pair);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                k8c k8cVar = (k8c) this.e;
                boolean z7 = this.b;
                j8c i11 = k8cVar.i(false);
                int i12 = ((j8c) this.d).a;
                UndoView undoView = ((yx1) this.c).R3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                l8c.K1(k8cVar, false, i12, view);
                if (z7) {
                    l8c.i0(k8cVar, i11, true);
                    return;
                }
                return;
            case 5:
                ((yx1) this.c).b9((String) this.d, (fi7) this.e, this.b);
                return;
            case 6:
                ix1 ix1Var = (ix1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                fi7 fi7Var = (fi7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                yx1 yx1Var = ix1Var.a;
                yz6.t(null, null, 2131743840, new Object[]{yx1Var.getMessagesController().D1(km3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                jl n = jl.n(message.suggested_post.price);
                if (n.a == kl.b) {
                    f = yx1Var.getMessagesController().r4.g.f();
                } else {
                    f = yx1Var.getMessagesController().r4.d.f();
                }
                if (z8) {
                    n = jl.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z8) {
                        yz6.t(null, null, 2131743837, new Object[]{n.g(), fc.R0(f)}, spannableStringBuilder);
                    } else {
                        yz6.t(null, null, 2131743836, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    yz6.t(null, null, 2131743838, new Object[]{n.g(), tk7.B0(message.suggested_post.schedule_date), fc.R0(f)}, spannableStringBuilder);
                } else {
                    yz6.t(null, null, 2131743835, new Object[]{n.g(), tk7.B0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) yx1Var).currentAccount;
                yz6.t(null, null, 2131743839, new Object[]{Long.valueOf(pq7.v1(i4).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                w51[] w51VarArr = new w51[1];
                n1 n1Var = new n1(w51VarArr, (byte) 13);
                ef[] efVarArr = new ef[1];
                String M03 = xo6.M0(2131743820, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747816;
                } else {
                    i5 = 2131743819;
                }
                ef s0 = el.s0(yx1Var, M03, spannableStringBuilder, xo6.M0(i5, null), false, new fo7(ix1Var, message, efVarArr, fi7Var, n1Var, (byte) 19));
                efVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z8 && n.a == kl.a) {
                    o41 a = p41.a(yx1Var.getParentActivity());
                    h8cVar = ((e) yx1Var).resourceProvider;
                    w51 G = new d61(a, h8cVar).G(2131624084, 10, xo6.M0(2131743834, null));
                    G.j = 60000;
                    G.k(true);
                    w51VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                wx1 wx1Var = (wx1) this.c;
                wx1Var.t((h64) this.d, (TLRPC.WallPaper) this.e, this.b);
                wx1Var.p(wx1Var.h);
                lw1 lw1Var = wx1Var.B.q1;
                if (lw1Var != null && (f6bVar = lw1Var.P) != null) {
                    f6bVar.invalidate();
                    return;
                }
                return;
            case 8:
                f72 f72Var = (f72) this.c;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                f72Var.getClass();
                String lowerCase = ((String) this.d).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    cn.g3(new c12(f72Var, new ArrayList(), (byte) 16));
                    return;
                }
                String S0 = xo6.D0().S0(lowerCase, true, false);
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
                        z62 z62Var = (z62) arrayList3.get(i14);
                        File file = z62Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i15 = 0;
                            while (true) {
                                if (i15 < i13) {
                                    String str3 = strArr[i15];
                                    String str4 = z62Var.b;
                                    if (str4 != null) {
                                        z = str4.toLowerCase().contains(str3);
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        arrayList4.add(z62Var);
                                    } else {
                                        i15++;
                                    }
                                }
                            }
                        }
                    }
                }
                cn.g3(new c12(f72Var, arrayList4, (byte) 16));
                return;
            case 9:
                yd2 yd2Var = (yd2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    yd2Var.p0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = yd2Var.c0;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z10) {
                        if (yd2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yd2Var.getParentActivity());
                            alertDialog$Builder2.a.X = xo6.M0(2131745583, null);
                            alertDialog$Builder2.a.V = xo6.M0(2131745581, null);
                            alertDialog$Builder2.g(xo6.M0(2131747393, null), null);
                            yd2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                pi6 pi6Var = yd2Var.K;
                if (pi6Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = yd2Var.p0;
                    if (tL_chatInviteExported2 != null) {
                        str = tL_chatInviteExported2.link;
                    }
                    pi6Var.setLink(str);
                    yd2Var.K.c(yd2Var.p0, yd2Var.d0);
                    return;
                }
                return;
            case 10:
                pe2 pe2Var = (pe2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z11 = this.b;
                chat3.join_to_send = z11;
                pq7 messagesController = pe2Var.y.d.getMessagesController();
                long j = chat3.id;
                xn7 xn7Var = new xn7(pe2Var, z11, chat3, (byte) 15);
                ke2 ke2Var = new ke2(pe2Var, (o96) this.e, (byte) 2);
                messagesController.getClass();
                TLMethod_channels_toggleJoinToSend tLMethod_channels_toggleJoinToSend = new TLMethod_channels_toggleJoinToSend();
                tLMethod_channels_toggleJoinToSend.channel = messagesController.i1(j);
                tLMethod_channels_toggleJoinToSend.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tLMethod_channels_toggleJoinToSend, new zi5(messagesController, xn7Var, ke2Var, (byte) 25), 64);
                return;
            case 11:
                pe2 pe2Var2 = (pe2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z12 = this.b;
                chat4.join_request = z12;
                pe2Var2.y.d.getMessagesController().v5(chat4.id, 0L, z12, false, false, new oe2(pe2Var2, (byte) 0), new ke2(pe2Var2, (n96) this.e, (byte) 1));
                return;
            case 12:
                fh2 fh2Var = (fh2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLMethod_phone_getGroupParticipants tLMethod_phone_getGroupParticipants = (TLMethod_phone_getGroupParticipants) this.e;
                fh2Var.u = false;
                if (z13) {
                    fh2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    pq7.v1(fh2Var.C.a).o4(groupparticipants.users, false);
                    pq7.v1(fh2Var.C.a).h4(groupparticipants.chats, false);
                    fh2Var.n(groupparticipants.participants, z13, tLMethod_phone_getGroupParticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                oj2 oj2Var = (oj2) this.c;
                boolean z14 = this.b;
                oj2Var.b = new ArrayList((ArrayList) this.d);
                ((ResultCallback) this.e).onComplete(oj2Var.d((z14 ? 1 : 0) | 2));
                return;
            case 14:
                j03 j03Var = (j03) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) j03Var.j0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        j03Var.i0.remove(tL_contact);
                        j03Var.j0.remove(Long.valueOf(user.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    j03Var.d(false);
                }
                j38 notificationCenter = j03Var.getNotificationCenter();
                int i17 = pq7.A5;
                notificationCenter.k(2, 1);
                j03Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    j38.e().k(302, 1, xo6.a0("DeletedFromYourContacts", null, 2131751389, str5));
                    return;
                }
                return;
            case 15:
                es3 es3Var = (es3) this.c;
                boolean z17 = this.b;
                vh5 vh5Var = (vh5) this.d;
                bs3 bs3Var = (bs3) this.e;
                if (!z17) {
                    es3Var.c = bs3Var;
                    vh5Var.setRightText(es3Var.H(bs3Var));
                    vh5Var.setRightTextMargin(6);
                    es3Var.M.clear();
                    es3Var.d = true;
                    es3Var.f();
                    es3Var.P();
                    return;
                }
                return;
            case 16:
                k34 k34Var = (k34) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                m34 m34Var = k34Var.s;
                if (k34Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        d44 d44Var = m34Var.r;
                        ArrayList arrayList6 = m34Var.n;
                        int i18 = d44.B1;
                        et7.a0(d44Var.a).z1(str6, messages_botresults);
                        k34Var.h = messages_botresults.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(messages_botresults.results);
                        k34Var.f();
                    }
                    m34Var.d.c(false);
                    k34Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                ae4 ae4Var = (ae4) this.d;
                jx8 jx8Var = (jx8) this.e;
                h77 c = h77.c((Context) this.c);
                if (c == null) {
                    j3e.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    nf3 nf3Var = ae4Var.s;
                    nf3Var.getClass();
                    nf3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (jx8Var) {
                    ix8 ix8Var = jx8Var.b;
                    ix8Var.getClass();
                    ix8Var.a(e);
                }
                return;
            case 18:
                boolean z20 = this.b;
                h8c h8cVar3 = (h8c) this.e;
                cn.g((String) this.c);
                zz0 zz0Var = ((i01) this.d).c;
                if (z20) {
                    new d61(zz0Var, h8cVar3).i(xo6.M0(2131746857, null)).j();
                    return;
                } else {
                    new d61(zz0Var, h8cVar3).k(false).j();
                    return;
                }
            case 19:
                i01 i01Var = (i01) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z21 = this.b;
                ef efVar = (ef) this.e;
                if (i01Var != null && !i01Var.L) {
                    i01Var.r0(true);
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
                yl5 yl5Var = (yl5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z22 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        yl5Var.k1(null, tL_chatInviteExported3.link, true, z22);
                        return;
                    }
                }
                return;
            case 21:
                op5 op5Var = (op5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    op5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z23) {
                        if (op5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(op5Var.getParentActivity());
                            alertDialog$Builder3.a.X = xo6.M0(2131745583, null);
                            alertDialog$Builder3.a.V = xo6.M0(2131745581, null);
                            alertDialog$Builder3.g(xo6.M0(2131747393, null), null);
                            op5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                op5Var.e = false;
                op5Var.a.f();
                return;
            case 22:
                l96 l96Var = (l96) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = (TLMethod_messages_importChatInvite) this.e;
                e eVar = l96Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            l96Var.setOnDismissListener(new h96(l96Var, z24, (byte) 0));
                        } else {
                            el.c0(l96Var.a, tL_error3, eVar, tLMethod_messages_importChatInvite, new Object[0]);
                        }
                    }
                    l96Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                aq7 aq7Var = (aq7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = aq7Var.b;
                tL_document.id = aq7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = aq7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                ok4.I(k5Var.a);
                File M = ok4.M(tL_document, null, true, true);
                if (M.exists()) {
                    if (!z25) {
                        cn.g3(new kt6(mediaController, M, (byte) 14));
                        return;
                    }
                    return;
                }
                cn.g3(new kt6(k5Var, tL_document, (byte) 15));
                return;
            case 24:
                x57 x57Var = (x57) this.c;
                boolean z26 = this.b;
                x57Var.getMessagesController().o4((ArrayList) this.d, z26);
                x57Var.getMessagesController().h4((ArrayList) this.e, z26);
                return;
            case 25:
                x57 x57Var2 = (x57) this.c;
                boolean z27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                mv6 mv6Var = (mv6) this.e;
                try {
                    x57Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = x57Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            tk4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = x57Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = x57Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i19 = 0;
                    while (i19 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i19);
                        SparseArray sparseArray = (SparseArray) mv6Var.f(fi7.E0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            fi7.E5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i20 = i9;
                            while (i20 < arrayList2.size()) {
                                fi7 fi7Var2 = (fi7) arrayList2.get(i20);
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
                                        sQLitePreparedStatement2.bindInteger(3, fi7Var2.i1());
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, fi7.E0(fi7Var2.k));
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
                    x57Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z2 = true;
                }
                break;
            case 26:
                x57 x57Var3 = (x57) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        x57Var3.P1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        x57Var3.Q1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                x57 x57Var4 = (x57) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    x57Var4.v1(str7, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    x57Var4.v1(str7, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                pq7 pq7Var = (pq7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                TLMethod_contacts_getBlocked tLMethod_contacts_getBlocked = (TLMethod_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = pq7Var.C0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    pq7Var.o4(contacts_blocked.users, false);
                    pq7Var.h4(contacts_blocked.chats, false);
                    pq7Var.getMessagesStorage().q1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    pq7Var.D0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    if (contacts_blocked.blocked.size() < tLMethod_contacts_getBlocked.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    pq7Var.E0 = z3;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i21 = 0; i21 < size3; i21++) {
                        longSparseIntArray.put(fi7.F1(contacts_blocked.blocked.get(i21).peer_id), 1);
                    }
                    pq7Var.B0 = false;
                    pq7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                pq7 pq7Var2 = (pq7) this.c;
                boolean z31 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                if (z31) {
                    pq7Var2.getNotificationCenter().k(2, 64);
                }
                pq7Var2.E5(0, -updates.chat_id, arrayList8);
                pq7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public gi(pe2 pe2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = pe2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public gi(d61 d61Var, boolean z, TLRPC.Chat chat, h8c h8cVar) {
        this.a = (byte) 1;
        this.d = d61Var;
        this.b = z;
        this.c = chat;
        this.e = h8cVar;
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

    public gi(String str, int i, i01 i01Var, h8c h8cVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = i01Var;
        this.e = h8cVar;
    }

    public gi(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
