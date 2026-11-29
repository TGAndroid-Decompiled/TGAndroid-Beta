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
public final class s55 implements kfc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public s55(s65 s65Var, i45 i45Var, v45 v45Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = s65Var;
        this.d = i45Var;
        this.e = v45Var;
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
                s65 s65Var = (s65) this.b;
                v76 v76Var = (v76) this.d;
                String str = (String) this.c;
                String str2 = (String) this.e;
                String str3 = (String) this.f;
                String str4 = (String) this.g;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                s65Var.getClass();
                if (tL_error == null && tonconnectsession2 != null) {
                    ArrayList arrayList = s65Var.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                        if (tonconnectsession3.id == tonconnectsession2.id && (tonconnectsession3.manifest != null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing)) {
                            tonconnectsession = tonconnectsession3;
                            s65Var.p(tonconnectsession);
                            v76Var.a(new n65(tonconnectsession, str, str2, str3, str4), null);
                            return;
                        }
                    }
                    tonconnectsession = tonconnectsession2;
                    s65Var.p(tonconnectsession);
                    v76Var.a(new n65(tonconnectsession, str, str2, str3, str4), null);
                    return;
                }
                v76Var.a(null, s65.z(tL_error, "createSession"));
                return;
            case 1:
                s65 s65Var2 = (s65) this.b;
                i45 i45Var = (i45) this.d;
                TL_wallet.tonConnectSession tonconnectsession4 = (TL_wallet.tonConnectSession) this.e;
                String str5 = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                n65 n65Var = (n65) this.g;
                v45 v45Var = (v45) obj;
                String str6 = (String) obj2;
                s65Var2.getClass();
                if (str6 == null) {
                    if (v45Var == null) {
                        str6 = "Recovery phrase is unavailable";
                    } else {
                        v45 b = v45Var.b();
                        Utilities.e.c(new vc7(s65Var2, b, tonconnectsession4, str5, bArr, n65Var, new i45(b, i45Var, (byte) 1), (byte) 8));
                        return;
                    }
                }
                i45Var.a(str6);
                return;
            case 2:
                s65 s65Var3 = (s65) this.b;
                wf2 wf2Var = (wf2) this.d;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                TL_wallet.tonConnectSession tonconnectsession5 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                c cVar = s65Var3.b;
                if (tL_error2 == null && tonconnectsession5 != null) {
                    if (tonconnectsession5.id == tL_urlAuthResultRequest.tc_session_id && tL_urlAuthResultRequest.tc_client_id.equals(tonconnectsession5.dapp_client_id) && !tonconnectsession5.closed && !tonconnectsession5.closing && tonconnectsession5.nonce != null && TextUtils.equals(str7, cVar.x()) && Arrays.equals(bArr2, cVar.D())) {
                        cVar.E(true, false, false, new r55(s65Var3, wf2Var, tonconnectsession5, str7, bArr2, jSONArray, tL_urlAuthResultRequest));
                        return;
                    } else {
                        wf2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        return;
                    }
                }
                wf2Var.a(null, s65.z(tL_error2, "createSession"));
                return;
            case 3:
                s65 s65Var4 = (s65) this.b;
                i45 i45Var2 = (i45) this.d;
                v45 v45Var2 = (v45) this.e;
                TL_wallet.tonConnectSession tonconnectsession6 = (TL_wallet.tonConnectSession) this.f;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.g;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                s65Var4.getClass();
                if (tL_error3 == null && tonconnectnexteventid != null) {
                    Utilities.e.c(new vc7(s65Var4, v45Var2, tonconnectsession6, str8, bArr3, tonconnectnexteventid, i45Var2, (byte) 10));
                    return;
                } else {
                    i45Var2.a(s65.z(tL_error3, "getNextEventId"));
                    return;
                }
            case 4:
                f75 f75Var = (f75) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.c;
                TextView textView = (TextView) this.e;
                r65 r65Var = (r65) this.f;
                bp1 bp1Var = (bp1) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!f75Var.e && !f75Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar2.q(wallettransaction.fee, true);
                        if (TextUtils.isEmpty(q)) {
                            V = nd6.V(null, null, 2131742738, r);
                        } else {
                            V = nd6.V(null, null, 2131742737, r, q);
                        }
                        textView.setText(V);
                    } else if (cVar2.z() < r65Var.c) {
                        iArr[0] = 2;
                        textView.setText(nd6.M0(2131742684, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(nd6.M0(2131742585, null));
                        if (str9 != null) {
                            s65.m("widget preview", str9);
                        }
                    }
                    bp1Var.run();
                    return;
                }
                return;
            default:
                sxa sxaVar = (sxa) this.b;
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
                    if (c.C(sxaVar.a).z() < stargiftdepositpayload.amount) {
                        textView2.setVisibility(8);
                        return;
                    } else {
                        runnableArr[0] = c.C(sxaVar.a).j(stargiftdepositpayload, new yb7(textView2, jArr, (byte) 12));
                        return;
                    }
                }
                return;
        }
    }

    public s55(s65 s65Var, Object obj, TLObject tLObject, String str, byte[] bArr, Object obj2, byte b) {
        this.a = b;
        this.b = s65Var;
        this.d = obj;
        this.e = tLObject;
        this.c = str;
        this.f = bArr;
        this.g = obj2;
    }

    public s55(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
