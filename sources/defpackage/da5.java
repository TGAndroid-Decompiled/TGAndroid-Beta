package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class da5 implements zkc {
    public final byte a = 0;
    public final boolean b;
    public final byte[] c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public da5(ma5 ma5Var, byte[] bArr, ia5 ia5Var, u75 u75Var, boolean z, h85 h85Var) {
        this.d = ma5Var;
        this.c = bArr;
        this.e = ia5Var;
        this.f = u75Var;
        this.b = z;
        this.g = h85Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                ma5 ma5Var = (ma5) this.d;
                byte[] bArr = this.c;
                ia5 ia5Var = (ia5) this.e;
                u75 u75Var = (u75) this.f;
                boolean z = this.b;
                h85 h85Var = (h85) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        ia5Var.o = true;
                        if (!z && ia5Var.l < 0) {
                            if ("disconnect".equals(ia5Var.e)) {
                                ma5Var.y(ia5Var, h85Var, new JSONObject(), -1, null, u75Var);
                                return;
                            } else if ("signData".equals(ia5Var.e)) {
                                if (ma5Var.A(ia5Var) && !ma5Var.i(ia5Var)) {
                                    Utilities.e.b(new np1(ma5Var, h85Var, ia5Var, u75Var, (byte) 26));
                                    return;
                                } else {
                                    ma5Var.y(ia5Var, h85Var, null, 0, "Request expired or wallet changed", u75Var);
                                    return;
                                }
                            } else if ("signMessage".equals(ia5Var.e)) {
                                WalletEngine2 walletEngine2 = ma5Var.b.b;
                                if (walletEngine2 != null && ma5Var.A(ia5Var) && !ma5Var.i(ia5Var)) {
                                    la5 la5Var = ia5Var.f;
                                    walletEngine2.signMessage(h85Var, la5Var, "ton-connect:" + ia5Var.a.id + ":" + ia5Var.b, new wv0(ma5Var, ia5Var, h85Var, u75Var, (byte) 8));
                                    return;
                                }
                                ma5Var.y(ia5Var, h85Var, null, 0, "Wallet unavailable or request expired", u75Var);
                                return;
                            } else {
                                ma5Var.B(ia5Var, h85Var, u75Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = ia5Var.l;
                            str = ia5Var.j;
                        }
                        ma5Var.y(ia5Var, h85Var, null, i, str, u75Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    ia5Var.n = true;
                }
                u75Var.a(ma5.z(tL_error, "claimRequest"));
                return;
            default:
                boolean z2 = this.b;
                p9d p9dVar = (p9d) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                go3 go3Var = (go3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    s9d.k[p9dVar.b] = true;
                    s9d.z(p9dVar, widgetQueryType, bArr2, iArr, go3Var);
                    return;
                }
                go3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                return;
        }
    }

    public da5(boolean z, p9d p9dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, go3 go3Var) {
        this.b = z;
        this.d = p9dVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = go3Var;
    }
}
