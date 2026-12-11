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
public final class i95 implements Runnable {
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

    public i95(it1 it1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, hdc hdcVar, o8 o8Var, ArrayList arrayList2) {
        this.a = (byte) 4;
        this.b = it1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = hdcVar;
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
                la5 la5Var = (la5) obj8;
                g85 g85Var = (g85) obj7;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str2 = (String) serializable;
                byte[] bArr = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                og2 og2Var = (og2) obj;
                la5Var.getClass();
                try {
                    am.f3(new ze7((Object) la5Var, str2, (Object) bArr, (Object) la5.s(g85Var, tonconnectsession, str2, bArr, jSONArray, tL_urlAuthResultRequest.domain, null, tonconnectchallenge, la5Var.f.getCurrentTime()), (Object) og2Var, (Object) tonconnectsession, (byte) 14));
                    return;
                } catch (Exception e) {
                    og2Var.a(null, la5.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final la5 la5Var2 = (la5) obj8;
                final String str3 = (String) serializable;
                final byte[] bArr2 = (byte[]) obj5;
                final TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str4 = ((ia5) obj2).a;
                final og2 og2Var2 = (og2) obj;
                final g85 g85Var2 = (g85) obj7;
                final JSONArray jSONArray2 = (JSONArray) obj4;
                final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) obj3;
                c cVar = la5Var2.b;
                if (TextUtils.equals(str3, cVar.y()) && Arrays.equals(bArr2, cVar.E()) && ((str = tonconnectsession2.client_id) == null || str4.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession2.id;
                    tonconnectregisterkey.client_id = str4;
                    la5Var2.f.sendRequestTyped(tonconnectregisterkey, new sc((byte) 0), new qkc() {
                        @Override
                        public final void a(Object obj9, Object obj10) {
                            la5 la5Var3 = la5.this;
                            og2 og2Var3 = og2Var2;
                            g85 g85Var3 = g85Var2;
                            TL_wallet.tonConnectSession tonconnectsession3 = tonconnectsession2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                            TL_wallet.tonConnectChallenge tonconnectchallenge2 = (TL_wallet.tonConnectChallenge) obj9;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj10;
                            la5Var3.getClass();
                            if (tL_error == null && tonconnectchallenge2 != null) {
                                Utilities.e.b(new i95(la5Var3, g85Var3, tonconnectsession3, str5, bArr3, jSONArray3, tL_urlAuthResultRequest3, tonconnectchallenge2, og2Var3, (byte) 0));
                            } else {
                                og2Var3.a(null, la5.z(tL_error, "registerKey"));
                            }
                        }
                    });
                    return;
                }
                og2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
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
                ewb ewbVar = (ewb) obj5;
                boolean[] zArr = (boolean[]) obj4;
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj2;
                nf nfVar = (nf) obj;
                if (!tL_urlAuthResultRequest3.request_wallet) {
                    ay7.a = vy0Var;
                    vy0Var.show();
                    return;
                }
                yq7 D = la5.D(context, iArr[0], null, tL_urlAuthResultRequest3, ewbVar, new z95(vy0VarArr, zArr, inputtonconnectoauthsessionArr, tL_urlAuthResultRequest3, vy0Var, nfVar, (byte) 5), new fk7(vy0VarArr, zArr, (byte) 27));
                vy0VarArr[0] = D;
                ay7.a = D;
                return;
            default:
                final it1 it1Var = (it1) obj8;
                boolean[] zArr2 = (boolean[]) obj7;
                String str5 = (String) serializable;
                LinearLayout linearLayout = (LinearLayout) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                String str6 = (String) obj4;
                final hdc hdcVar = (hdc) obj3;
                final o8 o8Var = (o8) obj2;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    if (str5 != null && (A0 = xbc.A0(xbc.F0(str5, null, null, false))) != null) {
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
                        zcc zccVar = (zcc) obj9;
                        final String str7 = zccVar.a;
                        if (!TextUtils.equals(str7, str6)) {
                            c8 c8Var2 = new c8(2, it1Var.d, it1Var.getContext(), false, false);
                            if (str5 != null && str5.equals(str7)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c8Var2.setChecked(z2);
                            c8Var2.setText(zccVar.b);
                            if (!z2) {
                                c8Var2.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view) {
                                        byte b2 = r5;
                                        o8 o8Var2 = o8Var;
                                        String str8 = str7;
                                        hdc hdcVar2 = hdcVar;
                                        it1 it1Var2 = it1Var;
                                        switch (b2) {
                                            case 0:
                                                hdcVar2.J(it1Var2.b, str8);
                                                o8Var2.d(true);
                                                it1Var2.b();
                                                return;
                                            default:
                                                hdcVar2.J(it1Var2.b, str8);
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
                    linearLayout.addView(new l8(it1Var.getContext(), it1Var.d), b1f.o(-1, 8));
                    int size2 = arrayList7.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj10 = arrayList7.get(i3);
                        i3++;
                        zcc zccVar2 = (zcc) obj10;
                        final String str8 = zccVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            if (str5 != null && str5.equals(str8)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c8 c8Var3 = new c8(2, it1Var.d, it1Var.getContext(), false, false);
                            c8Var3.setChecked(z);
                            c8Var3.setText(zccVar2.b);
                            if (!z) {
                                c8Var3.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view) {
                                        byte b2 = r5;
                                        o8 o8Var2 = o8Var;
                                        String str82 = str8;
                                        hdc hdcVar2 = hdcVar;
                                        it1 it1Var2 = it1Var;
                                        switch (b2) {
                                            case 0:
                                                hdcVar2.J(it1Var2.b, str82);
                                                o8Var2.d(true);
                                                it1Var2.b();
                                                return;
                                            default:
                                                hdcVar2.J(it1Var2.b, str82);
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

    public i95(la5 la5Var, String str, byte[] bArr, TL_wallet.tonConnectSession tonconnectsession, ia5 ia5Var, og2 og2Var, g85 g85Var, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = (byte) 1;
        this.b = la5Var;
        this.c = str;
        this.d = bArr;
        this.e = tonconnectsession;
        this.s = ia5Var;
        this.f = og2Var;
        this.h = g85Var;
        this.n = jSONArray;
        this.r = tL_urlAuthResultRequest;
    }

    public i95(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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

    public i95(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, vy0 vy0Var, vy0[] vy0VarArr, Context context, int[] iArr, ewb ewbVar, boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, nf nfVar) {
        this.a = (byte) 3;
        this.r = tL_urlAuthResultRequest;
        this.b = vy0Var;
        this.h = vy0VarArr;
        this.e = context;
        this.c = iArr;
        this.d = ewbVar;
        this.n = zArr;
        this.s = inputtonconnectoauthsessionArr;
        this.f = nfVar;
    }
}
