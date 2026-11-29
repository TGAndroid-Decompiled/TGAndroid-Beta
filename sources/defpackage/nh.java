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
public final class nh implements kfc {
    public final byte a = 0;
    public final Object b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public nh(int i, long j, f73 f73Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = f73Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        int i2;
        TLObject N0;
        TLObject N02;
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
                f73 f73Var = (f73) obj3;
                Integer num = (Integer) obj;
                String str = (String) obj2;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = ye7.t1(i5).k1(j);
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
                new d41(o21.a(context), f73Var).E(f73Var).j();
                return;
            case 1:
                Context context2 = (Context) obj4;
                wqb wqbVar = (wqb) obj5;
                xy4 xy4Var = (xy4) obj3;
                cx4 cx4Var = (cx4) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (cx4Var != null) {
                    int i6 = this.c;
                    aec.h(i6);
                    long n = fh3.n(cx4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        vz vzVar = new vz(context2, i6, cx4Var, j2, xy4Var);
                        if (i2 >= 0) {
                            N0 = ye7.t1(i6).Y1(Long.valueOf(n));
                        } else {
                            N0 = ye7.t1(i6).N0(Long.valueOf(-n));
                        }
                        if (i >= 0) {
                            N02 = ye7.t1(i6).Y1(Long.valueOf(j2));
                        } else {
                            N02 = ye7.t1(i6).N0(Long.valueOf(-j2));
                        }
                        LinearLayout j3 = mk9.j(context2, 1);
                        j3.addView(new rxa(context2, N0, N02), dve.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        op7.i(textView);
                        textView.setText(nd6.M0(2131750234, null));
                        int i7 = brb.j5;
                        te4.w(textView, i7, wqbVar, 1, 20.0f);
                        if (nd6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        textView.setGravity(i3);
                        if (nd6.a0) {
                            i4 = 5;
                        } else {
                            i4 = 3;
                        }
                        j3.addView(textView, dve.d(-2, -2.0f, i4 | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        asb.X(textView2, i7, wqbVar);
                        textView2.setTextSize(1, 16.0f);
                        mk9.r(null, null, 2131750233, new Object[]{fh3.s(n), fh3.s(j2)}, textView2);
                        j3.addView(textView2, dve.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(nd6.M0(2131751704, null), new m0(vzVar, (byte) 24));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        alertDialog$Builder.a.show();
                        return;
                    } else if (cx4Var.e.bid_date > 0 && !cx4Var.f()) {
                        tz tzVar = new tz(context2, wqbVar, null, cx4Var);
                        tzVar.i2 = xy4Var;
                        tzVar.show();
                        return;
                    } else {
                        new e00(context2, wqbVar, j2, cx4Var.d, xy4Var).show();
                        return;
                    }
                }
                return;
            case 2:
                s65 s65Var = (s65) obj5;
                rfc rfcVar = (rfc) obj4;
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
                        s65Var.f.sendRequestTyped(tonconnectclosesession, new lc((byte) 0), new h65(s65Var, rfcVar, j4, i8, (byte) 1));
                        return;
                    }
                    s65Var.d(i8, j4, rfcVar);
                    return;
                }
                rfcVar.a(s65.z(tL_error2, "submitResponse"));
                return;
            default:
                m29 m29Var = (m29) obj5;
                l29 l29Var = (l29) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (m29Var.x == ((int[]) obj4)[0]) {
                    m29Var.x = 0;
                }
                if (l29Var != null && m29.h(i5).get(j) == l29Var) {
                    if (tL_error3 == null) {
                        l29Var.b = SystemClock.elapsedRealtime();
                    } else {
                        m29.h(i5).remove(j);
                    }
                }
                if (tL_error3 != null) {
                    fd4.d("QrShare: setShareTheme " + tL_error3.text);
                    if (!m29Var.F) {
                        w29 w29Var = m29Var.b;
                        w29Var.getClass();
                        w29Var.d1(2131232442, nd6.M0(2131751038, null), null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public nh(s65 s65Var, rfc rfcVar, JSONObject jSONObject, long j, int i) {
        this.e = s65Var;
        this.b = rfcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public nh(m29 m29Var, int[] iArr, l29 l29Var, int i, long j) {
        this.e = m29Var;
        this.b = iArr;
        this.f = l29Var;
        this.c = i;
        this.d = j;
    }

    public nh(Context context, wqb wqbVar, int i, long j, xy4 xy4Var) {
        this.b = context;
        this.e = wqbVar;
        this.c = i;
        this.d = j;
        this.f = xy4Var;
    }
}
