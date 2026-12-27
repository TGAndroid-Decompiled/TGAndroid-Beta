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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.Wallet.c;
public final class vf5 implements Runnable {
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

    public vf5(qu1 qu1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, l9e l9eVar, o8 o8Var, ArrayList arrayList2) {
        this.a = (byte) 5;
        this.b = qu1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = l9eVar;
        this.s = o8Var;
        this.f = arrayList2;
    }

    @Override
    public final void run() {
        String str;
        boolean z;
        g67 g67Var;
        long X;
        boolean z2;
        boolean z3;
        boolean z4;
        View view;
        String B0;
        d67 d67Var = null;
        boolean z5 = false;
        switch (this.a) {
            case 0:
                wg5 wg5Var = (wg5) this.b;
                re5 re5Var = (re5) this.h;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                JSONArray jSONArray = (JSONArray) this.n;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.r;
                zqc zqcVar = (zqc) this.s;
                vi2 vi2Var = (vi2) this.f;
                wg5Var.getClass();
                try {
                    an.h3(new ul7((Object) wg5Var, str2, (Object) bArr, (Object) wg5.s(re5Var, tonconnectsession, str2, bArr, jSONArray, tL_urlAuthResultRequest.domain, null, zqcVar, wg5Var.f.getCurrentTime()), (Object) vi2Var, (Object) tonconnectsession, (byte) 15));
                    return;
                } catch (Exception e) {
                    vi2Var.a(null, wg5.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final wg5 wg5Var2 = (wg5) this.b;
                final String str3 = (String) this.c;
                final byte[] bArr2 = (byte[]) this.d;
                final TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.e;
                String str4 = (String) ((ira) this.s).b;
                final vi2 vi2Var2 = (vi2) this.f;
                final re5 re5Var2 = (re5) this.h;
                final JSONArray jSONArray2 = (JSONArray) this.n;
                final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) this.r;
                c cVar = wg5Var2.b;
                if (TextUtils.equals(str3, cVar.A()) && Arrays.equals(bArr2, cVar.G()) && ((str = tonconnectsession2.client_id) == null || str4.equalsIgnoreCase(str))) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.session_id = tonconnectsession2.id;
                    tLMethod.client_id = str4;
                    wg5Var2.f.sendRequestTyped(tLMethod, new oc((byte) 0), new jhe() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            wg5 wg5Var3 = wg5.this;
                            vi2 vi2Var3 = vi2Var2;
                            re5 re5Var3 = re5Var2;
                            TL_wallet.tonConnectSession tonconnectsession3 = tonconnectsession2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                            zqc zqcVar2 = (zqc) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            wg5Var3.getClass();
                            if (tL_error == null && zqcVar2 != null) {
                                Utilities.e.b(new vf5(wg5Var3, re5Var3, tonconnectsession3, str5, bArr3, jSONArray3, tL_urlAuthResultRequest3, zqcVar2, vi2Var3, (byte) 0));
                            } else {
                                vi2Var3.a(null, wg5.z(tL_error, "registerKey"));
                            }
                        }
                    });
                    return;
                }
                vi2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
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
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = (TLRPC.TL_urlAuthResultRequest) this.r;
                d01 d01Var = (d01) this.b;
                d01[] d01VarArr = (d01[]) this.h;
                Context context = (Context) this.e;
                int[] iArr = (int[]) this.c;
                krd krdVar = (krd) this.d;
                boolean[] zArr = (boolean[]) this.n;
                k5c[] k5cVarArr = (k5c[]) this.s;
                og ogVar = (og) this.f;
                if (!tL_urlAuthResultRequest3.request_wallet) {
                    o68.a = d01Var;
                    d01Var.show();
                    return;
                }
                lz7 D = wg5.D(context, iArr[0], null, tL_urlAuthResultRequest3, krdVar, new lg5(d01VarArr, zArr, k5cVarArr, tL_urlAuthResultRequest3, d01Var, ogVar, (byte) 5), new y18(d01VarArr, zArr, (byte) 10));
                d01VarArr[0] = D;
                o68.a = D;
                return;
            case 4:
                File file = (File) this.b;
                g7a g7aVar = (g7a) this.h;
                c7e[] c7eVarArr = (c7e[]) this.e;
                HandlerThread handlerThread = (HandlerThread) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) this.n;
                File file2 = (File) this.r;
                Handler handler = (Handler) this.s;
                e5a e5aVar = (e5a) this.f;
                try {
                    Uri fromFile = Uri.fromFile(file);
                    l67 l67Var = l67.g;
                    z57 z57Var = new z57();
                    c67 c67Var = new c67();
                    List list = Collections.EMPTY_LIST;
                    vv4 vv4Var = t06.b;
                    tq9 tq9Var = tq9.e;
                    e67 e67Var = new e67();
                    h67 h67Var = h67.d;
                    if (c67Var.b != null && c67Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    i4h.q(z);
                    if (fromFile != null) {
                        if (c67Var.a != null) {
                            d67Var = new d67(c67Var);
                        }
                        g67Var = new g67(fromFile, null, d67Var, null, list, null, tq9Var, -9223372036854775807L);
                    } else {
                        g67Var = null;
                    }
                    l67 l67Var2 = new l67("", new a67(z57Var), g67Var, new f67(e67Var), t67.M, h67Var);
                    ?? obj = new Object();
                    obj.a = l67Var2;
                    g67 g67Var2 = l67Var2.b;
                    if (g67Var2 == null) {
                        X = -9223372036854775807L;
                    } else {
                        X = ghe.X(g67Var2.h);
                    }
                    obj.d = X;
                    obj.e = -2147483647;
                    obj.f = s14.c;
                    obj.g = sr5.c;
                    vv4 vv4Var2 = t06.b;
                    obj.h = tq9.e;
                    obj.f = new s14(Collections.EMPTY_LIST, Collections.singletonList(new d5a(g7aVar, 0L, true)));
                    l14 l14Var = new l14(obj);
                    a7e a7eVar = new a7e(a.b);
                    Looper looper = handlerThread.getLooper();
                    a7eVar.l = looper;
                    el6 el6Var = a7eVar.g;
                    y0c y0cVar = el6Var.a;
                    cl6 cl6Var = el6Var.d;
                    if (y0cVar == null && cl6Var != null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    i4h.q(z2);
                    a7eVar.g = new el6(el6Var.e, looper, looper.getThread(), y0cVar, cl6Var, el6Var.j);
                    String n = vt7.n("video/avc");
                    i4h.h(vt7.m(n), "Not a video MIME type: %s", n);
                    a7eVar.b = n;
                    a7eVar.g.a(new f5a(zArr2, countDownLatch));
                    c7e a = a7eVar.a();
                    c7eVarArr[0] = a;
                    a.e(l14Var, file2.getAbsolutePath());
                    handler.post(e5aVar);
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    countDownLatch.countDown();
                    return;
                }
            default:
                final qu1 qu1Var = (qu1) this.b;
                boolean[] zArr3 = (boolean[]) this.h;
                String str5 = (String) this.c;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ArrayList arrayList6 = (ArrayList) this.d;
                String str6 = (String) this.n;
                final l9e l9eVar = (l9e) this.r;
                final o8 o8Var = (o8) this.s;
                ArrayList arrayList7 = (ArrayList) this.f;
                if (!zArr3[0]) {
                    if (str5 != null && (B0 = a8e.B0(a8e.G0(str5, null, null))) != null) {
                        c8 c8Var = new c8(2, qu1Var.d, qu1Var.getContext(), false, false);
                        c8Var.setChecked(true);
                        c8Var.setText(B0);
                        linearLayout.addView(c8Var);
                    }
                    int size = arrayList6.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        d9e d9eVar = (d9e) arrayList6.get(i2);
                        final String str7 = d9eVar.a;
                        if (TextUtils.equals(str7, str6)) {
                            i2 = i3;
                        } else {
                            c8 c8Var2 = new c8(2, qu1Var.d, qu1Var.getContext(), false, false);
                            if (str5 != null && str5.equals(str7)) {
                                z4 = z5 ? 1 : 0;
                                z5 = true;
                            } else {
                                z4 = z5 ? 1 : 0;
                            }
                            c8Var2.setChecked(z5);
                            c8Var2.setText(d9eVar.b);
                            if (!z5) {
                                view = c8Var2;
                                view.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view2) {
                                        byte b = r5;
                                        o8 o8Var2 = o8Var;
                                        String str8 = str7;
                                        l9e l9eVar2 = l9eVar;
                                        qu1 qu1Var2 = qu1Var;
                                        switch (b) {
                                            case 0:
                                                l9eVar2.K(qu1Var2.b, str8);
                                                o8Var2.d(true);
                                                qu1Var2.b();
                                                return;
                                            default:
                                                l9eVar2.K(qu1Var2.b, str8);
                                                o8Var2.d(true);
                                                qu1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            } else {
                                view = c8Var2;
                            }
                            linearLayout.addView(view);
                            i2 = i3;
                            z5 = z4;
                        }
                    }
                    int i4 = z5 ? 1 : 0;
                    linearLayout.addView(new l8(qu1Var.getContext(), qu1Var.d), tzg.o(-1, 8));
                    int size2 = arrayList7.size();
                    int i5 = i4;
                    while (i5 < size2) {
                        Object obj2 = arrayList7.get(i5);
                        i5++;
                        d9e d9eVar2 = (d9e) obj2;
                        final String str8 = d9eVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            if (str5 != null && str5.equals(str8)) {
                                z3 = 1;
                            } else {
                                z3 = i4;
                            }
                            c8 c8Var3 = new c8(2, qu1Var.d, qu1Var.getContext(), false, false);
                            c8Var3.setChecked(z3);
                            c8Var3.setText(d9eVar2.b);
                            if (z3 == 0) {
                                c8Var3.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view2) {
                                        byte b = r5;
                                        o8 o8Var2 = o8Var;
                                        String str82 = str8;
                                        l9e l9eVar2 = l9eVar;
                                        qu1 qu1Var2 = qu1Var;
                                        switch (b) {
                                            case 0:
                                                l9eVar2.K(qu1Var2.b, str82);
                                                o8Var2.d(true);
                                                qu1Var2.b();
                                                return;
                                            default:
                                                l9eVar2.K(qu1Var2.b, str82);
                                                o8Var2.d(true);
                                                qu1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(c8Var3);
                        }
                    }
                    zArr3[i4] = true;
                    return;
                }
                return;
        }
    }

    public vf5(wg5 wg5Var, String str, byte[] bArr, TL_wallet.tonConnectSession tonconnectsession, ira iraVar, vi2 vi2Var, re5 re5Var, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = (byte) 1;
        this.b = wg5Var;
        this.c = str;
        this.d = bArr;
        this.e = tonconnectsession;
        this.s = iraVar;
        this.f = vi2Var;
        this.h = re5Var;
        this.n = jSONArray;
        this.r = tL_urlAuthResultRequest;
    }

    public vf5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, byte b) {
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

    public vf5(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, d01 d01Var, d01[] d01VarArr, Context context, int[] iArr, krd krdVar, boolean[] zArr, k5c[] k5cVarArr, og ogVar) {
        this.a = (byte) 3;
        this.r = tL_urlAuthResultRequest;
        this.b = d01Var;
        this.h = d01VarArr;
        this.e = context;
        this.c = iArr;
        this.d = krdVar;
        this.n = zArr;
        this.s = k5cVarArr;
        this.f = ogVar;
    }
}
