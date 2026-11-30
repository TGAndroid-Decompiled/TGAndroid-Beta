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
public final class ng implements ggc {
    public final byte a = 0;
    public final Object b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public ng(int i, long j, j63 j63Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = j63Var;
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
                j63 j63Var = (j63) obj3;
                Integer num = (Integer) obj;
                String str = (String) obj2;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = ef7.s1(i5).j1(j);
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
                new e31(p11.a(context), j63Var).E(j63Var).j();
                return;
            case 1:
                Context context2 = (Context) obj4;
                trb trbVar = (trb) obj5;
                wy4 wy4Var = (wy4) obj3;
                cx4 cx4Var = (cx4) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (cx4Var != null) {
                    int i6 = this.c;
                    wec.h(i6);
                    long n = ig3.n(cx4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        vy vyVar = new vy(context2, i6, cx4Var, j2, wy4Var);
                        if (i2 >= 0) {
                            M0 = ef7.s1(i6).X1(Long.valueOf(n));
                        } else {
                            M0 = ef7.s1(i6).M0(Long.valueOf(-n));
                        }
                        if (i >= 0) {
                            M02 = ef7.s1(i6).X1(Long.valueOf(j2));
                        } else {
                            M02 = ef7.s1(i6).M0(Long.valueOf(-j2));
                        }
                        LinearLayout i7 = jl9.i(context2, 1);
                        i7.addView(new rya(context2, M0, M02), rwe.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        lq7.i(textView);
                        textView.setText(xd6.M0(2131750258, null));
                        int i8 = xrb.j5;
                        se4.x(textView, i8, trbVar, 1, 20.0f);
                        if (xd6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        textView.setGravity(i3);
                        if (xd6.a0) {
                            i4 = 5;
                        } else {
                            i4 = 3;
                        }
                        i7.addView(textView, rwe.d(-2, -2.0f, i4 | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        vsb.X(textView2, i8, trbVar);
                        textView2.setTextSize(1, 16.0f);
                        jl9.q(null, null, 2131750257, new Object[]{ig3.s(n), ig3.s(j2)}, textView2);
                        i7.addView(textView2, rwe.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context2);
                        alertDialog$Builder.n(i7);
                        alertDialog$Builder.j(xd6.M0(2131751728, null), new m0(vyVar, (byte) 22));
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                        alertDialog$Builder.a.show();
                        return;
                    } else if (cx4Var.e.bid_date > 0 && !cx4Var.f()) {
                        ty tyVar = new ty(context2, trbVar, null, cx4Var);
                        tyVar.i2 = wy4Var;
                        tyVar.show();
                        return;
                    } else {
                        new ez(context2, trbVar, j2, cx4Var.d, wy4Var).show();
                        return;
                    }
                }
                return;
            case 2:
                a75 a75Var = (a75) obj5;
                ngc ngcVar = (ngc) obj4;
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
                        a75Var.f.sendRequestTyped(tonconnectclosesession, new ic((byte) 0), new p65(a75Var, ngcVar, j3, i9, (byte) 1));
                        return;
                    }
                    a75Var.d(i9, j3, ngcVar);
                    return;
                }
                ngcVar.a(a75.z(tL_error2, "submitResponse"));
                return;
            default:
                l39 l39Var = (l39) obj5;
                k39 k39Var = (k39) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (l39Var.x == ((int[]) obj4)[0]) {
                    l39Var.x = 0;
                }
                if (k39Var != null && l39.h(i5).get(j) == k39Var) {
                    if (tL_error3 == null) {
                        k39Var.b = SystemClock.elapsedRealtime();
                    } else {
                        l39.h(i5).remove(j);
                    }
                }
                if (tL_error3 != null) {
                    ed4.d("QrShare: setShareTheme " + tL_error3.text);
                    if (!l39Var.F) {
                        v39 v39Var = l39Var.b;
                        v39Var.getClass();
                        v39Var.d1(2131232444, xd6.M0(2131751062, null), null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ng(a75 a75Var, ngc ngcVar, JSONObject jSONObject, long j, int i) {
        this.e = a75Var;
        this.b = ngcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public ng(l39 l39Var, int[] iArr, k39 k39Var, int i, long j) {
        this.e = l39Var;
        this.b = iArr;
        this.f = k39Var;
        this.c = i;
        this.d = j;
    }

    public ng(Context context, trb trbVar, int i, long j, wy4 wy4Var) {
        this.b = context;
        this.e = trbVar;
        this.c = i;
        this.d = j;
        this.f = wy4Var;
    }
}
