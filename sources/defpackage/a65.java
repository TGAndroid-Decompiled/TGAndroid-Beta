package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class a65 implements ggc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public a65(a75 a75Var, c55 c55Var, u45 u45Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = a75Var;
        this.d = c55Var;
        this.e = u45Var;
        this.f = tonconnectsession;
        this.c = str;
        this.g = bArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TL_wallet.tonConnectSession tonconnectsession;
        CharSequence V;
        int i = 0;
        switch (this.a) {
            case 0:
                a75 a75Var = (a75) this.b;
                e86 e86Var = (e86) this.d;
                String str = (String) this.c;
                String str2 = (String) this.e;
                String str3 = (String) this.f;
                String str4 = (String) this.g;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                a75Var.getClass();
                if (tL_error == null && tonconnectsession2 != null) {
                    ArrayList arrayList = a75Var.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                        if (tonconnectsession3.id == tonconnectsession2.id && (tonconnectsession3.manifest != null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing)) {
                            tonconnectsession = tonconnectsession3;
                            a75Var.p(tonconnectsession);
                            e86Var.a(new v65(tonconnectsession, str, str2, str3, str4), null);
                            return;
                        }
                    }
                    tonconnectsession = tonconnectsession2;
                    a75Var.p(tonconnectsession);
                    e86Var.a(new v65(tonconnectsession, str, str2, str3, str4), null);
                    return;
                }
                e86Var.a(null, a75.z(tL_error, "createSession"));
                return;
            case 1:
                a75 a75Var2 = (a75) this.b;
                c55 c55Var = (c55) this.d;
                TL_wallet.tonConnectSession tonconnectsession4 = (TL_wallet.tonConnectSession) this.e;
                String str5 = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                v65 v65Var = (v65) this.g;
                u45 u45Var = (u45) obj;
                String str6 = (String) obj2;
                a75Var2.getClass();
                if (str6 == null) {
                    if (u45Var == null) {
                        str6 = "Recovery phrase is unavailable";
                    } else {
                        u45 b = u45Var.b();
                        Utilities.e.c(new bd7(a75Var2, b, tonconnectsession4, str5, bArr, v65Var, new c55(b, c55Var, (byte) 1), (byte) 8));
                        return;
                    }
                }
                c55Var.a(str6);
                return;
            case 2:
                a75 a75Var3 = (a75) this.b;
                af2 af2Var = (af2) this.d;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                TL_wallet.tonConnectSession tonconnectsession5 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                c cVar = a75Var3.b;
                if (tL_error2 == null && tonconnectsession5 != null) {
                    if (tonconnectsession5.id == tL_urlAuthResultRequest.tc_session_id && tL_urlAuthResultRequest.tc_client_id.equals(tonconnectsession5.dapp_client_id) && !tonconnectsession5.closed && !tonconnectsession5.closing && tonconnectsession5.nonce != null && TextUtils.equals(str7, cVar.y()) && Arrays.equals(bArr2, cVar.E())) {
                        cVar.F(true, false, false, new z55(a75Var3, af2Var, tonconnectsession5, str7, bArr2, jSONArray, tL_urlAuthResultRequest));
                        return;
                    } else {
                        af2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        return;
                    }
                }
                af2Var.a(null, a75.z(tL_error2, "createSession"));
                return;
            case 3:
                a75 a75Var4 = (a75) this.b;
                c55 c55Var2 = (c55) this.d;
                u45 u45Var2 = (u45) this.e;
                TL_wallet.tonConnectSession tonconnectsession6 = (TL_wallet.tonConnectSession) this.f;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.g;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                a75Var4.getClass();
                if (tL_error3 == null && tonconnectnexteventid != null) {
                    Utilities.e.c(new bd7(a75Var4, u45Var2, tonconnectsession6, str8, bArr3, tonconnectnexteventid, c55Var2, (byte) 10));
                    return;
                } else {
                    c55Var2.a(a75.z(tL_error3, "getNextEventId"));
                    return;
                }
            case 4:
                n75 n75Var = (n75) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.c;
                TextView textView = (TextView) this.e;
                z65 z65Var = (z65) this.f;
                co1 co1Var = (co1) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!n75Var.e && !n75Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar2.q(wallettransaction.fee, true);
                        if (TextUtils.isEmpty(q)) {
                            V = xd6.V(null, null, 2131742762, r);
                        } else {
                            V = xd6.V(null, null, 2131742761, r, q);
                        }
                        textView.setText(V);
                    } else if (cVar2.A() < z65Var.c) {
                        iArr[0] = 2;
                        textView.setText(xd6.M0(2131742708, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(xd6.M0(2131742550, null));
                        if (str9 != null) {
                            a75.m("widget preview", str9);
                        }
                    }
                    co1Var.run();
                    return;
                }
                return;
            default:
                sya syaVar = (sya) this.b;
                TextView textView2 = (TextView) this.c;
                TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = (TL_stars.starGiftDepositPayload[]) this.e;
                Runnable[] runnableArr = (Runnable[]) this.f;
                long[] jArr = (long[]) this.g;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!((boolean[]) this.d)[0]) {
                    if (stargiftdepositpayload == null) {
                        textView2.setVisibility(8);
                        return;
                    }
                    stargiftdepositpayloadArr[0] = stargiftdepositpayload;
                    if (c.D(syaVar.a).A() < stargiftdepositpayload.amount) {
                        textView2.setVisibility(8);
                        return;
                    } else {
                        runnableArr[0] = c.D(syaVar.a).j(stargiftdepositpayload, new sc7(textView2, jArr, (byte) 11));
                        return;
                    }
                }
                return;
        }
    }

    public a65(a75 a75Var, Object obj, TLObject tLObject, String str, byte[] bArr, Object obj2, byte b) {
        this.a = b;
        this.b = a75Var;
        this.d = obj;
        this.e = tLObject;
        this.c = str;
        this.f = bArr;
        this.g = obj2;
    }

    public a65(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
