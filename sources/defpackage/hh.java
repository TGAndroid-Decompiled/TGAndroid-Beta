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
public final class hh implements zkc {
    public final byte a = 0;
    public final Object b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public hh(int i, long j, g83 g83Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = g83Var;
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
                g83 g83Var = (g83) obj3;
                Integer num = (Integer) obj;
                String str = (String) obj2;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = xi7.s1(i5).j1(j);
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
                new m41(x21.a(context), g83Var).E(g83Var).j();
                return;
            case 1:
                Context context2 = (Context) obj4;
                iwb iwbVar = (iwb) obj5;
                g25 g25Var = (g25) obj3;
                mz4 mz4Var = (mz4) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (mz4Var != null) {
                    int i6 = this.c;
                    njc.h(i6);
                    long n = gi3.n(mz4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        g00 g00Var = new g00(context2, i6, mz4Var, j2, g25Var);
                        if (i2 >= 0) {
                            M0 = xi7.s1(i6).X1(Long.valueOf(n));
                        } else {
                            M0 = xi7.s1(i6).M0(Long.valueOf(-n));
                        }
                        if (i >= 0) {
                            M02 = xi7.s1(i6).X1(Long.valueOf(j2));
                        } else {
                            M02 = xi7.s1(i6).M0(Long.valueOf(-j2));
                        }
                        LinearLayout j3 = op9.j(context2, 1);
                        j3.addView(new g3b(context2, M0, M02), k1f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        dv7.i(textView);
                        textView.setText(kh6.M0(2131750259, null));
                        int i7 = nwb.j5;
                        bh4.w(textView, i7, iwbVar, 1, 20.0f);
                        if (kh6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        textView.setGravity(i3);
                        if (kh6.a0) {
                            i4 = 5;
                        } else {
                            i4 = 3;
                        }
                        j3.addView(textView, k1f.d(-2, -2.0f, i4 | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        lxb.X(textView2, i7, iwbVar);
                        textView2.setTextSize(1, 16.0f);
                        op9.r(null, null, 2131750258, new Object[]{gi3.s(n), gi3.s(j2)}, textView2);
                        j3.addView(textView2, k1f.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(kh6.M0(2131751729, null), new m0(g00Var, (byte) 23));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        alertDialog$Builder.a.show();
                        return;
                    } else if (mz4Var.e.bid_date > 0 && !mz4Var.f()) {
                        e00 e00Var = new e00(context2, iwbVar, null, mz4Var);
                        e00Var.e2 = g25Var;
                        e00Var.show();
                        return;
                    } else {
                        new p00(context2, iwbVar, j2, mz4Var.d, g25Var).show();
                        return;
                    }
                }
                return;
            case 2:
                ma5 ma5Var = (ma5) obj5;
                glc glcVar = (glc) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null && (bool instanceof TLRPC.TL_boolTrue)) {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i8 = this.c;
                    if (optBoolean) {
                        TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                        tonconnectclosesession.session_id = j4;
                        ma5Var.f.sendRequestTyped(tonconnectclosesession, new tc((byte) 0), new ba5(ma5Var, glcVar, j4, i8, (byte) 1));
                        return;
                    }
                    ma5Var.d(i8, j4, glcVar);
                    return;
                }
                glcVar.a(ma5.z(tL_error2, "submitResponse"));
                return;
            default:
                e89 e89Var = (e89) obj5;
                d89 d89Var = (d89) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (e89Var.x == ((int[]) obj4)[0]) {
                    e89Var.x = 0;
                }
                if (d89Var != null && e89.h(i5).get(j) == d89Var) {
                    if (tL_error3 == null) {
                        d89Var.b = SystemClock.elapsedRealtime();
                    } else {
                        e89.h(i5).remove(j);
                    }
                }
                if (tL_error3 != null) {
                    mf4.d("QrShare: setShareTheme " + tL_error3.text);
                    if (!e89Var.F) {
                        o89 o89Var = e89Var.b;
                        o89Var.getClass();
                        o89Var.d1(2131232446, kh6.M0(2131751063, null), null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public hh(ma5 ma5Var, glc glcVar, JSONObject jSONObject, long j, int i) {
        this.e = ma5Var;
        this.b = glcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public hh(e89 e89Var, int[] iArr, d89 d89Var, int i, long j) {
        this.e = e89Var;
        this.b = iArr;
        this.f = d89Var;
        this.c = i;
        this.d = j;
    }

    public hh(Context context, iwb iwbVar, int i, long j, g25 g25Var) {
        this.b = context;
        this.e = iwbVar;
        this.c = i;
        this.d = j;
        this.f = g25Var;
    }
}
