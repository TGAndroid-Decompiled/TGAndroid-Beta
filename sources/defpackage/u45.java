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
public final class u45 implements Runnable {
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

    public u45(cs1 cs1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, r7c r7cVar, m8 m8Var, ArrayList arrayList2) {
        this.a = (byte) 4;
        this.b = cs1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = r7cVar;
        this.s = m8Var;
        this.f = arrayList2;
    }

    @Override
    public final void run() {
        String str;
        boolean z;
        boolean z2;
        String F0;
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
                x55 x55Var = (x55) obj8;
                z35 z35Var = (z35) obj7;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str2 = (String) serializable;
                byte[] bArr = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                ze2 ze2Var = (ze2) obj;
                x55Var.getClass();
                try {
                    gl.d3(new ga7((Object) x55Var, str2, (Object) bArr, (Object) x55.s(z35Var, tonconnectsession, str2, bArr, jSONArray, tL_urlAuthResultRequest.domain, null, tonconnectchallenge, x55Var.f.getCurrentTime()), (Object) ze2Var, (Object) tonconnectsession, (byte) 12));
                    return;
                } catch (Exception e) {
                    ze2Var.a(null, x55.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final x55 x55Var2 = (x55) obj8;
                final String str3 = (String) serializable;
                final byte[] bArr2 = (byte[]) obj5;
                final TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str4 = ((u55) obj2).a;
                final ze2 ze2Var2 = (ze2) obj;
                final z35 z35Var2 = (z35) obj7;
                final JSONArray jSONArray2 = (JSONArray) obj4;
                final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) obj3;
                c cVar = x55Var2.b;
                if (TextUtils.equals(str3, cVar.x()) && Arrays.equals(bArr2, cVar.D()) && ((str = tonconnectsession2.client_id) == null || str4.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession2.id;
                    tonconnectregisterkey.client_id = str4;
                    x55Var2.f.sendRequestTyped(tonconnectregisterkey, new hc((byte) 0), new zec() {
                        @Override
                        public final void a(Object obj9, Object obj10) {
                            x55 x55Var3 = x55.this;
                            ze2 ze2Var3 = ze2Var2;
                            z35 z35Var3 = z35Var2;
                            TL_wallet.tonConnectSession tonconnectsession3 = tonconnectsession2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                            TL_wallet.tonConnectChallenge tonconnectchallenge2 = (TL_wallet.tonConnectChallenge) obj9;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj10;
                            x55Var3.getClass();
                            if (tL_error == null && tonconnectchallenge2 != null) {
                                Utilities.e.c(new u45(x55Var3, z35Var3, tonconnectsession3, str5, bArr3, jSONArray3, tL_urlAuthResultRequest3, tonconnectchallenge2, ze2Var3, (byte) 0));
                            } else {
                                ze2Var3.a(null, x55.z(tL_error, "registerKey"));
                            }
                        }
                    });
                    return;
                }
                ze2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
                return;
            case 2:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj8;
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                ArrayList arrayList5 = (ArrayList) obj;
                notificationsCustomSettingsActivity.getMessagesController().j4((ArrayList) obj7, true);
                notificationsCustomSettingsActivity.getMessagesController().c4((ArrayList) obj6, true);
                notificationsCustomSettingsActivity.getMessagesController().g4((ArrayList) serializable);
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
                notificationsCustomSettingsActivity.o0(true);
                return;
            case 3:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = (TLRPC.TL_urlAuthResultRequest) obj3;
                nx0 nx0Var = (nx0) obj8;
                nx0[] nx0VarArr = (nx0[]) obj7;
                Context context = (Context) obj6;
                int[] iArr = (int[]) serializable;
                kqb kqbVar = (kqb) obj5;
                boolean[] zArr = (boolean[]) obj4;
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj2;
                se seVar = (se) obj;
                if (!tL_urlAuthResultRequest3.request_wallet) {
                    ps7.a = nx0Var;
                    nx0Var.show();
                    return;
                }
                um7 D = x55.D(context, iArr[0], null, tL_urlAuthResultRequest3, kqbVar, new l55(nx0VarArr, zArr, inputtonconnectoauthsessionArr, tL_urlAuthResultRequest3, nx0Var, seVar, (byte) 5), new an7(nx0VarArr, zArr, (byte) 14));
                nx0VarArr[0] = D;
                ps7.a = D;
                return;
            default:
                final cs1 cs1Var = (cs1) obj8;
                boolean[] zArr2 = (boolean[]) obj7;
                String str5 = (String) serializable;
                LinearLayout linearLayout = (LinearLayout) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                String str6 = (String) obj4;
                final r7c r7cVar = (r7c) obj3;
                final m8 m8Var = (m8) obj2;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    if (str5 != null && (F0 = i6c.F0(i6c.K0(str5, null, null))) != null) {
                        a8 a8Var = new a8(2, cs1Var.d, cs1Var.getContext(), false, false);
                        a8Var.setChecked(true);
                        a8Var.setText(F0);
                        linearLayout.addView(a8Var);
                    }
                    int size = arrayList6.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj9 = arrayList6.get(i2);
                        i2++;
                        k7c k7cVar = (k7c) obj9;
                        final String str7 = k7cVar.a;
                        if (!TextUtils.equals(str7, str6)) {
                            a8 a8Var2 = new a8(2, cs1Var.d, cs1Var.getContext(), false, false);
                            if (str5 != null && str5.equals(str7)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            a8Var2.setChecked(z2);
                            a8Var2.setText(k7cVar.b);
                            if (!z2) {
                                a8Var2.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view) {
                                        byte b2 = r5;
                                        m8 m8Var2 = m8Var;
                                        String str8 = str7;
                                        r7c r7cVar2 = r7cVar;
                                        cs1 cs1Var2 = cs1Var;
                                        switch (b2) {
                                            case 0:
                                                r7cVar2.I(cs1Var2.b, str8);
                                                m8Var2.d(true);
                                                cs1Var2.b();
                                                return;
                                            default:
                                                r7cVar2.I(cs1Var2.b, str8);
                                                m8Var2.d(true);
                                                cs1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(a8Var2);
                        }
                    }
                    linearLayout.addView(new j8(cs1Var.getContext(), cs1Var.d), que.o(-1, 8));
                    int size2 = arrayList7.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj10 = arrayList7.get(i3);
                        i3++;
                        k7c k7cVar2 = (k7c) obj10;
                        final String str8 = k7cVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            if (str5 != null && str5.equals(str8)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            a8 a8Var3 = new a8(2, cs1Var.d, cs1Var.getContext(), false, false);
                            a8Var3.setChecked(z);
                            a8Var3.setText(k7cVar2.b);
                            if (!z) {
                                a8Var3.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view) {
                                        byte b2 = r5;
                                        m8 m8Var2 = m8Var;
                                        String str82 = str8;
                                        r7c r7cVar2 = r7cVar;
                                        cs1 cs1Var2 = cs1Var;
                                        switch (b2) {
                                            case 0:
                                                r7cVar2.I(cs1Var2.b, str82);
                                                m8Var2.d(true);
                                                cs1Var2.b();
                                                return;
                                            default:
                                                r7cVar2.I(cs1Var2.b, str82);
                                                m8Var2.d(true);
                                                cs1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(a8Var3);
                        }
                    }
                    zArr2[0] = true;
                    return;
                }
                return;
        }
    }

    public u45(x55 x55Var, String str, byte[] bArr, TL_wallet.tonConnectSession tonconnectsession, u55 u55Var, ze2 ze2Var, z35 z35Var, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = (byte) 1;
        this.b = x55Var;
        this.c = str;
        this.d = bArr;
        this.e = tonconnectsession;
        this.s = u55Var;
        this.f = ze2Var;
        this.h = z35Var;
        this.n = jSONArray;
        this.r = tL_urlAuthResultRequest;
    }

    public u45(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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

    public u45(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, nx0 nx0Var, nx0[] nx0VarArr, Context context, int[] iArr, kqb kqbVar, boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, se seVar) {
        this.a = (byte) 3;
        this.r = tL_urlAuthResultRequest;
        this.b = nx0Var;
        this.h = nx0VarArr;
        this.e = context;
        this.c = iArr;
        this.d = kqbVar;
        this.n = zArr;
        this.s = inputtonconnectoauthsessionArr;
        this.f = seVar;
    }
}
