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
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.Wallet.c;
public final class ea5 implements Runnable {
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

    public ea5(it1 it1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, lfc lfcVar, o8 o8Var, ArrayList arrayList2) {
        this.a = (byte) 4;
        this.b = it1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = lfcVar;
        this.s = o8Var;
        this.f = arrayList2;
    }

    @Override
    public final void run() {
        String str;
        boolean z;
        boolean z2;
        String A0;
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
                ib5 ib5Var = (ib5) obj8;
                b95 b95Var = (b95) obj7;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str2 = (String) serializable;
                byte[] bArr = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                xg2 xg2Var = (xg2) obj;
                ib5Var.getClass();
                try {
                    bm.f3(new cg7((Object) ib5Var, str2, (Object) bArr, (Object) ib5.s(b95Var, tonconnectsession, str2, bArr, jSONArray, tL_urlAuthResultRequest.domain, null, tonconnectchallenge, ib5Var.f.getCurrentTime()), (Object) xg2Var, (Object) tonconnectsession, (byte) 14));
                    return;
                } catch (Exception e) {
                    xg2Var.a(null, ib5.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final ib5 ib5Var2 = (ib5) obj8;
                final String str3 = (String) serializable;
                final byte[] bArr2 = (byte[]) obj5;
                final TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str4 = ((fb5) obj2).a;
                final xg2 xg2Var2 = (xg2) obj;
                final b95 b95Var2 = (b95) obj7;
                final JSONArray jSONArray2 = (JSONArray) obj4;
                final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) obj3;
                c cVar = ib5Var2.b;
                if (TextUtils.equals(str3, cVar.y()) && Arrays.equals(bArr2, cVar.E()) && ((str = tonconnectsession2.client_id) == null || str4.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession2.id;
                    tonconnectregisterkey.client_id = str4;
                    ib5Var2.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new vmc() {
                        @Override
                        public final void a(Object obj9, Object obj10) {
                            ib5 ib5Var3 = ib5.this;
                            xg2 xg2Var3 = xg2Var2;
                            b95 b95Var3 = b95Var2;
                            TL_wallet.tonConnectSession tonconnectsession3 = tonconnectsession2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                            TL_wallet.tonConnectChallenge tonconnectchallenge2 = (TL_wallet.tonConnectChallenge) obj9;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj10;
                            ib5Var3.getClass();
                            if (tL_error == null && tonconnectchallenge2 != null) {
                                Utilities.e.b(new ea5(ib5Var3, b95Var3, tonconnectsession3, str5, bArr3, jSONArray3, tL_urlAuthResultRequest3, tonconnectchallenge2, xg2Var3, (byte) 0));
                            } else {
                                xg2Var3.a(null, ib5.z(tL_error, "registerKey"));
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
                notificationsCustomSettingsActivity.getMessagesController().k4((ArrayList) obj7, true);
                notificationsCustomSettingsActivity.getMessagesController().d4((ArrayList) obj6, true);
                notificationsCustomSettingsActivity.getMessagesController().h4((ArrayList) serializable);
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
                vy0 vy0Var = (vy0) obj8;
                vy0[] vy0VarArr = (vy0[]) obj7;
                Context context = (Context) obj6;
                int[] iArr = (int[]) serializable;
                cyb cybVar = (cyb) obj5;
                boolean[] zArr = (boolean[]) obj4;
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj2;
                of ofVar = (of) obj;
                if (!tL_urlAuthResultRequest3.request_wallet) {
                    dz7.a = vy0Var;
                    vy0Var.show();
                    return;
                }
                as7 D = ib5.D(context, iArr[0], null, tL_urlAuthResultRequest3, cybVar, new wa5(vy0VarArr, zArr, inputtonconnectoauthsessionArr, tL_urlAuthResultRequest3, vy0Var, ofVar, (byte) 5), new il7(vy0VarArr, zArr, (byte) 27));
                vy0VarArr[0] = D;
                dz7.a = D;
                return;
            default:
                final it1 it1Var = (it1) obj8;
                boolean[] zArr2 = (boolean[]) obj7;
                String str5 = (String) serializable;
                LinearLayout linearLayout = (LinearLayout) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                String str6 = (String) obj4;
                final lfc lfcVar = (lfc) obj3;
                final o8 o8Var = (o8) obj2;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    if (str5 != null && (A0 = bec.A0(bec.F0(str5, null, null, false))) != null) {
                        c8 c8Var = new c8(2, it1Var.d, it1Var.getContext(), false, false);
                        c8Var.setChecked(true);
                        c8Var.setText(A0);
                        linearLayout.addView(c8Var);
                    }
                    int size = arrayList6.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj9 = arrayList6.get(i2);
                        i2++;
                        dfc dfcVar = (dfc) obj9;
                        final String str7 = dfcVar.a;
                        if (!TextUtils.equals(str7, str6)) {
                            c8 c8Var2 = new c8(2, it1Var.d, it1Var.getContext(), false, false);
                            if (str5 != null && str5.equals(str7)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c8Var2.setChecked(z2);
                            c8Var2.setText(dfcVar.b);
                            if (!z2) {
                                c8Var2.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view) {
                                        byte b2 = r5;
                                        o8 o8Var2 = o8Var;
                                        String str8 = str7;
                                        lfc lfcVar2 = lfcVar;
                                        it1 it1Var2 = it1Var;
                                        switch (b2) {
                                            case 0:
                                                lfcVar2.J(it1Var2.b, str8);
                                                o8Var2.d(true);
                                                it1Var2.b();
                                                return;
                                            default:
                                                lfcVar2.J(it1Var2.b, str8);
                                                o8Var2.d(true);
                                                it1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(c8Var2);
                        }
                    }
                    linearLayout.addView(new l8(it1Var.getContext(), it1Var.d), l3f.o(-1, 8));
                    int size2 = arrayList7.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj10 = arrayList7.get(i3);
                        i3++;
                        dfc dfcVar2 = (dfc) obj10;
                        final String str8 = dfcVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            if (str5 != null && str5.equals(str8)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c8 c8Var3 = new c8(2, it1Var.d, it1Var.getContext(), false, false);
                            c8Var3.setChecked(z);
                            c8Var3.setText(dfcVar2.b);
                            if (!z) {
                                c8Var3.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view) {
                                        byte b2 = r5;
                                        o8 o8Var2 = o8Var;
                                        String str82 = str8;
                                        lfc lfcVar2 = lfcVar;
                                        it1 it1Var2 = it1Var;
                                        switch (b2) {
                                            case 0:
                                                lfcVar2.J(it1Var2.b, str82);
                                                o8Var2.d(true);
                                                it1Var2.b();
                                                return;
                                            default:
                                                lfcVar2.J(it1Var2.b, str82);
                                                o8Var2.d(true);
                                                it1Var2.b();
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

    public ea5(ib5 ib5Var, String str, byte[] bArr, TL_wallet.tonConnectSession tonconnectsession, fb5 fb5Var, xg2 xg2Var, b95 b95Var, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = (byte) 1;
        this.b = ib5Var;
        this.c = str;
        this.d = bArr;
        this.e = tonconnectsession;
        this.s = fb5Var;
        this.f = xg2Var;
        this.h = b95Var;
        this.n = jSONArray;
        this.r = tL_urlAuthResultRequest;
    }

    public ea5(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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

    public ea5(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, vy0 vy0Var, vy0[] vy0VarArr, Context context, int[] iArr, cyb cybVar, boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, of ofVar) {
        this.a = (byte) 3;
        this.r = tL_urlAuthResultRequest;
        this.b = vy0Var;
        this.h = vy0VarArr;
        this.e = context;
        this.c = iArr;
        this.d = cybVar;
        this.n = zArr;
        this.s = inputtonconnectoauthsessionArr;
        this.f = ofVar;
    }
}
