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
public final class ih implements rvc {
    public final byte a = 0;
    public final Object b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public ih(int i, long j, y93 y93Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = y93Var;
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
                y93 y93Var = (y93) obj3;
                Integer num = (Integer) obj;
                String str = (String) obj2;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = ep7.s1(i5).j1(j);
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
                new d51(p31.a(context), y93Var).E(y93Var).j();
                return;
            case 1:
                Context context2 = (Context) obj4;
                f6c f6cVar = (f6c) obj5;
                a75 a75Var = (a75) obj3;
                e45 e45Var = (e45) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (e45Var != null) {
                    int i6 = this.c;
                    ztc.h(i6);
                    long n = gl3.n(e45Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        m00 m00Var = new m00(context2, i6, e45Var, j2, a75Var);
                        if (i2 >= 0) {
                            M0 = ep7.s1(i6).X1(Long.valueOf(n));
                        } else {
                            M0 = ep7.s1(i6).M0(Long.valueOf(-n));
                        }
                        if (i >= 0) {
                            M02 = ep7.s1(i6).X1(Long.valueOf(j2));
                        } else {
                            M02 = ep7.s1(i6).M0(Long.valueOf(-j2));
                        }
                        LinearLayout k = le9.k(context2, 1);
                        k.addView(new ocb(context2, M0, M02), zdf.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        v18.i(textView);
                        textView.setText(on6.M0(2131750232, null));
                        int i7 = j6c.d5;
                        nk4.w(textView, i7, f6cVar, 1, 20.0f);
                        if (on6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        textView.setGravity(i3);
                        if (on6.a0) {
                            i4 = 5;
                        } else {
                            i4 = 3;
                        }
                        k.addView(textView, zdf.d(-2, -2.0f, i4 | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        m7c.X(textView2, i7, f6cVar);
                        textView2.setTextSize(1, 16.0f);
                        le9.r(null, null, 2131750231, new Object[]{gl3.s(n), gl3.s(j2)}, textView2);
                        k.addView(textView2, zdf.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context2);
                        alertDialog$Builder.n(k);
                        alertDialog$Builder.j(on6.M0(2131751730, null), new l0(m00Var, (byte) 23));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        alertDialog$Builder.a.show();
                        return;
                    } else if (e45Var.e.bid_date > 0 && !e45Var.f()) {
                        k00 k00Var = new k00(context2, f6cVar, null, e45Var);
                        k00Var.h2 = a75Var;
                        k00Var.show();
                        return;
                    } else {
                        new v00(context2, f6cVar, j2, e45Var.d, a75Var).show();
                        return;
                    }
                }
                return;
            case 2:
                wf5 wf5Var = (wf5) obj5;
                yvc yvcVar = (yvc) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null && (bool instanceof TLRPC.TL_boolTrue)) {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j3 = this.d;
                    int i8 = this.c;
                    if (optBoolean) {
                        TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                        tonconnectclosesession.session_id = j3;
                        wf5Var.f.sendRequestTyped(tonconnectclosesession, new tc((byte) 0), new lf5(wf5Var, yvcVar, j3, i8, (byte) 1));
                        return;
                    }
                    wf5Var.d(i8, j3, yvcVar);
                    return;
                }
                yvcVar.a(wf5.z(tL_error2, "submitResponse"));
                return;
            default:
                xf9 xf9Var = (xf9) obj5;
                wf9 wf9Var = (wf9) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (xf9Var.x == ((int[]) obj4)[0]) {
                    xf9Var.x = 0;
                }
                if (wf9Var != null && xf9.h(i5).get(j) == wf9Var) {
                    if (tL_error3 == null) {
                        wf9Var.b = SystemClock.elapsedRealtime();
                    } else {
                        xf9.h(i5).remove(j);
                    }
                }
                if (tL_error3 != null) {
                    pj4.d("QrShare: setShareTheme " + tL_error3.text);
                    if (!xf9Var.I) {
                        hg9 hg9Var = xf9Var.b;
                        hg9Var.getClass();
                        hg9Var.d1(2131232450, on6.M0(2131751064, null), null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ih(wf5 wf5Var, yvc yvcVar, JSONObject jSONObject, long j, int i) {
        this.e = wf5Var;
        this.b = yvcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public ih(xf9 xf9Var, int[] iArr, wf9 wf9Var, int i, long j) {
        this.e = xf9Var;
        this.b = iArr;
        this.f = wf9Var;
        this.c = i;
        this.d = j;
    }

    public ih(Context context, f6c f6cVar, int i, long j, a75 a75Var) {
        this.b = context;
        this.e = f6cVar;
        this.c = i;
        this.d = j;
        this.f = a75Var;
    }
}
