package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class ca5 implements qkc {
    public final byte a = 0;
    public final boolean b;
    public final byte[] c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ca5(la5 la5Var, byte[] bArr, ha5 ha5Var, t75 t75Var, boolean z, g85 g85Var) {
        this.d = la5Var;
        this.c = bArr;
        this.e = ha5Var;
        this.f = t75Var;
        this.b = z;
        this.g = g85Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                la5 la5Var = (la5) this.d;
                byte[] bArr = this.c;
                ha5 ha5Var = (ha5) this.e;
                t75 t75Var = (t75) this.f;
                boolean z = this.b;
                g85 g85Var = (g85) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        ha5Var.o = true;
                        if (!z && ha5Var.l < 0) {
                            if ("disconnect".equals(ha5Var.e)) {
                                la5Var.y(ha5Var, g85Var, new JSONObject(), -1, null, t75Var);
                                return;
                            } else if ("signData".equals(ha5Var.e)) {
                                if (la5Var.A(ha5Var) && !la5Var.i(ha5Var)) {
                                    Utilities.e.b(new lp1(la5Var, g85Var, ha5Var, t75Var, (byte) 26));
                                    return;
                                } else {
                                    la5Var.y(ha5Var, g85Var, null, 0, "Request expired or wallet changed", t75Var);
                                    return;
                                }
                            } else if ("signMessage".equals(ha5Var.e)) {
                                WalletEngine2 walletEngine2 = la5Var.b.b;
                                if (walletEngine2 != null && la5Var.A(ha5Var) && !la5Var.i(ha5Var)) {
                                    ka5 ka5Var = ha5Var.f;
                                    walletEngine2.signMessage(g85Var, ka5Var, "ton-connect:" + ha5Var.a.id + ":" + ha5Var.b, new wv0(la5Var, ha5Var, g85Var, t75Var, (byte) 8));
                                    return;
                                }
                                la5Var.y(ha5Var, g85Var, null, 0, "Wallet unavailable or request expired", t75Var);
                                return;
                            } else {
                                la5Var.B(ha5Var, g85Var, t75Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = ha5Var.l;
                            str = ha5Var.j;
                        }
                        la5Var.y(ha5Var, g85Var, null, i, str, t75Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    ha5Var.n = true;
                }
                t75Var.a(la5.z(tL_error, "claimRequest"));
                return;
            default:
                boolean z2 = this.b;
                g9d g9dVar = (g9d) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                fo3 fo3Var = (fo3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    j9d.k[g9dVar.b] = true;
                    j9d.z(g9dVar, widgetQueryType, bArr2, iArr, fo3Var);
                    return;
                }
                fo3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                return;
        }
    }

    public ca5(boolean z, g9d g9dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, fo3 fo3Var) {
        this.b = z;
        this.d = g9dVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = fo3Var;
    }
}
