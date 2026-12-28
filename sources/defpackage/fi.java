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
public final class fi implements w7f {
    public final byte a = 0;
    public final Object b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public fi(int i, long j, x73 x73Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = x73Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        int i2;
        TLObject O0;
        TLObject O02;
        int i3;
        String str;
        wv4 wv4Var;
        byte b = this.a;
        int i4 = 5;
        long j = this.d;
        int i5 = this.c;
        d7f d7fVar = null;
        Object obj3 = this.f;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                TLRPC.Photo photo = (TLRPC.Photo) obj5;
                Context context = (Context) obj4;
                x73 x73Var = (x73) obj3;
                Integer num = (Integer) obj;
                String str2 = (String) obj2;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gj7.w1(i5).n1(j);
                f6c f6cVar = new f6c((byte) 0);
                f6cVar.id = photo.id;
                f6cVar.file_reference = photo.file_reference;
                f6cVar.access_hash = photo.access_hash;
                tLMethod.photo_id = f6cVar;
                tLMethod.message = "";
                if (num.intValue() == 0) {
                    tLMethod.reason = nlc.inputReportReasonSpam;
                } else if (num.intValue() == 1) {
                    tLMethod.reason = nlc.inputReportReasonViolence;
                } else if (num.intValue() == 2) {
                    tLMethod.reason = nlc.inputReportReasonChildAbuse;
                } else if (num.intValue() == 5) {
                    tLMethod.reason = nlc.inputReportReasonPornography;
                } else if (num.intValue() == 3) {
                    tLMethod.reason = nlc.inputReportReasonIllegalDrugs;
                } else if (num.intValue() == 4) {
                    tLMethod.reason = nlc.inputReportReasonPersonalDetails;
                }
                ConnectionsManager.getInstance(i5).sendRequest(tLMethod, null);
                new u41(h31.a(context), x73Var).E(x73Var).j();
                return;
            case 1:
                Context context2 = (Context) obj4;
                wie wieVar = (wie) obj5;
                b45 b45Var = (b45) obj3;
                c15 c15Var = (c15) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (c15Var != null) {
                    int i6 = this.c;
                    b6f.h(i6);
                    long n = fj3.n(c15Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        v00 v00Var = new v00(context2, i6, c15Var, j2, b45Var);
                        if (i2 >= 0) {
                            O0 = gj7.w1(i6).b2(Long.valueOf(n));
                        } else {
                            O0 = gj7.w1(i6).O0(Long.valueOf(-n));
                        }
                        if (i >= 0) {
                            O02 = gj7.w1(i6).b2(Long.valueOf(j2));
                        } else {
                            O02 = gj7.w1(i6).O0(Long.valueOf(-j2));
                        }
                        LinearLayout j3 = g59.j(context2, 1);
                        j3.addView(new b3b(context2, O0, O02), nqh.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        yv7.i(textView);
                        textView.setText(ki6.M0(2131750185, null));
                        int i7 = aje.d5;
                        rh4.w(textView, i7, wieVar, 1, 20.0f);
                        if (ki6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        textView.setGravity(i3);
                        if (!ki6.a0) {
                            i4 = 3;
                        }
                        j3.addView(textView, nqh.d(-2, -2.0f, i4 | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        cke.X(textView2, i7, wieVar);
                        textView2.setTextSize(1, 16.0f);
                        g59.q(null, null, 2131750184, new Object[]{fj3.s(n), fj3.s(j2)}, textView2);
                        j3.addView(textView2, nqh.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(ki6.M0(2131751694, null), new l0(v00Var, (byte) 25));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        alertDialog$Builder.a.show();
                        return;
                    } else if (c15Var.e.bid_date > 0 && !c15Var.f()) {
                        t00 t00Var = new t00(context2, wieVar, null, c15Var);
                        t00Var.h2 = b45Var;
                        t00Var.show();
                        return;
                    } else {
                        new e10(context2, wieVar, j2, c15Var.d, b45Var).show();
                        return;
                    }
                }
                return;
            case 2:
                sc5 sc5Var = (sc5) obj5;
                d8f d8fVar = (d8f) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null && emb.d(hqb.boolTrue, tLEnumObject)) {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i8 = this.c;
                    if (optBoolean) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.session_id = j4;
                        sc5Var.f.sendRequestTyped(tLMethod2, new lc((byte) 0), new hc5(sc5Var, d8fVar, j4, i8, (byte) 1));
                        return;
                    }
                    sc5Var.d(i8, j4, d8fVar);
                    return;
                }
                d8fVar.a(sc5.z(tL_error2, "submitResponse"));
                return;
            case 3:
                m89 m89Var = (m89) obj5;
                l89 l89Var = (l89) obj3;
                TLEnumObject tLEnumObject2 = (TLEnumObject) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (m89Var.x == ((int[]) obj4)[0]) {
                    m89Var.x = 0;
                }
                if (l89Var != null && m89.h(i5).get(j) == l89Var) {
                    if (tL_error3 == null) {
                        l89Var.b = SystemClock.elapsedRealtime();
                    } else {
                        m89.h(i5).remove(j);
                    }
                }
                if (tL_error3 != null) {
                    tg4.d("QrShare: setShareTheme " + tL_error3.text);
                    if (!m89Var.I) {
                        w89 w89Var = m89Var.b;
                        w89Var.getClass();
                        w89Var.d1(2131232451, ki6.M0(2131751028, null), null);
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
                HashMap hashMap = h7f.b;
                hashMap.remove(str3);
                int i9 = this.c;
                long e = h7f.e(i9, str4);
                long j5 = this.d;
                if (e == j5) {
                    if (tLObject instanceof h8d) {
                        h7f.a(i9, str4);
                        String a0 = ki6.a0(null, null, 2131750428, "@" + str4, str5);
                        WeakReference weakReference = f7f.c;
                        if (weakReference == null) {
                            wv4Var = null;
                        } else {
                            wv4Var = (wv4) weakReference.get();
                        }
                        if (wv4Var != null && wv4Var.isShowing() && !wv4Var.L && str4.equalsIgnoreCase(f7f.d) && i9 == b6f.w0) {
                            WeakReference weakReference2 = f7f.e;
                            if (weakReference2 != null) {
                                d7fVar = (d7f) weakReference2.get();
                            }
                            if (d7fVar != null && d7fVar.c == wv4Var && d7fVar.l) {
                                d7fVar.n.run();
                            }
                            f7f.i(i9, wv4Var, str4, j5, a0);
                            return;
                        }
                        h50.w(a0, f7f.k(), 2131623990, 36);
                        return;
                    } else if (tL_error4 != null && (str = tL_error4.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        long intValue = Utilities.A(tL_error4.text).intValue() * 1000;
                        hashMap.put(str3, Long.valueOf(SystemClock.elapsedRealtime() + intValue));
                        h7f.f(i9, intValue, str4, 0);
                        return;
                    } else if (tL_error4 != null) {
                        h7f.a(i9, str4);
                        f7f.j(f7f.k(), tL_error4.text);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public fi(sc5 sc5Var, d8f d8fVar, JSONObject jSONObject, long j, int i) {
        this.e = sc5Var;
        this.b = d8fVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public fi(m89 m89Var, int[] iArr, l89 l89Var, int i, long j) {
        this.e = m89Var;
        this.b = iArr;
        this.f = l89Var;
        this.c = i;
        this.d = j;
    }

    public fi(Context context, wie wieVar, int i, long j, b45 b45Var) {
        this.b = context;
        this.e = wieVar;
        this.c = i;
        this.d = j;
        this.f = b45Var;
    }

    public fi(String str, int i, String str2, String str3, long j) {
        this.e = str;
        this.c = i;
        this.b = str2;
        this.d = j;
        this.f = str3;
    }
}
