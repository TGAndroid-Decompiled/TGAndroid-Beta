package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class s75 implements jic {
    public final byte a = 1;
    public final t85 b;
    public final TL_wallet.tonConnectSession c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public s75(t85 t85Var, hg2 hg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = t85Var;
        this.f = hg2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        t85 t85Var = this.b;
        switch (b) {
            case 0:
                v65 v65Var = (v65) this.f;
                n65 n65Var = (n65) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                o85 o85Var = (o85) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                t85Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new lo0(t85Var, n65Var, tonconnectsession, str, bArr, o85Var, tonconnectchallenge, v65Var, (byte) 4));
                    return;
                } else {
                    v65Var.a(t85.z(tL_error, "registerKey"));
                    return;
                }
            default:
                hg2 hg2Var = (hg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                n65 n65Var2 = (n65) obj;
                String str3 = (String) obj2;
                t85Var.getClass();
                if (str3 == null && n65Var2 != null) {
                    n65 b2 = n65Var2.b();
                    Utilities.e.b(new lo0(t85Var, b2, tonconnectsession2, str2, bArr2, jSONArray, tL_urlAuthResultRequest, new hg2(b2, hg2Var, (byte) 23), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                hg2Var.a(null, str3);
                return;
        }
    }

    public s75(t85 t85Var, v65 v65Var, n65 n65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, o85 o85Var) {
        this.b = t85Var;
        this.f = v65Var;
        this.g = n65Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = o85Var;
    }
}
