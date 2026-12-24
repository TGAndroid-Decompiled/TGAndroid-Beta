package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tlgen.TLMethod_account_reportProfilePhoto;
import org.telegram.tlgen.TLMethod_wallet_tonConnectCloseSession;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hh implements vpc {
    public final byte a = 0;
    public final Object b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public hh(int i, long j, n83 n83Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = n83Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        int i2;
        TLObject M0;
        TLObject M02;
        int i3;
        String str;
        cv4 cv4Var;
        byte b = this.a;
        int i4 = 5;
        long j = this.d;
        int i5 = this.c;
        cpc cpcVar = null;
        Object obj3 = this.f;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                TLRPC.Photo photo = (TLRPC.Photo) obj5;
                Context context = (Context) obj4;
                n83 n83Var = (n83) obj3;
                Integer num = (Integer) obj;
                String str2 = (String) obj2;
                TLMethod_account_reportProfilePhoto tLMethod_account_reportProfilePhoto = new TLMethod_account_reportProfilePhoto();
                tLMethod_account_reportProfilePhoto.peer = pk7.u1(i5).l1(j);
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.file_reference = photo.file_reference;
                tL_inputPhoto.access_hash = photo.access_hash;
                tLMethod_account_reportProfilePhoto.photo_id = tL_inputPhoto;
                tLMethod_account_reportProfilePhoto.message = "";
                if (num.intValue() == 0) {
                    tLMethod_account_reportProfilePhoto.reason = new TLRPC.TL_inputReportReasonSpam();
                } else if (num.intValue() == 1) {
                    tLMethod_account_reportProfilePhoto.reason = new TLRPC.TL_inputReportReasonViolence();
                } else if (num.intValue() == 2) {
                    tLMethod_account_reportProfilePhoto.reason = new TLRPC.TL_inputReportReasonChildAbuse();
                } else if (num.intValue() == 5) {
                    tLMethod_account_reportProfilePhoto.reason = new TLRPC.TL_inputReportReasonPornography();
                } else if (num.intValue() == 3) {
                    tLMethod_account_reportProfilePhoto.reason = new TLRPC.TL_inputReportReasonIllegalDrugs();
                } else if (num.intValue() == 4) {
                    tLMethod_account_reportProfilePhoto.reason = new TLRPC.TL_inputReportReasonPersonalDetails();
                }
                ConnectionsManager.getInstance(i5).sendRequest(tLMethod_account_reportProfilePhoto, null);
                new j41(u21.a(context), n83Var).E(n83Var).j();
                return;
            case 1:
                Context context2 = (Context) obj4;
                k0c k0cVar = (k0c) obj5;
                g35 g35Var = (g35) obj3;
                h05 h05Var = (h05) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (h05Var != null) {
                    int i6 = this.c;
                    znc.h(i6);
                    long n = qi3.n(h05Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        h00 h00Var = new h00(context2, i6, h05Var, j2, g35Var);
                        if (i2 >= 0) {
                            M0 = pk7.u1(i6).Z1(Long.valueOf(n));
                        } else {
                            M0 = pk7.u1(i6).M0(Long.valueOf(-n));
                        }
                        if (i >= 0) {
                            M02 = pk7.u1(i6).Z1(Long.valueOf(j2));
                        } else {
                            M02 = pk7.u1(i6).M0(Long.valueOf(-j2));
                        }
                        LinearLayout i7 = nu9.i(context2, 1);
                        i7.addView(new n6b(context2, M0, M02), o6f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        xw7.i(textView);
                        textView.setText(wi6.M0(2131750219, null));
                        int i8 = p0c.d5;
                        xu2.s(textView, i8, k0cVar, 1, 20.0f);
                        if (wi6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        textView.setGravity(i3);
                        if (!wi6.a0) {
                            i4 = 3;
                        }
                        i7.addView(textView, o6f.d(-2, -2.0f, i4 | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        r1c.X(textView2, i8, k0cVar);
                        textView2.setTextSize(1, 16.0f);
                        nu9.r(null, null, 2131750218, new Object[]{qi3.s(n), qi3.s(j2)}, textView2);
                        i7.addView(textView2, o6f.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context2);
                        alertDialog$Builder.n(i7);
                        alertDialog$Builder.j(wi6.M0(2131751727, null), new m0(h00Var, (byte) 23));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        alertDialog$Builder.a.show();
                        return;
                    } else if (h05Var.e.bid_date > 0 && !h05Var.f()) {
                        f00 f00Var = new f00(context2, k0cVar, null, h05Var);
                        f00Var.e2 = g35Var;
                        f00Var.show();
                        return;
                    } else {
                        new q00(context2, k0cVar, j2, h05Var.d, g35Var).show();
                        return;
                    }
                }
                return;
            case 2:
                pb5 pb5Var = (pb5) obj5;
                cqc cqcVar = (cqc) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null && (bool instanceof TLRPC.TL_boolTrue)) {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j3 = this.d;
                    int i9 = this.c;
                    if (optBoolean) {
                        TLMethod_wallet_tonConnectCloseSession tLMethod_wallet_tonConnectCloseSession = new TLMethod_wallet_tonConnectCloseSession();
                        tLMethod_wallet_tonConnectCloseSession.session_id = j3;
                        pb5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCloseSession, new tc((byte) 0), new eb5(pb5Var, cqcVar, j3, i9, (byte) 1));
                        return;
                    }
                    pb5Var.d(i9, j3, cqcVar);
                    return;
                }
                cqcVar.a(pb5.z(tL_error2, "submitResponse"));
                return;
            case 3:
                wa9 wa9Var = (wa9) obj5;
                va9 va9Var = (va9) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (wa9Var.x == ((int[]) obj4)[0]) {
                    wa9Var.x = 0;
                }
                if (va9Var != null && wa9.h(i5).get(j) == va9Var) {
                    if (tL_error3 == null) {
                        va9Var.b = SystemClock.elapsedRealtime();
                    } else {
                        wa9.h(i5).remove(j);
                    }
                }
                if (tL_error3 != null) {
                    zf4.d("QrShare: setShareTheme " + tL_error3.text);
                    if (!wa9Var.F) {
                        hb9 hb9Var = wa9Var.b;
                        hb9Var.getClass();
                        hb9Var.d1(2131232450, wi6.M0(2131751061, null), null);
                        return;
                    }
                    return;
                }
                return;
            default:
                String str3 = (String) obj5;
                String str4 = (String) obj4;
                String str5 = (String) obj3;
                TLObject tLObject = (TLObject) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                HashMap hashMap = fpc.b;
                hashMap.remove(str3);
                int i10 = this.c;
                long e = fpc.e(i10, str4);
                long j4 = this.d;
                if (e == j4) {
                    if (tLObject instanceof TL_fragment.TL_assignUsernameResultAssigned) {
                        fpc.a(i10, str4);
                        String a0 = wi6.a0(null, null, 2131750461, "@" + str4, str5);
                        WeakReference weakReference = epc.c;
                        if (weakReference == null) {
                            cv4Var = null;
                        } else {
                            cv4Var = (cv4) weakReference.get();
                        }
                        if (cv4Var != null && cv4Var.isShowing() && !cv4Var.I && str4.equalsIgnoreCase(epc.d) && i10 == znc.t0) {
                            WeakReference weakReference2 = epc.e;
                            if (weakReference2 != null) {
                                cpcVar = (cpc) weakReference2.get();
                            }
                            if (cpcVar != null && cpcVar.c == cv4Var && cpcVar.l) {
                                cpcVar.n.run();
                            }
                            epc.i(i10, cv4Var, str4, j4, a0);
                            return;
                        }
                        o40.w(a0, epc.k(), 2131623990, 36);
                        return;
                    } else if (tL_error4 != null && (str = tL_error4.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        long intValue = Utilities.z(tL_error4.text).intValue() * 1000;
                        hashMap.put(str3, Long.valueOf(SystemClock.elapsedRealtime() + intValue));
                        fpc.f(i10, intValue, str4, 0);
                        return;
                    } else if (tL_error4 != null) {
                        fpc.a(i10, str4);
                        epc.j(epc.k(), tL_error4.text);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public hh(pb5 pb5Var, cqc cqcVar, JSONObject jSONObject, long j, int i) {
        this.e = pb5Var;
        this.b = cqcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public hh(wa9 wa9Var, int[] iArr, va9 va9Var, int i, long j) {
        this.e = wa9Var;
        this.b = iArr;
        this.f = va9Var;
        this.c = i;
        this.d = j;
    }

    public hh(Context context, k0c k0cVar, int i, long j, g35 g35Var) {
        this.b = context;
        this.e = k0cVar;
        this.c = i;
        this.d = j;
        this.f = g35Var;
    }

    public hh(String str, int i, String str2, String str3, long j) {
        this.e = str;
        this.c = i;
        this.b = str2;
        this.d = j;
        this.f = str3;
    }
}
