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
public final class gi implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public gi(cw6 cw6Var, jxb jxbVar, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = cw6Var;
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
        wue wueVar;
        zpa zpaVar;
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
                iqb iqbVar = (iqb) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z4 && gd2.T(iqbVar)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            if (gd2.V(iqbVar)) {
                                i = 2131752355;
                            } else {
                                i = 2131751453;
                            }
                            textView.setText(rf6.M0(i, null));
                            return;
                        } else if (iqbVar.monoforum) {
                            textView.setText(rf6.M0(2131748631, null));
                            return;
                        } else if (iqbVar.megagroup) {
                            textView.setText(rf6.M0(2131748627, null));
                            return;
                        } else {
                            textView.setText(rf6.M0(2131748640, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                j41 j41Var = (j41) this.d;
                boolean z5 = this.b;
                iqb iqbVar2 = (iqb) this.c;
                wue wueVar2 = (wue) this.e;
                if (z5) {
                    M0 = rf6.M0(2131753436, "BoostingGiveawayCreated");
                } else {
                    M0 = rf6.M0(2131753547, "BoostingAwardsCreated");
                }
                if (z5) {
                    if (gd2.V(iqbVar2)) {
                        i3 = 2131753510;
                    } else {
                        i3 = 2131753509;
                    }
                    M02 = rf6.M0(i3, null);
                } else {
                    if (gd2.V(iqbVar2)) {
                        i2 = 2131753512;
                    } else {
                        i2 = 2131753511;
                    }
                    M02 = rf6.M0(i2, null);
                }
                c41 I = j41Var.I(2131624228, M0, pm.S2(M02, ave.pj, 0, new lo0(iqbVar2), wueVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                j81 j81Var = (j81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z6 = this.b;
                HashMap hashMap = j81Var.c;
                if (hashMap != null && (arrayList = (ArrayList) hashMap.get(pair)) != null) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        ((yjf) obj2).a(obj);
                    }
                    if (z6) {
                        arrayList.clear();
                        j81Var.c.remove(pair);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                zue zueVar = (zue) this.e;
                boolean z7 = this.b;
                yue i11 = zueVar.i(false);
                int i12 = ((yue) this.d).a;
                UndoView undoView = ((wu1) this.c).R3;
                if (undoView != null) {
                    view = undoView.getUndoButton();
                }
                ave.K1(zueVar, false, i12, view);
                if (z7) {
                    ave.i0(zueVar, i11, true);
                    return;
                }
                return;
            case 5:
                ((wu1) this.c).f9((z77) this.e, (String) this.d, this.b);
                return;
            case 6:
                iu1 iu1Var = (iu1) this.c;
                fac facVar = (fac) this.d;
                boolean z8 = this.b;
                z77 z77Var = (z77) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                wu1 wu1Var = iu1Var.a;
                zo6.v(null, null, 2131743807, new Object[]{wu1Var.getMessagesController().E1(nth.n(facVar.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                wk n = wk.n(facVar.suggested_post.price);
                if (n.a == xk.b) {
                    f = wu1Var.getMessagesController().r4.g.f();
                } else {
                    f = wu1Var.getMessagesController().r4.d.f();
                }
                if (z8) {
                    n = wk.j((n.b / 1000) * f, n.a);
                }
                if (facVar.suggested_post.schedule_date == 0) {
                    if (z8) {
                        zo6.v(null, null, 2131743804, new Object[]{n.g(), fc.R0(f)}, spannableStringBuilder);
                    } else {
                        zo6.v(null, null, 2131743803, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z8) {
                    zo6.v(null, null, 2131743805, new Object[]{n.g(), ga7.A0(facVar.suggested_post.schedule_date), fc.R0(f)}, spannableStringBuilder);
                } else {
                    zo6.v(null, null, 2131743802, new Object[]{n.g(), ga7.A0(facVar.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i4 = ((e) wu1Var).currentAccount;
                zo6.v(null, null, 2131743806, new Object[]{Long.valueOf(gg7.w1(i4).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                c41[] c41VarArr = new c41[1];
                n1 n1Var = new n1(c41VarArr, (byte) 13);
                bf[] bfVarArr = new bf[1];
                String M03 = rf6.M0(2131743787, null);
                if (facVar.suggested_post.schedule_date == 0) {
                    i5 = 2131747786;
                } else {
                    i5 = 2131743786;
                }
                bf s0 = sk.s0(wu1Var, M03, spannableStringBuilder, rf6.M0(i5, null), false, new vd7(iu1Var, facVar, bfVarArr, z77Var, n1Var, (byte) 19));
                bfVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z8 && n.a == xk.a) {
                    v21 a = w21.a(wu1Var.getParentActivity());
                    wueVar = ((e) wu1Var).resourceProvider;
                    c41 G = new j41(a, wueVar).G(2131624084, 10, rf6.M0(2131743801, null));
                    G.j = 60000;
                    G.k(true);
                    c41VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                uu1 uu1Var = (uu1) this.c;
                uu1Var.t((e14) this.d, (ibd) this.e, this.b);
                uu1Var.p(uu1Var.h);
                st1 st1Var = uu1Var.B.q1;
                if (st1Var != null && (zpaVar = st1Var.P) != null) {
                    zpaVar.invalidate();
                    return;
                }
                return;
            case 8:
                x32 x32Var = (x32) this.c;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                x32Var.getClass();
                String lowerCase = ((String) this.d).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pm.h3(new ay1(x32Var, new ArrayList(), (byte) 16));
                    return;
                }
                String S0 = rf6.D0().S0(lowerCase, true, false);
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
                        r32 r32Var = (r32) arrayList3.get(i14);
                        File file = r32Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i15 = 0;
                            while (true) {
                                if (i15 < i13) {
                                    String str3 = strArr[i15];
                                    String str4 = r32Var.b;
                                    if (str4 != null) {
                                        z = str4.toLowerCase().contains(str3);
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        arrayList4.add(r32Var);
                                    } else {
                                        i15++;
                                    }
                                }
                            }
                        }
                    }
                }
                pm.h3(new ay1(x32Var, arrayList4, (byte) 16));
                return;
            case 9:
                ga2 ga2Var = (ga2) this.c;
                jxb jxbVar = (jxb) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z10 = this.b;
                if (jxbVar == null) {
                    kxb kxbVar = (kxb) tLObject;
                    ga2Var.p0 = kxbVar;
                    lqb lqbVar = ga2Var.c0;
                    if (lqbVar != null) {
                        lqbVar.exported_invite = kxbVar;
                    }
                    if (z10) {
                        if (ga2Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ga2Var.getParentActivity());
                            alertDialog$Builder2.a.X = rf6.M0(2131745553, null);
                            alertDialog$Builder2.a.V = rf6.M0(2131745551, null);
                            alertDialog$Builder2.g(rf6.M0(2131747363, null), null);
                            ga2Var.showDialog(alertDialog$Builder2.a);
                        } else {
                            return;
                        }
                    }
                }
                w86 w86Var = ga2Var.K;
                if (w86Var != null) {
                    kxb kxbVar2 = ga2Var.p0;
                    if (kxbVar2 != null) {
                        str = kxbVar2.link;
                    }
                    w86Var.setLink(str);
                    ga2Var.K.c(ga2Var.p0, ga2Var.d0);
                    return;
                }
                return;
            case 10:
                ea2 ea2Var = (ea2) this.d;
                iqb iqbVar3 = (iqb) this.c;
                boolean z11 = this.b;
                iqbVar3.join_to_send = z11;
                gg7 messagesController = ((wa2) ((st) ea2Var.H).e).getMessagesController();
                long j = iqbVar3.id;
                kd7 kd7Var = new kd7(ea2Var, z11, iqbVar3, (byte) 15);
                sa2 sa2Var = new sa2(ea2Var, (zz5) this.e, (byte) 1);
                messagesController.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.channel = messagesController.j1(j);
                tLMethod.enabled = z11;
                messagesController.getConnectionsManager().sendRequest(tLMethod, new ub5(messagesController, kd7Var, sa2Var, (byte) 25), 64);
                return;
            case 11:
                ea2 ea2Var2 = (ea2) this.d;
                iqb iqbVar4 = (iqb) this.c;
                boolean z12 = this.b;
                iqbVar4.join_request = z12;
                ((wa2) ((st) ea2Var2.H).e).getMessagesController().v5(iqbVar4.id, 0L, z12, false, false, new ua2(ea2Var2, (byte) 0), new sa2(ea2Var2, (yz5) this.e, (byte) 2));
                return;
            case 12:
                ed2 ed2Var = (ed2) this.c;
                boolean z13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                cke ckeVar = (cke) this.e;
                ed2Var.u = false;
                if (z13) {
                    ed2Var.v = false;
                }
                if (tLObject2 != null) {
                    gsd gsdVar = (gsd) tLObject2;
                    gg7.w1(ed2Var.C.a).o4(gsdVar.users, false);
                    gg7.w1(ed2Var.C.a).h4(gsdVar.chats, false);
                    ed2Var.n(gsdVar.participants, z13, ckeVar.offset, gsdVar.next_offset, gsdVar.version, gsdVar.count);
                    return;
                }
                return;
            case 13:
                gf2 gf2Var = (gf2) this.c;
                boolean z14 = this.b;
                gf2Var.b = new ArrayList((ArrayList) this.d);
                ((ResultCallback) this.e).onComplete(gf2Var.d((z14 ? 1 : 0) | 2));
                return;
            case 14:
                uv2 uv2Var = (uv2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                boolean z15 = this.b;
                String str5 = (String) this.e;
                int size2 = arrayList5.size();
                boolean z16 = false;
                int i16 = 0;
                while (i16 < size2) {
                    Object obj3 = arrayList5.get(i16);
                    i16++;
                    s8d s8dVar = (s8d) obj3;
                    jub jubVar = (jub) uv2Var.j0.get(Long.valueOf(s8dVar.id));
                    if (jubVar != null) {
                        uv2Var.i0.remove(jubVar);
                        uv2Var.j0.remove(Long.valueOf(s8dVar.id));
                        z16 = true;
                    }
                }
                if (z16) {
                    uv2Var.d(false);
                }
                ws7 notificationCenter = uv2Var.getNotificationCenter();
                int i17 = gg7.A5;
                notificationCenter.k(2, 1);
                uv2Var.getNotificationCenter().k(25, new Object[0]);
                if (z15) {
                    ws7.e().k(302, 1, rf6.a0("DeletedFromYourContacts", null, 2131751389, str5));
                    return;
                }
                return;
            case 15:
                in3 in3Var = (in3) this.c;
                boolean z17 = this.b;
                qa5 qa5Var = (qa5) this.d;
                fn3 fn3Var = (fn3) this.e;
                if (!z17) {
                    in3Var.c = fn3Var;
                    qa5Var.setRightText(in3Var.H(fn3Var));
                    qa5Var.setRightTextMargin(6);
                    in3Var.M.clear();
                    in3Var.d = true;
                    in3Var.f();
                    in3Var.P();
                    return;
                }
                return;
            case 16:
                my3 my3Var = (my3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z18 = this.b;
                oy3 oy3Var = my3Var.s;
                if (my3Var.r) {
                    if (tLObject3 instanceof kld) {
                        kld kldVar = (kld) tLObject3;
                        fz3 fz3Var = oy3Var.r;
                        ArrayList arrayList6 = oy3Var.n;
                        int i18 = fz3.B1;
                        wi7.c0(fz3Var.a).B1(str6, kldVar);
                        my3Var.h = kldVar.next_offset;
                        if (z18) {
                            arrayList6.clear();
                        }
                        arrayList6.size();
                        arrayList6.addAll(kldVar.results);
                        my3Var.f();
                    }
                    oy3Var.d.c(false);
                    my3Var.r = false;
                    return;
                }
                return;
            case 17:
                boolean z19 = this.b;
                e84 e84Var = (e84) this.d;
                sl8 sl8Var = (sl8) this.e;
                nx6 e = nx6.e((Context) this.c);
                if (e == null) {
                    log.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z19) {
                    ua3 ua3Var = e84Var.s;
                    ua3Var.getClass();
                    ua3Var.f.a(e);
                }
                LogSessionId g = e.g();
                synchronized (sl8Var) {
                    rl8 rl8Var = sl8Var.b;
                    rl8Var.getClass();
                    rl8Var.a(g);
                }
                return;
            case 18:
                boolean z20 = this.b;
                wue wueVar3 = (wue) this.e;
                pm.g((String) this.c);
                jy0 jy0Var = ((sy0) this.d).c;
                if (z20) {
                    new j41(jy0Var, wueVar3).i(rf6.M0(2131746827, null)).j();
                    return;
                } else {
                    new j41(jy0Var, wueVar3).k(false).j();
                    return;
                }
            case 19:
                rd5 rd5Var = (rd5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                lqb lqbVar2 = (lqb) this.e;
                boolean z21 = this.b;
                if (tLObject4 instanceof kxb) {
                    kxb kxbVar3 = (kxb) tLObject4;
                    if (lqbVar2 != null) {
                        lqbVar2.exported_invite = kxbVar3;
                        return;
                    } else {
                        rd5Var.k1(null, kxbVar3.link, true, z21);
                        return;
                    }
                }
                return;
            case 20:
                sy0 sy0Var = (sy0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z22 = this.b;
                bf bfVar = (bf) this.e;
                if (sy0Var != null && !sy0Var.L) {
                    sy0Var.r0(true);
                    editTextBoldCursor.requestFocus();
                    if (z22) {
                        pm.h3(new k(editTextBoldCursor, (byte) 3));
                        return;
                    }
                    return;
                } else if (bfVar != null && bfVar.isShowing()) {
                    bfVar.l(true);
                    editTextBoldCursor.requestFocus();
                    if (z22) {
                        pm.h3(new k(editTextBoldCursor, (byte) 4));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 21:
                ug5 ug5Var = (ug5) this.c;
                jxb jxbVar2 = (jxb) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                if (jxbVar2 == null) {
                    ug5Var.f = (kxb) tLObject5;
                    if (z23) {
                        if (ug5Var.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ug5Var.getParentActivity());
                            alertDialog$Builder3.a.X = rf6.M0(2131745553, null);
                            alertDialog$Builder3.a.V = rf6.M0(2131745551, null);
                            alertDialog$Builder3.g(rf6.M0(2131747363, null), null);
                            ug5Var.showDialog(alertDialog$Builder3.a);
                        } else {
                            return;
                        }
                    }
                }
                ug5Var.e = false;
                ug5Var.a.f();
                return;
            case 22:
                wz5 wz5Var = (wz5) this.c;
                jxb jxbVar3 = (jxb) this.d;
                boolean z24 = this.b;
                tce tceVar = (tce) this.e;
                e eVar = wz5Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (jxbVar3 != null) {
                        if ("INVITE_REQUEST_SENT".equals(jxbVar3.text)) {
                            wz5Var.setOnDismissListener(new rz5(wz5Var, z24, (byte) 1));
                        } else {
                            sk.c0(wz5Var.a, jxbVar3, eVar, tceVar, new Object[0]);
                        }
                    }
                    wz5Var.dismiss();
                    return;
                }
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                rf7 rf7Var = (rf7) this.d;
                l5 l5Var = (l5) this.e;
                boolean z25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = rf7Var.b;
                tL_document.id = rf7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = rf7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(l5Var.a).getCurrentDatacenterId();
                le4.I(l5Var.a);
                File M = le4.M(tL_document, null, true, true);
                if (M.exists()) {
                    if (!z25) {
                        pm.h3(new mj6(mediaController, M, (byte) 16));
                        return;
                    }
                    return;
                }
                pm.h3(new mj6(l5Var, tL_document, (byte) 17));
                return;
            case 24:
                cw6 cw6Var = (cw6) this.c;
                boolean z26 = this.b;
                cw6Var.getMessagesController().o4((ArrayList) this.d, z26);
                cw6Var.getMessagesController().h4((ArrayList) this.e, z26);
                return;
            case 25:
                cw6 cw6Var2 = (cw6) this.c;
                boolean z27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                bm6 bm6Var = (bm6) this.e;
                try {
                    cw6Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = cw6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            qe4.g(e, z2);
                            return;
                        }
                    } else {
                        executeFast = cw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement4 = cw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i19 = 0;
                    while (i19 < arrayList7.size()) {
                        fac facVar2 = (fac) arrayList7.get(i19);
                        SparseArray sparseArray = (SparseArray) bm6Var.f(z77.E0(facVar2));
                        if (sparseArray != null && (arrayList2 = (ArrayList) sparseArray.get(facVar2.id)) != null) {
                            z77.G5(facVar2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(facVar2.getObjectSize());
                            facVar2.serializeToStream(nativeByteBuffer);
                            int i20 = i9;
                            while (i20 < arrayList2.size()) {
                                z77 z77Var2 = (z77) arrayList2.get(i20);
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
                                        sQLitePreparedStatement2.bindInteger(i7, facVar2.id);
                                        sQLitePreparedStatement2.bindInteger(3, z77Var2.j1());
                                        sQLitePreparedStatement3 = sQLitePreparedStatement4;
                                        sQLitePreparedStatement2.bindLong(4, z77.E0(z77Var2.k));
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
                    cw6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z2 = true;
                }
                break;
            case 26:
                cw6 cw6Var3 = (cw6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof pwb) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        cw6Var3.P1 = (pwb) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        cw6Var3.Q1 = (pwb) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                cw6 cw6Var4 = (cw6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str7 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof dpd) {
                    cw6Var4.v1(str7, z29, (dpd) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    cw6Var4.v1(str7, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                gg7 gg7Var = (gg7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                c5e c5eVar = (c5e) this.e;
                LongSparseIntArray longSparseIntArray = gg7Var.C0;
                if (tLObject8 != null) {
                    yhd yhdVar = (yhd) tLObject8;
                    gg7Var.o4(yhdVar.users, false);
                    gg7Var.h4(yhdVar.chats, false);
                    gg7Var.getMessagesStorage().s1(yhdVar.users, yhdVar.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    gg7Var.D0 = Math.max(yhdVar.count, yhdVar.blocked.size());
                    if (yhdVar.blocked.size() < c5eVar.limit) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    gg7Var.E0 = z3;
                    int size3 = yhdVar.blocked.size();
                    for (int i21 = 0; i21 < size3; i21++) {
                        longSparseIntArray.put(z77.G1(yhdVar.blocked.get(i21).peer_id), 1);
                    }
                    gg7Var.B0 = false;
                    gg7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                gg7 gg7Var2 = (gg7) this.c;
                boolean z31 = this.b;
                g8d g8dVar = (g8d) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                if (z31) {
                    gg7Var2.getNotificationCenter().k(2, 64);
                }
                gg7Var2.E5(0, -g8dVar.chat_id, arrayList8);
                gg7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public gi(ea2 ea2Var, iqb iqbVar, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = ea2Var;
        this.c = iqbVar;
        this.b = z;
        this.e = runnable;
    }

    public gi(j41 j41Var, boolean z, iqb iqbVar, wue wueVar) {
        this.a = (byte) 1;
        this.d = j41Var;
        this.b = z;
        this.c = iqbVar;
        this.e = wueVar;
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

    public gi(String str, int i, sy0 sy0Var, wue wueVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = sy0Var;
        this.e = wueVar;
    }

    public gi(boolean z, iqb iqbVar, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = iqbVar;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
