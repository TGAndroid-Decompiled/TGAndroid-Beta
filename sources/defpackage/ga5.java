package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class ga5 implements vmc {
    public final byte a = 0;
    public final ib5 b;
    public final TL_wallet.tonConnectSession c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ga5(ib5 ib5Var, xg2 xg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = ib5Var;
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
        ib5 ib5Var = this.b;
        switch (b) {
            case 0:
                o85 o85Var = (o85) this.f;
                b95 b95Var = (b95) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                db5 db5Var = (db5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ib5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new wo0(ib5Var, b95Var, tonconnectsession, str, bArr, db5Var, tonconnectchallenge, o85Var, (byte) 4));
                    return;
                } else {
                    o85Var.a(ib5.z(tL_error, "registerKey"));
                    return;
                }
            default:
                xg2 xg2Var = (xg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                b95 b95Var2 = (b95) obj;
                String str3 = (String) obj2;
                ib5Var.getClass();
                if (str3 == null && b95Var2 != null) {
                    b95 b2 = b95Var2.b();
                    Utilities.e.b(new wo0(ib5Var, b2, tonconnectsession2, str2, bArr2, jSONArray, tL_urlAuthResultRequest, new xg2(b2, xg2Var, (byte) 22), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                xg2Var.a(null, str3);
                return;
        }
    }

    public ga5(ib5 ib5Var, o85 o85Var, b95 b95Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, db5 db5Var) {
        this.b = ib5Var;
        this.f = o85Var;
        this.g = b95Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = db5Var;
    }
}
