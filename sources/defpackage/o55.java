package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class o55 implements zec {
    public final byte a = 0;
    public final boolean b;
    public final byte[] c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public o55(x55 x55Var, byte[] bArr, t55 t55Var, s45 s45Var, boolean z, z35 z35Var) {
        this.d = x55Var;
        this.c = bArr;
        this.e = t55Var;
        this.f = s45Var;
        this.b = z;
        this.g = z35Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                x55 x55Var = (x55) this.d;
                byte[] bArr = this.c;
                t55 t55Var = (t55) this.e;
                s45 s45Var = (s45) this.f;
                boolean z = this.b;
                z35 z35Var = (z35) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        t55Var.o = true;
                        if (!z && t55Var.l < 0) {
                            if ("disconnect".equals(t55Var.e)) {
                                x55Var.y(t55Var, z35Var, new JSONObject(), -1, null, s45Var);
                                return;
                            } else if ("signData".equals(t55Var.e)) {
                                if (x55Var.A(t55Var) && !x55Var.i(t55Var)) {
                                    Utilities.e.c(new co1(x55Var, z35Var, t55Var, s45Var, (byte) 26));
                                    return;
                                } else {
                                    x55Var.y(t55Var, z35Var, null, 0, "Request expired or wallet changed", s45Var);
                                    return;
                                }
                            } else if ("signMessage".equals(t55Var.e)) {
                                WalletEngine2 walletEngine2 = x55Var.b.b;
                                if (walletEngine2 != null && x55Var.A(t55Var) && !x55Var.i(t55Var)) {
                                    w55 w55Var = t55Var.f;
                                    walletEngine2.signMessage(z35Var, w55Var, "ton-connect:" + t55Var.a.id + ":" + t55Var.b, new nu0(x55Var, t55Var, z35Var, s45Var, (byte) 8));
                                    return;
                                }
                                x55Var.y(t55Var, z35Var, null, 0, "Wallet unavailable or request expired", s45Var);
                                return;
                            } else {
                                x55Var.B(t55Var, z35Var, s45Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = t55Var.l;
                            str = t55Var.j;
                        }
                        x55Var.y(t55Var, z35Var, null, i, str, s45Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    t55Var.n = true;
                }
                s45Var.a(x55.z(tL_error, "claimRequest"));
                return;
            default:
                boolean z2 = this.b;
                e3d e3dVar = (e3d) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                km3 km3Var = (km3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    h3d.k[e3dVar.b] = true;
                    h3d.z(e3dVar, widgetQueryType, bArr2, iArr, km3Var);
                    return;
                }
                km3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                return;
        }
    }

    public o55(boolean z, e3d e3dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, km3 km3Var) {
        this.b = z;
        this.d = e3dVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = km3Var;
    }
}
