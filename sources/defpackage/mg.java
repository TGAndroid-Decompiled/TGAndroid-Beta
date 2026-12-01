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
public final class mg implements ihc {
    public final byte a = 0;
    public final Object b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public mg(int i, long j, d73 d73Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = d73Var;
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
                d73 d73Var = (d73) obj3;
                Integer num = (Integer) obj;
                String str = (String) obj2;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = fg7.s1(i5).j1(j);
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
                new p31(a21.a(context), d73Var).E(d73Var).j();
                return;
            case 1:
                Context context2 = (Context) obj4;
                vsb vsbVar = (vsb) obj5;
                sz4 sz4Var = (sz4) obj3;
                yx4 yx4Var = (yx4) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (yx4Var != null) {
                    int i6 = this.c;
                    yfc.h(i6);
                    long n = bh3.n(yx4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        hz hzVar = new hz(context2, i6, yx4Var, j2, sz4Var);
                        if (i2 >= 0) {
                            M0 = fg7.s1(i6).X1(Long.valueOf(n));
                        } else {
                            M0 = fg7.s1(i6).M0(Long.valueOf(-n));
                        }
                        if (i >= 0) {
                            M02 = fg7.s1(i6).X1(Long.valueOf(j2));
                        } else {
                            M02 = fg7.s1(i6).M0(Long.valueOf(-j2));
                        }
                        LinearLayout i7 = jm9.i(context2, 1);
                        i7.addView(new sza(context2, M0, M02), rxe.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        kr7.i(textView);
                        textView.setText(ue6.M0(2131750258, null));
                        int i8 = zsb.j5;
                        nf4.x(textView, i8, vsbVar, 1, 20.0f);
                        if (ue6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        textView.setGravity(i3);
                        if (ue6.a0) {
                            i4 = 5;
                        } else {
                            i4 = 3;
                        }
                        i7.addView(textView, rxe.d(-2, -2.0f, i4 | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        xtb.X(textView2, i8, vsbVar);
                        textView2.setTextSize(1, 16.0f);
                        jm9.q(null, null, 2131750257, new Object[]{bh3.s(n), bh3.s(j2)}, textView2);
                        i7.addView(textView2, rxe.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, context2);
                        alertDialog$Builder.n(i7);
                        alertDialog$Builder.j(ue6.M0(2131751728, null), new m0(hzVar, (byte) 23));
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        alertDialog$Builder.a.show();
                        return;
                    } else if (yx4Var.e.bid_date > 0 && !yx4Var.f()) {
                        fz fzVar = new fz(context2, vsbVar, null, yx4Var);
                        fzVar.e2 = sz4Var;
                        fzVar.show();
                        return;
                    } else {
                        new qz(context2, vsbVar, j2, yx4Var.d, sz4Var).show();
                        return;
                    }
                }
                return;
            case 2:
                x75 x75Var = (x75) obj5;
                phc phcVar = (phc) obj4;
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
                        x75Var.f.sendRequestTyped(tonconnectclosesession, new hc((byte) 0), new m75(x75Var, phcVar, j3, i9, (byte) 1));
                        return;
                    }
                    x75Var.d(i9, j3, phcVar);
                    return;
                }
                phcVar.a(x75.z(tL_error2, "submitResponse"));
                return;
            default:
                k49 k49Var = (k49) obj5;
                j49 j49Var = (j49) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (k49Var.x == ((int[]) obj4)[0]) {
                    k49Var.x = 0;
                }
                if (j49Var != null && k49.h(i5).get(j) == j49Var) {
                    if (tL_error3 == null) {
                        j49Var.b = SystemClock.elapsedRealtime();
                    } else {
                        k49.h(i5).remove(j);
                    }
                }
                if (tL_error3 != null) {
                    zd4.d("QrShare: setShareTheme " + tL_error3.text);
                    if (!k49Var.F) {
                        u49 u49Var = k49Var.b;
                        u49Var.getClass();
                        u49Var.d1(2131232444, ue6.M0(2131751062, null), null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public mg(x75 x75Var, phc phcVar, JSONObject jSONObject, long j, int i) {
        this.e = x75Var;
        this.b = phcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public mg(k49 k49Var, int[] iArr, j49 j49Var, int i, long j) {
        this.e = k49Var;
        this.b = iArr;
        this.f = j49Var;
        this.c = i;
        this.d = j;
    }

    public mg(Context context, vsb vsbVar, int i, long j, sz4 sz4Var) {
        this.b = context;
        this.e = vsbVar;
        this.c = i;
        this.d = j;
        this.f = sz4Var;
    }
}
