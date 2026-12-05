package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class s85 implements yjc {
    public final byte a = 0;
    public final boolean b;
    public final byte[] c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public s85(b95 b95Var, byte[] bArr, x85 x85Var, d75 d75Var, boolean z, v65 v65Var) {
        this.d = b95Var;
        this.c = bArr;
        this.e = x85Var;
        this.f = d75Var;
        this.b = z;
        this.g = v65Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                b95 b95Var = (b95) this.d;
                byte[] bArr = this.c;
                x85 x85Var = (x85) this.e;
                d75 d75Var = (d75) this.f;
                boolean z = this.b;
                v65 v65Var = (v65) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        x85Var.o = true;
                        if (!z && x85Var.l < 0) {
                            if ("disconnect".equals(x85Var.e)) {
                                b95Var.y(x85Var, v65Var, new JSONObject(), -1, null, d75Var);
                                return;
                            } else if ("signData".equals(x85Var.e)) {
                                if (b95Var.A(x85Var) && !b95Var.i(x85Var)) {
                                    Utilities.e.b(new dp1(b95Var, v65Var, x85Var, d75Var, (byte) 26));
                                    return;
                                } else {
                                    b95Var.y(x85Var, v65Var, null, 0, "Request expired or wallet changed", d75Var);
                                    return;
                                }
                            } else if ("signMessage".equals(x85Var.e)) {
                                WalletEngine2 walletEngine2 = b95Var.b.b;
                                if (walletEngine2 != null && b95Var.A(x85Var) && !b95Var.i(x85Var)) {
                                    a95 a95Var = x85Var.f;
                                    walletEngine2.signMessage(v65Var, a95Var, "ton-connect:" + x85Var.a.id + ":" + x85Var.b, new mv0(b95Var, x85Var, v65Var, d75Var, (byte) 8));
                                    return;
                                }
                                b95Var.y(x85Var, v65Var, null, 0, "Wallet unavailable or request expired", d75Var);
                                return;
                            } else {
                                b95Var.B(x85Var, v65Var, d75Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = x85Var.l;
                            str = x85Var.j;
                        }
                        b95Var.y(x85Var, v65Var, null, i, str, d75Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    x85Var.n = true;
                }
                d75Var.a(b95.z(tL_error, "claimRequest"));
                return;
            default:
                boolean z2 = this.b;
                q8d q8dVar = (q8d) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                xn3 xn3Var = (xn3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    t8d.k[q8dVar.b] = true;
                    t8d.z(q8dVar, widgetQueryType, bArr2, iArr, xn3Var);
                    return;
                }
                xn3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                return;
        }
    }

    public s85(boolean z, q8d q8dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, xn3 xn3Var) {
        this.b = z;
        this.d = q8dVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = xn3Var;
    }
}
