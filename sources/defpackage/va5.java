package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class va5 implements qmc {
    public final byte a = 0;
    public final boolean b;
    public final byte[] c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public va5(eb5 eb5Var, byte[] bArr, ab5 ab5Var, l85 l85Var, boolean z, y85 y85Var) {
        this.d = eb5Var;
        this.c = bArr;
        this.e = ab5Var;
        this.f = l85Var;
        this.b = z;
        this.g = y85Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                eb5 eb5Var = (eb5) this.d;
                byte[] bArr = this.c;
                ab5 ab5Var = (ab5) this.e;
                l85 l85Var = (l85) this.f;
                boolean z = this.b;
                y85 y85Var = (y85) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        ab5Var.o = true;
                        if (!z && ab5Var.l < 0) {
                            if ("disconnect".equals(ab5Var.e)) {
                                eb5Var.y(ab5Var, y85Var, new JSONObject(), -1, null, l85Var);
                                return;
                            } else if ("signData".equals(ab5Var.e)) {
                                if (eb5Var.A(ab5Var) && !eb5Var.i(ab5Var)) {
                                    Utilities.e.b(new kp1(eb5Var, y85Var, ab5Var, l85Var, (byte) 27));
                                    return;
                                } else {
                                    eb5Var.y(ab5Var, y85Var, null, 0, "Request expired or wallet changed", l85Var);
                                    return;
                                }
                            } else if ("signMessage".equals(ab5Var.e)) {
                                WalletEngine2 walletEngine2 = eb5Var.b.b;
                                if (walletEngine2 != null && eb5Var.A(ab5Var) && !eb5Var.i(ab5Var)) {
                                    db5 db5Var = ab5Var.f;
                                    walletEngine2.signMessage(y85Var, db5Var, "ton-connect:" + ab5Var.a.id + ":" + ab5Var.b, new wv0(eb5Var, ab5Var, y85Var, l85Var, (byte) 8));
                                    return;
                                }
                                eb5Var.y(ab5Var, y85Var, null, 0, "Wallet unavailable or request expired", l85Var);
                                return;
                            } else {
                                eb5Var.B(ab5Var, y85Var, l85Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = ab5Var.l;
                            str = ab5Var.j;
                        }
                        eb5Var.y(ab5Var, y85Var, null, i, str, l85Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    ab5Var.n = true;
                }
                l85Var.a(eb5.z(tL_error, "claimRequest"));
                return;
            default:
                boolean z2 = this.b;
                kbd kbdVar = (kbd) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                so3 so3Var = (so3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    nbd.k[kbdVar.b] = true;
                    nbd.z(kbdVar, widgetQueryType, bArr2, iArr, so3Var);
                    return;
                }
                so3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                return;
        }
    }

    public va5(boolean z, kbd kbdVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, so3 so3Var) {
        this.b = z;
        this.d = kbdVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = so3Var;
    }
}
