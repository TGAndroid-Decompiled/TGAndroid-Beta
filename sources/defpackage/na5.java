package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class na5 implements vpc {
    public final byte a = 0;
    public final pb5 b;
    public final TL_wallet.tonConnectSession c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public na5(pb5 pb5Var, xg2 xg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = pb5Var;
        this.f = xg2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        pb5 pb5Var = this.b;
        switch (b) {
            case 0:
                w85 w85Var = (w85) this.f;
                j95 j95Var = (j95) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                kb5 kb5Var = (kb5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                pb5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new uo0(pb5Var, j95Var, tonconnectsession, str, bArr, kb5Var, tonconnectchallenge, w85Var, (byte) 4));
                    return;
                } else {
                    w85Var.a(pb5.z(tL_error, "registerKey"));
                    return;
                }
            default:
                xg2 xg2Var = (xg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                j95 j95Var2 = (j95) obj;
                String str3 = (String) obj2;
                pb5Var.getClass();
                if (str3 == null && j95Var2 != null) {
                    j95 b2 = j95Var2.b();
                    Utilities.e.b(new uo0(pb5Var, b2, tonconnectsession2, str2, bArr2, jSONArray, tL_urlAuthResultRequest, new xg2(b2, xg2Var, (byte) 22), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                xg2Var.a(null, str3);
                return;
        }
    }

    public na5(pb5 pb5Var, w85 w85Var, j95 j95Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, kb5 kb5Var) {
        this.b = pb5Var;
        this.f = w85Var;
        this.g = j95Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = kb5Var;
    }
}
