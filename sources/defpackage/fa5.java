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
public final class fa5 implements smc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public fa5(fb5 fb5Var, m85 m85Var, z85 z85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = fb5Var;
        this.d = m85Var;
        this.e = z85Var;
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
                fb5 fb5Var = (fb5) this.b;
                pc6 pc6Var = (pc6) this.d;
                String str = (String) this.c;
                String str2 = (String) this.e;
                String str3 = (String) this.f;
                String str4 = (String) this.g;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                fb5Var.getClass();
                if (tL_error == null && tonconnectsession2 != null) {
                    ArrayList arrayList = fb5Var.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                        if (tonconnectsession3.id == tonconnectsession2.id && (tonconnectsession3.manifest != null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing)) {
                            tonconnectsession = tonconnectsession3;
                            fb5Var.p(tonconnectsession);
                            pc6Var.a(new ab5(tonconnectsession, str, str2, str3, str4), null);
                            return;
                        }
                    }
                    tonconnectsession = tonconnectsession2;
                    fb5Var.p(tonconnectsession);
                    pc6Var.a(new ab5(tonconnectsession, str, str2, str3, str4), null);
                    return;
                }
                pc6Var.a(null, fb5.z(tL_error, "createSession"));
                return;
            case 1:
                fb5 fb5Var2 = (fb5) this.b;
                m85 m85Var = (m85) this.d;
                TL_wallet.tonConnectSession tonconnectsession4 = (TL_wallet.tonConnectSession) this.e;
                String str5 = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                ab5 ab5Var = (ab5) this.g;
                z85 z85Var = (z85) obj;
                String str6 = (String) obj2;
                fb5Var2.getClass();
                if (str6 == null) {
                    if (z85Var == null) {
                        str6 = "Recovery phrase is unavailable";
                    } else {
                        z85 b = z85Var.b();
                        Utilities.e.b(new fh7(fb5Var2, b, tonconnectsession4, str5, bArr, ab5Var, new m85(b, m85Var, (byte) 2), (byte) 8));
                        return;
                    }
                }
                m85Var.a(str6);
                return;
            case 2:
                fb5 fb5Var3 = (fb5) this.b;
                xg2 xg2Var = (xg2) this.d;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                TL_wallet.tonConnectSession tonconnectsession5 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                c cVar = fb5Var3.b;
                if (tL_error2 == null && tonconnectsession5 != null) {
                    if (tonconnectsession5.id == tL_urlAuthResultRequest.tc_session_id && tL_urlAuthResultRequest.tc_client_id.equals(tonconnectsession5.dapp_client_id) && !tonconnectsession5.closed && !tonconnectsession5.closing && tonconnectsession5.nonce != null && TextUtils.equals(str7, cVar.y()) && Arrays.equals(bArr2, cVar.E())) {
                        cVar.F(true, false, false, new ea5(fb5Var3, xg2Var, tonconnectsession5, str7, bArr2, jSONArray, tL_urlAuthResultRequest));
                        return;
                    } else {
                        xg2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        return;
                    }
                }
                xg2Var.a(null, fb5.z(tL_error2, "createSession"));
                return;
            case 3:
                fb5 fb5Var4 = (fb5) this.b;
                m85 m85Var2 = (m85) this.d;
                z85 z85Var2 = (z85) this.e;
                TL_wallet.tonConnectSession tonconnectsession6 = (TL_wallet.tonConnectSession) this.f;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.g;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                fb5Var4.getClass();
                if (tL_error3 == null && tonconnectnexteventid != null) {
                    Utilities.e.b(new fh7(fb5Var4, z85Var2, tonconnectsession6, str8, bArr3, tonconnectnexteventid, m85Var2, (byte) 10));
                    return;
                } else {
                    m85Var2.a(fb5.z(tL_error3, "getNextEventId"));
                    return;
                }
            case 4:
                tb5 tb5Var = (tb5) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.c;
                TextView textView = (TextView) this.e;
                eb5 eb5Var = (eb5) this.f;
                hb5 hb5Var = (hb5) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!tb5Var.e && !tb5Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar2.q(wallettransaction.fee, true);
                        if (TextUtils.isEmpty(q)) {
                            V = ii6.V(null, null, 2131742672, r);
                        } else {
                            V = ii6.V(null, null, 2131742671, r, q);
                        }
                        textView.setText(V);
                    } else if (cVar2.A() < eb5Var.c) {
                        iArr[0] = 2;
                        textView.setText(ii6.M0(2131742618, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(ii6.M0(2131742457, null));
                        if (str9 != null) {
                            fb5.m("widget preview", str9);
                        }
                    }
                    hb5Var.run();
                    return;
                }
                return;
            default:
                t4b t4bVar = (t4b) this.b;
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
                    if (c.D(t4bVar.a).A() < stargiftdepositpayload.amount) {
                        textView2.setVisibility(8);
                        return;
                    } else {
                        runnableArr[0] = c.D(t4bVar.a).j(stargiftdepositpayload, new ch7(textView2, jArr, (byte) 11));
                        return;
                    }
                }
                return;
        }
    }

    public fa5(fb5 fb5Var, Object obj, TLObject tLObject, String str, byte[] bArr, Object obj2, byte b) {
        this.a = b;
        this.b = fb5Var;
        this.d = obj;
        this.e = tLObject;
        this.c = str;
        this.f = bArr;
        this.g = obj2;
    }

    public fa5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
