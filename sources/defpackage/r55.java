package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class r55 implements kfc {
    public final byte a = 0;
    public final s65 b;
    public final TL_wallet.tonConnectSession c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public r55(s65 s65Var, wf2 wf2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = s65Var;
        this.f = wf2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        s65 s65Var = this.b;
        switch (b) {
            case 0:
                i45 i45Var = (i45) this.f;
                v45 v45Var = (v45) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                n65 n65Var = (n65) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                s65Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.c(new no0(s65Var, v45Var, tonconnectsession, str, bArr, n65Var, tonconnectchallenge, i45Var, (byte) 4));
                    return;
                } else {
                    i45Var.a(s65.z(tL_error, "registerKey"));
                    return;
                }
            default:
                wf2 wf2Var = (wf2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                v45 v45Var2 = (v45) obj;
                String str3 = (String) obj2;
                s65Var.getClass();
                if (str3 == null && v45Var2 != null) {
                    v45 b2 = v45Var2.b();
                    Utilities.e.c(new no0(s65Var, b2, tonconnectsession2, str2, bArr2, jSONArray, tL_urlAuthResultRequest, new wf2(b2, wf2Var, (byte) 25), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                wf2Var.a(null, str3);
                return;
        }
    }

    public r55(s65 s65Var, i45 i45Var, v45 v45Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, n65 n65Var) {
        this.b = s65Var;
        this.f = i45Var;
        this.g = v45Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = n65Var;
    }
}
