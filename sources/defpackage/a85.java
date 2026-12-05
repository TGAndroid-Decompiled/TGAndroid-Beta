package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class a85 implements yjc {
    public final byte a = 0;
    public final b95 b;
    public final TL_wallet.tonConnectSession c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public a85(b95 b95Var, gg2 gg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = b95Var;
        this.f = gg2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        b95 b95Var = this.b;
        switch (b) {
            case 0:
                d75 d75Var = (d75) this.f;
                v65 v65Var = (v65) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                w85 w85Var = (w85) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                b95Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new lo0(b95Var, v65Var, tonconnectsession, str, bArr, w85Var, tonconnectchallenge, d75Var, (byte) 4));
                    return;
                } else {
                    d75Var.a(b95.z(tL_error, "registerKey"));
                    return;
                }
            default:
                gg2 gg2Var = (gg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                v65 v65Var2 = (v65) obj;
                String str3 = (String) obj2;
                b95Var.getClass();
                if (str3 == null && v65Var2 != null) {
                    v65 b2 = v65Var2.b();
                    Utilities.e.b(new lo0(b95Var, b2, tonconnectsession2, str2, bArr2, jSONArray, tL_urlAuthResultRequest, new gg2(b2, gg2Var, (byte) 23), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                gg2Var.a(null, str3);
                return;
        }
    }

    public a85(b95 b95Var, d75 d75Var, v65 v65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, w85 w85Var) {
        this.b = b95Var;
        this.f = d75Var;
        this.g = v65Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = w85Var;
    }
}
