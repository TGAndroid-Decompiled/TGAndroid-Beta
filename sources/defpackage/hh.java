package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hh implements jmc {
    public final byte a = 0;
    public final Object b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public hh(int i, long j, s83 s83Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = s83Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        int i2;
        TLObject M0;
        TLObject M02;
        int i3;
        int i4;
        byte b = this.a;
        long j = this.d;
        int i5 = this.c;
        Object obj3 = this.f;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                TLRPC.Photo photo = (TLRPC.Photo) obj5;
                Context context = (Context) obj4;
                s83 s83Var = (s83) obj3;
                Integer num = (Integer) obj;
                String str = (String) obj2;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = ij7.s1(i5).j1(j);
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.file_reference = photo.file_reference;
                tL_inputPhoto.access_hash = photo.access_hash;
                reportprofilephoto.photo_id = tL_inputPhoto;
                reportprofilephoto.message = "";
                if (num.intValue() == 0) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonSpam();
                } else if (num.intValue() == 1) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonViolence();
                } else if (num.intValue() == 2) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonChildAbuse();
                } else if (num.intValue() == 5) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonPornography();
                } else if (num.intValue() == 3) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonIllegalDrugs();
                } else if (num.intValue() == 4) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonPersonalDetails();
                }
                ConnectionsManager.getInstance(i5).sendRequest(reportprofilephoto, null);
                new m41(x21.a(context), s83Var).E(s83Var).j();
                return;
            case 1:
                Context context2 = (Context) obj4;
                rxb rxbVar = (rxb) obj5;
                t25 t25Var = (t25) obj3;
                yz4 yz4Var = (yz4) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (yz4Var != null) {
                    int i6 = this.c;
                    wkc.h(i6);
                    long n = ri3.n(yz4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        g00 g00Var = new g00(context2, i6, yz4Var, j2, t25Var);
                        if (i2 >= 0) {
                            M0 = ij7.s1(i6).X1(Long.valueOf(n));
                        } else {
                            M0 = ij7.s1(i6).M0(Long.valueOf(-n));
                        }
                        if (i >= 0) {
                            M02 = ij7.s1(i6).X1(Long.valueOf(j2));
                        } else {
                            M02 = ij7.s1(i6).M0(Long.valueOf(-j2));
                        }
                        LinearLayout i7 = ms9.i(context2, 1);
                        i7.addView(new o4b(context2, M0, M02), x2f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        ov7.i(textView);
                        textView.setText(fi6.M0(2131750256, null));
                        int i8 = vxb.d5;
                        zu2.s(textView, i8, rxbVar, 1, 20.0f);
                        if (fi6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        textView.setGravity(i3);
                        if (fi6.a0) {
                            i4 = 5;
                        } else {
                            i4 = 3;
                        }
                        i7.addView(textView, x2f.d(-2, -2.0f, i4 | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        xyb.X(textView2, i8, rxbVar);
                        textView2.setTextSize(1, 16.0f);
                        ms9.q(null, null, 2131750255, new Object[]{ri3.s(n), ri3.s(j2)}, textView2);
                        i7.addView(textView2, x2f.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context2);
                        alertDialog$Builder.n(i7);
                        alertDialog$Builder.j(fi6.M0(2131751730, null), new m0(g00Var, (byte) 23));
                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                        alertDialog$Builder.a.show();
                        return;
                    } else if (yz4Var.e.bid_date > 0 && !yz4Var.f()) {
                        e00 e00Var = new e00(context2, rxbVar, null, yz4Var);
                        e00Var.e2 = t25Var;
                        e00Var.show();
                        return;
                    } else {
                        new p00(context2, rxbVar, j2, yz4Var.d, t25Var).show();
                        return;
                    }
                }
                return;
            case 2:
                cb5 cb5Var = (cb5) obj5;
                qmc qmcVar = (qmc) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null && (bool instanceof TLRPC.TL_boolTrue)) {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j3 = this.d;
                    int i9 = this.c;
                    if (optBoolean) {
                        TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                        tonconnectclosesession.session_id = j3;
                        cb5Var.f.sendRequestTyped(tonconnectclosesession, new tc((byte) 0), new ra5(cb5Var, qmcVar, j3, i9, (byte) 1));
                        return;
                    }
                    cb5Var.d(i9, j3, qmcVar);
                    return;
                }
                qmcVar.a(cb5.z(tL_error2, "submitResponse"));
                return;
            default:
                w89 w89Var = (w89) obj5;
                v89 v89Var = (v89) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (w89Var.x == ((int[]) obj4)[0]) {
                    w89Var.x = 0;
                }
                if (v89Var != null && w89.h(i5).get(j) == v89Var) {
                    if (tL_error3 == null) {
                        v89Var.b = SystemClock.elapsedRealtime();
                    } else {
                        w89.h(i5).remove(j);
                    }
                }
                if (tL_error3 != null) {
                    zf4.d("QrShare: setShareTheme " + tL_error3.text);
                    if (!w89Var.F) {
                        g99 g99Var = w89Var.b;
                        g99Var.getClass();
                        g99Var.d1(2131232446, fi6.M0(2131751064, null), null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public hh(cb5 cb5Var, qmc qmcVar, JSONObject jSONObject, long j, int i) {
        this.e = cb5Var;
        this.b = qmcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public hh(w89 w89Var, int[] iArr, v89 v89Var, int i, long j) {
        this.e = w89Var;
        this.b = iArr;
        this.f = v89Var;
        this.c = i;
        this.d = j;
    }

    public hh(Context context, rxb rxbVar, int i, long j, t25 t25Var) {
        this.b = context;
        this.e = rxbVar;
        this.c = i;
        this.d = j;
        this.f = t25Var;
    }
}
