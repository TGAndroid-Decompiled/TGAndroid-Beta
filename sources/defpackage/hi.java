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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hi implements jhe {
    public final byte a = 0;
    public final Object b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public hi(int i, long j, ua3 ua3Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = ua3Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        int i2;
        TLObject O0;
        TLObject O02;
        int i3;
        String str;
        wz4 wz4Var;
        byte b = this.a;
        int i4 = 5;
        long j = this.d;
        int i5 = this.c;
        rge rgeVar = null;
        Object obj3 = this.f;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                TLRPC.Photo photo = (TLRPC.Photo) obj5;
                Context context = (Context) obj4;
                ua3 ua3Var = (ua3) obj3;
                Integer num = (Integer) obj;
                String str2 = (String) obj2;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = kq7.w1(i5).n1(j);
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.file_reference = photo.file_reference;
                tL_inputPhoto.access_hash = photo.access_hash;
                tLMethod.photo_id = tL_inputPhoto;
                tLMethod.message = "";
                if (num.intValue() == 0) {
                    tLMethod.reason = m7c.inputReportReasonSpam;
                } else if (num.intValue() == 1) {
                    tLMethod.reason = m7c.inputReportReasonViolence;
                } else if (num.intValue() == 2) {
                    tLMethod.reason = m7c.inputReportReasonChildAbuse;
                } else if (num.intValue() == 5) {
                    tLMethod.reason = m7c.inputReportReasonPornography;
                } else if (num.intValue() == 3) {
                    tLMethod.reason = m7c.inputReportReasonIllegalDrugs;
                } else if (num.intValue() == 4) {
                    tLMethod.reason = m7c.inputReportReasonPersonalDetails;
                }
                ConnectionsManager.getInstance(i5).sendRequest(tLMethod, null);
                new x51(j41.a(context), ua3Var).E(ua3Var).j();
                return;
            case 1:
                Context context2 = (Context) obj4;
                krd krdVar = (krd) obj5;
                d85 d85Var = (d85) obj3;
                d55 d55Var = (d55) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (d55Var != null) {
                    int i6 = this.c;
                    mfe.h(i6);
                    long n = dm3.n(d55Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        k10 k10Var = new k10(context2, i6, d55Var, j2, d85Var);
                        if (i2 >= 0) {
                            O0 = kq7.w1(i6).b2(Long.valueOf(n));
                        } else {
                            O0 = kq7.w1(i6).O0(Long.valueOf(-n));
                        }
                        if (i >= 0) {
                            O02 = kq7.w1(i6).b2(Long.valueOf(j2));
                        } else {
                            O02 = kq7.w1(i6).O0(Long.valueOf(-j2));
                        }
                        LinearLayout j3 = de9.j(context2, 1);
                        j3.addView(new feb(context2, O0, O02), tzg.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        e38.i(textView);
                        textView.setText(qo6.M0(2131750185, null));
                        int i7 = ord.d5;
                        kl4.w(textView, i7, krdVar, 1, 20.0f);
                        if (qo6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        textView.setGravity(i3);
                        if (!qo6.a0) {
                            i4 = 3;
                        }
                        j3.addView(textView, tzg.d(-2, -2.0f, i4 | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        qsd.X(textView2, i7, krdVar);
                        textView2.setTextSize(1, 16.0f);
                        de9.q(null, null, 2131750184, new Object[]{dm3.s(n), dm3.s(j2)}, textView2);
                        j3.addView(textView2, tzg.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(qo6.M0(2131751694, null), new l0(k10Var, (byte) 25));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        alertDialog$Builder.a.show();
                        return;
                    } else if (d55Var.e.bid_date > 0 && !d55Var.f()) {
                        i10 i10Var = new i10(context2, krdVar, null, d55Var);
                        i10Var.h2 = d85Var;
                        i10Var.show();
                        return;
                    } else {
                        new t10(context2, krdVar, j2, d55Var.d, d85Var).show();
                        return;
                    }
                }
                return;
            case 2:
                wg5 wg5Var = (wg5) obj5;
                qhe qheVar = (qhe) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null && (bool instanceof TLRPC.TL_boolTrue)) {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i8 = this.c;
                    if (optBoolean) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.session_id = j4;
                        wg5Var.f.sendRequestTyped(tLMethod2, new oc((byte) 0), new mg5(wg5Var, qheVar, j4, i8, (byte) 1));
                        return;
                    }
                    wg5Var.d(i8, j4, qheVar);
                    return;
                }
                qheVar.a(wg5.z(tL_error2, "submitResponse"));
                return;
            case 3:
                lh9 lh9Var = (lh9) obj5;
                kh9 kh9Var = (kh9) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (lh9Var.x == ((int[]) obj4)[0]) {
                    lh9Var.x = 0;
                }
                if (kh9Var != null && lh9.h(i5).get(j) == kh9Var) {
                    if (tL_error3 == null) {
                        kh9Var.b = SystemClock.elapsedRealtime();
                    } else {
                        lh9.h(i5).remove(j);
                    }
                }
                if (tL_error3 != null) {
                    mk4.d("QrShare: setShareTheme " + tL_error3.text);
                    if (!lh9Var.I) {
                        vh9 vh9Var = lh9Var.b;
                        vh9Var.getClass();
                        vh9Var.d1(2131232451, qo6.M0(2131751028, null), null);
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
                HashMap hashMap = uge.b;
                hashMap.remove(str3);
                int i9 = this.c;
                long e = uge.e(i9, str4);
                long j5 = this.d;
                if (e == j5) {
                    if (tLObject instanceof zjc) {
                        uge.a(i9, str4);
                        String a0 = qo6.a0(null, null, 2131750428, "@" + str4, str5);
                        WeakReference weakReference = tge.c;
                        if (weakReference == null) {
                            wz4Var = null;
                        } else {
                            wz4Var = (wz4) weakReference.get();
                        }
                        if (wz4Var != null && wz4Var.isShowing() && !wz4Var.L && str4.equalsIgnoreCase(tge.d) && i9 == mfe.w0) {
                            WeakReference weakReference2 = tge.e;
                            if (weakReference2 != null) {
                                rgeVar = (rge) weakReference2.get();
                            }
                            if (rgeVar != null && rgeVar.c == wz4Var && rgeVar.l) {
                                rgeVar.n.run();
                            }
                            tge.i(i9, wz4Var, str4, j5, a0);
                            return;
                        }
                        w50.w(a0, tge.k(), 2131623990, 36);
                        return;
                    } else if (tL_error4 != null && (str = tL_error4.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        long intValue = Utilities.z(tL_error4.text).intValue() * 1000;
                        hashMap.put(str3, Long.valueOf(SystemClock.elapsedRealtime() + intValue));
                        uge.f(i9, intValue, str4, 0);
                        return;
                    } else if (tL_error4 != null) {
                        uge.a(i9, str4);
                        tge.j(tge.k(), tL_error4.text);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public hi(wg5 wg5Var, qhe qheVar, JSONObject jSONObject, long j, int i) {
        this.e = wg5Var;
        this.b = qheVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public hi(lh9 lh9Var, int[] iArr, kh9 kh9Var, int i, long j) {
        this.e = lh9Var;
        this.b = iArr;
        this.f = kh9Var;
        this.c = i;
        this.d = j;
    }

    public hi(Context context, krd krdVar, int i, long j, d85 d85Var) {
        this.b = context;
        this.e = krdVar;
        this.c = i;
        this.d = j;
        this.f = d85Var;
    }

    public hi(String str, int i, String str2, String str3, long j) {
        this.e = str;
        this.c = i;
        this.b = str2;
        this.d = j;
        this.f = str3;
    }
}
