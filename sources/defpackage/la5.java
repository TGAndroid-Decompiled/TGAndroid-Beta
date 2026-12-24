package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_tonConnectRegisterKey;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.Wallet.c;
public final class la5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Serializable c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public la5(bt1 bt1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, bic bicVar, o8 o8Var, ArrayList arrayList2) {
        this.a = (byte) 4;
        this.b = bt1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = bicVar;
        this.s = o8Var;
        this.f = arrayList2;
    }

    @Override
    public final void run() {
        String str;
        boolean z;
        boolean z2;
        String B0;
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.s;
        Object obj3 = this.r;
        Object obj4 = this.n;
        Object obj5 = this.d;
        Object obj6 = this.e;
        Serializable serializable = this.c;
        Object obj7 = this.h;
        Object obj8 = this.b;
        switch (b) {
            case 0:
                pb5 pb5Var = (pb5) obj8;
                j95 j95Var = (j95) obj7;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str2 = (String) serializable;
                byte[] bArr = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                xg2 xg2Var = (xg2) obj;
                pb5Var.getClass();
                try {
                    bm.g3(new gg7((Object) pb5Var, str2, (Object) bArr, (Object) pb5.s(j95Var, tonconnectsession, str2, bArr, jSONArray, tL_urlAuthResultRequest.domain, null, tonconnectchallenge, pb5Var.f.getCurrentTime()), (Object) xg2Var, (Object) tonconnectsession, (byte) 15));
                    return;
                } catch (Exception e) {
                    xg2Var.a(null, pb5.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final pb5 pb5Var2 = (pb5) obj8;
                final String str3 = (String) serializable;
                final byte[] bArr2 = (byte[]) obj5;
                final TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str4 = ((mb5) obj2).a;
                final xg2 xg2Var2 = (xg2) obj;
                final j95 j95Var2 = (j95) obj7;
                final JSONArray jSONArray2 = (JSONArray) obj4;
                final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) obj3;
                c cVar = pb5Var2.b;
                if (TextUtils.equals(str3, cVar.A()) && Arrays.equals(bArr2, cVar.G()) && ((str = tonconnectsession2.client_id) == null || str4.equalsIgnoreCase(str))) {
                    TLMethod_wallet_tonConnectRegisterKey tLMethod_wallet_tonConnectRegisterKey = new TLMethod_wallet_tonConnectRegisterKey();
                    tLMethod_wallet_tonConnectRegisterKey.session_id = tonconnectsession2.id;
                    tLMethod_wallet_tonConnectRegisterKey.client_id = str4;
                    pb5Var2.f.sendRequestTyped(tLMethod_wallet_tonConnectRegisterKey, new tc((byte) 0), new vpc() {
                        @Override
                        public final void a(Object obj9, Object obj10) {
                            pb5 pb5Var3 = pb5.this;
                            xg2 xg2Var3 = xg2Var2;
                            j95 j95Var3 = j95Var2;
                            TL_wallet.tonConnectSession tonconnectsession3 = tonconnectsession2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                            TL_wallet.tonConnectChallenge tonconnectchallenge2 = (TL_wallet.tonConnectChallenge) obj9;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj10;
                            pb5Var3.getClass();
                            if (tL_error == null && tonconnectchallenge2 != null) {
                                Utilities.e.b(new la5(pb5Var3, j95Var3, tonconnectsession3, str5, bArr3, jSONArray3, tL_urlAuthResultRequest3, tonconnectchallenge2, xg2Var3, (byte) 0));
                            } else {
                                xg2Var3.a(null, pb5.z(tL_error, "registerKey"));
                            }
                        }
                    });
                    return;
                }
                xg2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
                return;
            case 2:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj8;
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                ArrayList arrayList5 = (ArrayList) obj;
                notificationsCustomSettingsActivity.getMessagesController().m4((ArrayList) obj7, true);
                notificationsCustomSettingsActivity.getMessagesController().f4((ArrayList) obj6, true);
                notificationsCustomSettingsActivity.getMessagesController().j4((ArrayList) serializable);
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
                notificationsCustomSettingsActivity.r0(true);
                return;
            case 3:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = (TLRPC.TL_urlAuthResultRequest) obj3;
                ry0 ry0Var = (ry0) obj8;
                ry0[] ry0VarArr = (ry0[]) obj7;
                Context context = (Context) obj6;
                int[] iArr = (int[]) serializable;
                k0c k0cVar = (k0c) obj5;
                boolean[] zArr = (boolean[]) obj4;
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj2;
                of ofVar = (of) obj;
                if (!tL_urlAuthResultRequest3.request_wallet) {
                    h08.a = ry0Var;
                    ry0Var.show();
                    return;
                }
                ct7 D = pb5.D(context, iArr[0], null, tL_urlAuthResultRequest3, k0cVar, new db5(ry0VarArr, zArr, inputtonconnectoauthsessionArr, tL_urlAuthResultRequest3, ry0Var, ofVar, (byte) 5), new b08(ry0VarArr, zArr, (byte) 0));
                ry0VarArr[0] = D;
                h08.a = D;
                return;
            default:
                final bt1 bt1Var = (bt1) obj8;
                boolean[] zArr2 = (boolean[]) obj7;
                String str5 = (String) serializable;
                LinearLayout linearLayout = (LinearLayout) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                String str6 = (String) obj4;
                final bic bicVar = (bic) obj3;
                final o8 o8Var = (o8) obj2;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    if (str5 != null && (B0 = qgc.B0(qgc.G0(str5, null, null))) != null) {
                        c8 c8Var = new c8(2, bt1Var.d, bt1Var.getContext(), false, false);
                        c8Var.setChecked(true);
                        c8Var.setText(B0);
                        linearLayout.addView(c8Var);
                    }
                    int size = arrayList6.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj9 = arrayList6.get(i2);
                        i2++;
                        shc shcVar = (shc) obj9;
                        final String str7 = shcVar.a;
                        if (!TextUtils.equals(str7, str6)) {
                            c8 c8Var2 = new c8(2, bt1Var.d, bt1Var.getContext(), false, false);
                            if (str5 != null && str5.equals(str7)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c8Var2.setChecked(z2);
                            c8Var2.setText(shcVar.b);
                            if (!z2) {
                                c8Var2.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view) {
                                        byte b2 = r5;
                                        o8 o8Var2 = o8Var;
                                        String str8 = str7;
                                        bic bicVar2 = bicVar;
                                        bt1 bt1Var2 = bt1Var;
                                        switch (b2) {
                                            case 0:
                                                bicVar2.J(bt1Var2.b, str8);
                                                o8Var2.d(true);
                                                bt1Var2.b();
                                                return;
                                            default:
                                                bicVar2.J(bt1Var2.b, str8);
                                                o8Var2.d(true);
                                                bt1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(c8Var2);
                        }
                    }
                    linearLayout.addView(new l8(bt1Var.getContext(), bt1Var.d), o6f.o(-1, 8));
                    int size2 = arrayList7.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj10 = arrayList7.get(i3);
                        i3++;
                        shc shcVar2 = (shc) obj10;
                        final String str8 = shcVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            if (str5 != null && str5.equals(str8)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c8 c8Var3 = new c8(2, bt1Var.d, bt1Var.getContext(), false, false);
                            c8Var3.setChecked(z);
                            c8Var3.setText(shcVar2.b);
                            if (!z) {
                                c8Var3.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view) {
                                        byte b2 = r5;
                                        o8 o8Var2 = o8Var;
                                        String str82 = str8;
                                        bic bicVar2 = bicVar;
                                        bt1 bt1Var2 = bt1Var;
                                        switch (b2) {
                                            case 0:
                                                bicVar2.J(bt1Var2.b, str82);
                                                o8Var2.d(true);
                                                bt1Var2.b();
                                                return;
                                            default:
                                                bicVar2.J(bt1Var2.b, str82);
                                                o8Var2.d(true);
                                                bt1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(c8Var3);
                        }
                    }
                    zArr2[0] = true;
                    return;
                }
                return;
        }
    }

    public la5(pb5 pb5Var, String str, byte[] bArr, TL_wallet.tonConnectSession tonconnectsession, mb5 mb5Var, xg2 xg2Var, j95 j95Var, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = (byte) 1;
        this.b = pb5Var;
        this.c = str;
        this.d = bArr;
        this.e = tonconnectsession;
        this.s = mb5Var;
        this.f = xg2Var;
        this.h = j95Var;
        this.n = jSONArray;
        this.r = tL_urlAuthResultRequest;
    }

    public la5(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.a = b;
        this.b = obj;
        this.h = obj2;
        this.e = obj3;
        this.c = serializable;
        this.d = obj4;
        this.n = obj5;
        this.r = obj6;
        this.s = obj7;
        this.f = obj8;
    }

    public la5(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, ry0 ry0Var, ry0[] ry0VarArr, Context context, int[] iArr, k0c k0cVar, boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, of ofVar) {
        this.a = (byte) 3;
        this.r = tL_urlAuthResultRequest;
        this.b = ry0Var;
        this.h = ry0VarArr;
        this.e = context;
        this.c = iArr;
        this.d = k0cVar;
        this.n = zArr;
        this.s = inputtonconnectoauthsessionArr;
        this.f = ofVar;
    }
}
