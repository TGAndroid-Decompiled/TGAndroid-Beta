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
public final class hh implements smc {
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
                reportprofilephoto.peer = mj7.s1(i5).j1(j);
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
                ayb aybVar = (ayb) obj5;
                w25 w25Var = (w25) obj3;
                b05 b05Var = (b05) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (b05Var != null) {
                    int i6 = this.c;
                    glc.h(i6);
                    long n = si3.n(b05Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        g00 g00Var = new g00(context2, i6, b05Var, j2, w25Var);
                        if (i2 >= 0) {
                            M0 = mj7.s1(i6).X1(Long.valueOf(n));
                        } else {
                            M0 = mj7.s1(i6).M0(Long.valueOf(-n));
                        }
                        if (i >= 0) {
                            M02 = mj7.s1(i6).X1(Long.valueOf(j2));
                        } else {
                            M02 = mj7.s1(i6).M0(Long.valueOf(-j2));
                        }
                        LinearLayout i7 = qs9.i(context2, 1);
                        i7.addView(new s4b(context2, M0, M02), j3f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        sv7.i(textView);
                        textView.setText(ii6.M0(2131750256, null));
                        int i8 = eyb.d5;
                        zu2.s(textView, i8, aybVar, 1, 20.0f);
                        if (ii6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        textView.setGravity(i3);
                        if (ii6.a0) {
                            i4 = 5;
                        } else {
                            i4 = 3;
                        }
                        i7.addView(textView, j3f.d(-2, -2.0f, i4 | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        gzb.X(textView2, i8, aybVar);
                        textView2.setTextSize(1, 16.0f);
                        qs9.q(null, null, 2131750255, new Object[]{si3.s(n), si3.s(j2)}, textView2);
                        i7.addView(textView2, j3f.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context2);
                        alertDialog$Builder.n(i7);
                        alertDialog$Builder.j(ii6.M0(2131751730, null), new m0(g00Var, (byte) 23));
                        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                        alertDialog$Builder.a.show();
                        return;
                    } else if (b05Var.e.bid_date > 0 && !b05Var.f()) {
                        e00 e00Var = new e00(context2, aybVar, null, b05Var);
                        e00Var.e2 = w25Var;
                        e00Var.show();
                        return;
                    } else {
                        new p00(context2, aybVar, j2, b05Var.d, w25Var).show();
                        return;
                    }
                }
                return;
            case 2:
                fb5 fb5Var = (fb5) obj5;
                zmc zmcVar = (zmc) obj4;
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
                        fb5Var.f.sendRequestTyped(tonconnectclosesession, new tc((byte) 0), new ua5(fb5Var, zmcVar, j3, i9, (byte) 1));
                        return;
                    }
                    fb5Var.d(i9, j3, zmcVar);
                    return;
                }
                zmcVar.a(fb5.z(tL_error2, "submitResponse"));
                return;
            default:
                a99 a99Var = (a99) obj5;
                z89 z89Var = (z89) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (a99Var.x == ((int[]) obj4)[0]) {
                    a99Var.x = 0;
                }
                if (z89Var != null && a99.h(i5).get(j) == z89Var) {
                    if (tL_error3 == null) {
                        z89Var.b = SystemClock.elapsedRealtime();
                    } else {
                        a99.h(i5).remove(j);
                    }
                }
                if (tL_error3 != null) {
                    cg4.d("QrShare: setShareTheme " + tL_error3.text);
                    if (!a99Var.F) {
                        k99 k99Var = a99Var.b;
                        k99Var.getClass();
                        k99Var.d1(2131232446, ii6.M0(2131751064, null), null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public hh(fb5 fb5Var, zmc zmcVar, JSONObject jSONObject, long j, int i) {
        this.e = fb5Var;
        this.b = zmcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public hh(a99 a99Var, int[] iArr, z89 z89Var, int i, long j) {
        this.e = a99Var;
        this.b = iArr;
        this.f = z89Var;
        this.c = i;
        this.d = j;
    }

    public hh(Context context, ayb aybVar, int i, long j, w25 w25Var) {
        this.b = context;
        this.e = aybVar;
        this.c = i;
        this.d = j;
        this.f = w25Var;
    }
}
