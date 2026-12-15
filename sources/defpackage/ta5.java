package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class ta5 implements jmc {
    public final byte a = 0;
    public final boolean b;
    public final byte[] c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ta5(cb5 cb5Var, byte[] bArr, ya5 ya5Var, j85 j85Var, boolean z, w85 w85Var) {
        this.d = cb5Var;
        this.c = bArr;
        this.e = ya5Var;
        this.f = j85Var;
        this.b = z;
        this.g = w85Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                cb5 cb5Var = (cb5) this.d;
                byte[] bArr = this.c;
                ya5 ya5Var = (ya5) this.e;
                j85 j85Var = (j85) this.f;
                boolean z = this.b;
                w85 w85Var = (w85) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        ya5Var.o = true;
                        if (!z && ya5Var.l < 0) {
                            if ("disconnect".equals(ya5Var.e)) {
                                cb5Var.y(ya5Var, w85Var, new JSONObject(), -1, null, j85Var);
                                return;
                            } else if ("signData".equals(ya5Var.e)) {
                                if (cb5Var.A(ya5Var) && !cb5Var.i(ya5Var)) {
                                    Utilities.e.b(new kp1(cb5Var, w85Var, ya5Var, j85Var, (byte) 27));
                                    return;
                                } else {
                                    cb5Var.y(ya5Var, w85Var, null, 0, "Request expired or wallet changed", j85Var);
                                    return;
                                }
                            } else if ("signMessage".equals(ya5Var.e)) {
                                WalletEngine2 walletEngine2 = cb5Var.b.b;
                                if (walletEngine2 != null && cb5Var.A(ya5Var) && !cb5Var.i(ya5Var)) {
                                    bb5 bb5Var = ya5Var.f;
                                    walletEngine2.signMessage(w85Var, bb5Var, "ton-connect:" + ya5Var.a.id + ":" + ya5Var.b, new wv0(cb5Var, ya5Var, w85Var, j85Var, (byte) 8));
                                    return;
                                }
                                cb5Var.y(ya5Var, w85Var, null, 0, "Wallet unavailable or request expired", j85Var);
                                return;
                            } else {
                                cb5Var.B(ya5Var, w85Var, j85Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = ya5Var.l;
                            str = ya5Var.j;
                        }
                        cb5Var.y(ya5Var, w85Var, null, i, str, j85Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    ya5Var.n = true;
                }
                j85Var.a(cb5.z(tL_error, "claimRequest"));
                return;
            default:
                boolean z2 = this.b;
                bbd bbdVar = (bbd) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                so3 so3Var = (so3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    ebd.k[bbdVar.b] = true;
                    ebd.z(bbdVar, widgetQueryType, bArr2, iArr, so3Var);
                    return;
                }
                so3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                return;
        }
    }

    public ta5(boolean z, bbd bbdVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, so3 so3Var) {
        this.b = z;
        this.d = bbdVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = so3Var;
    }
}
