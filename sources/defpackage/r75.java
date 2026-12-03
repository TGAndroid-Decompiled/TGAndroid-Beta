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
public final class r75 implements iic {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public r75(r85 r85Var, t65 t65Var, l65 l65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = r85Var;
        this.d = t65Var;
        this.e = l65Var;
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
                r85 r85Var = (r85) this.b;
                u96 u96Var = (u96) this.d;
                String str = (String) this.c;
                String str2 = (String) this.e;
                String str3 = (String) this.f;
                String str4 = (String) this.g;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                r85Var.getClass();
                if (tL_error == null && tonconnectsession2 != null) {
                    ArrayList arrayList = r85Var.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                        if (tonconnectsession3.id == tonconnectsession2.id && (tonconnectsession3.manifest != null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing)) {
                            tonconnectsession = tonconnectsession3;
                            r85Var.p(tonconnectsession);
                            u96Var.a(new m85(tonconnectsession, str, str2, str3, str4), null);
                            return;
                        }
                    }
                    tonconnectsession = tonconnectsession2;
                    r85Var.p(tonconnectsession);
                    u96Var.a(new m85(tonconnectsession, str, str2, str3, str4), null);
                    return;
                }
                u96Var.a(null, r85.z(tL_error, "createSession"));
                return;
            case 1:
                r85 r85Var2 = (r85) this.b;
                t65 t65Var = (t65) this.d;
                TL_wallet.tonConnectSession tonconnectsession4 = (TL_wallet.tonConnectSession) this.e;
                String str5 = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                m85 m85Var = (m85) this.g;
                l65 l65Var = (l65) obj;
                String str6 = (String) obj2;
                r85Var2.getClass();
                if (str6 == null) {
                    if (l65Var == null) {
                        str6 = "Recovery phrase is unavailable";
                    } else {
                        l65 b = l65Var.b();
                        Utilities.e.c(new ue7(r85Var2, b, tonconnectsession4, str5, bArr, m85Var, new t65(b, t65Var, (byte) 1), (byte) 8));
                        return;
                    }
                }
                t65Var.a(str6);
                return;
            case 2:
                r85 r85Var3 = (r85) this.b;
                gg2 gg2Var = (gg2) this.d;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                TL_wallet.tonConnectSession tonconnectsession5 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                c cVar = r85Var3.b;
                if (tL_error2 == null && tonconnectsession5 != null) {
                    if (tonconnectsession5.id == tL_urlAuthResultRequest.tc_session_id && tL_urlAuthResultRequest.tc_client_id.equals(tonconnectsession5.dapp_client_id) && !tonconnectsession5.closed && !tonconnectsession5.closing && tonconnectsession5.nonce != null && TextUtils.equals(str7, cVar.y()) && Arrays.equals(bArr2, cVar.E())) {
                        cVar.F(true, false, false, new q75(r85Var3, gg2Var, tonconnectsession5, str7, bArr2, jSONArray, tL_urlAuthResultRequest));
                        return;
                    } else {
                        gg2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        return;
                    }
                }
                gg2Var.a(null, r85.z(tL_error2, "createSession"));
                return;
            case 3:
                r85 r85Var4 = (r85) this.b;
                t65 t65Var2 = (t65) this.d;
                l65 l65Var2 = (l65) this.e;
                TL_wallet.tonConnectSession tonconnectsession6 = (TL_wallet.tonConnectSession) this.f;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.g;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                r85Var4.getClass();
                if (tL_error3 == null && tonconnectnexteventid != null) {
                    Utilities.e.c(new ue7(r85Var4, l65Var2, tonconnectsession6, str8, bArr3, tonconnectnexteventid, t65Var2, (byte) 10));
                    return;
                } else {
                    t65Var2.a(r85.z(tL_error3, "getNextEventId"));
                    return;
                }
            case 4:
                e95 e95Var = (e95) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.c;
                TextView textView = (TextView) this.e;
                q85 q85Var = (q85) this.f;
                cp1 cp1Var = (cp1) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!e95Var.e && !e95Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar2.q(wallettransaction.fee, true);
                        if (TextUtils.isEmpty(q)) {
                            V = of6.V(null, null, 2131742756, r);
                        } else {
                            V = of6.V(null, null, 2131742755, r, q);
                        }
                        textView.setText(V);
                    } else if (cVar2.A() < q85Var.c) {
                        iArr[0] = 2;
                        textView.setText(of6.M0(2131742702, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(of6.M0(2131742544, null));
                        if (str9 != null) {
                            r85.m("widget preview", str9);
                        }
                    }
                    cp1Var.run();
                    return;
                }
                return;
            default:
                p0b p0bVar = (p0b) this.b;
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
                    if (c.D(p0bVar.a).A() < stargiftdepositpayload.amount) {
                        textView2.setVisibility(8);
                        return;
                    } else {
                        runnableArr[0] = c.D(p0bVar.a).j(stargiftdepositpayload, new le7(textView2, jArr, (byte) 11));
                        return;
                    }
                }
                return;
        }
    }

    public r75(r85 r85Var, Object obj, TLObject tLObject, String str, byte[] bArr, Object obj2, byte b) {
        this.a = b;
        this.b = r85Var;
        this.d = obj;
        this.e = tLObject;
        this.c = str;
        this.f = bArr;
        this.g = obj2;
    }

    public r75(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
