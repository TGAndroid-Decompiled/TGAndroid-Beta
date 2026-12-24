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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_tonConnectRegisterKey;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.Wallet.c;
public final class cg5 implements Runnable {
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

    public cg5(xu1 xu1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, hqc hqcVar, o8 o8Var, ArrayList arrayList2) {
        this.a = (byte) 5;
        this.b = xu1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = hqcVar;
        this.s = o8Var;
        this.f = arrayList2;
    }

    @Override
    public final void run() {
        String str;
        boolean z;
        n67 n67Var;
        long X;
        boolean z2;
        boolean z3;
        boolean z4;
        View view;
        String B0;
        k67 k67Var = null;
        boolean z5 = false;
        switch (this.a) {
            case 0:
                fh5 fh5Var = (fh5) this.b;
                ye5 ye5Var = (ye5) this.h;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                JSONArray jSONArray = (JSONArray) this.n;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.r;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.s;
                ej2 ej2Var = (ej2) this.f;
                fh5Var.getClass();
                try {
                    cn.g3(new gm7((Object) fh5Var, str2, (Object) bArr, (Object) fh5.s(ye5Var, tonconnectsession, str2, bArr, jSONArray, tL_urlAuthResultRequest.domain, null, tonconnectchallenge, fh5Var.f.getCurrentTime()), (Object) ej2Var, (Object) tonconnectsession, (byte) 15));
                    return;
                } catch (Exception e) {
                    ej2Var.a(null, fh5.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final fh5 fh5Var2 = (fh5) this.b;
                final String str3 = (String) this.c;
                final byte[] bArr2 = (byte[]) this.d;
                final TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.e;
                String str4 = ((ch5) this.s).a;
                final ej2 ej2Var2 = (ej2) this.f;
                final ye5 ye5Var2 = (ye5) this.h;
                final JSONArray jSONArray2 = (JSONArray) this.n;
                final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) this.r;
                c cVar = fh5Var2.b;
                if (TextUtils.equals(str3, cVar.A()) && Arrays.equals(bArr2, cVar.G()) && ((str = tonconnectsession2.client_id) == null || str4.equalsIgnoreCase(str))) {
                    TLMethod_wallet_tonConnectRegisterKey tLMethod_wallet_tonConnectRegisterKey = new TLMethod_wallet_tonConnectRegisterKey();
                    tLMethod_wallet_tonConnectRegisterKey.session_id = tonconnectsession2.id;
                    tLMethod_wallet_tonConnectRegisterKey.client_id = str4;
                    fh5Var2.f.sendRequestTyped(tLMethod_wallet_tonConnectRegisterKey, new oc((byte) 0), new dyc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            fh5 fh5Var3 = fh5.this;
                            ej2 ej2Var3 = ej2Var2;
                            ye5 ye5Var3 = ye5Var2;
                            TL_wallet.tonConnectSession tonconnectsession3 = tonconnectsession2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                            TL_wallet.tonConnectChallenge tonconnectchallenge2 = (TL_wallet.tonConnectChallenge) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            fh5Var3.getClass();
                            if (tL_error == null && tonconnectchallenge2 != null) {
                                Utilities.e.b(new cg5(fh5Var3, ye5Var3, tonconnectsession3, str5, bArr3, jSONArray3, tL_urlAuthResultRequest3, tonconnectchallenge2, ej2Var3, (byte) 0));
                            } else {
                                ej2Var3.a(null, fh5.z(tL_error, "registerKey"));
                            }
                        }
                    });
                    return;
                }
                ej2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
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
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = (TLRPC.TL_urlAuthResultRequest) this.r;
                i01 i01Var = (i01) this.b;
                i01[] i01VarArr = (i01[]) this.h;
                Context context = (Context) this.e;
                int[] iArr = (int[]) this.c;
                h8c h8cVar = (h8c) this.d;
                boolean[] zArr = (boolean[]) this.n;
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) this.s;
                pg pgVar = (pg) this.f;
                if (!tL_urlAuthResultRequest3.request_wallet) {
                    t68.a = i01Var;
                    i01Var.show();
                    return;
                }
                oz7 D = fh5.D(context, iArr[0], null, tL_urlAuthResultRequest3, h8cVar, new tg5(i01VarArr, zArr, inputtonconnectoauthsessionArr, tL_urlAuthResultRequest3, i01Var, pgVar, (byte) 5), new d28(i01VarArr, zArr, (byte) 10));
                i01VarArr[0] = D;
                t68.a = D;
                return;
            case 4:
                File file = (File) this.b;
                n7a n7aVar = (n7a) this.h;
                ync[] yncVarArr = (ync[]) this.e;
                HandlerThread handlerThread = (HandlerThread) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) this.n;
                File file2 = (File) this.r;
                Handler handler = (Handler) this.s;
                m5a m5aVar = (m5a) this.f;
                try {
                    Uri fromFile = Uri.fromFile(file);
                    s67 s67Var = s67.g;
                    g67 g67Var = new g67();
                    j67 j67Var = new j67();
                    List list = Collections.EMPTY_LIST;
                    bw4 bw4Var = b16.b;
                    zq9 zq9Var = zq9.e;
                    l67 l67Var = new l67();
                    o67 o67Var = o67.d;
                    if (j67Var.b != null && j67Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    alf.q(z);
                    if (fromFile != null) {
                        if (j67Var.a != null) {
                            k67Var = new k67(j67Var);
                        }
                        n67Var = new n67(fromFile, null, k67Var, null, list, null, zq9Var, -9223372036854775807L);
                    } else {
                        n67Var = null;
                    }
                    s67 s67Var2 = new s67("", new h67(g67Var), n67Var, new m67(l67Var), a77.M, o67Var);
                    ?? obj = new Object();
                    obj.a = s67Var2;
                    n67 n67Var2 = s67Var2.b;
                    if (n67Var2 == null) {
                        X = -9223372036854775807L;
                    } else {
                        X = ayc.X(n67Var2.h);
                    }
                    obj.d = X;
                    obj.e = -2147483647;
                    obj.f = x14.c;
                    obj.g = bs5.c;
                    bw4 bw4Var2 = b16.b;
                    obj.h = zq9.e;
                    obj.f = new x14(Collections.EMPTY_LIST, Collections.singletonList(new l5a(n7aVar, 0L, true)));
                    q14 q14Var = new q14(obj);
                    wnc wncVar = new wnc(a.b);
                    Looper looper = handlerThread.getLooper();
                    wncVar.l = looper;
                    kl6 kl6Var = wncVar.g;
                    f1c f1cVar = kl6Var.a;
                    il6 il6Var = kl6Var.d;
                    if (f1cVar == null && il6Var != null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    alf.q(z2);
                    wncVar.g = new kl6(kl6Var.e, looper, looper.getThread(), f1cVar, il6Var, kl6Var.j);
                    String n = zt7.n("video/avc");
                    alf.h(zt7.m(n), "Not a video MIME type: %s", n);
                    wncVar.b = n;
                    wncVar.g.a(new n5a(zArr2, countDownLatch));
                    ync a = wncVar.a();
                    yncVarArr[0] = a;
                    a.e(q14Var, file2.getAbsolutePath());
                    handler.post(m5aVar);
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    countDownLatch.countDown();
                    return;
                }
            default:
                final xu1 xu1Var = (xu1) this.b;
                boolean[] zArr3 = (boolean[]) this.h;
                String str5 = (String) this.c;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ArrayList arrayList6 = (ArrayList) this.d;
                String str6 = (String) this.n;
                final hqc hqcVar = (hqc) this.r;
                final o8 o8Var = (o8) this.s;
                ArrayList arrayList7 = (ArrayList) this.f;
                if (!zArr3[0]) {
                    if (str5 != null && (B0 = voc.B0(voc.G0(str5, null, null))) != null) {
                        c8 c8Var = new c8(2, xu1Var.d, xu1Var.getContext(), false, false);
                        c8Var.setChecked(true);
                        c8Var.setText(B0);
                        linearLayout.addView(c8Var);
                    }
                    int size = arrayList6.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        zpc zpcVar = (zpc) arrayList6.get(i2);
                        final String str7 = zpcVar.a;
                        if (TextUtils.equals(str7, str6)) {
                            i2 = i3;
                        } else {
                            c8 c8Var2 = new c8(2, xu1Var.d, xu1Var.getContext(), false, false);
                            if (str5 != null && str5.equals(str7)) {
                                z4 = z5 ? 1 : 0;
                                z5 = true;
                            } else {
                                z4 = z5 ? 1 : 0;
                            }
                            c8Var2.setChecked(z5);
                            c8Var2.setText(zpcVar.b);
                            if (!z5) {
                                view = c8Var2;
                                view.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view2) {
                                        byte b = r5;
                                        o8 o8Var2 = o8Var;
                                        String str8 = str7;
                                        hqc hqcVar2 = hqcVar;
                                        xu1 xu1Var2 = xu1Var;
                                        switch (b) {
                                            case 0:
                                                hqcVar2.J(xu1Var2.b, str8);
                                                o8Var2.d(true);
                                                xu1Var2.b();
                                                return;
                                            default:
                                                hqcVar2.J(xu1Var2.b, str8);
                                                o8Var2.d(true);
                                                xu1Var2.b();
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
                    linearLayout.addView(new l8(xu1Var.getContext(), xu1Var.d), mgf.o(-1, 8));
                    int size2 = arrayList7.size();
                    int i5 = i4;
                    while (i5 < size2) {
                        Object obj2 = arrayList7.get(i5);
                        i5++;
                        zpc zpcVar2 = (zpc) obj2;
                        final String str8 = zpcVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            if (str5 != null && str5.equals(str8)) {
                                z3 = 1;
                            } else {
                                z3 = i4;
                            }
                            c8 c8Var3 = new c8(2, xu1Var.d, xu1Var.getContext(), false, false);
                            c8Var3.setChecked(z3);
                            c8Var3.setText(zpcVar2.b);
                            if (z3 == 0) {
                                c8Var3.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view2) {
                                        byte b = r5;
                                        o8 o8Var2 = o8Var;
                                        String str82 = str8;
                                        hqc hqcVar2 = hqcVar;
                                        xu1 xu1Var2 = xu1Var;
                                        switch (b) {
                                            case 0:
                                                hqcVar2.J(xu1Var2.b, str82);
                                                o8Var2.d(true);
                                                xu1Var2.b();
                                                return;
                                            default:
                                                hqcVar2.J(xu1Var2.b, str82);
                                                o8Var2.d(true);
                                                xu1Var2.b();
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

    public cg5(fh5 fh5Var, String str, byte[] bArr, TL_wallet.tonConnectSession tonconnectsession, ch5 ch5Var, ej2 ej2Var, ye5 ye5Var, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = (byte) 1;
        this.b = fh5Var;
        this.c = str;
        this.d = bArr;
        this.e = tonconnectsession;
        this.s = ch5Var;
        this.f = ej2Var;
        this.h = ye5Var;
        this.n = jSONArray;
        this.r = tL_urlAuthResultRequest;
    }

    public cg5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, byte b) {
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

    public cg5(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, i01 i01Var, i01[] i01VarArr, Context context, int[] iArr, h8c h8cVar, boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, pg pgVar) {
        this.a = (byte) 3;
        this.r = tL_urlAuthResultRequest;
        this.b = i01Var;
        this.h = i01VarArr;
        this.e = context;
        this.c = iArr;
        this.d = h8cVar;
        this.n = zArr;
        this.s = inputtonconnectoauthsessionArr;
        this.f = pgVar;
    }
}
