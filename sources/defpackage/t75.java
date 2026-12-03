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
public final class t75 implements jic {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public t75(t85 t85Var, v65 v65Var, n65 n65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = t85Var;
        this.d = v65Var;
        this.e = n65Var;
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
                t85 t85Var = (t85) this.b;
                w96 w96Var = (w96) this.d;
                String str = (String) this.c;
                String str2 = (String) this.e;
                String str3 = (String) this.f;
                String str4 = (String) this.g;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                t85Var.getClass();
                if (tL_error == null && tonconnectsession2 != null) {
                    ArrayList arrayList = t85Var.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                        if (tonconnectsession3.id == tonconnectsession2.id && (tonconnectsession3.manifest != null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing)) {
                            tonconnectsession = tonconnectsession3;
                            t85Var.p(tonconnectsession);
                            w96Var.a(new o85(tonconnectsession, str, str2, str3, str4), null);
                            return;
                        }
                    }
                    tonconnectsession = tonconnectsession2;
                    t85Var.p(tonconnectsession);
                    w96Var.a(new o85(tonconnectsession, str, str2, str3, str4), null);
                    return;
                }
                w96Var.a(null, t85.z(tL_error, "createSession"));
                return;
            case 1:
                t85 t85Var2 = (t85) this.b;
                v65 v65Var = (v65) this.d;
                TL_wallet.tonConnectSession tonconnectsession4 = (TL_wallet.tonConnectSession) this.e;
                String str5 = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                o85 o85Var = (o85) this.g;
                n65 n65Var = (n65) obj;
                String str6 = (String) obj2;
                t85Var2.getClass();
                if (str6 == null) {
                    if (n65Var == null) {
                        str6 = "Recovery phrase is unavailable";
                    } else {
                        n65 b = n65Var.b();
                        Utilities.e.b(new we7(t85Var2, b, tonconnectsession4, str5, bArr, o85Var, new v65(b, v65Var, (byte) 1), (byte) 8));
                        return;
                    }
                }
                v65Var.a(str6);
                return;
            case 2:
                t85 t85Var3 = (t85) this.b;
                hg2 hg2Var = (hg2) this.d;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                TL_wallet.tonConnectSession tonconnectsession5 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                c cVar = t85Var3.b;
                if (tL_error2 == null && tonconnectsession5 != null) {
                    if (tonconnectsession5.id == tL_urlAuthResultRequest.tc_session_id && tL_urlAuthResultRequest.tc_client_id.equals(tonconnectsession5.dapp_client_id) && !tonconnectsession5.closed && !tonconnectsession5.closing && tonconnectsession5.nonce != null && TextUtils.equals(str7, cVar.y()) && Arrays.equals(bArr2, cVar.E())) {
                        cVar.F(true, false, false, new s75(t85Var3, hg2Var, tonconnectsession5, str7, bArr2, jSONArray, tL_urlAuthResultRequest));
                        return;
                    } else {
                        hg2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        return;
                    }
                }
                hg2Var.a(null, t85.z(tL_error2, "createSession"));
                return;
            case 3:
                t85 t85Var4 = (t85) this.b;
                v65 v65Var2 = (v65) this.d;
                n65 n65Var2 = (n65) this.e;
                TL_wallet.tonConnectSession tonconnectsession6 = (TL_wallet.tonConnectSession) this.f;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.g;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                t85Var4.getClass();
                if (tL_error3 == null && tonconnectnexteventid != null) {
                    Utilities.e.b(new we7(t85Var4, n65Var2, tonconnectsession6, str8, bArr3, tonconnectnexteventid, v65Var2, (byte) 10));
                    return;
                } else {
                    v65Var2.a(t85.z(tL_error3, "getNextEventId"));
                    return;
                }
            case 4:
                g95 g95Var = (g95) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.c;
                TextView textView = (TextView) this.e;
                s85 s85Var = (s85) this.f;
                ep1 ep1Var = (ep1) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!g95Var.e && !g95Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar2.q(wallettransaction.fee, true);
                        if (TextUtils.isEmpty(q)) {
                            V = qf6.V(null, null, 2131742754, r);
                        } else {
                            V = qf6.V(null, null, 2131742753, r, q);
                        }
                        textView.setText(V);
                    } else if (cVar2.A() < s85Var.c) {
                        iArr[0] = 2;
                        textView.setText(qf6.M0(2131742700, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(qf6.M0(2131742542, null));
                        if (str9 != null) {
                            t85.m("widget preview", str9);
                        }
                    }
                    ep1Var.run();
                    return;
                }
                return;
            default:
                q0b q0bVar = (q0b) this.b;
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
                    if (c.D(q0bVar.a).A() < stargiftdepositpayload.amount) {
                        textView2.setVisibility(8);
                        return;
                    } else {
                        runnableArr[0] = c.D(q0bVar.a).j(stargiftdepositpayload, new ne7(textView2, jArr, (byte) 11));
                        return;
                    }
                }
                return;
        }
    }

    public t75(t85 t85Var, Object obj, TLObject tLObject, String str, byte[] bArr, Object obj2, byte b) {
        this.a = b;
        this.b = t85Var;
        this.d = obj;
        this.e = tLObject;
        this.c = str;
        this.f = bArr;
        this.g = obj2;
    }

    public t75(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
