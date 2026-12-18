package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class ue5 implements rvc {
    public final byte a = 1;
    public final wf5 b;
    public final TL_wallet.tonConnectSession c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ue5(wf5 wf5Var, ai2 ai2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = wf5Var;
        this.f = ai2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        wf5 wf5Var = this.b;
        switch (b) {
            case 0:
                cd5 cd5Var = (cd5) this.f;
                pd5 pd5Var = (pd5) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                rf5 rf5Var = (rf5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                wf5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new mp0(wf5Var, pd5Var, tonconnectsession, str, bArr, rf5Var, tonconnectchallenge, cd5Var, (byte) 4));
                    return;
                } else {
                    cd5Var.a(wf5.z(tL_error, "registerKey"));
                    return;
                }
            default:
                ai2 ai2Var = (ai2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                pd5 pd5Var2 = (pd5) obj;
                String str3 = (String) obj2;
                wf5Var.getClass();
                if (str3 == null && pd5Var2 != null) {
                    pd5 b2 = pd5Var2.b();
                    Utilities.e.b(new mp0(wf5Var, b2, tonconnectsession2, str2, bArr2, jSONArray, tL_urlAuthResultRequest, new ai2(b2, ai2Var, (byte) 22), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                ai2Var.a(null, str3);
                return;
        }
    }

    public ue5(wf5 wf5Var, cd5 cd5Var, pd5 pd5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, rf5 rf5Var) {
        this.b = wf5Var;
        this.f = cd5Var;
        this.g = pd5Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = rf5Var;
    }
}
