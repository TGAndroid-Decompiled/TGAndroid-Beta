package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class ba5 implements jmc {
    public final byte a = 0;
    public final cb5 b;
    public final TL_wallet.tonConnectSession c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ba5(cb5 cb5Var, xg2 xg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = cb5Var;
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
        cb5 cb5Var = this.b;
        switch (b) {
            case 0:
                j85 j85Var = (j85) this.f;
                w85 w85Var = (w85) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                xa5 xa5Var = (xa5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cb5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new wo0(cb5Var, w85Var, tonconnectsession, str, bArr, xa5Var, tonconnectchallenge, j85Var, (byte) 4));
                    return;
                } else {
                    j85Var.a(cb5.z(tL_error, "registerKey"));
                    return;
                }
            default:
                xg2 xg2Var = (xg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                w85 w85Var2 = (w85) obj;
                String str3 = (String) obj2;
                cb5Var.getClass();
                if (str3 == null && w85Var2 != null) {
                    w85 b2 = w85Var2.b();
                    Utilities.e.b(new wo0(cb5Var, b2, tonconnectsession2, str2, bArr2, jSONArray, tL_urlAuthResultRequest, new xg2(b2, xg2Var, (byte) 22), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                xg2Var.a(null, str3);
                return;
        }
    }

    public ba5(cb5 cb5Var, j85 j85Var, w85 w85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, xa5 xa5Var) {
        this.b = cb5Var;
        this.f = j85Var;
        this.g = w85Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = xa5Var;
    }
}
