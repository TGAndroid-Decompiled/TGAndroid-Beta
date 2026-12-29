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
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fi implements nbf {
    public final byte a = 0;
    public final Object b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public fi(int i, long j, y73 y73Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = y73Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        int i2;
        TLObject O0;
        TLObject O02;
        int i3;
        String str;
        xv4 xv4Var;
        byte b = this.a;
        int i4 = 5;
        long j = this.d;
        int i5 = this.c;
        waf wafVar = null;
        Object obj3 = this.f;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                TLRPC.Photo photo = (TLRPC.Photo) obj5;
                Context context = (Context) obj4;
                y73 y73Var = (y73) obj3;
                Integer num = (Integer) obj;
                String str2 = (String) obj2;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = mk7.w1(i5).n1(j);
                w8c w8cVar = new w8c((byte) 0);
                w8cVar.id = photo.id;
                w8cVar.file_reference = photo.file_reference;
                w8cVar.access_hash = photo.access_hash;
                tLMethod.photo_id = w8cVar;
                tLMethod.message = "";
                if (num.intValue() == 0) {
                    tLMethod.reason = foc.inputReportReasonSpam;
                } else if (num.intValue() == 1) {
                    tLMethod.reason = foc.inputReportReasonViolence;
                } else if (num.intValue() == 2) {
                    tLMethod.reason = foc.inputReportReasonChildAbuse;
                } else if (num.intValue() == 5) {
                    tLMethod.reason = foc.inputReportReasonPornography;
                } else if (num.intValue() == 3) {
                    tLMethod.reason = foc.inputReportReasonIllegalDrugs;
                } else if (num.intValue() == 4) {
                    tLMethod.reason = foc.inputReportReasonPersonalDetails;
                }
                ConnectionsManager.getInstance(i5).sendRequest(tLMethod, null);
                new v41(i31.a(context), y73Var).E(y73Var).j();
                return;
            case 1:
                Context context2 = (Context) obj4;
                ule uleVar = (ule) obj5;
                c45 c45Var = (c45) obj3;
                d15 d15Var = (d15) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (d15Var != null) {
                    int i6 = this.c;
                    t9f.h(i6);
                    long n = gj3.n(d15Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        v00 v00Var = new v00(context2, i6, d15Var, j2, c45Var);
                        if (i2 >= 0) {
                            O0 = mk7.w1(i6).b2(Long.valueOf(n));
                        } else {
                            O0 = mk7.w1(i6).O0(Long.valueOf(-n));
                        }
                        if (i >= 0) {
                            O02 = mk7.w1(i6).b2(Long.valueOf(j2));
                        } else {
                            O02 = mk7.w1(i6).O0(Long.valueOf(-j2));
                        }
                        LinearLayout j3 = y69.j(context2, 1);
                        j3.addView(new u4b(context2, O0, O02), euh.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        ex7.i(textView);
                        textView.setText(fj6.M0(2131750185, null));
                        int i7 = yle.d5;
                        sh4.w(textView, i7, uleVar, 1, 20.0f);
                        if (fj6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        textView.setGravity(i3);
                        if (!fj6.a0) {
                            i4 = 3;
                        }
                        j3.addView(textView, euh.d(-2, -2.0f, i4 | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        ane.X(textView2, i7, uleVar);
                        textView2.setTextSize(1, 16.0f);
                        y69.q(null, null, 2131750184, new Object[]{gj3.s(n), gj3.s(j2)}, textView2);
                        j3.addView(textView2, euh.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(fj6.M0(2131751694, null), new l0(v00Var, (byte) 25));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        alertDialog$Builder.a.show();
                        return;
                    } else if (d15Var.e.bid_date > 0 && !d15Var.f()) {
                        t00 t00Var = new t00(context2, uleVar, null, d15Var);
                        t00Var.h2 = c45Var;
                        t00Var.show();
                        return;
                    } else {
                        new e10(context2, uleVar, j2, d15Var.d, c45Var).show();
                        return;
                    }
                }
                return;
            case 2:
                uc5 uc5Var = (uc5) obj5;
                ubf ubfVar = (ubf) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null && mob.d(psb.boolTrue, tLEnumObject)) {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i8 = this.c;
                    if (optBoolean) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.session_id = j4;
                        uc5Var.f.sendRequestTyped(tLMethod2, new lc((byte) 0), new jc5(uc5Var, ubfVar, j4, i8, (byte) 1));
                        return;
                    }
                    uc5Var.d(i8, j4, ubfVar);
                    return;
                }
                ubfVar.a(uc5.z(tL_error2, "submitResponse"));
                return;
            case 3:
                fa9 fa9Var = (fa9) obj5;
                ea9 ea9Var = (ea9) obj3;
                TLEnumObject tLEnumObject2 = (TLEnumObject) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (fa9Var.x == ((int[]) obj4)[0]) {
                    fa9Var.x = 0;
                }
                if (ea9Var != null && fa9.h(i5).get(j) == ea9Var) {
                    if (tL_error3 == null) {
                        ea9Var.b = SystemClock.elapsedRealtime();
                    } else {
                        fa9.h(i5).remove(j);
                    }
                }
                if (tL_error3 != null) {
                    ug4.d("QrShare: setShareTheme " + tL_error3.text);
                    if (!fa9Var.I) {
                        pa9 pa9Var = fa9Var.b;
                        pa9Var.getClass();
                        pa9Var.d1(2131232451, fj6.M0(2131751028, null), null);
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
                HashMap hashMap = zaf.b;
                hashMap.remove(str3);
                int i9 = this.c;
                long e = zaf.e(i9, str4);
                long j5 = this.d;
                if (e == j5) {
                    if (tLObject instanceof bbd) {
                        zaf.a(i9, str4);
                        String a0 = fj6.a0(null, null, 2131750428, "@" + str4, str5);
                        WeakReference weakReference = yaf.c;
                        if (weakReference == null) {
                            xv4Var = null;
                        } else {
                            xv4Var = (xv4) weakReference.get();
                        }
                        if (xv4Var != null && xv4Var.isShowing() && !xv4Var.L && str4.equalsIgnoreCase(yaf.d) && i9 == t9f.w0) {
                            WeakReference weakReference2 = yaf.e;
                            if (weakReference2 != null) {
                                wafVar = (waf) weakReference2.get();
                            }
                            if (wafVar != null && wafVar.c == xv4Var && wafVar.l) {
                                wafVar.n.run();
                            }
                            yaf.i(i9, xv4Var, str4, j5, a0);
                            return;
                        }
                        h50.w(a0, yaf.k(), 2131623990, 36);
                        return;
                    } else if (tL_error4 != null && (str = tL_error4.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        long intValue = Utilities.A(tL_error4.text).intValue() * 1000;
                        hashMap.put(str3, Long.valueOf(SystemClock.elapsedRealtime() + intValue));
                        zaf.f(i9, intValue, str4, 0);
                        return;
                    } else if (tL_error4 != null) {
                        zaf.a(i9, str4);
                        yaf.j(yaf.k(), tL_error4.text);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public fi(uc5 uc5Var, ubf ubfVar, JSONObject jSONObject, long j, int i) {
        this.e = uc5Var;
        this.b = ubfVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public fi(fa9 fa9Var, int[] iArr, ea9 ea9Var, int i, long j) {
        this.e = fa9Var;
        this.b = iArr;
        this.f = ea9Var;
        this.c = i;
        this.d = j;
    }

    public fi(Context context, ule uleVar, int i, long j, c45 c45Var) {
        this.b = context;
        this.e = uleVar;
        this.c = i;
        this.d = j;
        this.f = c45Var;
    }

    public fi(String str, int i, String str2, String str3, long j) {
        this.e = str;
        this.c = i;
        this.b = str2;
        this.d = j;
        this.f = str3;
    }
}
