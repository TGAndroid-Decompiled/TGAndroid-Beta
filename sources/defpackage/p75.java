package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class p75 implements lhc {
    public final byte a = 0;
    public final boolean b;
    public final byte[] c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public p75(y75 y75Var, byte[] bArr, u75 u75Var, a65 a65Var, boolean z, s55 s55Var) {
        this.d = y75Var;
        this.c = bArr;
        this.e = u75Var;
        this.f = a65Var;
        this.b = z;
        this.g = s55Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                y75 y75Var = (y75) this.d;
                byte[] bArr = this.c;
                u75 u75Var = (u75) this.e;
                a65 a65Var = (a65) this.f;
                boolean z = this.b;
                s55 s55Var = (s55) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        u75Var.o = true;
                        if (!z && u75Var.l < 0) {
                            if ("disconnect".equals(u75Var.e)) {
                                y75Var.y(u75Var, s55Var, new JSONObject(), -1, null, a65Var);
                                return;
                            } else if ("signData".equals(u75Var.e)) {
                                if (y75Var.A(u75Var) && !y75Var.i(u75Var)) {
                                    Utilities.e.c(new po1(y75Var, s55Var, u75Var, a65Var, (byte) 26));
                                    return;
                                } else {
                                    y75Var.y(u75Var, s55Var, null, 0, "Request expired or wallet changed", a65Var);
                                    return;
                                }
                            } else if ("signMessage".equals(u75Var.e)) {
                                WalletEngine2 walletEngine2 = y75Var.b.b;
                                if (walletEngine2 != null && y75Var.A(u75Var) && !y75Var.i(u75Var)) {
                                    x75 x75Var = u75Var.f;
                                    walletEngine2.signMessage(s55Var, x75Var, "ton-connect:" + u75Var.a.id + ":" + u75Var.b, new zu0(y75Var, u75Var, s55Var, a65Var, (byte) 8));
                                    return;
                                }
                                y75Var.y(u75Var, s55Var, null, 0, "Wallet unavailable or request expired", a65Var);
                                return;
                            } else {
                                y75Var.B(u75Var, s55Var, a65Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = u75Var.l;
                            str = u75Var.j;
                        }
                        y75Var.y(u75Var, s55Var, null, i, str, a65Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    u75Var.n = true;
                }
                a65Var.a(y75.z(tL_error, "claimRequest"));
                return;
            default:
                boolean z2 = this.b;
                z5d z5dVar = (z5d) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                fn3 fn3Var = (fn3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    d6d.k[z5dVar.b] = true;
                    d6d.z(z5dVar, widgetQueryType, bArr2, iArr, fn3Var);
                    return;
                }
                fn3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                return;
        }
    }

    public p75(boolean z, z5d z5dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, fn3 fn3Var) {
        this.b = z;
        this.d = z5dVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = fn3Var;
    }
}
