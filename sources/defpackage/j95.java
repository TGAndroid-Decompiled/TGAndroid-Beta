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
public final class j95 implements Runnable {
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

    public j95(lt1 lt1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, ndc ndcVar, o8 o8Var, ArrayList arrayList2) {
        this.a = (byte) 4;
        this.b = lt1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = ndcVar;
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
                ma5 ma5Var = (ma5) obj8;
                h85 h85Var = (h85) obj7;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str2 = (String) serializable;
                byte[] bArr = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                pg2 pg2Var = (pg2) obj;
                ma5Var.getClass();
                try {
                    bm.f3(new lf7((Object) ma5Var, str2, (Object) bArr, (Object) ma5.s(h85Var, tonconnectsession, str2, bArr, jSONArray, tL_urlAuthResultRequest.domain, null, tonconnectchallenge, ma5Var.f.getCurrentTime()), (Object) pg2Var, (Object) tonconnectsession, (byte) 14));
                    return;
                } catch (Exception e) {
                    pg2Var.a(null, ma5.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final ma5 ma5Var2 = (ma5) obj8;
                final String str3 = (String) serializable;
                final byte[] bArr2 = (byte[]) obj5;
                final TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str4 = ((ja5) obj2).a;
                final pg2 pg2Var2 = (pg2) obj;
                final h85 h85Var2 = (h85) obj7;
                final JSONArray jSONArray2 = (JSONArray) obj4;
                final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) obj3;
                c cVar = ma5Var2.b;
                if (TextUtils.equals(str3, cVar.y()) && Arrays.equals(bArr2, cVar.E()) && ((str = tonconnectsession2.client_id) == null || str4.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession2.id;
                    tonconnectregisterkey.client_id = str4;
                    ma5Var2.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new zkc() {
                        @Override
                        public final void a(Object obj9, Object obj10) {
                            ma5 ma5Var3 = ma5.this;
                            pg2 pg2Var3 = pg2Var2;
                            h85 h85Var3 = h85Var2;
                            TL_wallet.tonConnectSession tonconnectsession3 = tonconnectsession2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                            TL_wallet.tonConnectChallenge tonconnectchallenge2 = (TL_wallet.tonConnectChallenge) obj9;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj10;
                            ma5Var3.getClass();
                            if (tL_error == null && tonconnectchallenge2 != null) {
                                Utilities.e.b(new j95(ma5Var3, h85Var3, tonconnectsession3, str5, bArr3, jSONArray3, tL_urlAuthResultRequest3, tonconnectchallenge2, pg2Var3, (byte) 0));
                            } else {
                                pg2Var3.a(null, ma5.z(tL_error, "registerKey"));
                            }
                        }
                    });
                    return;
                }
                pg2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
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
                notificationsCustomSettingsActivity.q0(true);
                return;
            case 3:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = (TLRPC.TL_urlAuthResultRequest) obj3;
                vy0 vy0Var = (vy0) obj8;
                vy0[] vy0VarArr = (vy0[]) obj7;
                Context context = (Context) obj6;
                int[] iArr = (int[]) serializable;
                iwb iwbVar = (iwb) obj5;
                boolean[] zArr = (boolean[]) obj4;
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj2;
                of ofVar = (of) obj;
                if (!tL_urlAuthResultRequest3.request_wallet) {
                    ny7.a = vy0Var;
                    vy0Var.show();
                    return;
                }
                lr7 D = ma5.D(context, iArr[0], null, tL_urlAuthResultRequest3, iwbVar, new aa5(vy0VarArr, zArr, inputtonconnectoauthsessionArr, tL_urlAuthResultRequest3, vy0Var, ofVar, (byte) 5), new sk7(vy0VarArr, zArr, (byte) 27));
                vy0VarArr[0] = D;
                ny7.a = D;
                return;
            default:
                final lt1 lt1Var = (lt1) obj8;
                boolean[] zArr2 = (boolean[]) obj7;
                String str5 = (String) serializable;
                LinearLayout linearLayout = (LinearLayout) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                String str6 = (String) obj4;
                final ndc ndcVar = (ndc) obj3;
                final o8 o8Var = (o8) obj2;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    if (str5 != null && (A0 = dcc.A0(dcc.F0(str5, null, null, false))) != null) {
                        c8 c8Var = new c8(2, lt1Var.d, lt1Var.getContext(), false, false);
                        c8Var.setChecked(true);
                        c8Var.setText(A0);
                        linearLayout.addView(c8Var);
                    }
                    int size = arrayList6.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj9 = arrayList6.get(i2);
                        i2++;
                        fdc fdcVar = (fdc) obj9;
                        final String str7 = fdcVar.a;
                        if (!TextUtils.equals(str7, str6)) {
                            c8 c8Var2 = new c8(2, lt1Var.d, lt1Var.getContext(), false, false);
                            if (str5 != null && str5.equals(str7)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c8Var2.setChecked(z2);
                            c8Var2.setText(fdcVar.b);
                            if (!z2) {
                                c8Var2.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view) {
                                        byte b2 = r5;
                                        o8 o8Var2 = o8Var;
                                        String str8 = str7;
                                        ndc ndcVar2 = ndcVar;
                                        lt1 lt1Var2 = lt1Var;
                                        switch (b2) {
                                            case 0:
                                                ndcVar2.J(lt1Var2.b, str8);
                                                o8Var2.d(true);
                                                lt1Var2.b();
                                                return;
                                            default:
                                                ndcVar2.J(lt1Var2.b, str8);
                                                o8Var2.d(true);
                                                lt1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(c8Var2);
                        }
                    }
                    linearLayout.addView(new l8(lt1Var.getContext(), lt1Var.d), k1f.o(-1, 8));
                    int size2 = arrayList7.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj10 = arrayList7.get(i3);
                        i3++;
                        fdc fdcVar2 = (fdc) obj10;
                        final String str8 = fdcVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            if (str5 != null && str5.equals(str8)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c8 c8Var3 = new c8(2, lt1Var.d, lt1Var.getContext(), false, false);
                            c8Var3.setChecked(z);
                            c8Var3.setText(fdcVar2.b);
                            if (!z) {
                                c8Var3.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view) {
                                        byte b2 = r5;
                                        o8 o8Var2 = o8Var;
                                        String str82 = str8;
                                        ndc ndcVar2 = ndcVar;
                                        lt1 lt1Var2 = lt1Var;
                                        switch (b2) {
                                            case 0:
                                                ndcVar2.J(lt1Var2.b, str82);
                                                o8Var2.d(true);
                                                lt1Var2.b();
                                                return;
                                            default:
                                                ndcVar2.J(lt1Var2.b, str82);
                                                o8Var2.d(true);
                                                lt1Var2.b();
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

    public j95(ma5 ma5Var, String str, byte[] bArr, TL_wallet.tonConnectSession tonconnectsession, ja5 ja5Var, pg2 pg2Var, h85 h85Var, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = (byte) 1;
        this.b = ma5Var;
        this.c = str;
        this.d = bArr;
        this.e = tonconnectsession;
        this.s = ja5Var;
        this.f = pg2Var;
        this.h = h85Var;
        this.n = jSONArray;
        this.r = tL_urlAuthResultRequest;
    }

    public j95(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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

    public j95(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, vy0 vy0Var, vy0[] vy0VarArr, Context context, int[] iArr, iwb iwbVar, boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, of ofVar) {
        this.a = (byte) 3;
        this.r = tL_urlAuthResultRequest;
        this.b = vy0Var;
        this.h = vy0VarArr;
        this.e = context;
        this.c = iArr;
        this.d = iwbVar;
        this.n = zArr;
        this.s = inputtonconnectoauthsessionArr;
        this.f = ofVar;
    }
}
