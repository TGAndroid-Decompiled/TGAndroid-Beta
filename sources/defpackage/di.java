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

    public di(zz6 zz6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = zz6Var;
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
        ule uleVar;
        rwa rwaVar;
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
                bxb bxbVar = (bxb) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z4 && qe2.T(bxbVar)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            if (qe2.V(bxbVar)) {
                                i = 2131752355;
                            } else {
                                i = 2131751453;
                            }
                            textView.setText(fj6.M0(i, null));
                            return;
                        } else if (bxbVar.monoforum) {
                            textView.setText(fj6.M0(2131748631, null));
                            return;
                        } else if (bxbVar.megagroup) {
                            textView.setText(fj6.M0(2131748627, null));
                            return;
                        } else {
                            textView.setText(fj6.M0(2131748640, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                v41 v41Var = (v41) this.d;
                boolean z5 = this.b;
                bxb bxbVar2 = (bxb) this.c;
                ule uleVar2 = (ule) this.e;
                if (z5) {
                    M0 = fj6.M0(2131753436, "BoostingGiveawayCreated");
                } else {
                    M0 = fj6.M0(2131753547, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (qe2.V(bxbVar2)) {
                        i3 = 2131753510;
                    } else {
                        i3 = 2131753509;
                    }
                    M02 = fj6.M0(i3, null);
                } else {
                    if (qe2.V(bxbVar2)) {
                        i2 = 2131753512;
                    } else {
                        i2 = 2131753511;
                    }
                    M02 = fj6.M0(i2, null);
                }
                o41 I = v41Var.I(2131624228, M0, nm.S2(M02, yle.pj, 0, new ro0(bxbVar2), uleVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                v81 v81Var = (v81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z6 = this.b;
                HashMap hashMap = v81Var.c;
                if (hashMap != null && (arrayList = (ArrayList) hashMap.get(pair)) != null) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        ((ubf) obj2).a(obj);
                    }
                    if (z6) {
                        arrayList.clear();
                        v81Var.c.remove(pair);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                xle xleVar = (xle) this.e;
                boolean z7 = this.b;
                wle i11 = xleVar.i(false);
                int i12 = ((wle) this.d).a;
                UndoView undoView = ((yv1) this.c).R3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                yle.K1(xleVar, false, i12, view);
                if (z7) {
                    yle.i0(xleVar, i11, true);
                    return;
                }
                return;
            case 5:
                ((yv1) this.c).f9((dc7) this.e, (String) this.d, this.b);
                return;
            case 6:
                kv1 kv1Var = (kv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z8 = this.b;
                dc7 dc7Var = (dc7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                yv1 yv1Var = kv1Var.a;
                zt6.v(null, null, 2131743809, new Object[]{yv1Var.getMessagesController().E1(gj3.n(message.from_id), false)}, spannableStringBuilder);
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
                        zt6.v(null, null, 2131743806, new Object[]{n.g(), dc.R0(f)}, spannableStringBuilder);
                    } else {
                        zt6.v(null, null, 2131743805, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    zt6.v(null, null, 2131743807, new Object[]{n.g(), me7.B0(message.suggested_post.schedule_date), dc.R0(f)}, spannableStringBuilder);
                } else {
                    zt6.v(null, null, 2131743804, new Object[]{n.g(), me7.B0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) yv1Var).currentAccount;
                zt6.v(null, null, 2131743808, new Object[]{Long.valueOf(mk7.w1(i4).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                o41[] o41VarArr = new o41[1];
                n1 n1Var = new n1(o41VarArr, (byte) 13);
                ze[] zeVarArr = new ze[1];
                String M03 = fj6.M0(2131743789, null);
                if (message.suggested_post.schedule_date == 0) {
                    i5 = 2131747786;
                } else {
                    i5 = 2131743788;
                }
                ze s0 = qk.s0(yv1Var, M03, spannableStringBuilder, fj6.M0(i5, null), false, new yh7(kv1Var, message, zeVarArr, dc7Var, n1Var, (byte) 19));
                zeVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z8 && n.a == vk.a) {
                    h31 a = i31.a(yv1Var.getParentActivity());
                    uleVar = ((e) yv1Var).resourceProvider;
                    o41 G = new v41(a, uleVar).G(2131624084, 10, fj6.M0(2131743803, null));
                    G.j = 60000;
                    G.k(true);
                    o41VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                wv1 wv1Var = (wv1) this.c;
                wv1Var.t((y24) this.d, (m4d) this.e, this.b);
                wv1Var.p(wv1Var.h);
                qu1 qu1Var = wv1Var.B.q1;
                if (qu1Var != null && (rwaVar = qu1Var.P) != null) {
                    rwaVar.invalidate();
                    return;
                }
                return;
            case 8:
                b52 b52Var = (b52) this.c;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                b52Var.getClass();
                String lowerCase = ((String) this.d).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    nm.h3(new bz1(b52Var, new ArrayList(), (byte) 16));
                    return;
                }
                String S0 = fj6.D0().S0(lowerCase, true, false);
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
                        v42 v42Var = (v42) arrayList3.get(i14);
                        File file = v42Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i15 = 0;
                            while (true) {
                                if (i15 < i13) {
                                    String str3 = strArr[i15];
                                    String str4 = v42Var.b;
                                    if (str4 != null) {
                                        z = str4.toLowerCase().contains(str3);
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        arrayList4.add(v42Var);
                                    } else {
                                        i15++;
                                    }
                                }
                            }
                        }
                    }
                }
                nm.h3(new bz1(b52Var, arrayList4, (byte) 16));
                return;
            case 9:
                ob2 ob2Var = (ob2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (tL_error == null) {
                    o2c o2cVar = (o2c) tLObject;
                    ob2Var.p0 = o2cVar;
                    dxb dxbVar = ob2Var.c0;
                    if (dxbVar != null) {
                        dxbVar.exported_invite = o2cVar;
                    }
                    if (z10) {
                        if (ob2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ob2Var.getParentActivity());
                            alertDialog$Builder2.a.X = fj6.M0(2131745553, null);
                            alertDialog$Builder2.a.V = fj6.M0(2131745551, null);
                            alertDialog$Builder2.g(fj6.M0(2131747363, null), null);
                            ob2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                jc6 jc6Var = ob2Var.K;
                if (jc6Var != null) {
                    o2c o2cVar2 = ob2Var.p0;
                    if (o2cVar2 != null) {
                        str = o2cVar2.link;
                    }
                    jc6Var.setLink(str);
                    ob2Var.K.c(ob2Var.p0, ob2Var.d0);
                    return;
                }
                return;
            case 10:
                lb2 lb2Var = (lb2) this.d;
                bxb bxbVar3 = (bxb) this.c;
                boolean z11 = this.b;
                bxbVar3.join_to_send = z11;
                mk7 messagesController = ((ec2) ((n82) lb2Var.H).e).getMessagesController();
                long j = bxbVar3.id;
                lh7 lh7Var = new lh7(lb2Var, z11, bxbVar3, (byte) 15);
                ac2 ac2Var = new ac2(lb2Var, (k36) this.e, (byte) 1);
                messagesController.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.channel = messagesController.j1(j);
                tLMethod.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tLMethod, new oe5(messagesController, lh7Var, ac2Var, (byte) 25), 64);
                return;
            case 11:
                lb2 lb2Var2 = (lb2) this.d;
                bxb bxbVar4 = (bxb) this.c;
                boolean z12 = this.b;
                bxbVar4.join_request = z12;
                ((ec2) ((n82) lb2Var2.H).e).getMessagesController().v5(bxbVar4.id, 0L, z12, false, false, new cc2(lb2Var2, (byte) 0), new ac2(lb2Var2, (j36) this.e, (byte) 2));
                return;
            case 12:
                oe2 oe2Var = (oe2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                bbe bbeVar = (bbe) this.e;
                oe2Var.u = false;
                if (z13) {
                    oe2Var.v = false;
                }
                if (tLObject2 != null) {
                    mjd mjdVar = (mjd) tLObject2;
                    mk7.w1(oe2Var.C.a).o4(mjdVar.users, false);
                    mk7.w1(oe2Var.C.a).h4(mjdVar.chats, false);
                    oe2Var.n(mjdVar.participants, z13, bbeVar.offset, mjdVar.next_offset, mjdVar.version, mjdVar.count);
                    return;
                }
                return;
            case 13:
                tg2 tg2Var = (tg2) this.c;
                boolean z14 = this.b;
                tg2Var.b = new ArrayList((ArrayList) this.d);
                ((ResultCallback) this.e).onComplete(tg2Var.d((z14 ? 1 : 0) | 2));
                return;
            case 14:
                jx2 jx2Var = (jx2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                boolean z15 = this.b;
                String str5 = (String) this.e;
                int size2 = arrayList5.size();
                boolean z16 = false;
                int i16 = 0;
                while (i16 < size2) {
                    Object obj3 = arrayList5.get(i16);
                    i16++;
                    k2d k2dVar = (k2d) obj3;
                    zzb zzbVar = (zzb) jx2Var.j0.get(Long.valueOf(k2dVar.id));
                    if (zzbVar != null) {
                        jx2Var.i0.remove(zzbVar);
                        jx2Var.j0.remove(Long.valueOf(k2dVar.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    jx2Var.d(false);
                }
                ex7 notificationCenter = jx2Var.getNotificationCenter();
                int i17 = mk7.A5;
                notificationCenter.k(2, 1);
                jx2Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    ex7.e().k(302, 1, fj6.a0("DeletedFromYourContacts", null, 2131751389, str5));
                    return;
                }
                return;
            case 15:
                yo3 yo3Var = (yo3) this.c;
                boolean z17 = this.b;
                kd5 kd5Var = (kd5) this.d;
                vo3 vo3Var = (vo3) this.e;
                if (!z17) {
                    yo3Var.c = vo3Var;
                    kd5Var.setRightText(yo3Var.H(vo3Var));
                    kd5Var.setRightTextMargin(6);
                    yo3Var.M.clear();
                    yo3Var.d = true;
                    yo3Var.f();
                    yo3Var.P();
                    return;
                }
                return;
            case 16:
                d04 d04Var = (d04) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                f04 f04Var = d04Var.s;
                if (d04Var.r) {
                    if (tLObject3 instanceof edd) {
                        edd eddVar = (edd) tLObject3;
                        w04 w04Var = f04Var.r;
                        ArrayList arrayList6 = f04Var.n;
                        int i18 = w04.B1;
                        cn7.c0(w04Var.a).B1(str6, eddVar);
                        d04Var.h = eddVar.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(eddVar.results);
                        d04Var.f();
                    }
                    f04Var.d.c(false);
                    d04Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                fa4 fa4Var = (fa4) this.d;
                mq8 mq8Var = (mq8) this.e;
                k17 e = k17.e((Context) this.c);
                if (e == null) {
                    tgg.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    jc3 jc3Var = fa4Var.s;
                    jc3Var.getClass();
                    jc3Var.f.a(e);
                }
                LogSessionId g = e.g();
                synchronized (mq8Var) {
                    lq8 lq8Var = mq8Var.b;
                    lq8Var.getClass();
                    lq8Var.a(g);
                }
                return;
            case 18:
                boolean z20 = this.b;
                ule uleVar3 = (ule) this.e;
                nm.g((String) this.c);
                uy0 uy0Var = ((dz0) this.d).c;
                if (z20) {
                    new v41(uy0Var, uleVar3).i(fj6.M0(2131746827, null)).j();
                    return;
                } else {
                    new v41(uy0Var, uleVar3).k(false).j();
                    return;
                }
            case 19:
                og5 og5Var = (og5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                dxb dxbVar2 = (dxb) this.e;
                boolean z21 = this.b;
                if (tLObject4 instanceof o2c) {
                    o2c o2cVar3 = (o2c) tLObject4;
                    if (dxbVar2 != null) {
                        dxbVar2.exported_invite = o2cVar3;
                        return;
                    } else {
                        og5Var.k1(null, o2cVar3.link, true, z21);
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
                tj5 tj5Var = (tj5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (tL_error2 == null) {
                    tj5Var.f = (o2c) tLObject5;
                    if (z23) {
                        if (tj5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(tj5Var.getParentActivity());
                            alertDialog$Builder3.a.X = fj6.M0(2131745553, null);
                            alertDialog$Builder3.a.V = fj6.M0(2131745551, null);
                            alertDialog$Builder3.g(fj6.M0(2131747363, null), null);
                            tj5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                tj5Var.e = false;
                tj5Var.a.f();
                return;
            case 22:
                h36 h36Var = (h36) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z24 = this.b;
                s3e s3eVar = (s3e) this.e;
                e eVar = h36Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                            h36Var.setOnDismissListener(new d36(h36Var, z24, (byte) 0));
                        } else {
                            qk.c0(h36Var.a, tL_error3, eVar, s3eVar, new Object[0]);
                        }
                    }
                    h36Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                xj7 xj7Var = (xj7) this.d;
                j5 j5Var = (j5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = xj7Var.b;
                tL_document.id = xj7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = xj7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(j5Var.a).getCurrentDatacenterId();
                pg4.I(j5Var.a);
                File M = pg4.M(tL_document, null, true, true);
                if (M.exists()) {
                    if (!z25) {
                        nm.h3(new dn6(mediaController, M, (byte) 16));
                        return;
                    }
                    return;
                }
                nm.h3(new dn6(j5Var, tL_document, (byte) 17));
                return;
            case 24:
                zz6 zz6Var = (zz6) this.c;
                boolean z26 = this.b;
                zz6Var.getMessagesController().o4((ArrayList) this.d, z26);
                zz6Var.getMessagesController().h4((ArrayList) this.e, z26);
                return;
            case 25:
                zz6 zz6Var2 = (zz6) this.c;
                boolean z27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                sp6 sp6Var = (sp6) this.e;
                try {
                    zz6Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = zz6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            ug4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = zz6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = zz6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i19 = 0;
                    while (i19 < arrayList7.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i19);
                        SparseArray sparseArray = (SparseArray) sp6Var.f(dc7.E0(message2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(message2.id)) != null) {
                            dc7.G5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i20 = i9;
                            while (i20 < arrayList2.size()) {
                                dc7 dc7Var2 = (dc7) arrayList2.get(i20);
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
                                        sQLitePreparedStatement2.bindInteger(3, dc7Var2.j1());
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, dc7.E0(dc7Var2.k));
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
                    zz6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z2 = true;
                }
                break;
            case 26:
                zz6 zz6Var3 = (zz6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof a2c) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        zz6Var3.P1 = (a2c) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        zz6Var3.Q1 = (a2c) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                zz6 zz6Var4 = (zz6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    zz6Var4.v1(str7, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    zz6Var4.v1(str7, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                mk7 mk7Var = (mk7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                awd awdVar = (awd) this.e;
                LongSparseIntArray longSparseIntArray = mk7Var.C0;
                if (tLObject8 != null) {
                    w9d w9dVar = (w9d) tLObject8;
                    mk7Var.o4(w9dVar.users, false);
                    mk7Var.h4(w9dVar.chats, false);
                    mk7Var.getMessagesStorage().s1(w9dVar.users, w9dVar.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    mk7Var.D0 = Math.max(w9dVar.count, w9dVar.blocked.size());
                    if (w9dVar.blocked.size() < awdVar.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    mk7Var.E0 = z3;
                    int size3 = w9dVar.blocked.size();
                    for (int i21 = 0; i21 < size3; i21++) {
                        longSparseIntArray.put(dc7.G1(w9dVar.blocked.get(i21).peer_id), 1);
                    }
                    mk7Var.B0 = false;
                    mk7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                mk7 mk7Var2 = (mk7) this.c;
                boolean z31 = this.b;
                y1d y1dVar = (y1d) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                if (z31) {
                    mk7Var2.getNotificationCenter().k(2, 64);
                }
                mk7Var2.E5(0, -y1dVar.chat_id, arrayList8);
                mk7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public di(lb2 lb2Var, bxb bxbVar, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = lb2Var;
        this.c = bxbVar;
        this.b = z;
        this.e = runnable;
    }

    public di(v41 v41Var, boolean z, bxb bxbVar, ule uleVar) {
        this.a = (byte) 1;
        this.d = v41Var;
        this.b = z;
        this.c = bxbVar;
        this.e = uleVar;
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

    public di(String str, int i, dz0 dz0Var, ule uleVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = dz0Var;
        this.e = uleVar;
    }

    public di(boolean z, bxb bxbVar, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = bxbVar;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
