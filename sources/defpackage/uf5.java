package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class uf5 implements jhe {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public uf5(wg5 wg5Var, ee5 ee5Var, re5 re5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = wg5Var;
        this.d = ee5Var;
        this.g = re5Var;
        this.e = tonconnectsession;
        this.c = str;
        this.f = bArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TL_wallet.tonConnectSession tonconnectsession;
        CharSequence V;
        int i = 0;
        switch (this.a) {
            case 0:
                wg5 wg5Var = (wg5) this.b;
                ee5 ee5Var = (ee5) this.d;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.e;
                String str = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                sg5 sg5Var = (sg5) this.g;
                re5 re5Var = (re5) obj;
                String str2 = (String) obj2;
                wg5Var.getClass();
                if (str2 == null) {
                    if (re5Var == null) {
                        str2 = "Recovery phrase is unavailable";
                    } else {
                        re5 b = re5Var.b();
                        Utilities.e.b(new bo7(wg5Var, b, tonconnectsession2, str, bArr, sg5Var, new ee5(b, ee5Var, (byte) 5), (byte) 8));
                        return;
                    }
                }
                ee5Var.a(str2);
                return;
            case 1:
                wg5 wg5Var2 = (wg5) this.b;
                yi6 yi6Var = (yi6) this.d;
                String str3 = (String) this.c;
                String str4 = (String) this.e;
                String str5 = (String) this.f;
                String str6 = (String) this.g;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                wg5Var2.getClass();
                if (tL_error == null && tonconnectsession3 != null) {
                    ArrayList arrayList = wg5Var2.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        TL_wallet.tonConnectSession tonconnectsession4 = (TL_wallet.tonConnectSession) obj3;
                        if (tonconnectsession4.id == tonconnectsession3.id && (tonconnectsession4.manifest != null || tonconnectsession4.manifest_error != null || tonconnectsession4.closed || tonconnectsession4.closing)) {
                            tonconnectsession = tonconnectsession4;
                            wg5Var2.p(tonconnectsession);
                            yi6Var.a(new sg5(tonconnectsession, str3, str4, str5, str6), null);
                            return;
                        }
                    }
                    tonconnectsession = tonconnectsession3;
                    wg5Var2.p(tonconnectsession);
                    yi6Var.a(new sg5(tonconnectsession, str3, str4, str5, str6), null);
                    return;
                }
                yi6Var.a(null, wg5.z(tL_error, "createSession"));
                return;
            case 2:
                wg5 wg5Var3 = (wg5) this.b;
                vi2 vi2Var = (vi2) this.d;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                TL_wallet.tonConnectSession tonconnectsession5 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                c cVar = wg5Var3.b;
                if (tL_error2 == null && tonconnectsession5 != null) {
                    if (tonconnectsession5.id == tL_urlAuthResultRequest.tc_session_id && tL_urlAuthResultRequest.tc_client_id.equals(tonconnectsession5.dapp_client_id) && !tonconnectsession5.closed && !tonconnectsession5.closing && tonconnectsession5.nonce != null && TextUtils.equals(str7, cVar.A()) && Arrays.equals(bArr2, cVar.G())) {
                        cVar.H(true, false, false, new xf5(wg5Var3, vi2Var, tonconnectsession5, str7, bArr2, jSONArray, tL_urlAuthResultRequest));
                        return;
                    } else {
                        vi2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        return;
                    }
                }
                vi2Var.a(null, wg5.z(tL_error2, "createSession"));
                return;
            case 3:
                wg5 wg5Var4 = (wg5) this.b;
                ee5 ee5Var2 = (ee5) this.d;
                re5 re5Var2 = (re5) this.g;
                TL_wallet.tonConnectSession tonconnectsession6 = (TL_wallet.tonConnectSession) this.e;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.f;
                s9c s9cVar = (s9c) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                wg5Var4.getClass();
                if (tL_error3 == null && s9cVar != null) {
                    Utilities.e.b(new bo7(wg5Var4, re5Var2, tonconnectsession6, str8, bArr3, s9cVar, ee5Var2, (byte) 9));
                    return;
                } else {
                    ee5Var2.a(wg5.z(tL_error3, "getNextEventId"));
                    return;
                }
            case 4:
                jh5 jh5Var = (jh5) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.e;
                TextView textView = (TextView) this.c;
                vg5 vg5Var = (vg5) this.f;
                xq1 xq1Var = (xq1) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!jh5Var.e && !jh5Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                        CharSequence s = cVar2.s(wallettransaction.fee, true);
                        if (TextUtils.isEmpty(s)) {
                            V = qo6.V(null, null, 2131742562, t);
                        } else {
                            V = qo6.V(null, null, 2131742561, t, s);
                        }
                        textView.setText(V);
                    } else if (cVar2.C() < vg5Var.c) {
                        iArr[0] = 2;
                        textView.setText(qo6.M0(2131742508, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(qo6.M0(2131742346, null));
                        if (str9 != null) {
                            wg5.m("widget preview", str9);
                        }
                    }
                    xq1Var.run();
                    return;
                }
                return;
            default:
                geb gebVar = (geb) this.b;
                TextView textView2 = (TextView) this.e;
                qoc[] qocVarArr = (qoc[]) this.c;
                Runnable[] runnableArr = (Runnable[]) this.f;
                long[] jArr = (long[]) this.g;
                qoc qocVar = (qoc) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!((boolean[]) this.d)[0]) {
                    if (qocVar == null) {
                        textView2.setVisibility(8);
                        return;
                    }
                    qocVarArr[0] = qocVar;
                    if (c.F(gebVar.a).C() < qocVar.amount) {
                        textView2.setVisibility(8);
                        return;
                    } else {
                        runnableArr[0] = c.F(gebVar.a).l(qocVar, new en7(textView2, jArr, (byte) 12));
                        return;
                    }
                }
                return;
        }
    }

    public uf5(wg5 wg5Var, yi6 yi6Var, String str, String str2, String str3, String str4) {
        this.a = (byte) 1;
        this.b = wg5Var;
        this.d = yi6Var;
        this.c = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }

    public uf5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
