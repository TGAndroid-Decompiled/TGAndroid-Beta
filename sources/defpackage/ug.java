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
public final class ug implements iic {
    public final byte a = 0;
    public final Object b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public ug(int i, long j, w73 w73Var, Context context, TLRPC.Photo photo) {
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
                reportprofilephoto.peer = yg7.s1(i5).j1(j);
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
                new b41(m21.a(context), w73Var).E(w73Var).j();
                return;
            case 1:
                Context context2 = (Context) obj4;
                rtb rtbVar = (rtb) obj5;
                m05 m05Var = (m05) obj3;
                sy4 sy4Var = (sy4) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (sy4Var != null) {
                    int i6 = this.c;
                    xgc.h(i6);
                    long n = uh3.n(sy4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        uz uzVar = new uz(context2, i6, sy4Var, j2, m05Var);
                        if (i2 >= 0) {
                            M0 = yg7.s1(i6).X1(Long.valueOf(n));
                        } else {
                            M0 = yg7.s1(i6).M0(Long.valueOf(-n));
                        }
                        if (i >= 0) {
                            M02 = yg7.s1(i6).X1(Long.valueOf(j2));
                        } else {
                            M02 = yg7.s1(i6).M0(Long.valueOf(-j2));
                        }
                        LinearLayout j3 = cn9.j(context2, 1);
                        j3.addView(new o0b(context2, M0, M02), sye.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        ds7.i(textView);
                        textView.setText(of6.M0(2131750258, null));
                        int i7 = wtb.j5;
                        ig4.w(textView, i7, rtbVar, 1, 20.0f);
                        if (of6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        textView.setGravity(i3);
                        if (of6.a0) {
                            i4 = 5;
                        } else {
                            i4 = 3;
                        }
                        j3.addView(textView, sye.d(-2, -2.0f, i4 | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        uub.X(textView2, i7, rtbVar);
                        textView2.setTextSize(1, 16.0f);
                        cn9.r(null, null, 2131750257, new Object[]{uh3.s(n), uh3.s(j2)}, textView2);
                        j3.addView(textView2, sye.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(of6.M0(2131751728, null), new m0(uzVar, (byte) 23));
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                        alertDialog$Builder.a.show();
                        return;
                    } else if (sy4Var.e.bid_date > 0 && !sy4Var.f()) {
                        sz szVar = new sz(context2, rtbVar, null, sy4Var);
                        szVar.e2 = m05Var;
                        szVar.show();
                        return;
                    } else {
                        new d00(context2, rtbVar, j2, sy4Var.d, m05Var).show();
                        return;
                    }
                }
                return;
            case 2:
                r85 r85Var = (r85) obj5;
                pic picVar = (pic) obj4;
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
                        r85Var.f.sendRequestTyped(tonconnectclosesession, new pc((byte) 0), new g85(r85Var, picVar, j4, i8, (byte) 1));
                        return;
                    }
                    r85Var.d(i8, j4, picVar);
                    return;
                }
                picVar.a(r85.z(tL_error2, "submitResponse"));
                return;
            default:
                f59 f59Var = (f59) obj5;
                e59 e59Var = (e59) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (f59Var.x == ((int[]) obj4)[0]) {
                    f59Var.x = 0;
                }
                if (e59Var != null && f59.h(i5).get(j) == e59Var) {
                    if (tL_error3 == null) {
                        e59Var.b = SystemClock.elapsedRealtime();
                    } else {
                        f59.h(i5).remove(j);
                    }
                }
                if (tL_error3 != null) {
                    ue4.d("QrShare: setShareTheme " + tL_error3.text);
                    if (!f59Var.F) {
                        p59 p59Var = f59Var.b;
                        p59Var.getClass();
                        p59Var.d1(2131232444, of6.M0(2131751062, null), null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ug(r85 r85Var, pic picVar, JSONObject jSONObject, long j, int i) {
        this.e = r85Var;
        this.b = picVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public ug(f59 f59Var, int[] iArr, e59 e59Var, int i, long j) {
        this.e = f59Var;
        this.b = iArr;
        this.f = e59Var;
        this.c = i;
        this.d = j;
    }

    public ug(Context context, rtb rtbVar, int i, long j, m05 m05Var) {
        this.b = context;
        this.e = rtbVar;
        this.c = i;
        this.d = j;
        this.f = m05Var;
    }
}
