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
public final class vg implements yjc {
    public final byte a = 0;
    public final Object b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public vg(int i, long j, w73 w73Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = w73Var;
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
                w73 w73Var = (w73) obj3;
                Integer num = (Integer) obj;
                String str = (String) obj2;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = kh7.s1(i5).j1(j);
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
                new c41(n21.a(context), w73Var).E(w73Var).j();
                return;
            case 1:
                Context context2 = (Context) obj4;
                hvb hvbVar = (hvb) obj5;
                w05 w05Var = (w05) obj3;
                cz4 cz4Var = (cz4) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (cz4Var != null) {
                    int i6 = this.c;
                    nic.h(i6);
                    long n = uh3.n(cz4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        vz vzVar = new vz(context2, i6, cz4Var, j2, w05Var);
                        if (i2 >= 0) {
                            M0 = kh7.s1(i6).X1(Long.valueOf(n));
                        } else {
                            M0 = kh7.s1(i6).M0(Long.valueOf(-n));
                        }
                        if (i >= 0) {
                            M02 = kh7.s1(i6).X1(Long.valueOf(j2));
                        } else {
                            M02 = kh7.s1(i6).M0(Long.valueOf(-j2));
                        }
                        LinearLayout i7 = io9.i(context2, 1);
                        i7.addView(new c2b(context2, M0, M02), j0f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        rt7.i(textView);
                        textView.setText(ag6.M0(2131750258, null));
                        int i8 = lvb.j5;
                        tg4.x(textView, i8, hvbVar, 1, 20.0f);
                        if (ag6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        textView.setGravity(i3);
                        if (ag6.a0) {
                            i4 = 5;
                        } else {
                            i4 = 3;
                        }
                        i7.addView(textView, j0f.d(-2, -2.0f, i4 | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        jwb.X(textView2, i8, hvbVar);
                        textView2.setTextSize(1, 16.0f);
                        io9.q(null, null, 2131750257, new Object[]{uh3.s(n), uh3.s(j2)}, textView2);
                        i7.addView(textView2, j0f.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context2);
                        alertDialog$Builder.n(i7);
                        alertDialog$Builder.j(ag6.M0(2131751728, null), new m0(vzVar, (byte) 23));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        alertDialog$Builder.a.show();
                        return;
                    } else if (cz4Var.e.bid_date > 0 && !cz4Var.f()) {
                        tz tzVar = new tz(context2, hvbVar, null, cz4Var);
                        tzVar.e2 = w05Var;
                        tzVar.show();
                        return;
                    } else {
                        new e00(context2, hvbVar, j2, cz4Var.d, w05Var).show();
                        return;
                    }
                }
                return;
            case 2:
                b95 b95Var = (b95) obj5;
                fkc fkcVar = (fkc) obj4;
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
                        b95Var.f.sendRequestTyped(tonconnectclosesession, new qc((byte) 0), new q85(b95Var, fkcVar, j3, i9, (byte) 1));
                        return;
                    }
                    b95Var.d(i9, j3, fkcVar);
                    return;
                }
                fkcVar.a(b95.z(tL_error2, "submitResponse"));
                return;
            default:
                p69 p69Var = (p69) obj5;
                o69 o69Var = (o69) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (p69Var.x == ((int[]) obj4)[0]) {
                    p69Var.x = 0;
                }
                if (o69Var != null && p69.h(i5).get(j) == o69Var) {
                    if (tL_error3 == null) {
                        o69Var.b = SystemClock.elapsedRealtime();
                    } else {
                        p69.h(i5).remove(j);
                    }
                }
                if (tL_error3 != null) {
                    ef4.d("QrShare: setShareTheme " + tL_error3.text);
                    if (!p69Var.F) {
                        z69 z69Var = p69Var.b;
                        z69Var.getClass();
                        z69Var.d1(2131232444, ag6.M0(2131751062, null), null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public vg(b95 b95Var, fkc fkcVar, JSONObject jSONObject, long j, int i) {
        this.e = b95Var;
        this.b = fkcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public vg(p69 p69Var, int[] iArr, o69 o69Var, int i, long j) {
        this.e = p69Var;
        this.b = iArr;
        this.f = o69Var;
        this.c = i;
        this.d = j;
    }

    public vg(Context context, hvb hvbVar, int i, long j, w05 w05Var) {
        this.b = context;
        this.e = hvbVar;
        this.c = i;
        this.d = j;
        this.f = w05Var;
    }
}
