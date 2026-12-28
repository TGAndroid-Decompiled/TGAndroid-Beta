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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class di implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public di(sy6 sy6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = sy6Var;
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
        wie wieVar;
        wua wuaVar;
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
                tub tubVar = (tub) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z4 && pe2.T(tubVar)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            if (pe2.V(tubVar)) {
                                i = 2131752355;
                            } else {
                                i = 2131751453;
                            }
                            textView.setText(ki6.M0(i, null));
                            return;
                        } else if (tubVar.monoforum) {
                            textView.setText(ki6.M0(2131748634, null));
                            return;
                        } else if (tubVar.megagroup) {
                            textView.setText(ki6.M0(2131748630, null));
                            return;
                        } else {
                            textView.setText(ki6.M0(2131748643, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                u41 u41Var = (u41) this.d;
                boolean z5 = this.b;
                tub tubVar2 = (tub) this.c;
                wie wieVar2 = (wie) this.e;
                if (z5) {
                    M0 = ki6.M0(2131753436, "BoostingGiveawayCreated");
                } else {
                    M0 = ki6.M0(2131753547, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (pe2.V(tubVar2)) {
                        i3 = 2131753510;
                    } else {
                        i3 = 2131753509;
                    }
                    M02 = ki6.M0(i3, null);
                } else {
                    if (pe2.V(tubVar2)) {
                        i2 = 2131753512;
                    } else {
                        i2 = 2131753511;
                    }
                    M02 = ki6.M0(i2, null);
                }
                n41 I = u41Var.I(2131624228, M0, nm.S2(M02, aje.pj, 0, new ro0(tubVar2), wieVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                u81 u81Var = (u81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z6 = this.b;
                HashMap hashMap = u81Var.c;
                if (hashMap != null && (arrayList = (ArrayList) hashMap.get(pair)) != null) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        ((d8f) obj2).a(obj);
                    }
                    if (z6) {
                        arrayList.clear();
                        u81Var.c.remove(pair);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                zie zieVar = (zie) this.e;
                boolean z7 = this.b;
                yie i11 = zieVar.i(false);
                int i12 = ((yie) this.d).a;
                UndoView undoView = ((yv1) this.c).R3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                aje.K1(zieVar, false, i12, view);
                if (z7) {
                    aje.i0(zieVar, i11, true);
                    return;
                }
                return;
            case 5:
                ((yv1) this.c).f9((String) this.d, (xa7) this.e, this.b);
                return;
            case 6:
                kv1 kv1Var = (kv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                xa7 xa7Var = (xa7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                yv1 yv1Var = kv1Var.a;
                ss6.v(null, null, 2131743843, new Object[]{yv1Var.getMessagesController().E1(fj3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                uk n = uk.n(message.suggested_post.price);
                if (n.a == vk.b) {
                    f = yv1Var.getMessagesController().r4.g.f();
                } else {
                    f = yv1Var.getMessagesController().r4.d.f();
                }
                if (z8) {
                    n = uk.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z8) {
                        ss6.v(null, null, 2131743840, new Object[]{n.g(), dc.R0(f)}, spannableStringBuilder);
                    } else {
                        ss6.v(null, null, 2131743839, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    ss6.v(null, null, 2131743841, new Object[]{n.g(), gd7.B0(message.suggested_post.schedule_date), dc.R0(f)}, spannableStringBuilder);
                } else {
                    ss6.v(null, null, 2131743838, new Object[]{n.g(), gd7.B0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) yv1Var).currentAccount;
                ss6.v(null, null, 2131743842, new Object[]{Long.valueOf(gj7.w1(i4).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                n41[] n41VarArr = new n41[1];
                n1 n1Var = new n1(n41VarArr, (byte) 13);
                ze[] zeVarArr = new ze[1];
                String M03 = ki6.M0(2131743823, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747819;
                } else {
                    i5 = 2131743822;
                }
                ze s0 = qk.s0(yv1Var, M03, spannableStringBuilder, ki6.M0(i5, null), false, new sg7(kv1Var, message, zeVarArr, xa7Var, n1Var, (byte) 19));
                zeVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z8 && n.a == vk.a) {
                    g31 a = h31.a(yv1Var.getParentActivity());
                    wieVar = ((e) yv1Var).resourceProvider;
                    n41 G = new u41(a, wieVar).G(2131624084, 10, ki6.M0(2131743837, null));
                    G.j = 60000;
                    G.k(true);
                    n41VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                wv1 wv1Var = (wv1) this.c;
                wv1Var.t((x24) this.d, (s1d) this.e, this.b);
                wv1Var.p(wv1Var.h);
                pu1 pu1Var = wv1Var.B.q1;
                if (pu1Var != null && (wuaVar = pu1Var.P) != null) {
                    wuaVar.invalidate();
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
                    nm.h3(new az1(a52Var, new ArrayList(), (byte) 16));
                    return;
                }
                String S0 = ki6.D0().S0(lowerCase, true, false);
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
                nm.h3(new az1(a52Var, arrayList4, (byte) 16));
                return;
            case 9:
                nb2 nb2Var = (nb2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (tL_error == null) {
                    xzb xzbVar = (xzb) tLObject;
                    nb2Var.p0 = xzbVar;
                    vub vubVar = nb2Var.c0;
                    if (vubVar != null) {
                        vubVar.exported_invite = xzbVar;
                    }
                    if (z10) {
                        if (nb2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nb2Var.getParentActivity());
                            alertDialog$Builder2.a.X = ki6.M0(2131745586, null);
                            alertDialog$Builder2.a.V = ki6.M0(2131745584, null);
                            alertDialog$Builder2.g(ki6.M0(2131747396, null), null);
                            nb2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                fc6 fc6Var = nb2Var.K;
                if (fc6Var != null) {
                    xzb xzbVar2 = nb2Var.p0;
                    if (xzbVar2 != null) {
                        str = xzbVar2.link;
                    }
                    fc6Var.setLink(str);
                    nb2Var.K.c(nb2Var.p0, nb2Var.d0);
                    return;
                }
                return;
            case 10:
                kb2 kb2Var = (kb2) this.d;
                tub tubVar3 = (tub) this.c;
                boolean z11 = this.b;
                tubVar3.join_to_send = z11;
                gj7 messagesController = ((dc2) ((m82) kb2Var.H).e).getMessagesController();
                long j = tubVar3.id;
                eg7 eg7Var = new eg7(kb2Var, z11, tubVar3, (byte) 15);
                zb2 zb2Var = new zb2(kb2Var, (j36) this.e, (byte) 1);
                messagesController.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.channel = messagesController.j1(j);
                tLMethod.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tLMethod, new me5(messagesController, eg7Var, zb2Var, (byte) 22), 64);
                return;
            case 11:
                kb2 kb2Var2 = (kb2) this.d;
                tub tubVar4 = (tub) this.c;
                boolean z12 = this.b;
                tubVar4.join_request = z12;
                ((dc2) ((m82) kb2Var2.H).e).getMessagesController().x5(tubVar4.id, 0L, z12, false, false, new bc2(kb2Var2, (byte) 0), new zb2(kb2Var2, (i36) this.e, (byte) 2));
                return;
            case 12:
                ne2 ne2Var = (ne2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                e8e e8eVar = (e8e) this.e;
                ne2Var.u = false;
                if (z13) {
                    ne2Var.v = false;
                }
                if (tLObject2 != null) {
                    sgd sgdVar = (sgd) tLObject2;
                    gj7.w1(ne2Var.C.a).q4(sgdVar.users, false);
                    gj7.w1(ne2Var.C.a).j4(sgdVar.chats, false);
                    ne2Var.n(sgdVar.participants, z13, e8eVar.offset, sgdVar.next_offset, sgdVar.version, sgdVar.count);
                    return;
                }
                return;
            case 13:
                sg2 sg2Var = (sg2) this.c;
                boolean z14 = this.b;
                sg2Var.b = new ArrayList((ArrayList) this.d);
                ((ResultCallback) this.e).onComplete(sg2Var.d((z14 ? 1 : 0) | 2));
                return;
            case 14:
                hx2 hx2Var = (hx2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                boolean z15 = this.b;
                String str5 = (String) this.e;
                int size2 = arrayList5.size();
                boolean z16 = false;
                int i16 = 0;
                while (i16 < size2) {
                    Object obj3 = arrayList5.get(i16);
                    i16++;
                    qzc qzcVar = (qzc) obj3;
                    rxb rxbVar = (rxb) hx2Var.j0.get(Long.valueOf(qzcVar.id));
                    if (rxbVar != null) {
                        hx2Var.i0.remove(rxbVar);
                        hx2Var.j0.remove(Long.valueOf(qzcVar.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    hx2Var.d(false);
                }
                yv7 notificationCenter = hx2Var.getNotificationCenter();
                int i17 = gj7.A5;
                notificationCenter.k(2, 1);
                hx2Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    yv7.e().k(302, 1, ki6.a0("DeletedFromYourContacts", null, 2131751389, str5));
                    return;
                }
                return;
            case 15:
                xo3 xo3Var = (xo3) this.c;
                boolean z17 = this.b;
                id5 id5Var = (id5) this.d;
                uo3 uo3Var = (uo3) this.e;
                if (!z17) {
                    xo3Var.c = uo3Var;
                    id5Var.setRightText(xo3Var.H(uo3Var));
                    id5Var.setRightTextMargin(6);
                    xo3Var.M.clear();
                    xo3Var.d = true;
                    xo3Var.f();
                    xo3Var.P();
                    return;
                }
                return;
            case 16:
                c04 c04Var = (c04) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                e04 e04Var = c04Var.s;
                if (c04Var.r) {
                    if (tLObject3 instanceof kad) {
                        kad kadVar = (kad) tLObject3;
                        v04 v04Var = e04Var.r;
                        ArrayList arrayList6 = e04Var.n;
                        int i18 = v04.B1;
                        xl7.b0(v04Var.a).A1(str6, kadVar);
                        c04Var.h = kadVar.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(kadVar.results);
                        c04Var.f();
                    }
                    e04Var.d.c(false);
                    c04Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                ea4 ea4Var = (ea4) this.d;
                uo8 uo8Var = (uo8) this.e;
                d07 e = d07.e((Context) this.c);
                if (e == null) {
                    cdg.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    ic3 ic3Var = ea4Var.s;
                    ic3Var.getClass();
                    ic3Var.f.a(e);
                }
                LogSessionId g = e.g();
                synchronized (uo8Var) {
                    to8 to8Var = uo8Var.b;
                    to8Var.getClass();
                    to8Var.a(g);
                }
                return;
            case 18:
                boolean z20 = this.b;
                wie wieVar3 = (wie) this.e;
                nm.g((String) this.c);
                uy0 uy0Var = ((dz0) this.d).c;
                if (z20) {
                    new u41(uy0Var, wieVar3).i(ki6.M0(2131746860, null)).j();
                    return;
                } else {
                    new u41(uy0Var, wieVar3).k(false).j();
                    return;
                }
            case 19:
                mg5 mg5Var = (mg5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                vub vubVar2 = (vub) this.e;
                boolean z21 = this.b;
                if (tLObject4 instanceof xzb) {
                    xzb xzbVar3 = (xzb) tLObject4;
                    if (vubVar2 != null) {
                        vubVar2.exported_invite = xzbVar3;
                        return;
                    } else {
                        mg5Var.k1(null, xzbVar3.link, true, z21);
                        return;
                    }
                }
                return;
            case 20:
                dz0 dz0Var = (dz0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z22 = this.b;
                ze zeVar = (ze) this.e;
                if (dz0Var != null && !dz0Var.L) {
                    dz0Var.s0(true);
                    editTextBoldCursor.requestFocus();
                    if (z22) {
                        nm.h3(new k(editTextBoldCursor, (byte) 3));
                        return;
                    }
                    return;
                } else if (zeVar != null && zeVar.isShowing()) {
                    zeVar.l(true);
                    editTextBoldCursor.requestFocus();
                    if (z22) {
                        nm.h3(new k(editTextBoldCursor, (byte) 4));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 21:
                rj5 rj5Var = (rj5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    rj5Var.f = (xzb) tLObject5;
                    if (z23) {
                        if (rj5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(rj5Var.getParentActivity());
                            alertDialog$Builder3.a.X = ki6.M0(2131745586, null);
                            alertDialog$Builder3.a.V = ki6.M0(2131745584, null);
                            alertDialog$Builder3.g(ki6.M0(2131747396, null), null);
                            rj5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                rj5Var.e = false;
                rj5Var.a.f();
                return;
            case 22:
                g36 g36Var = (g36) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                v0e v0eVar = (v0e) this.e;
                e eVar = g36Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            g36Var.setOnDismissListener(new c36(g36Var, z24, (byte) 0));
                        } else {
                            qk.c0(g36Var.a, tL_error3, eVar, v0eVar, new Object[0]);
                        }
                    }
                    g36Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                si7 si7Var = (si7) this.d;
                j5 j5Var = (j5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = si7Var.b;
                tL_document.id = si7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = si7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(j5Var.a).getCurrentDatacenterId();
                og4.I(j5Var.a);
                File M = og4.M(tL_document, null, true, true);
                if (M.exists()) {
                    if (!z25) {
                        nm.h3(new vm6(mediaController, M, (byte) 13));
                        return;
                    }
                    return;
                }
                nm.h3(new vm6(j5Var, tL_document, (byte) 14));
                return;
            case 24:
                sy6 sy6Var = (sy6) this.c;
                boolean z26 = this.b;
                sy6Var.getMessagesController().q4((ArrayList) this.d, z26);
                sy6Var.getMessagesController().j4((ArrayList) this.e, z26);
                return;
            case 25:
                sy6 sy6Var2 = (sy6) this.c;
                boolean z27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                xo6 xo6Var = (xo6) this.e;
                try {
                    sy6Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = sy6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            tg4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = sy6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = sy6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i19 = 0;
                    while (i19 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i19);
                        SparseArray sparseArray = (SparseArray) xo6Var.f(xa7.E0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            xa7.F5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i20 = i9;
                            while (i20 < arrayList2.size()) {
                                xa7 xa7Var2 = (xa7) arrayList2.get(i20);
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
                                        sQLitePreparedStatement2.bindInteger(3, xa7Var2.j1());
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, xa7.E0(xa7Var2.k));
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
                    sy6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z2 = true;
                }
                break;
            case 26:
                sy6 sy6Var3 = (sy6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof jzb) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        sy6Var3.P1 = (jzb) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        sy6Var3.Q1 = (jzb) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                sy6 sy6Var4 = (sy6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    sy6Var4.v1(str7, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    sy6Var4.v1(str7, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                gj7 gj7Var = (gj7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                ftd ftdVar = (ftd) this.e;
                LongSparseIntArray longSparseIntArray = gj7Var.C0;
                if (tLObject8 != null) {
                    c7d c7dVar = (c7d) tLObject8;
                    gj7Var.q4(c7dVar.users, false);
                    gj7Var.j4(c7dVar.chats, false);
                    gj7Var.getMessagesStorage().r1(c7dVar.users, c7dVar.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    gj7Var.D0 = Math.max(c7dVar.count, c7dVar.blocked.size());
                    if (c7dVar.blocked.size() < ftdVar.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    gj7Var.E0 = z3;
                    int size3 = c7dVar.blocked.size();
                    for (int i21 = 0; i21 < size3; i21++) {
                        longSparseIntArray.put(xa7.G1(c7dVar.blocked.get(i21).peer_id), 1);
                    }
                    gj7Var.B0 = false;
                    gj7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                gj7 gj7Var2 = (gj7) this.c;
                boolean z31 = this.b;
                ezc ezcVar = (ezc) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                if (z31) {
                    gj7Var2.getNotificationCenter().k(2, 64);
                }
                gj7Var2.G5(0, -ezcVar.chat_id, arrayList8);
                gj7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public di(kb2 kb2Var, tub tubVar, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = kb2Var;
        this.c = tubVar;
        this.b = z;
        this.e = runnable;
    }

    public di(u41 u41Var, boolean z, tub tubVar, wie wieVar) {
        this.a = (byte) 1;
        this.d = u41Var;
        this.b = z;
        this.c = tubVar;
        this.e = wieVar;
    }

    public di(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public di(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public di(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    public di(String str, int i, dz0 dz0Var, wie wieVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = dz0Var;
        this.e = wieVar;
    }

    public di(boolean z, tub tubVar, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = tubVar;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
