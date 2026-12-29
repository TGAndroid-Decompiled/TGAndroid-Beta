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
public final class sb5 implements Runnable {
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

    public sb5(et1 et1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, x3f x3fVar, m8 m8Var, ArrayList arrayList2) {
        this.a = (byte) 5;
        this.b = et1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = x3fVar;
        this.s = m8Var;
        this.f = arrayList2;
    }

    @Override
    public final void run() {
        String str;
        boolean z;
        p07 p07Var;
        long X;
        boolean z2;
        boolean z3;
        boolean z4;
        View view;
        String B0;
        m07 m07Var = null;
        boolean z5 = false;
        switch (this.a) {
            case 0:
                uc5 uc5Var = (uc5) this.b;
                pa5 pa5Var = (pa5) this.h;
                lvc lvcVar = (lvc) this.e;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                JSONArray jSONArray = (JSONArray) this.n;
                j2d j2dVar = (j2d) this.r;
                cmd cmdVar = (cmd) this.s;
                kg2 kg2Var = (kg2) this.f;
                uc5Var.getClass();
                try {
                    nm.h3(new qg7((Object) uc5Var, str2, (Object) bArr, (Object) uc5.s(pa5Var, lvcVar, str2, bArr, jSONArray, j2dVar.domain, null, cmdVar, uc5Var.f.getCurrentTime()), (Object) kg2Var, (Object) lvcVar, (byte) 16));
                    return;
                } catch (Exception e) {
                    kg2Var.a(null, uc5.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final uc5 uc5Var2 = (uc5) this.b;
                final String str3 = (String) this.c;
                final byte[] bArr2 = (byte[]) this.d;
                final lvc lvcVar2 = (lvc) this.e;
                String str4 = (String) ((zzf) this.s).b;
                final kg2 kg2Var2 = (kg2) this.f;
                final pa5 pa5Var2 = (pa5) this.h;
                final JSONArray jSONArray2 = (JSONArray) this.n;
                final j2d j2dVar2 = (j2d) this.r;
                c cVar = uc5Var2.b;
                if (TextUtils.equals(str3, cVar.A()) && Arrays.equals(bArr2, cVar.G()) && ((str = lvcVar2.client_id) == null || str4.equalsIgnoreCase(str))) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.session_id = lvcVar2.id;
                    tLMethod.client_id = str4;
                    uc5Var2.f.sendRequestTyped(tLMethod, new lc((byte) 0), new nbf() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            uc5 uc5Var3 = uc5.this;
                            kg2 kg2Var3 = kg2Var2;
                            pa5 pa5Var3 = pa5Var2;
                            lvc lvcVar3 = lvcVar2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            j2d j2dVar3 = j2dVar2;
                            cmd cmdVar2 = (cmd) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            uc5Var3.getClass();
                            if (tL_error == null && cmdVar2 != null) {
                                Utilities.e.b(new sb5(uc5Var3, pa5Var3, lvcVar3, str5, bArr3, jSONArray3, j2dVar3, cmdVar2, kg2Var3, (byte) 0));
                            } else {
                                kg2Var3.a(null, uc5.z(tL_error, "registerKey"));
                            }
                        }
                    });
                    return;
                }
                kg2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
                return;
            case 2:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.b;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.n;
                ArrayList arrayList3 = (ArrayList) this.r;
                ArrayList arrayList4 = (ArrayList) this.s;
                ArrayList arrayList5 = (ArrayList) this.f;
                notificationsCustomSettingsActivity.getMessagesController().o4((ArrayList) this.h, true);
                notificationsCustomSettingsActivity.getMessagesController().h4((ArrayList) this.e, true);
                notificationsCustomSettingsActivity.getMessagesController().l4((ArrayList) this.c);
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
                j2d j2dVar3 = (j2d) this.r;
                dz0 dz0Var = (dz0) this.b;
                dz0[] dz0VarArr = (dz0[]) this.h;
                Context context = (Context) this.e;
                int[] iArr = (int[]) this.c;
                ule uleVar = (ule) this.d;
                boolean[] zArr = (boolean[]) this.n;
                rbc[] rbcVarArr = (rbc[]) this.s;
                pg pgVar = (pg) this.f;
                if (!j2dVar3.request_wallet) {
                    n08.a = dz0Var;
                    dz0Var.show();
                    return;
                }
                kt7 D = uc5.D(context, iArr[0], null, j2dVar3, uleVar, new ic5(dz0VarArr, zArr, rbcVarArr, j2dVar3, dz0Var, pgVar, (byte) 5), new lv7(dz0VarArr, zArr, (byte) 12));
                dz0VarArr[0] = D;
                n08.a = D;
                return;
            case 4:
                File file = (File) this.b;
                qz9 qz9Var = (qz9) this.h;
                h1f[] h1fVarArr = (h1f[]) this.e;
                HandlerThread handlerThread = (HandlerThread) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) this.n;
                File file2 = (File) this.r;
                Handler handler = (Handler) this.s;
                qx9 qx9Var = (qx9) this.f;
                try {
                    Uri fromFile = Uri.fromFile(file);
                    u07 u07Var = u07.g;
                    i07 i07Var = new i07();
                    l07 l07Var = new l07();
                    List list = Collections.EMPTY_LIST;
                    yr4 yr4Var = fv5.b;
                    gj9 gj9Var = gj9.e;
                    n07 n07Var = new n07();
                    q07 q07Var = q07.d;
                    if (l07Var.b != null && l07Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    wyh.q(z);
                    if (fromFile != null) {
                        if (l07Var.a != null) {
                            m07Var = new m07(l07Var);
                        }
                        p07Var = new p07(fromFile, null, m07Var, null, list, null, gj9Var, -9223372036854775807L);
                    } else {
                        p07Var = null;
                    }
                    u07 u07Var2 = new u07("", new j07(i07Var), p07Var, new o07(n07Var), c17.M, q07Var);
                    ?? obj = new Object();
                    obj.a = u07Var2;
                    p07 p07Var2 = u07Var2.b;
                    if (p07Var2 == null) {
                        X = -9223372036854775807L;
                    } else {
                        X = lbf.X(p07Var2.h);
                    }
                    obj.d = X;
                    obj.e = -2147483647;
                    obj.f = ry3.c;
                    obj.g = fm5.d;
                    yr4 yr4Var2 = fv5.b;
                    obj.h = gj9.e;
                    obj.f = new ry3(Collections.EMPTY_LIST, Collections.singletonList(new px9(qz9Var, 0L, true)));
                    ky3 ky3Var = new ky3(obj);
                    f1f f1fVar = new f1f(a.b);
                    Looper looper = handlerThread.getLooper();
                    f1fVar.l = looper;
                    df6 df6Var = f1fVar.g;
                    irb irbVar = df6Var.a;
                    bf6 bf6Var = df6Var.d;
                    if (irbVar == null && bf6Var != null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    wyh.q(z2);
                    f1fVar.g = new df6(df6Var.e, looper, looper.getThread(), irbVar, bf6Var, df6Var.j);
                    String n = xn7.n("video/avc");
                    wyh.h(xn7.m(n), "Not a video MIME type: %s", n);
                    f1fVar.b = n;
                    f1fVar.g.a(new rx9(zArr2, countDownLatch));
                    h1f a = f1fVar.a();
                    h1fVarArr[0] = a;
                    a.e(ky3Var, file2.getAbsolutePath());
                    handler.post(qx9Var);
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    countDownLatch.countDown();
                    return;
                }
            default:
                final et1 et1Var = (et1) this.b;
                boolean[] zArr3 = (boolean[]) this.h;
                String str5 = (String) this.c;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ArrayList arrayList6 = (ArrayList) this.d;
                String str6 = (String) this.n;
                final x3f x3fVar = (x3f) this.r;
                final m8 m8Var = (m8) this.s;
                ArrayList arrayList7 = (ArrayList) this.f;
                if (!zArr3[0]) {
                    if (str5 != null && (B0 = h2f.B0(h2f.H0(str5, null, null))) != null) {
                        a8 a8Var = new a8(2, et1Var.d, et1Var.getContext(), false, false);
                        a8Var.setChecked(true);
                        a8Var.setText(B0);
                        linearLayout.addView(a8Var);
                    }
                    int size = arrayList6.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        p3f p3fVar = (p3f) arrayList6.get(i2);
                        final String str7 = p3fVar.a;
                        if (TextUtils.equals(str7, str6)) {
                            i2 = i3;
                        } else {
                            a8 a8Var2 = new a8(2, et1Var.d, et1Var.getContext(), false, false);
                            if (str5 != null && str5.equals(str7)) {
                                z4 = z5 ? 1 : 0;
                                z5 = true;
                            } else {
                                z4 = z5 ? 1 : 0;
                            }
                            a8Var2.setChecked(z5);
                            a8Var2.setText(p3fVar.b);
                            if (!z5) {
                                view = a8Var2;
                                view.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view2) {
                                        byte b = r5;
                                        m8 m8Var2 = m8Var;
                                        String str8 = str7;
                                        x3f x3fVar2 = x3fVar;
                                        et1 et1Var2 = et1Var;
                                        switch (b) {
                                            case 0:
                                                x3fVar2.S(et1Var2.b, str8);
                                                m8Var2.d(true);
                                                et1Var2.b();
                                                return;
                                            default:
                                                x3fVar2.S(et1Var2.b, str8);
                                                m8Var2.d(true);
                                                et1Var2.b();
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
                    linearLayout.addView(new j8(et1Var.getContext(), et1Var.d), euh.o(-1, 8));
                    int size2 = arrayList7.size();
                    int i5 = i4;
                    while (i5 < size2) {
                        Object obj2 = arrayList7.get(i5);
                        i5++;
                        p3f p3fVar2 = (p3f) obj2;
                        final String str8 = p3fVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            if (str5 != null && str5.equals(str8)) {
                                z3 = 1;
                            } else {
                                z3 = i4;
                            }
                            a8 a8Var3 = new a8(2, et1Var.d, et1Var.getContext(), false, false);
                            a8Var3.setChecked(z3);
                            a8Var3.setText(p3fVar2.b);
                            if (z3 == 0) {
                                a8Var3.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view2) {
                                        byte b = r5;
                                        m8 m8Var2 = m8Var;
                                        String str82 = str8;
                                        x3f x3fVar2 = x3fVar;
                                        et1 et1Var2 = et1Var;
                                        switch (b) {
                                            case 0:
                                                x3fVar2.S(et1Var2.b, str82);
                                                m8Var2.d(true);
                                                et1Var2.b();
                                                return;
                                            default:
                                                x3fVar2.S(et1Var2.b, str82);
                                                m8Var2.d(true);
                                                et1Var2.b();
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

    public sb5(uc5 uc5Var, String str, byte[] bArr, lvc lvcVar, zzf zzfVar, kg2 kg2Var, pa5 pa5Var, JSONArray jSONArray, j2d j2dVar) {
        this.a = (byte) 1;
        this.b = uc5Var;
        this.c = str;
        this.d = bArr;
        this.e = lvcVar;
        this.s = zzfVar;
        this.f = kg2Var;
        this.h = pa5Var;
        this.n = jSONArray;
        this.r = j2dVar;
    }

    public sb5(j2d j2dVar, dz0 dz0Var, dz0[] dz0VarArr, Context context, int[] iArr, ule uleVar, boolean[] zArr, rbc[] rbcVarArr, pg pgVar) {
        this.a = (byte) 3;
        this.r = j2dVar;
        this.b = dz0Var;
        this.h = dz0VarArr;
        this.e = context;
        this.c = iArr;
        this.d = uleVar;
        this.n = zArr;
        this.s = rbcVarArr;
        this.f = pgVar;
    }

    public sb5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, byte b) {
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
