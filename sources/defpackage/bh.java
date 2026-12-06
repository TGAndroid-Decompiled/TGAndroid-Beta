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
public final class bh implements fkc {
    public final byte a = 0;
    public final Object b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public bh(int i, long j, b83 b83Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = b83Var;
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
                b83 b83Var = (b83) obj3;
                Integer num = (Integer) obj;
                String str = (String) obj2;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = qh7.s1(i5).j1(j);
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
                new h41(s21.a(context), b83Var).E(b83Var).j();
                return;
            case 1:
                Context context2 = (Context) obj4;
                nvb nvbVar = (nvb) obj5;
                c15 c15Var = (c15) obj3;
                iz4 iz4Var = (iz4) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (iz4Var != null) {
                    int i6 = this.c;
                    uic.h(i6);
                    long n = ai3.n(iz4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        a00 a00Var = new a00(context2, i6, iz4Var, j2, c15Var);
                        if (i2 >= 0) {
                            M0 = qh7.s1(i6).X1(Long.valueOf(n));
                        } else {
                            M0 = qh7.s1(i6).M0(Long.valueOf(-n));
                        }
                        if (i >= 0) {
                            M02 = qh7.s1(i6).X1(Long.valueOf(j2));
                        } else {
                            M02 = qh7.s1(i6).M0(Long.valueOf(-j2));
                        }
                        LinearLayout j3 = to9.j(context2, 1);
                        j3.addView(new l2b(context2, M0, M02), n0f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        yt7.i(textView);
                        textView.setText(fg6.M0(2131750259, null));
                        int i7 = svb.j5;
                        xg4.w(textView, i7, nvbVar, 1, 20.0f);
                        if (fg6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        textView.setGravity(i3);
                        if (fg6.a0) {
                            i4 = 5;
                        } else {
                            i4 = 3;
                        }
                        j3.addView(textView, n0f.d(-2, -2.0f, i4 | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        qwb.X(textView2, i7, nvbVar);
                        textView2.setTextSize(1, 16.0f);
                        to9.r(null, null, 2131750258, new Object[]{ai3.s(n), ai3.s(j2)}, textView2);
                        j3.addView(textView2, n0f.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(fg6.M0(2131751729, null), new m0(a00Var, (byte) 22));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        alertDialog$Builder.a.show();
                        return;
                    } else if (iz4Var.e.bid_date > 0 && !iz4Var.f()) {
                        yz yzVar = new yz(context2, nvbVar, null, iz4Var);
                        yzVar.e2 = c15Var;
                        yzVar.show();
                        return;
                    } else {
                        new j00(context2, nvbVar, j2, iz4Var.d, c15Var).show();
                        return;
                    }
                }
                return;
            case 2:
                h95 h95Var = (h95) obj5;
                mkc mkcVar = (mkc) obj4;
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
                        h95Var.f.sendRequestTyped(tonconnectclosesession, new sc((byte) 0), new w85(h95Var, mkcVar, j4, i8, (byte) 1));
                        return;
                    }
                    h95Var.d(i8, j4, mkcVar);
                    return;
                }
                mkcVar.a(h95.z(tL_error2, "submitResponse"));
                return;
            default:
                y69 y69Var = (y69) obj5;
                x69 x69Var = (x69) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (y69Var.x == ((int[]) obj4)[0]) {
                    y69Var.x = 0;
                }
                if (x69Var != null && y69.h(i5).get(j) == x69Var) {
                    if (tL_error3 == null) {
                        x69Var.b = SystemClock.elapsedRealtime();
                    } else {
                        y69.h(i5).remove(j);
                    }
                }
                if (tL_error3 != null) {
                    if4.d("QrShare: setShareTheme " + tL_error3.text);
                    if (!y69Var.F) {
                        i79 i79Var = y69Var.b;
                        i79Var.getClass();
                        i79Var.d1(2131232444, fg6.M0(2131751063, null), null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public bh(h95 h95Var, mkc mkcVar, JSONObject jSONObject, long j, int i) {
        this.e = h95Var;
        this.b = mkcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public bh(y69 y69Var, int[] iArr, x69 x69Var, int i, long j) {
        this.e = y69Var;
        this.b = iArr;
        this.f = x69Var;
        this.c = i;
        this.d = j;
    }

    public bh(Context context, nvb nvbVar, int i, long j, c15 c15Var) {
        this.b = context;
        this.e = nvbVar;
        this.c = i;
        this.d = j;
        this.f = c15Var;
    }
}
