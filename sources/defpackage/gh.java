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
public final class gh implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public gh(l47 l47Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = l47Var;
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
        f6c f6cVar;
        i4b i4bVar;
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
                if (z4 && dg2.T(chat)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            if (dg2.V(chat)) {
                                i = 2131752390;
                            } else {
                                i = 2131751489;
                            }
                            textView.setText(on6.M0(i, null));
                            return;
                        } else if (chat.monoforum) {
                            textView.setText(on6.M0(2131748677, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(on6.M0(2131748673, null));
                            return;
                        } else {
                            textView.setText(on6.M0(2131748686, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                d51 d51Var = (d51) this.d;
                boolean z5 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                f6c f6cVar2 = (f6c) this.e;
                if (z5) {
                    M0 = on6.M0(2131753468, "BoostingGiveawayCreated");
                } else {
                    M0 = on6.M0(2131753579, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (dg2.V(chat2)) {
                        i3 = 2131753542;
                    } else {
                        i3 = 2131753541;
                    }
                    M02 = on6.M0(i3, null);
                } else {
                    if (dg2.V(chat2)) {
                        i2 = 2131753544;
                    } else {
                        i2 = 2131753543;
                    }
                    M02 = on6.M0(i2, null);
                }
                w41 I = d51Var.I(2131624227, M0, cm.Q2(M02, j6c.pj, 0, new ro0(chat2), f6cVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                e91 e91Var = (e91) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z6 = this.b;
                HashMap hashMap = e91Var.c;
                if (hashMap != null && (arrayList = (ArrayList) hashMap.get(pair)) != null) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        ((yvc) obj2).a(obj);
                    }
                    if (z6) {
                        arrayList.clear();
                        e91Var.c.remove(pair);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                i6c i6cVar = (i6c) this.e;
                boolean z7 = this.b;
                h6c i11 = i6cVar.i(false);
                int i12 = ((h6c) this.d).a;
                UndoView undoView = ((zw1) this.c).Q3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                j6c.J1(i6cVar, false, i12, view);
                if (z7) {
                    j6c.h0(i6cVar, i11, true);
                    return;
                }
                return;
            case 5:
                ((zw1) this.c).Y8((String) this.d, (ug7) this.e, this.b);
                return;
            case 6:
                jw1 jw1Var = (jw1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                ug7 ug7Var = (ug7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                zw1 zw1Var = jw1Var.a;
                ny6.t(null, null, 2131743914, new Object[]{zw1Var.getMessagesController().A1(gl3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                jk n = jk.n(message.suggested_post.price);
                if (n.a == kk.b) {
                    f = zw1Var.getMessagesController().q4.g.f();
                } else {
                    f = zw1Var.getMessagesController().q4.d.f();
                }
                if (z8) {
                    n = jk.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z8) {
                        ny6.t(null, null, 2131743911, new Object[]{n.g(), fc.R0(f)}, spannableStringBuilder);
                    } else {
                        ny6.t(null, null, 2131743910, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    ny6.t(null, null, 2131743912, new Object[]{n.g(), hj7.A0(message.suggested_post.schedule_date), fc.R0(f)}, spannableStringBuilder);
                } else {
                    ny6.t(null, null, 2131743909, new Object[]{n.g(), hj7.A0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) zw1Var).currentAccount;
                ny6.t(null, null, 2131743913, new Object[]{Long.valueOf(ep7.s1(i4).q4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                w41[] w41VarArr = new w41[1];
                n1 n1Var = new n1(w41VarArr, (byte) 13);
                ee[] eeVarArr = new ee[1];
                String M03 = on6.M0(2131743894, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747860;
                } else {
                    i5 = 2131743893;
                }
                ee s0 = ek.s0(zw1Var, M03, spannableStringBuilder, on6.M0(i5, null), false, new nm7(jw1Var, message, eeVarArr, ug7Var, n1Var, (byte) 19));
                eeVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z8 && n.a == kk.a) {
                    o31 a = p31.a(zw1Var.getParentActivity());
                    f6cVar = ((e) zw1Var).resourceProvider;
                    w41 G = new d51(a, f6cVar).G(2131624083, 10, on6.M0(2131743908, null));
                    G.j = 60000;
                    G.k(true);
                    w41VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                xw1 xw1Var = (xw1) this.c;
                xw1Var.s((a54) this.d, (TLRPC.WallPaper) this.e, this.b);
                xw1Var.p(xw1Var.h);
                nv1 nv1Var = xw1Var.z.p1;
                if (nv1Var != null && (i4bVar = nv1Var.P) != null) {
                    i4bVar.invalidate();
                    return;
                }
                return;
            case 8:
                i62 i62Var = (i62) this.c;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                i62Var.getClass();
                String lowerCase = ((String) this.d).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    cm.f3(new e02(i62Var, new ArrayList(), (byte) 15));
                    return;
                }
                String S0 = on6.D0().S0(lowerCase, true, false);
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
                        c62 c62Var = (c62) arrayList3.get(i14);
                        File file = c62Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i15 = 0;
                            while (true) {
                                if (i15 < i13) {
                                    String str3 = strArr[i15];
                                    String str4 = c62Var.b;
                                    if (str4 != null) {
                                        z = str4.toLowerCase().contains(str3);
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        arrayList4.add(c62Var);
                                    } else {
                                        i15++;
                                    }
                                }
                            }
                        }
                    }
                }
                cm.f3(new e02(i62Var, arrayList4, (byte) 15));
                return;
            case 9:
                xc2 xc2Var = (xc2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    xc2Var.p0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = xc2Var.c0;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z10) {
                        if (xc2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xc2Var.getParentActivity());
                            alertDialog$Builder2.a.X = on6.M0(2131745628, null);
                            alertDialog$Builder2.a.V = on6.M0(2131745626, null);
                            alertDialog$Builder2.g(on6.M0(2131747437, null), null);
                            xc2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                gh6 gh6Var = xc2Var.K;
                if (gh6Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = xc2Var.p0;
                    if (tL_chatInviteExported2 != null) {
                        str = tL_chatInviteExported2.link;
                    }
                    gh6Var.setLink(str);
                    xc2Var.K.c(xc2Var.p0, xc2Var.d0);
                    return;
                }
                return;
            case 10:
                od2 od2Var = (od2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z11 = this.b;
                chat3.join_to_send = z11;
                ep7 messagesController = od2Var.y.d.getMessagesController();
                long j = chat3.id;
                hm7 hm7Var = new hm7(od2Var, z11, chat3, (byte) 15);
                nd2 nd2Var = new nd2(od2Var, (g86) this.e, (byte) 1);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new sh5(messagesController, hm7Var, nd2Var, (byte) 25), 64);
                return;
            case 11:
                od2 od2Var2 = (od2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z12 = this.b;
                chat4.join_request = z12;
                od2Var2.y.d.getMessagesController().r5(chat4.id, 0L, z12, false, false, new md2(od2Var2, (byte) 0), new nd2(od2Var2, (f86) this.e, (byte) 0));
                return;
            case 12:
                bg2 bg2Var = (bg2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                bg2Var.u = false;
                if (z13) {
                    bg2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    ep7.s1(bg2Var.C.a).k4(groupparticipants.users, false);
                    ep7.s1(bg2Var.C.a).d4(groupparticipants.chats, false);
                    bg2Var.n(groupparticipants.participants, z13, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                ki2 ki2Var = (ki2) this.c;
                boolean z14 = this.b;
                ki2Var.b = new ArrayList((ArrayList) this.d);
                ((ResultCallback) this.e).onComplete(ki2Var.d((z14 ? 1 : 0) | 2));
                return;
            case 14:
                gz2 gz2Var = (gz2) this.c;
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
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) gz2Var.j0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        gz2Var.i0.remove(tL_contact);
                        gz2Var.j0.remove(Long.valueOf(user.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    gz2Var.d(false);
                }
                v18 notificationCenter = gz2Var.getNotificationCenter();
                int i17 = ep7.z5;
                notificationCenter.k(2, 1);
                gz2Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    v18.e().k(298, 1, on6.a0("DeletedFromYourContacts", null, 2131751425, str5));
                    return;
                }
                return;
            case 15:
                ar3 ar3Var = (ar3) this.c;
                boolean z17 = this.b;
                og5 og5Var = (og5) this.d;
                xq3 xq3Var = (xq3) this.e;
                if (!z17) {
                    ar3Var.c = xq3Var;
                    og5Var.setRightText(ar3Var.H(xq3Var));
                    og5Var.setRightTextMargin(6);
                    ar3Var.M.clear();
                    ar3Var.d = true;
                    ar3Var.f();
                    ar3Var.P();
                    return;
                }
                return;
            case 16:
                c24 c24Var = (c24) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                e24 e24Var = c24Var.s;
                if (c24Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        v24 v24Var = e24Var.r;
                        ArrayList arrayList6 = e24Var.n;
                        int i18 = v24.B1;
                        sr7.a0(v24Var.a).z1(str6, messages_botresults);
                        c24Var.h = messages_botresults.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(messages_botresults.results);
                        c24Var.f();
                    }
                    e24Var.d.c(false);
                    c24Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                vc4 vc4Var = (vc4) this.d;
                wv8 wv8Var = (wv8) this.e;
                v57 c = v57.c((Context) this.c);
                if (c == null) {
                    v0e.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    je3 je3Var = vc4Var.s;
                    je3Var.getClass();
                    je3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (wv8Var) {
                    vv8 vv8Var = wv8Var.b;
                    vv8Var.getClass();
                    vv8Var.a(e);
                }
                return;
            case 18:
                boolean z20 = this.b;
                f6c f6cVar3 = (f6c) this.e;
                cm.g((String) this.c);
                az0 az0Var = ((jz0) this.d).c;
                if (z20) {
                    new d51(az0Var, f6cVar3).i(on6.M0(2131746901, null)).j();
                    return;
                } else {
                    new d51(az0Var, f6cVar3).k(false).j();
                    return;
                }
            case 19:
                jz0 jz0Var = (jz0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z21 = this.b;
                ee eeVar = (ee) this.e;
                if (jz0Var != null && !jz0Var.L) {
                    jz0Var.q0(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        cm.f3(new k(editTextBoldCursor, (byte) 3));
                        return;
                    }
                    return;
                } else if (eeVar != null && eeVar.isShowing()) {
                    eeVar.l(true);
                    editTextBoldCursor.requestFocus();
                    if (z21) {
                        cm.f3(new k(editTextBoldCursor, (byte) 4));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                rk5 rk5Var = (rk5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z22 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        rk5Var.j1(null, tL_chatInviteExported3.link, true, z22);
                        return;
                    }
                }
                return;
            case 21:
                ho5 ho5Var = (ho5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    ho5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z23) {
                        if (ho5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ho5Var.getParentActivity());
                            alertDialog$Builder3.a.X = on6.M0(2131745628, null);
                            alertDialog$Builder3.a.V = on6.M0(2131745626, null);
                            alertDialog$Builder3.g(on6.M0(2131747437, null), null);
                            ho5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                ho5Var.e = false;
                ho5Var.a.f();
                return;
            case 22:
                d86 d86Var = (d86) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = d86Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            d86Var.setOnDismissListener(new z76(d86Var, z24, (byte) 1));
                        } else {
                            ek.c0(d86Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        }
                    }
                    d86Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                po7 po7Var = (po7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = po7Var.b;
                tL_document.id = po7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = po7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                kj4.H(k5Var.a);
                File L = kj4.L(tL_document, null, true, true);
                if (L.exists()) {
                    if (!z25) {
                        cm.f3(new ps6(mediaController, L, (byte) 12));
                        return;
                    }
                    return;
                }
                cm.f3(new ps6(k5Var, tL_document, (byte) 13));
                return;
            case 24:
                l47 l47Var = (l47) this.c;
                boolean z26 = this.b;
                l47Var.getMessagesController().k4((ArrayList) this.d, z26);
                l47Var.getMessagesController().d4((ArrayList) this.e, z26);
                return;
            case 25:
                l47 l47Var2 = (l47) this.c;
                boolean z27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                cu6 cu6Var = (cu6) this.e;
                try {
                    l47Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = l47Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            pj4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = l47Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = l47Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i19 = 0;
                    while (i19 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i19);
                        SparseArray sparseArray = (SparseArray) cu6Var.f(ug7.B0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            ug7.x5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i20 = i9;
                            while (i20 < arrayList2.size()) {
                                ug7 ug7Var2 = (ug7) arrayList2.get(i20);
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
                                        sQLitePreparedStatement2.bindInteger(3, ug7Var2.f1());
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, ug7.B0(ug7Var2.k));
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
                    l47Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z2 = true;
                }
                break;
            case 26:
                l47 l47Var3 = (l47) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        l47Var3.P1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        l47Var3.Q1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                l47 l47Var4 = (l47) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    l47Var4.u1(str7, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    l47Var4.u1(str7, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                ep7 ep7Var = (ep7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = ep7Var.C0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    ep7Var.k4(contacts_blocked.users, false);
                    ep7Var.d4(contacts_blocked.chats, false);
                    ep7Var.getMessagesStorage().q1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    ep7Var.D0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    if (contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ep7Var.E0 = z3;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i21 = 0; i21 < size3; i21++) {
                        longSparseIntArray.put(ug7.C1(contacts_blocked.blocked.get(i21).peer_id), 1);
                    }
                    ep7Var.B0 = false;
                    ep7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                ep7 ep7Var2 = (ep7) this.c;
                boolean z31 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                if (z31) {
                    ep7Var2.getNotificationCenter().k(2, 64);
                }
                ep7Var2.A5(0, -updates.chat_id, arrayList8);
                ep7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public gh(od2 od2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = od2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public gh(d51 d51Var, boolean z, TLRPC.Chat chat, f6c f6cVar) {
        this.a = (byte) 1;
        this.d = d51Var;
        this.b = z;
        this.c = chat;
        this.e = f6cVar;
    }

    public gh(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public gh(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public gh(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    public gh(String str, int i, jz0 jz0Var, f6c f6cVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = jz0Var;
        this.e = f6cVar;
    }

    public gh(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
