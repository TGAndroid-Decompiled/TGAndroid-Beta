package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class eg5 implements dyc {
    public final byte a = 1;
    public final fh5 b;
    public final TL_wallet.tonConnectSession c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public eg5(fh5 fh5Var, ej2 ej2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = fh5Var;
        this.f = ej2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fh5 fh5Var = this.b;
        switch (b) {
            case 0:
                je5 je5Var = (je5) this.f;
                ye5 ye5Var = (ye5) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                ah5 ah5Var = (ah5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                fh5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new mq0(fh5Var, ye5Var, tonconnectsession, str, bArr, ah5Var, tonconnectchallenge, je5Var, (byte) 4));
                    return;
                } else {
                    je5Var.a(fh5.z(tL_error, "registerKey"));
                    return;
                }
            default:
                ej2 ej2Var = (ej2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                ye5 ye5Var2 = (ye5) obj;
                String str3 = (String) obj2;
                fh5Var.getClass();
                if (str3 == null && ye5Var2 != null) {
                    ye5 b2 = ye5Var2.b();
                    Utilities.e.b(new mq0(fh5Var, b2, tonconnectsession2, str2, bArr2, jSONArray, tL_urlAuthResultRequest, new ej2(b2, ej2Var, (byte) 24), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                ej2Var.a(null, str3);
                return;
        }
    }

    public eg5(fh5 fh5Var, je5 je5Var, ye5 ye5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, ah5 ah5Var) {
        this.b = fh5Var;
        this.f = je5Var;
        this.g = ye5Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = ah5Var;
    }
}
