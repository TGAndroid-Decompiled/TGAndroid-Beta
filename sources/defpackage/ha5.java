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
public final class ha5 implements vmc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ha5(ib5 ib5Var, o85 o85Var, b95 b95Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = ib5Var;
        this.d = o85Var;
        this.e = b95Var;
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
                ib5 ib5Var = (ib5) this.b;
                rc6 rc6Var = (rc6) this.d;
                String str = (String) this.c;
                String str2 = (String) this.e;
                String str3 = (String) this.f;
                String str4 = (String) this.g;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ib5Var.getClass();
                if (tL_error == null && tonconnectsession2 != null) {
                    ArrayList arrayList = ib5Var.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                        if (tonconnectsession3.id == tonconnectsession2.id && (tonconnectsession3.manifest != null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing)) {
                            tonconnectsession = tonconnectsession3;
                            ib5Var.p(tonconnectsession);
                            rc6Var.a(new db5(tonconnectsession, str, str2, str3, str4), null);
                            return;
                        }
                    }
                    tonconnectsession = tonconnectsession2;
                    ib5Var.p(tonconnectsession);
                    rc6Var.a(new db5(tonconnectsession, str, str2, str3, str4), null);
                    return;
                }
                rc6Var.a(null, ib5.z(tL_error, "createSession"));
                return;
            case 1:
                ib5 ib5Var2 = (ib5) this.b;
                o85 o85Var = (o85) this.d;
                TL_wallet.tonConnectSession tonconnectsession4 = (TL_wallet.tonConnectSession) this.e;
                String str5 = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                db5 db5Var = (db5) this.g;
                b95 b95Var = (b95) obj;
                String str6 = (String) obj2;
                ib5Var2.getClass();
                if (str6 == null) {
                    if (b95Var == null) {
                        str6 = "Recovery phrase is unavailable";
                    } else {
                        b95 b = b95Var.b();
                        Utilities.e.b(new hh7(ib5Var2, b, tonconnectsession4, str5, bArr, db5Var, new o85(b, o85Var, (byte) 2), (byte) 8));
                        return;
                    }
                }
                o85Var.a(str6);
                return;
            case 2:
                ib5 ib5Var3 = (ib5) this.b;
                xg2 xg2Var = (xg2) this.d;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                TL_wallet.tonConnectSession tonconnectsession5 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                c cVar = ib5Var3.b;
                if (tL_error2 == null && tonconnectsession5 != null) {
                    if (tonconnectsession5.id == tL_urlAuthResultRequest.tc_session_id && tL_urlAuthResultRequest.tc_client_id.equals(tonconnectsession5.dapp_client_id) && !tonconnectsession5.closed && !tonconnectsession5.closing && tonconnectsession5.nonce != null && TextUtils.equals(str7, cVar.y()) && Arrays.equals(bArr2, cVar.E())) {
                        cVar.F(true, false, false, new ga5(ib5Var3, xg2Var, tonconnectsession5, str7, bArr2, jSONArray, tL_urlAuthResultRequest));
                        return;
                    } else {
                        xg2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        return;
                    }
                }
                xg2Var.a(null, ib5.z(tL_error2, "createSession"));
                return;
            case 3:
                ib5 ib5Var4 = (ib5) this.b;
                o85 o85Var2 = (o85) this.d;
                b95 b95Var2 = (b95) this.e;
                TL_wallet.tonConnectSession tonconnectsession6 = (TL_wallet.tonConnectSession) this.f;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.g;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ib5Var4.getClass();
                if (tL_error3 == null && tonconnectnexteventid != null) {
                    Utilities.e.b(new hh7(ib5Var4, b95Var2, tonconnectsession6, str8, bArr3, tonconnectnexteventid, o85Var2, (byte) 10));
                    return;
                } else {
                    o85Var2.a(ib5.z(tL_error3, "getNextEventId"));
                    return;
                }
            case 4:
                wb5 wb5Var = (wb5) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.c;
                TextView textView = (TextView) this.e;
                hb5 hb5Var = (hb5) this.f;
                kb5 kb5Var = (kb5) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!wb5Var.e && !wb5Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar2.q(wallettransaction.fee, true);
                        if (TextUtils.isEmpty(q)) {
                            V = ki6.V(null, null, 2131742672, r);
                        } else {
                            V = ki6.V(null, null, 2131742671, r, q);
                        }
                        textView.setText(V);
                    } else if (cVar2.A() < hb5Var.c) {
                        iArr[0] = 2;
                        textView.setText(ki6.M0(2131742618, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(ki6.M0(2131742457, null));
                        if (str9 != null) {
                            ib5.m("widget preview", str9);
                        }
                    }
                    kb5Var.run();
                    return;
                }
                return;
            default:
                v4b v4bVar = (v4b) this.b;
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
                    if (c.D(v4bVar.a).A() < stargiftdepositpayload.amount) {
                        textView2.setVisibility(8);
                        return;
                    } else {
                        runnableArr[0] = c.D(v4bVar.a).j(stargiftdepositpayload, new eh7(textView2, jArr, (byte) 11));
                        return;
                    }
                }
                return;
        }
    }

    public ha5(ib5 ib5Var, Object obj, TLObject tLObject, String str, byte[] bArr, Object obj2, byte b) {
        this.a = b;
        this.b = ib5Var;
        this.d = obj;
        this.e = tLObject;
        this.c = str;
        this.f = bArr;
        this.g = obj2;
    }

    public ha5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
