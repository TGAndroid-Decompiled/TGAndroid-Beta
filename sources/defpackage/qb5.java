package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.Wallet.c;
public final class qb5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public qb5(ct1 ct1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, i0f i0fVar, m8 m8Var, ArrayList arrayList2) {
        this.a = (byte) 5;
        this.b = ct1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = i0fVar;
        this.s = m8Var;
        this.f = arrayList2;
    }

    @Override
    public final void run() {
        String str;
        boolean z;
        iz6 iz6Var;
        long X;
        boolean z2;
        boolean z3;
        boolean z4;
        View view;
        String B0;
        fz6 fz6Var = null;
        boolean z5 = false;
        switch (this.a) {
            case 0:
                sc5 sc5Var = (sc5) this.b;
                oa5 oa5Var = (oa5) this.h;
                ssc sscVar = (ssc) this.e;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                JSONArray jSONArray = (JSONArray) this.n;
                pzc pzcVar = (pzc) this.r;
                ijd ijdVar = (ijd) this.s;
                jg2 jg2Var = (jg2) this.f;
                sc5Var.getClass();
                try {
                    nm.h3(new jf7((Object) sc5Var, str2, (Object) bArr, (Object) sc5.s(oa5Var, sscVar, str2, bArr, jSONArray, pzcVar.domain, null, ijdVar, sc5Var.f.getCurrentTime()), (Object) jg2Var, (Object) sscVar, (byte) 16));
                    return;
                } catch (Exception e) {
                    jg2Var.a(null, sc5.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final sc5 sc5Var2 = (sc5) this.b;
                final String str3 = (String) this.c;
                final byte[] bArr2 = (byte[]) this.d;
                final ssc sscVar2 = (ssc) this.e;
                String str4 = (String) ((ewf) this.s).b;
                final jg2 jg2Var2 = (jg2) this.f;
                final oa5 oa5Var2 = (oa5) this.h;
                final JSONArray jSONArray2 = (JSONArray) this.n;
                final pzc pzcVar2 = (pzc) this.r;
                c cVar = sc5Var2.b;
                if (TextUtils.equals(str3, cVar.A()) && Arrays.equals(bArr2, cVar.G()) && ((str = sscVar2.client_id) == null || str4.equalsIgnoreCase(str))) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.session_id = sscVar2.id;
                    tLMethod.client_id = str4;
                    sc5Var2.f.sendRequestTyped(tLMethod, new lc((byte) 0), new w7f() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            sc5 sc5Var3 = sc5.this;
                            jg2 jg2Var3 = jg2Var2;
                            oa5 oa5Var3 = oa5Var2;
                            ssc sscVar3 = sscVar2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            pzc pzcVar3 = pzcVar2;
                            ijd ijdVar2 = (ijd) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            sc5Var3.getClass();
                            if (tL_error == null && ijdVar2 != null) {
                                Utilities.e.b(new qb5(sc5Var3, oa5Var3, sscVar3, str5, bArr3, jSONArray3, pzcVar3, ijdVar2, jg2Var3, (byte) 0));
                            } else {
                                jg2Var3.a(null, sc5.z(tL_error, "registerKey"));
                            }
                        }
                    });
                    return;
                }
                jg2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
                return;
            case 2:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.b;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.n;
                ArrayList arrayList3 = (ArrayList) this.r;
                ArrayList arrayList4 = (ArrayList) this.s;
                ArrayList arrayList5 = (ArrayList) this.f;
                notificationsCustomSettingsActivity.getMessagesController().q4((ArrayList) this.h, true);
                notificationsCustomSettingsActivity.getMessagesController().j4((ArrayList) this.e, true);
                notificationsCustomSettingsActivity.getMessagesController().n4((ArrayList) this.c);
                int i = notificationsCustomSettingsActivity.s;
                if (i == 1) {
                    notificationsCustomSettingsActivity.x = arrayList;
                } else if (i == 0) {
                    notificationsCustomSettingsActivity.x = arrayList2;
                } else if (i == 3) {
                    notificationsCustomSettingsActivity.x = arrayList3;
                    notificationsCustomSettingsActivity.w = arrayList4;
                } else {
                    notificationsCustomSettingsActivity.x = arrayList5;
                }
                notificationsCustomSettingsActivity.y0(true);
                return;
            case 3:
                pzc pzcVar3 = (pzc) this.r;
                dz0 dz0Var = (dz0) this.b;
                dz0[] dz0VarArr = (dz0[]) this.h;
                Context context = (Context) this.e;
                int[] iArr = (int[]) this.c;
                wie wieVar = (wie) this.d;
                boolean[] zArr = (boolean[]) this.n;
                a9c[] a9cVarArr = (a9c[]) this.s;
                pg pgVar = (pg) this.f;
                if (!pzcVar3.request_wallet) {
                    hz7.a = dz0Var;
                    dz0Var.show();
                    return;
                }
                fs7 D = sc5.D(context, iArr[0], null, pzcVar3, wieVar, new gc5(dz0VarArr, zArr, a9cVarArr, pzcVar3, dz0Var, pgVar, (byte) 5), new wu7(dz0VarArr, zArr, (byte) 9));
                dz0VarArr[0] = D;
                hz7.a = D;
                return;
            case 4:
                File file = (File) this.b;
                xx9 xx9Var = (xx9) this.h;
                eye[] eyeVarArr = (eye[]) this.e;
                HandlerThread handlerThread = (HandlerThread) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) this.n;
                File file2 = (File) this.r;
                Handler handler = (Handler) this.s;
                wv9 wv9Var = (wv9) this.f;
                try {
                    Uri fromFile = Uri.fromFile(file);
                    nz6 nz6Var = nz6.g;
                    bz6 bz6Var = new bz6();
                    ez6 ez6Var = new ez6();
                    List list = Collections.EMPTY_LIST;
                    xr4 xr4Var = dv5.b;
                    oh9 oh9Var = oh9.e;
                    gz6 gz6Var = new gz6();
                    jz6 jz6Var = jz6.d;
                    if (ez6Var.b != null && ez6Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    evh.q(z);
                    if (fromFile != null) {
                        if (ez6Var.a != null) {
                            fz6Var = new fz6(ez6Var);
                        }
                        iz6Var = new iz6(fromFile, null, fz6Var, null, list, null, oh9Var, -9223372036854775807L);
                    } else {
                        iz6Var = null;
                    }
                    nz6 nz6Var2 = new nz6("", new cz6(bz6Var), iz6Var, new hz6(gz6Var), vz6.M, jz6Var);
                    ?? obj = new Object();
                    obj.a = nz6Var2;
                    iz6 iz6Var2 = nz6Var2.b;
                    if (iz6Var2 == null) {
                        X = -9223372036854775807L;
                    } else {
                        X = t7f.X(iz6Var2.h);
                    }
                    obj.d = X;
                    obj.e = -2147483647;
                    obj.f = qy3.c;
                    obj.g = dm5.d;
                    xr4 xr4Var2 = dv5.b;
                    obj.h = oh9.e;
                    obj.f = new qy3(Collections.EMPTY_LIST, Collections.singletonList(new vv9(xx9Var, 0L, true)));
                    jy3 jy3Var = new jy3(obj);
                    cye cyeVar = new cye(a.b);
                    Looper looper = handlerThread.getLooper();
                    cyeVar.l = looper;
                    ze6 ze6Var = cyeVar.g;
                    apb apbVar = ze6Var.a;
                    xe6 xe6Var = ze6Var.d;
                    if (apbVar == null && xe6Var != null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    evh.q(z2);
                    cyeVar.g = new ze6(ze6Var.e, looper, looper.getThread(), apbVar, xe6Var, ze6Var.j);
                    String n = sm7.n("video/avc");
                    evh.h(sm7.m(n), "Not a video MIME type: %s", n);
                    cyeVar.b = n;
                    cyeVar.g.a(new xv9(zArr2, countDownLatch));
                    eye a = cyeVar.a();
                    eyeVarArr[0] = a;
                    a.e(jy3Var, file2.getAbsolutePath());
                    handler.post(wv9Var);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    countDownLatch.countDown();
                    return;
                }
            default:
                final ct1 ct1Var = (ct1) this.b;
                boolean[] zArr3 = (boolean[]) this.h;
                String str5 = (String) this.c;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ArrayList arrayList6 = (ArrayList) this.d;
                String str6 = (String) this.n;
                final i0f i0fVar = (i0f) this.r;
                final m8 m8Var = (m8) this.s;
                ArrayList arrayList7 = (ArrayList) this.f;
                if (!zArr3[0]) {
                    if (str5 != null && (B0 = yye.B0(yye.G0(str5, null, null))) != null) {
                        a8 a8Var = new a8(2, ct1Var.d, ct1Var.getContext(), false, false);
                        a8Var.setChecked(true);
                        a8Var.setText(B0);
                        linearLayout.addView(a8Var);
                    }
                    int size = arrayList6.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        a0f a0fVar = (a0f) arrayList6.get(i2);
                        final String str7 = a0fVar.a;
                        if (TextUtils.equals(str7, str6)) {
                            i2 = i3;
                        } else {
                            a8 a8Var2 = new a8(2, ct1Var.d, ct1Var.getContext(), false, false);
                            if (str5 != null && str5.equals(str7)) {
                                z4 = z5 ? 1 : 0;
                                z5 = true;
                            } else {
                                z4 = z5 ? 1 : 0;
                            }
                            a8Var2.setChecked(z5);
                            a8Var2.setText(a0fVar.b);
                            if (!z5) {
                                view = a8Var2;
                                view.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view2) {
                                        byte b = r5;
                                        m8 m8Var2 = m8Var;
                                        String str8 = str7;
                                        i0f i0fVar2 = i0fVar;
                                        ct1 ct1Var2 = ct1Var;
                                        switch (b) {
                                            case 0:
                                                i0fVar2.K(ct1Var2.b, str8);
                                                m8Var2.d(true);
                                                ct1Var2.b();
                                                return;
                                            default:
                                                i0fVar2.K(ct1Var2.b, str8);
                                                m8Var2.d(true);
                                                ct1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            } else {
                                view = a8Var2;
                            }
                            linearLayout.addView(view);
                            i2 = i3;
                            z5 = z4;
                        }
                    }
                    int i4 = z5 ? 1 : 0;
                    linearLayout.addView(new j8(ct1Var.getContext(), ct1Var.d), nqh.o(-1, 8));
                    int size2 = arrayList7.size();
                    int i5 = i4;
                    while (i5 < size2) {
                        Object obj2 = arrayList7.get(i5);
                        i5++;
                        a0f a0fVar2 = (a0f) obj2;
                        final String str8 = a0fVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            if (str5 != null && str5.equals(str8)) {
                                z3 = 1;
                            } else {
                                z3 = i4;
                            }
                            a8 a8Var3 = new a8(2, ct1Var.d, ct1Var.getContext(), false, false);
                            a8Var3.setChecked(z3);
                            a8Var3.setText(a0fVar2.b);
                            if (z3 == 0) {
                                a8Var3.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view2) {
                                        byte b = r5;
                                        m8 m8Var2 = m8Var;
                                        String str82 = str8;
                                        i0f i0fVar2 = i0fVar;
                                        ct1 ct1Var2 = ct1Var;
                                        switch (b) {
                                            case 0:
                                                i0fVar2.K(ct1Var2.b, str82);
                                                m8Var2.d(true);
                                                ct1Var2.b();
                                                return;
                                            default:
                                                i0fVar2.K(ct1Var2.b, str82);
                                                m8Var2.d(true);
                                                ct1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(a8Var3);
                        }
                    }
                    zArr3[i4] = true;
                    return;
                }
                return;
        }
    }

    public qb5(sc5 sc5Var, String str, byte[] bArr, ssc sscVar, ewf ewfVar, jg2 jg2Var, oa5 oa5Var, JSONArray jSONArray, pzc pzcVar) {
        this.a = (byte) 1;
        this.b = sc5Var;
        this.c = str;
        this.d = bArr;
        this.e = sscVar;
        this.s = ewfVar;
        this.f = jg2Var;
        this.h = oa5Var;
        this.n = jSONArray;
        this.r = pzcVar;
    }

    public qb5(pzc pzcVar, dz0 dz0Var, dz0[] dz0VarArr, Context context, int[] iArr, wie wieVar, boolean[] zArr, a9c[] a9cVarArr, pg pgVar) {
        this.a = (byte) 3;
        this.r = pzcVar;
        this.b = dz0Var;
        this.h = dz0VarArr;
        this.e = context;
        this.c = iArr;
        this.d = wieVar;
        this.n = zArr;
        this.s = a9cVarArr;
        this.f = pgVar;
    }

    public qb5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, byte b) {
        this.a = b;
        this.b = obj;
        this.h = obj2;
        this.e = obj3;
        this.c = obj4;
        this.d = obj5;
        this.n = obj6;
        this.r = obj7;
        this.s = obj8;
        this.f = obj9;
    }
}
