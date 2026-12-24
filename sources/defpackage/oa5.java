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
public final class oa5 implements vpc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public oa5(pb5 pb5Var, w85 w85Var, j95 j95Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = pb5Var;
        this.d = w85Var;
        this.e = j95Var;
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
                pb5 pb5Var = (pb5) this.b;
                dd6 dd6Var = (dd6) this.d;
                String str = (String) this.c;
                String str2 = (String) this.e;
                String str3 = (String) this.f;
                String str4 = (String) this.g;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                pb5Var.getClass();
                if (tL_error == null && tonconnectsession2 != null) {
                    ArrayList arrayList = pb5Var.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                        if (tonconnectsession3.id == tonconnectsession2.id && (tonconnectsession3.manifest != null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing)) {
                            tonconnectsession = tonconnectsession3;
                            pb5Var.p(tonconnectsession);
                            dd6Var.a(new kb5(tonconnectsession, str, str2, str3, str4), null);
                            return;
                        }
                    }
                    tonconnectsession = tonconnectsession2;
                    pb5Var.p(tonconnectsession);
                    dd6Var.a(new kb5(tonconnectsession, str, str2, str3, str4), null);
                    return;
                }
                dd6Var.a(null, pb5.z(tL_error, "createSession"));
                return;
            case 1:
                pb5 pb5Var2 = (pb5) this.b;
                w85 w85Var = (w85) this.d;
                TL_wallet.tonConnectSession tonconnectsession4 = (TL_wallet.tonConnectSession) this.e;
                String str5 = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                kb5 kb5Var = (kb5) this.g;
                j95 j95Var = (j95) obj;
                String str6 = (String) obj2;
                pb5Var2.getClass();
                if (str6 == null) {
                    if (j95Var == null) {
                        str6 = "Recovery phrase is unavailable";
                    } else {
                        j95 b = j95Var.b();
                        Utilities.e.b(new li7(pb5Var2, b, tonconnectsession4, str5, bArr, kb5Var, new w85(b, w85Var, (byte) 3), (byte) 8));
                        return;
                    }
                }
                w85Var.a(str6);
                return;
            case 2:
                pb5 pb5Var3 = (pb5) this.b;
                xg2 xg2Var = (xg2) this.d;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                TL_wallet.tonConnectSession tonconnectsession5 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                c cVar = pb5Var3.b;
                if (tL_error2 == null && tonconnectsession5 != null) {
                    if (tonconnectsession5.id == tL_urlAuthResultRequest.tc_session_id && tL_urlAuthResultRequest.tc_client_id.equals(tonconnectsession5.dapp_client_id) && !tonconnectsession5.closed && !tonconnectsession5.closing && tonconnectsession5.nonce != null && TextUtils.equals(str7, cVar.A()) && Arrays.equals(bArr2, cVar.G())) {
                        cVar.H(true, false, false, new na5(pb5Var3, xg2Var, tonconnectsession5, str7, bArr2, jSONArray, tL_urlAuthResultRequest));
                        return;
                    } else {
                        xg2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        return;
                    }
                }
                xg2Var.a(null, pb5.z(tL_error2, "createSession"));
                return;
            case 3:
                pb5 pb5Var4 = (pb5) this.b;
                w85 w85Var2 = (w85) this.d;
                j95 j95Var2 = (j95) this.e;
                TL_wallet.tonConnectSession tonconnectsession6 = (TL_wallet.tonConnectSession) this.f;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.g;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                pb5Var4.getClass();
                if (tL_error3 == null && tonconnectnexteventid != null) {
                    Utilities.e.b(new li7(pb5Var4, j95Var2, tonconnectsession6, str8, bArr3, tonconnectnexteventid, w85Var2, (byte) 10));
                    return;
                } else {
                    w85Var2.a(pb5.z(tL_error3, "getNextEventId"));
                    return;
                }
            case 4:
                cc5 cc5Var = (cc5) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.c;
                TextView textView = (TextView) this.e;
                ob5 ob5Var = (ob5) this.f;
                hp1 hp1Var = (hp1) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!cc5Var.e && !cc5Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                        CharSequence s = cVar2.s(wallettransaction.fee, true);
                        if (TextUtils.isEmpty(s)) {
                            V = wi6.V(null, null, 2131742590, t);
                        } else {
                            V = wi6.V(null, null, 2131742589, t, s);
                        }
                        textView.setText(V);
                    } else if (cVar2.C() < ob5Var.c) {
                        iArr[0] = 2;
                        textView.setText(wi6.M0(2131742536, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(wi6.M0(2131742374, null));
                        if (str9 != null) {
                            pb5.m("widget preview", str9);
                        }
                    }
                    hp1Var.run();
                    return;
                }
                return;
            default:
                o6b o6bVar = (o6b) this.b;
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
                    if (c.F(o6bVar.a).C() < stargiftdepositpayload.amount) {
                        textView2.setVisibility(8);
                        return;
                    } else {
                        runnableArr[0] = c.F(o6bVar.a).l(stargiftdepositpayload, new ji7(textView2, jArr, (byte) 10));
                        return;
                    }
                }
                return;
        }
    }

    public oa5(pb5 pb5Var, Object obj, TLObject tLObject, String str, byte[] bArr, Object obj2, byte b) {
        this.a = b;
        this.b = pb5Var;
        this.d = obj;
        this.e = tLObject;
        this.c = str;
        this.f = bArr;
        this.g = obj2;
    }

    public oa5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
