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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class fi implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fi(q57 q57Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = q57Var;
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
        krd krdVar;
        y5b y5bVar;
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
                if (z4 && yg2.T(chat)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            if (yg2.V(chat)) {
                                i = 2131752355;
                            } else {
                                i = 2131751453;
                            }
                            textView.setText(qo6.M0(i, null));
                            return;
                        } else if (chat.monoforum) {
                            textView.setText(qo6.M0(2131748634, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(qo6.M0(2131748630, null));
                            return;
                        } else {
                            textView.setText(qo6.M0(2131748643, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                x51 x51Var = (x51) this.d;
                boolean z5 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                krd krdVar2 = (krd) this.e;
                if (z5) {
                    M0 = qo6.M0(2131753436, "BoostingGiveawayCreated");
                } else {
                    M0 = qo6.M0(2131753547, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (yg2.V(chat2)) {
                        i3 = 2131753510;
                    } else {
                        i3 = 2131753509;
                    }
                    M02 = qo6.M0(i3, null);
                } else {
                    if (yg2.V(chat2)) {
                        i2 = 2131753512;
                    } else {
                        i2 = 2131753511;
                    }
                    M02 = qo6.M0(i2, null);
                }
                q51 I = x51Var.I(2131624228, M0, an.S2(M02, ord.pj, 0, new np0(chat2), krdVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                z91 z91Var = (z91) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z6 = this.b;
                HashMap hashMap = z91Var.c;
                if (hashMap != null && (arrayList = (ArrayList) hashMap.get(pair)) != null) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        ((qhe) obj2).a(obj);
                    }
                    if (z6) {
                        arrayList.clear();
                        z91Var.c.remove(pair);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                nrd nrdVar = (nrd) this.e;
                boolean z7 = this.b;
                mrd i11 = nrdVar.i(false);
                int i12 = ((mrd) this.d).a;
                UndoView undoView = ((rx1) this.c).R3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                ord.K1(nrdVar, false, i12, view);
                if (z7) {
                    ord.i0(nrdVar, i11, true);
                    return;
                }
                return;
            case 5:
                ((rx1) this.c).f9((String) this.d, (vh7) this.e, this.b);
                return;
            case 6:
                bx1 bx1Var = (bx1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                vh7 vh7Var = (vh7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                rx1 rx1Var = bx1Var.a;
                qz6.u(null, null, 2131743843, new Object[]{rx1Var.getMessagesController().E1(dm3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                hl n = hl.n(message.suggested_post.price);
                if (n.a == il.b) {
                    f = rx1Var.getMessagesController().r4.g.f();
                } else {
                    f = rx1Var.getMessagesController().r4.d.f();
                }
                if (z8) {
                    n = hl.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z8) {
                        qz6.u(null, null, 2131743840, new Object[]{n.g(), fc.R0(f)}, spannableStringBuilder);
                    } else {
                        qz6.u(null, null, 2131743839, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    qz6.u(null, null, 2131743841, new Object[]{n.g(), jk7.B0(message.suggested_post.schedule_date), fc.R0(f)}, spannableStringBuilder);
                } else {
                    qz6.u(null, null, 2131743838, new Object[]{n.g(), jk7.B0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) rx1Var).currentAccount;
                qz6.u(null, null, 2131743842, new Object[]{Long.valueOf(kq7.w1(i4).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                q51[] q51VarArr = new q51[1];
                n1 n1Var = new n1(q51VarArr, (byte) 13);
                df[] dfVarArr = new df[1];
                String M03 = qo6.M0(2131743823, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747819;
                } else {
                    i5 = 2131743822;
                }
                df s0 = dl.s0(rx1Var, M03, spannableStringBuilder, qo6.M0(i5, null), false, new yn7(bx1Var, message, dfVarArr, vh7Var, n1Var, (byte) 19));
                dfVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z8 && n.a == il.a) {
                    i41 a = j41.a(rx1Var.getParentActivity());
                    krdVar = ((e) rx1Var).resourceProvider;
                    q51 G = new x51(a, krdVar).G(2131624084, 10, qo6.M0(2131743837, null));
                    G.j = 60000;
                    G.k(true);
                    q51VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                px1 px1Var = (px1) this.c;
                px1Var.t((b64) this.d, (TLRPC.WallPaper) this.e, this.b);
                px1Var.p(px1Var.h);
                ew1 ew1Var = px1Var.B.q1;
                if (ew1Var != null && (y5bVar = ew1Var.P) != null) {
                    y5bVar.invalidate();
                    return;
                }
                return;
            case 8:
                y62 y62Var = (y62) this.c;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                y62Var.getClass();
                String lowerCase = ((String) this.d).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    an.h3(new v02(y62Var, new ArrayList(), (byte) 16));
                    return;
                }
                String S0 = qo6.D0().S0(lowerCase, true, false);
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
                        s62 s62Var = (s62) arrayList3.get(i14);
                        File file = s62Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i15 = 0;
                            while (true) {
                                if (i15 < i13) {
                                    String str3 = strArr[i15];
                                    String str4 = s62Var.b;
                                    if (str4 != null) {
                                        z = str4.toLowerCase().contains(str3);
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        arrayList4.add(s62Var);
                                    } else {
                                        i15++;
                                    }
                                }
                            }
                        }
                    }
                }
                an.h3(new v02(y62Var, arrayList4, (byte) 16));
                return;
            case 9:
                qd2 qd2Var = (qd2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    qd2Var.p0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = qd2Var.c0;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z10) {
                        if (qd2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(qd2Var.getParentActivity());
                            alertDialog$Builder2.a.X = qo6.M0(2131745586, null);
                            alertDialog$Builder2.a.V = qo6.M0(2131745584, null);
                            alertDialog$Builder2.g(qo6.M0(2131747396, null), null);
                            qd2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                ji6 ji6Var = qd2Var.K;
                if (ji6Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qd2Var.p0;
                    if (tL_chatInviteExported2 != null) {
                        str = tL_chatInviteExported2.link;
                    }
                    ji6Var.setLink(str);
                    qd2Var.K.c(qd2Var.p0, qd2Var.d0);
                    return;
                }
                return;
            case 10:
                he2 he2Var = (he2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z11 = this.b;
                chat3.join_to_send = z11;
                kq7 messagesController = he2Var.y.d.getMessagesController();
                long j = chat3.id;
                pn7 pn7Var = new pn7(he2Var, z11, chat3, (byte) 15);
                ce2 ce2Var = new ce2(he2Var, (g96) this.e, (byte) 2);
                messagesController.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.channel = messagesController.j1(j);
                tLMethod.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tLMethod, new qi5(messagesController, pn7Var, ce2Var, (byte) 25), 64);
                return;
            case 11:
                he2 he2Var2 = (he2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z12 = this.b;
                chat4.join_request = z12;
                he2Var2.y.d.getMessagesController().x5(chat4.id, 0L, z12, false, false, new ge2(he2Var2, (byte) 0), new ce2(he2Var2, (f96) this.e, (byte) 1));
                return;
            case 12:
                wg2 wg2Var = (wg2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                ggd ggdVar = (ggd) this.e;
                wg2Var.u = false;
                if (z13) {
                    wg2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    kq7.w1(wg2Var.C.a).q4(groupparticipants.users, false);
                    kq7.w1(wg2Var.C.a).j4(groupparticipants.chats, false);
                    wg2Var.n(groupparticipants.participants, z13, ggdVar.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                fj2 fj2Var = (fj2) this.c;
                boolean z14 = this.b;
                fj2Var.b = new ArrayList((ArrayList) this.d);
                ((ResultCallback) this.e).onComplete(fj2Var.d((z14 ? 1 : 0) | 2));
                return;
            case 14:
                b03 b03Var = (b03) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) b03Var.j0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        b03Var.i0.remove(tL_contact);
                        b03Var.j0.remove(Long.valueOf(user.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    b03Var.d(false);
                }
                e38 notificationCenter = b03Var.getNotificationCenter();
                int i17 = kq7.A5;
                notificationCenter.k(2, 1);
                b03Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    e38.e().k(302, 1, qo6.a0("DeletedFromYourContacts", null, 2131751389, str5));
                    return;
                }
                return;
            case 15:
                yr3 yr3Var = (yr3) this.c;
                boolean z17 = this.b;
                mh5 mh5Var = (mh5) this.d;
                vr3 vr3Var = (vr3) this.e;
                if (!z17) {
                    yr3Var.c = vr3Var;
                    mh5Var.setRightText(yr3Var.H(vr3Var));
                    mh5Var.setRightTextMargin(6);
                    yr3Var.M.clear();
                    yr3Var.d = true;
                    yr3Var.f();
                    yr3Var.P();
                    return;
                }
                return;
            case 16:
                f34 f34Var = (f34) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                h34 h34Var = f34Var.s;
                if (f34Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        y34 y34Var = h34Var.r;
                        ArrayList arrayList6 = h34Var.n;
                        int i18 = y34.B1;
                        at7.b0(y34Var.a).A1(str6, messages_botresults);
                        f34Var.h = messages_botresults.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(messages_botresults.results);
                        f34Var.f();
                    }
                    h34Var.d.c(false);
                    f34Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                td4 td4Var = (td4) this.d;
                ex8 ex8Var = (ex8) this.e;
                a77 c = a77.c((Context) this.c);
                if (c == null) {
                    rmf.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    ff3 ff3Var = td4Var.s;
                    ff3Var.getClass();
                    ff3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (ex8Var) {
                    dx8 dx8Var = ex8Var.b;
                    dx8Var.getClass();
                    dx8Var.a(e);
                }
                return;
            case 18:
                boolean z20 = this.b;
                krd krdVar3 = (krd) this.e;
                an.g((String) this.c);
                uz0 uz0Var = ((d01) this.d).c;
                if (z20) {
                    new x51(uz0Var, krdVar3).i(qo6.M0(2131746860, null)).j();
                    return;
                } else {
                    new x51(uz0Var, krdVar3).k(false).j();
                    return;
                }
            case 19:
                d01 d01Var = (d01) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z21 = this.b;
                df dfVar = (df) this.e;
                if (d01Var != null && !d01Var.L) {
                    d01Var.s0(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        an.h3(new k(editTextBoldCursor, (byte) 3));
                        return;
                    }
                    return;
                } else if (dfVar != null && dfVar.isShowing()) {
                    dfVar.l(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        an.h3(new k(editTextBoldCursor, (byte) 4));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                pl5 pl5Var = (pl5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z22 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        pl5Var.k1(null, tL_chatInviteExported3.link, true, z22);
                        return;
                    }
                }
                return;
            case 21:
                fp5 fp5Var = (fp5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    fp5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z23) {
                        if (fp5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(fp5Var.getParentActivity());
                            alertDialog$Builder3.a.X = qo6.M0(2131745586, null);
                            alertDialog$Builder3.a.V = qo6.M0(2131745584, null);
                            alertDialog$Builder3.g(qo6.M0(2131747396, null), null);
                            fp5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                fp5Var.e = false;
                fp5Var.a.f();
                return;
            case 22:
                d96 d96Var = (d96) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                x8d x8dVar = (x8d) this.e;
                e eVar = d96Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            d96Var.setOnDismissListener(new z86(d96Var, z24, (byte) 0));
                        } else {
                            dl.c0(d96Var.a, tL_error3, eVar, x8dVar, new Object[0]);
                        }
                    }
                    d96Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                vp7 vp7Var = (vp7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = vp7Var.b;
                tL_document.id = vp7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = vp7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                hk4.I(k5Var.a);
                File M = hk4.M(tL_document, null, true, true);
                if (M.exists()) {
                    if (!z25) {
                        an.h3(new dt6(mediaController, M, (byte) 14));
                        return;
                    }
                    return;
                }
                an.h3(new dt6(k5Var, tL_document, (byte) 15));
                return;
            case 24:
                q57 q57Var = (q57) this.c;
                boolean z26 = this.b;
                q57Var.getMessagesController().q4((ArrayList) this.d, z26);
                q57Var.getMessagesController().j4((ArrayList) this.e, z26);
                return;
            case 25:
                q57 q57Var2 = (q57) this.c;
                boolean z27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                fv6 fv6Var = (fv6) this.e;
                try {
                    q57Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = q57Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            mk4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = q57Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = q57Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i19 = 0;
                    while (i19 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i19);
                        SparseArray sparseArray = (SparseArray) fv6Var.f(vh7.E0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            vh7.E5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i20 = i9;
                            while (i20 < arrayList2.size()) {
                                vh7 vh7Var2 = (vh7) arrayList2.get(i20);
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
                                        sQLitePreparedStatement2.bindInteger(3, vh7Var2.i1());
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, vh7.E0(vh7Var2.k));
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
                    q57Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z2 = true;
                }
                break;
            case 26:
                q57 q57Var3 = (q57) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        q57Var3.P1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        q57Var3.Q1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                q57 q57Var4 = (q57) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    q57Var4.v1(str7, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    q57Var4.v1(str7, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                kq7 kq7Var = (kq7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                c1d c1dVar = (c1d) this.e;
                LongSparseIntArray longSparseIntArray = kq7Var.C0;
                if (tLObject8 != null) {
                    ajc ajcVar = (ajc) tLObject8;
                    kq7Var.q4(ajcVar.users, false);
                    kq7Var.j4(ajcVar.chats, false);
                    kq7Var.getMessagesStorage().r1(ajcVar.users, ajcVar.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    kq7Var.D0 = Math.max(ajcVar.count, ajcVar.blocked.size());
                    if (ajcVar.blocked.size() < c1dVar.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    kq7Var.E0 = z3;
                    int size3 = ajcVar.blocked.size();
                    for (int i21 = 0; i21 < size3; i21++) {
                        longSparseIntArray.put(vh7.F1(ajcVar.blocked.get(i21).peer_id), 1);
                    }
                    kq7Var.B0 = false;
                    kq7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                kq7 kq7Var2 = (kq7) this.c;
                boolean z31 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                if (z31) {
                    kq7Var2.getNotificationCenter().k(2, 64);
                }
                kq7Var2.G5(0, -updates.chat_id, arrayList8);
                kq7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public fi(he2 he2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = he2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public fi(x51 x51Var, boolean z, TLRPC.Chat chat, krd krdVar) {
        this.a = (byte) 1;
        this.d = x51Var;
        this.b = z;
        this.c = chat;
        this.e = krdVar;
    }

    public fi(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public fi(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public fi(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    public fi(String str, int i, d01 d01Var, krd krdVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = d01Var;
        this.e = krdVar;
    }

    public fi(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
