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
public final class ii implements rjf {
    public final byte a = 0;
    public final Object b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public ii(int i, long j, j63 j63Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = j63Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        int i2;
        TLObject O0;
        TLObject O02;
        int i3;
        String str;
        jt4 jt4Var;
        byte b = this.a;
        int i4 = 5;
        long j = this.d;
        int i5 = this.c;
        zif zifVar = null;
        Object obj3 = this.f;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                TLRPC.Photo photo = (TLRPC.Photo) obj5;
                Context context = (Context) obj4;
                j63 j63Var = (j63) obj3;
                Integer num = (Integer) obj;
                String str2 = (String) obj2;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gg7.w1(i5).n1(j);
                x4c x4cVar = new x4c((byte) 0);
                x4cVar.id = photo.id;
                x4cVar.file_reference = photo.file_reference;
                x4cVar.access_hash = photo.access_hash;
                tLMethod.photo_id = x4cVar;
                tLMethod.message = "";
                if (num.intValue() == 0) {
                    tLMethod.reason = irc.inputReportReasonSpam;
                } else if (num.intValue() == 1) {
                    tLMethod.reason = irc.inputReportReasonViolence;
                } else if (num.intValue() == 2) {
                    tLMethod.reason = irc.inputReportReasonChildAbuse;
                } else if (num.intValue() == 5) {
                    tLMethod.reason = irc.inputReportReasonPornography;
                } else if (num.intValue() == 3) {
                    tLMethod.reason = irc.inputReportReasonIllegalDrugs;
                } else if (num.intValue() == 4) {
                    tLMethod.reason = irc.inputReportReasonPersonalDetails;
                }
                ConnectionsManager.getInstance(i5).sendRequest(tLMethod, null);
                new j41(w21.a(context), j63Var).E(j63Var).j();
                return;
            case 1:
                Context context2 = (Context) obj4;
                wue wueVar = (wue) obj5;
                k15 k15Var = (k15) obj3;
                ny4 ny4Var = (ny4) obj;
                jxb jxbVar = (jxb) obj2;
                if (ny4Var != null) {
                    int i6 = this.c;
                    zhf.h(i6);
                    long n = nth.n(ny4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        t00 t00Var = new t00(context2, i6, ny4Var, j2, k15Var);
                        if (i2 >= 0) {
                            O0 = gg7.w1(i6).b2(Long.valueOf(n));
                        } else {
                            O0 = gg7.w1(i6).O0(Long.valueOf(-n));
                        }
                        if (i >= 0) {
                            O02 = gg7.w1(i6).b2(Long.valueOf(j2));
                        } else {
                            O02 = gg7.w1(i6).O0(Long.valueOf(-j2));
                        }
                        LinearLayout j3 = dd8.j(context2, 1);
                        j3.addView(new yxa(context2, O0, O02), g2i.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        ws7.i(textView);
                        textView.setText(rf6.M0(2131750185, null));
                        int i7 = ave.d5;
                        of4.x(textView, i7, wueVar, 1, 20.0f);
                        if (rf6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        textView.setGravity(i3);
                        if (!rf6.a0) {
                            i4 = 3;
                        }
                        j3.addView(textView, g2i.d(-2, -2.0f, i4 | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        bwe.X(textView2, i7, wueVar);
                        textView2.setTextSize(1, 16.0f);
                        dd8.p(null, null, 2131750184, new Object[]{nth.s(n), nth.s(j2)}, textView2);
                        j3.addView(textView2, g2i.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(rf6.M0(2131751694, null), new l0(t00Var, (byte) 25));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        alertDialog$Builder.a.show();
                        return;
                    } else if (ny4Var.e.bid_date > 0 && !ny4Var.f()) {
                        p00 p00Var = new p00(context2, wueVar, null, ny4Var);
                        p00Var.h2 = k15Var;
                        p00Var.show();
                        return;
                    } else {
                        new a10(context2, wueVar, j2, ny4Var.d, k15Var).show();
                        return;
                    }
                }
                return;
            case 2:
                aa5 aa5Var = (aa5) obj5;
                yjf yjfVar = (yjf) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (jxbVar2 == null && loa.d(flb.boolTrue, tLEnumObject)) {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i8 = this.c;
                    if (optBoolean) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.session_id = j4;
                        aa5Var.f.sendRequestTyped(tLMethod2, new mc((byte) 0), new p95(aa5Var, yjfVar, j4, i8, (byte) 1));
                        return;
                    }
                    aa5Var.d(i8, j4, yjfVar);
                    return;
                }
                yjfVar.a(aa5.z(jxbVar2, "submitResponse"));
                return;
            case 3:
                x49 x49Var = (x49) obj5;
                w49 w49Var = (w49) obj3;
                TLEnumObject tLEnumObject2 = (TLEnumObject) obj;
                jxb jxbVar3 = (jxb) obj2;
                if (x49Var.x == ((int[]) obj4)[0]) {
                    x49Var.x = 0;
                }
                if (w49Var != null && x49.h(i5).get(j) == w49Var) {
                    if (jxbVar3 == null) {
                        w49Var.b = SystemClock.elapsedRealtime();
                    } else {
                        x49.h(i5).remove(j);
                    }
                }
                if (jxbVar3 != null) {
                    qe4.d("QrShare: setShareTheme " + jxbVar3.text);
                    if (!x49Var.I) {
                        h59 h59Var = x49Var.b;
                        h59Var.getClass();
                        h59Var.d1(2131232451, rf6.M0(2131751028, null), null);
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
                jxb jxbVar4 = (jxb) obj2;
                HashMap hashMap = cjf.b;
                hashMap.remove(str3);
                int i9 = this.c;
                long e = cjf.e(i9, str4);
                long j5 = this.d;
                if (e == j5) {
                    if (tLObject instanceof ejd) {
                        cjf.a(i9, str4);
                        String a0 = rf6.a0(null, null, 2131750428, "@" + str4, str5);
                        WeakReference weakReference = bjf.c;
                        if (weakReference == null) {
                            jt4Var = null;
                        } else {
                            jt4Var = (jt4) weakReference.get();
                        }
                        if (jt4Var != null && jt4Var.isShowing() && !jt4Var.L && str4.equalsIgnoreCase(bjf.d) && i9 == zhf.w0) {
                            WeakReference weakReference2 = bjf.e;
                            if (weakReference2 != null) {
                                zifVar = (zif) weakReference2.get();
                            }
                            if (zifVar != null && zifVar.c == jt4Var && zifVar.l) {
                                zifVar.n.run();
                            }
                            bjf.i(i9, jt4Var, str4, j5, a0);
                            return;
                        }
                        c50.w(a0, bjf.k(), 2131623990, 36);
                        return;
                    } else if (jxbVar4 != null && (str = jxbVar4.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        long intValue = Utilities.A(jxbVar4.text).intValue() * 1000;
                        hashMap.put(str3, Long.valueOf(SystemClock.elapsedRealtime() + intValue));
                        cjf.f(i9, intValue, str4, 0);
                        return;
                    } else if (jxbVar4 != null) {
                        cjf.a(i9, str4);
                        bjf.j(bjf.k(), jxbVar4.text);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public ii(aa5 aa5Var, yjf yjfVar, JSONObject jSONObject, long j, int i) {
        this.e = aa5Var;
        this.b = yjfVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public ii(x49 x49Var, int[] iArr, w49 w49Var, int i, long j) {
        this.e = x49Var;
        this.b = iArr;
        this.f = w49Var;
        this.c = i;
        this.d = j;
    }

    public ii(Context context, wue wueVar, int i, long j, k15 k15Var) {
        this.b = context;
        this.e = wueVar;
        this.c = i;
        this.d = j;
        this.f = k15Var;
    }

    public ii(String str, int i, String str2, String str3, long j) {
        this.e = str;
        this.c = i;
        this.b = str2;
        this.d = j;
        this.f = str3;
    }
}
