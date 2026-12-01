package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class o75 implements ihc {
    public final byte a = 0;
    public final boolean b;
    public final byte[] c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public o75(x75 x75Var, byte[] bArr, t75 t75Var, z55 z55Var, boolean z, r55 r55Var) {
        this.d = x75Var;
        this.c = bArr;
        this.e = t75Var;
        this.f = z55Var;
        this.b = z;
        this.g = r55Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                x75 x75Var = (x75) this.d;
                byte[] bArr = this.c;
                t75 t75Var = (t75) this.e;
                z55 z55Var = (z55) this.f;
                boolean z = this.b;
                r55 r55Var = (r55) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        t75Var.o = true;
                        if (!z && t75Var.l < 0) {
                            if ("disconnect".equals(t75Var.e)) {
                                x75Var.y(t75Var, r55Var, new JSONObject(), -1, null, z55Var);
                                return;
                            } else if ("signData".equals(t75Var.e)) {
                                if (x75Var.A(t75Var) && !x75Var.i(t75Var)) {
                                    Utilities.e.c(new po1(x75Var, r55Var, t75Var, z55Var, (byte) 26));
                                    return;
                                } else {
                                    x75Var.y(t75Var, r55Var, null, 0, "Request expired or wallet changed", z55Var);
                                    return;
                                }
                            } else if ("signMessage".equals(t75Var.e)) {
                                WalletEngine2 walletEngine2 = x75Var.b.b;
                                if (walletEngine2 != null && x75Var.A(t75Var) && !x75Var.i(t75Var)) {
                                    w75 w75Var = t75Var.f;
                                    walletEngine2.signMessage(r55Var, w75Var, "ton-connect:" + t75Var.a.id + ":" + t75Var.b, new zu0(x75Var, t75Var, r55Var, z55Var, (byte) 8));
                                    return;
                                }
                                x75Var.y(t75Var, r55Var, null, 0, "Wallet unavailable or request expired", z55Var);
                                return;
                            } else {
                                x75Var.B(t75Var, r55Var, z55Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = t75Var.l;
                            str = t75Var.j;
                        }
                        x75Var.y(t75Var, r55Var, null, i, str, z55Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    t75Var.n = true;
                }
                z55Var.a(x75.z(tL_error, "claimRequest"));
                return;
            default:
                boolean z2 = this.b;
                x5d x5dVar = (x5d) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                en3 en3Var = (en3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    a6d.k[x5dVar.b] = true;
                    a6d.z(x5dVar, widgetQueryType, bArr2, iArr, en3Var);
                    return;
                }
                en3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                return;
        }
    }

    public o75(boolean z, x5d x5dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, en3 en3Var) {
        this.b = z;
        this.d = x5dVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = en3Var;
    }
}
