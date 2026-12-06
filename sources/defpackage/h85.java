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
public final class h85 implements fkc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public h85(h95 h95Var, j75 j75Var, b75 b75Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = h95Var;
        this.d = j75Var;
        this.e = b75Var;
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
                h95 h95Var = (h95) this.b;
                la6 la6Var = (la6) this.d;
                String str = (String) this.c;
                String str2 = (String) this.e;
                String str3 = (String) this.f;
                String str4 = (String) this.g;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                h95Var.getClass();
                if (tL_error == null && tonconnectsession2 != null) {
                    ArrayList arrayList = h95Var.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                        if (tonconnectsession3.id == tonconnectsession2.id && (tonconnectsession3.manifest != null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing)) {
                            tonconnectsession = tonconnectsession3;
                            h95Var.p(tonconnectsession);
                            la6Var.a(new c95(tonconnectsession, str, str2, str3, str4), null);
                            return;
                        }
                    }
                    tonconnectsession = tonconnectsession2;
                    h95Var.p(tonconnectsession);
                    la6Var.a(new c95(tonconnectsession, str, str2, str3, str4), null);
                    return;
                }
                la6Var.a(null, h95.z(tL_error, "createSession"));
                return;
            case 1:
                h95 h95Var2 = (h95) this.b;
                j75 j75Var = (j75) this.d;
                TL_wallet.tonConnectSession tonconnectsession4 = (TL_wallet.tonConnectSession) this.e;
                String str5 = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                c95 c95Var = (c95) this.g;
                b75 b75Var = (b75) obj;
                String str6 = (String) obj2;
                h95Var2.getClass();
                if (str6 == null) {
                    if (b75Var == null) {
                        str6 = "Recovery phrase is unavailable";
                    } else {
                        b75 b = b75Var.b();
                        Utilities.e.b(new lf7(h95Var2, b, tonconnectsession4, str5, bArr, c95Var, new j75(b, j75Var, (byte) 1), (byte) 8));
                        return;
                    }
                }
                j75Var.a(str6);
                return;
            case 2:
                h95 h95Var3 = (h95) this.b;
                lg2 lg2Var = (lg2) this.d;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                TL_wallet.tonConnectSession tonconnectsession5 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                c cVar = h95Var3.b;
                if (tL_error2 == null && tonconnectsession5 != null) {
                    if (tonconnectsession5.id == tL_urlAuthResultRequest.tc_session_id && tL_urlAuthResultRequest.tc_client_id.equals(tonconnectsession5.dapp_client_id) && !tonconnectsession5.closed && !tonconnectsession5.closing && tonconnectsession5.nonce != null && TextUtils.equals(str7, cVar.y()) && Arrays.equals(bArr2, cVar.E())) {
                        cVar.F(true, false, false, new g85(h95Var3, lg2Var, tonconnectsession5, str7, bArr2, jSONArray, tL_urlAuthResultRequest));
                        return;
                    } else {
                        lg2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        return;
                    }
                }
                lg2Var.a(null, h95.z(tL_error2, "createSession"));
                return;
            case 3:
                h95 h95Var4 = (h95) this.b;
                j75 j75Var2 = (j75) this.d;
                b75 b75Var2 = (b75) this.e;
                TL_wallet.tonConnectSession tonconnectsession6 = (TL_wallet.tonConnectSession) this.f;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.g;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                h95Var4.getClass();
                if (tL_error3 == null && tonconnectnexteventid != null) {
                    Utilities.e.b(new lf7(h95Var4, b75Var2, tonconnectsession6, str8, bArr3, tonconnectnexteventid, j75Var2, (byte) 10));
                    return;
                } else {
                    j75Var2.a(h95.z(tL_error3, "getNextEventId"));
                    return;
                }
            case 4:
                u95 u95Var = (u95) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.c;
                TextView textView = (TextView) this.e;
                g95 g95Var = (g95) this.f;
                jp1 jp1Var = (jp1) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!u95Var.e && !u95Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar2.q(wallettransaction.fee, true);
                        if (TextUtils.isEmpty(q)) {
                            V = fg6.V(null, null, 2131742712, r);
                        } else {
                            V = fg6.V(null, null, 2131742711, r, q);
                        }
                        textView.setText(V);
                    } else if (cVar2.A() < g95Var.c) {
                        iArr[0] = 2;
                        textView.setText(fg6.M0(2131742658, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(fg6.M0(2131742500, null));
                        if (str9 != null) {
                            h95.m("widget preview", str9);
                        }
                    }
                    jp1Var.run();
                    return;
                }
                return;
            default:
                m2b m2bVar = (m2b) this.b;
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
                    if (c.D(m2bVar.a).A() < stargiftdepositpayload.amount) {
                        textView2.setVisibility(8);
                        return;
                    } else {
                        runnableArr[0] = c.D(m2bVar.a).j(stargiftdepositpayload, new ff7(textView2, jArr, (byte) 11));
                        return;
                    }
                }
                return;
        }
    }

    public h85(h95 h95Var, Object obj, TLObject tLObject, String str, byte[] bArr, Object obj2, byte b) {
        this.a = b;
        this.b = h95Var;
        this.d = obj;
        this.e = tLObject;
        this.c = str;
        this.f = bArr;
        this.g = obj2;
    }

    public h85(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
