package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class l95 implements zkc {
    public final byte a = 1;
    public final ma5 b;
    public final TL_wallet.tonConnectSession c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public l95(ma5 ma5Var, pg2 pg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = ma5Var;
        this.f = pg2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ma5 ma5Var = this.b;
        switch (b) {
            case 0:
                u75 u75Var = (u75) this.f;
                h85 h85Var = (h85) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                ha5 ha5Var = (ha5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ma5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new vo0(ma5Var, h85Var, tonconnectsession, str, bArr, ha5Var, tonconnectchallenge, u75Var, (byte) 4));
                    return;
                } else {
                    u75Var.a(ma5.z(tL_error, "registerKey"));
                    return;
                }
            default:
                pg2 pg2Var = (pg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                h85 h85Var2 = (h85) obj;
                String str3 = (String) obj2;
                ma5Var.getClass();
                if (str3 == null && h85Var2 != null) {
                    h85 b2 = h85Var2.b();
                    Utilities.e.b(new vo0(ma5Var, b2, tonconnectsession2, str2, bArr2, jSONArray, tL_urlAuthResultRequest, new pg2(b2, pg2Var, (byte) 23), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                pg2Var.a(null, str3);
                return;
        }
    }

    public l95(ma5 ma5Var, u75 u75Var, h85 h85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, ha5 ha5Var) {
        this.b = ma5Var;
        this.f = u75Var;
        this.g = h85Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = ha5Var;
    }
}
