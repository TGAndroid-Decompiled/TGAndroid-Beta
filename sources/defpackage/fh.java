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
public final class fh implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fh(uz6 uz6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = uz6Var;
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
        k0c k0cVar;
        lya lyaVar;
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
        r14 = null;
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
                                i = 2131752387;
                            } else {
                                i = 2131751486;
                            }
                            textView.setText(wi6.M0(i, null));
                            return;
                        } else if (chat.monoforum) {
                            textView.setText(wi6.M0(2131748664, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(wi6.M0(2131748660, null));
                            return;
                        } else {
                            textView.setText(wi6.M0(2131748673, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                j41 j41Var = (j41) this.d;
                boolean z5 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                k0c k0cVar2 = (k0c) this.e;
                if (z5) {
                    M0 = wi6.M0(2131753468, "BoostingGiveawayCreated");
                } else {
                    M0 = wi6.M0(2131753579, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (bf2.V(chat2)) {
                        i3 = 2131753542;
                    } else {
                        i3 = 2131753541;
                    }
                    M02 = wi6.M0(i3, null);
                } else {
                    if (bf2.V(chat2)) {
                        i2 = 2131753544;
                    } else {
                        i2 = 2131753543;
                    }
                    M02 = wi6.M0(i2, null);
                }
                b41 I = j41Var.I(2131624215, M0, bm.R2(M02, p0c.pj, 0, new zn0(chat2), k0cVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                k81 k81Var = (k81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z6 = this.b;
                HashMap hashMap = k81Var.c;
                if (hashMap != null && (arrayList = (ArrayList) hashMap.get(pair)) != null) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        ((cqc) obj2).a(obj);
                    }
                    if (z6) {
                        arrayList.clear();
                        k81Var.c.remove(pair);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                o0c o0cVar = (o0c) this.e;
                boolean z7 = this.b;
                n0c i11 = o0cVar.i(false);
                int i12 = ((n0c) this.d).a;
                UndoView undoView = ((zv1) this.c).O3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                p0c.J1(o0cVar, false, i12, view);
                if (z7) {
                    p0c.i0(o0cVar, i11, true);
                    return;
                }
                return;
            case 5:
                ((zv1) this.c).T8((String) this.d, (fc7) this.e, this.b);
                return;
            case 6:
                jv1 jv1Var = (jv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                fc7 fc7Var = (fc7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                zv1 zv1Var = jv1Var.a;
                j47.s(null, null, 2131743871, new Object[]{zv1Var.getMessagesController().C1(qi3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                ik n = ik.n(message.suggested_post.price);
                if (n.a == jk.b) {
                    f = zv1Var.getMessagesController().n4.g.f();
                } else {
                    f = zv1Var.getMessagesController().n4.d.f();
                }
                if (z8) {
                    n = ik.j((n.b / 1000) * f, n.a);
                }
                ik ikVar = n;
                if (message.suggested_post.schedule_date == 0) {
                    if (z8) {
                        j47.s(null, null, 2131743868, new Object[]{ikVar.g(), fc.K0(f)}, spannableStringBuilder);
                    } else {
                        j47.s(null, null, 2131743867, new Object[]{ikVar.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    j47.s(null, null, 2131743869, new Object[]{ikVar.g(), se7.B0(message.suggested_post.schedule_date), fc.K0(f)}, spannableStringBuilder);
                } else {
                    j47.s(null, null, 2131743866, new Object[]{ikVar.g(), se7.B0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) zv1Var).currentAccount;
                j47.s(null, null, 2131743870, new Object[]{Long.valueOf(pk7.u1(i4).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                b41[] b41VarArr = new b41[1];
                o1 o1Var = new o1(b41VarArr, (byte) 13);
                de[] deVarArr = new de[1];
                String M03 = wi6.M0(2131743851, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747847;
                } else {
                    i5 = 2131743850;
                }
                de s0 = dk.s0(zv1Var, M03, spannableStringBuilder, wi6.M0(i5, null), false, new di7(jv1Var, message, deVarArr, fc7Var, o1Var, (byte) 19));
                deVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z8 && ikVar.a == jk.a) {
                    t21 a = u21.a(zv1Var.getParentActivity());
                    k0cVar = ((e) zv1Var).resourceProvider;
                    b41 G = new j41(a, k0cVar).G(2131624070, 10, wi6.M0(2131743865, null));
                    G.j = 60000;
                    G.k(true);
                    b41VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                xv1 xv1Var = (xv1) this.c;
                xv1Var.r((e24) this.d, (TLRPC.WallPaper) this.e, this.b);
                xv1Var.o(xv1Var.h);
                nu1 nu1Var = xv1Var.z.n1;
                if (nu1Var != null && (lyaVar = nu1Var.M) != null) {
                    lyaVar.invalidate();
                    return;
                }
                return;
            case 8:
                a52 a52Var = (a52) this.c;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                a52Var.getClass();
                String lowerCase = ((String) this.d).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    bm.g3(new dz1(a52Var, new ArrayList(), (byte) 14));
                    return;
                }
                String S0 = wi6.D0().S0(lowerCase, true, false);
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
                        u42 u42Var = (u42) arrayList3.get(i14);
                        File file = u42Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i15 = 0;
                            while (true) {
                                if (i15 < i13) {
                                    String str3 = strArr[i15];
                                    String str4 = u42Var.b;
                                    if (str4 != null) {
                                        z = str4.toLowerCase().contains(str3);
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        arrayList4.add(u42Var);
                                    } else {
                                        i15++;
                                    }
                                }
                            }
                        }
                    }
                }
                bm.g3(new dz1(a52Var, arrayList4, (byte) 14));
                return;
            case 9:
                tb2 tb2Var = (tb2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    tb2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = tb2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z10) {
                        if (tb2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tb2Var.getParentActivity());
                            alertDialog$Builder2.a.U = wi6.M0(2131745614, null);
                            alertDialog$Builder2.a.S = wi6.M0(2131745612, null);
                            alertDialog$Builder2.g(wi6.M0(2131747424, null), null);
                            tb2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                oc6 oc6Var = tb2Var.H;
                if (oc6Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tb2Var.m0;
                    if (tL_chatInviteExported2 != null) {
                        str = tL_chatInviteExported2.link;
                    }
                    oc6Var.setLink(str);
                    tb2Var.H.c(tb2Var.m0, tb2Var.a0);
                    return;
                }
                return;
            case 10:
                kc2 kc2Var = (kc2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z11 = this.b;
                chat3.join_to_send = z11;
                pk7 messagesController = kc2Var.y.d.getMessagesController();
                long j = chat3.id;
                vh7 vh7Var = new vh7(kc2Var, z11, chat3, (byte) 14);
                jc2 jc2Var = new jc2(kc2Var, (m36) this.e, (byte) 0);
                messagesController.getClass();
                TLMethod_channels_toggleJoinToSend tLMethod_channels_toggleJoinToSend = new TLMethod_channels_toggleJoinToSend();
                tLMethod_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tLMethod_channels_toggleJoinToSend.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tLMethod_channels_toggleJoinToSend, new jd5(messagesController, vh7Var, jc2Var, (byte) 25), 64);
                return;
            case 11:
                kc2 kc2Var2 = (kc2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z12 = this.b;
                chat4.join_request = z12;
                kc2Var2.y.d.getMessagesController().t5(chat4.id, 0L, z12, false, false, new ic2(kc2Var2, (byte) 0), new dz1(kc2Var2, (l36) this.e, (byte) 29));
                return;
            case 12:
                ze2 ze2Var = (ze2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLMethod_phone_getGroupParticipants tLMethod_phone_getGroupParticipants = (TLMethod_phone_getGroupParticipants) this.e;
                ze2Var.u = false;
                if (z13) {
                    ze2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    pk7.u1(ze2Var.C.a).m4(groupparticipants.users, false);
                    pk7.u1(ze2Var.C.a).f4(groupparticipants.chats, false);
                    ze2Var.n(groupparticipants.participants, z13, tLMethod_phone_getGroupParticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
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
                yx2 yx2Var = (yx2) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) yx2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        yx2Var.f0.remove(tL_contact);
                        yx2Var.g0.remove(Long.valueOf(user.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    yx2Var.d(false);
                }
                xw7 notificationCenter = yx2Var.getNotificationCenter();
                int i17 = pk7.w5;
                notificationCenter.k(2, 1);
                yx2Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    xw7.e().k(301, 1, wi6.a0("DeletedFromYourContacts", null, 2131751422, str5));
                    return;
                }
                return;
            case 15:
                mo3 mo3Var = (mo3) this.c;
                boolean z17 = this.b;
                ec5 ec5Var = (ec5) this.d;
                jo3 jo3Var = (jo3) this.e;
                if (!z17) {
                    mo3Var.c = jo3Var;
                    ec5Var.setRightText(mo3Var.H(jo3Var));
                    ec5Var.setRightTextMargin(6);
                    mo3Var.J.clear();
                    mo3Var.d = true;
                    mo3Var.f();
                    mo3Var.P();
                    return;
                }
                return;
            case 16:
                hz3 hz3Var = (hz3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                jz3 jz3Var = hz3Var.s;
                if (hz3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        b04 b04Var = jz3Var.r;
                        ArrayList arrayList6 = jz3Var.n;
                        int i18 = b04.y1;
                        en7.a0(b04Var.a).z1(str6, messages_botresults);
                        hz3Var.h = messages_botresults.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(messages_botresults.results);
                        hz3Var.f();
                    }
                    jz3Var.d.c(false);
                    hz3Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                o94 o94Var = (o94) this.d;
                vq8 vq8Var = (vq8) this.e;
                f17 c = f17.c((Context) this.c);
                if (c == null) {
                    rtd.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    uc3 uc3Var = o94Var.s;
                    uc3Var.getClass();
                    uc3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (vq8Var) {
                    uq8 uq8Var = vq8Var.b;
                    uq8Var.getClass();
                    uq8Var.a(e);
                }
                return;
            case 18:
                boolean z20 = this.b;
                k0c k0cVar3 = (k0c) this.e;
                bm.g((String) this.c);
                iy0 iy0Var = ((ry0) this.d).c;
                if (z20) {
                    new j41(iy0Var, k0cVar3).i(wi6.M0(2131746888, null)).j();
                    return;
                } else {
                    new j41(iy0Var, k0cVar3).k(false).j();
                    return;
                }
            case 19:
                ry0 ry0Var = (ry0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z21 = this.b;
                de deVar = (de) this.e;
                if (ry0Var != null && !ry0Var.I) {
                    ry0Var.s0(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        bm.g3(new l(editTextBoldCursor, (byte) 3));
                        return;
                    }
                    return;
                } else if (deVar != null && deVar.isShowing()) {
                    deVar.l(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        bm.g3(new l(editTextBoldCursor, (byte) 4));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                jg5 jg5Var = (jg5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z22 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        jg5Var.k1(null, tL_chatInviteExported3.link, true, z22);
                        return;
                    }
                }
                return;
            case 21:
                zj5 zj5Var = (zj5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    zj5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z23) {
                        if (zj5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(zj5Var.getParentActivity());
                            alertDialog$Builder3.a.U = wi6.M0(2131745614, null);
                            alertDialog$Builder3.a.S = wi6.M0(2131745612, null);
                            alertDialog$Builder3.g(wi6.M0(2131747424, null), null);
                            zj5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                zj5Var.e = false;
                zj5Var.a.f();
                return;
            case 22:
                j36 j36Var = (j36) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = (TLMethod_messages_importChatInvite) this.e;
                e eVar = j36Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            j36Var.setOnDismissListener(new f36(j36Var, z24, (byte) 0));
                        } else {
                            dk.c0(j36Var.a, tL_error3, eVar, tLMethod_messages_importChatInvite, new Object[0]);
                        }
                    }
                    j36Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                ak7 ak7Var = (ak7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = ak7Var.b;
                tL_document.id = ak7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = ak7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                uf4.I(k5Var.a);
                File M = uf4.M(tL_document, null, true, true);
                if (M.exists()) {
                    if (!z25) {
                        bm.g3(new xo6(mediaController, M, (byte) 6));
                        return;
                    }
                    return;
                }
                bm.g3(new xo6(k5Var, tL_document, (byte) 7));
                return;
            case 24:
                uz6 uz6Var = (uz6) this.c;
                boolean z26 = this.b;
                uz6Var.getMessagesController().m4((ArrayList) this.d, z26);
                uz6Var.getMessagesController().f4((ArrayList) this.e, z26);
                return;
            case 25:
                uz6 uz6Var2 = (uz6) this.c;
                boolean z27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                kp6 kp6Var = (kp6) this.e;
                try {
                    uz6Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = uz6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            zf4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = uz6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = uz6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i19 = 0;
                    while (i19 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i19);
                        SparseArray sparseArray = (SparseArray) kp6Var.f(fc7.E0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            fc7.C5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i20 = i9;
                            while (i20 < arrayList2.size()) {
                                fc7 fc7Var2 = (fc7) arrayList2.get(i20);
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
                                        sQLitePreparedStatement2.bindInteger(3, fc7Var2.i1());
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, fc7.E0(fc7Var2.k));
                                        sQLitePreparedStatement2.step();
                                    }
                                    i9++;
                                    i7 = 2;
                                    sQLitePreparedStatement4 = sQLitePreparedStatement3;
                                    i8 = 1;
                                }
                                i20++;
                                i9 = 0;
                                i7 = 2;
                                i8 = 1;
                            }
                            sQLitePreparedStatement = sQLitePreparedStatement4;
                            nativeByteBuffer.reuse();
                        } else {
                            sQLitePreparedStatement = sQLitePreparedStatement4;
                        }
                        i19++;
                        i9 = 0;
                        i7 = 2;
                        sQLitePreparedStatement4 = sQLitePreparedStatement;
                        i8 = 1;
                    }
                    SQLitePreparedStatement sQLitePreparedStatement5 = sQLitePreparedStatement4;
                    executeFast.dispose();
                    if (sQLitePreparedStatement5 != null) {
                        sQLitePreparedStatement5.dispose();
                    }
                    uz6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z2 = true;
                }
                break;
            case 26:
                uz6 uz6Var3 = (uz6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        uz6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        uz6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                uz6 uz6Var4 = (uz6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    uz6Var4.v1(str7, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    uz6Var4.v1(str7, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                pk7 pk7Var = (pk7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                TLMethod_contacts_getBlocked tLMethod_contacts_getBlocked = (TLMethod_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = pk7Var.z0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    pk7Var.m4(contacts_blocked.users, false);
                    pk7Var.f4(contacts_blocked.chats, false);
                    pk7Var.getMessagesStorage().q1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    pk7Var.A0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    if (contacts_blocked.blocked.size() < tLMethod_contacts_getBlocked.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    pk7Var.B0 = z3;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i21 = 0; i21 < size3; i21++) {
                        longSparseIntArray.put(fc7.F1(contacts_blocked.blocked.get(i21).peer_id), 1);
                    }
                    pk7Var.y0 = false;
                    pk7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                pk7 pk7Var2 = (pk7) this.c;
                boolean z31 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                if (z31) {
                    pk7Var2.getNotificationCenter().k(2, 64);
                }
                pk7Var2.C5(0, -updates.chat_id, arrayList8);
                pk7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public fh(kc2 kc2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = kc2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public fh(j41 j41Var, boolean z, TLRPC.Chat chat, k0c k0cVar) {
        this.a = (byte) 1;
        this.d = j41Var;
        this.b = z;
        this.c = chat;
        this.e = k0cVar;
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

    public fh(String str, int i, ry0 ry0Var, k0c k0cVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = ry0Var;
        this.e = k0cVar;
    }

    public fh(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
