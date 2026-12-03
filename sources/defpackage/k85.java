package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class k85 implements jic {
    public final byte a = 0;
    public final boolean b;
    public final byte[] c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public k85(t85 t85Var, byte[] bArr, p85 p85Var, v65 v65Var, boolean z, n65 n65Var) {
        this.d = t85Var;
        this.c = bArr;
        this.e = p85Var;
        this.f = v65Var;
        this.b = z;
        this.g = n65Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                t85 t85Var = (t85) this.d;
                byte[] bArr = this.c;
                p85 p85Var = (p85) this.e;
                v65 v65Var = (v65) this.f;
                boolean z = this.b;
                n65 n65Var = (n65) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        p85Var.o = true;
                        if (!z && p85Var.l < 0) {
                            if ("disconnect".equals(p85Var.e)) {
                                t85Var.y(p85Var, n65Var, new JSONObject(), -1, null, v65Var);
                                return;
                            } else if ("signData".equals(p85Var.e)) {
                                if (t85Var.A(p85Var) && !t85Var.i(p85Var)) {
                                    Utilities.e.b(new ep1(t85Var, n65Var, p85Var, v65Var, (byte) 26));
                                    return;
                                } else {
                                    t85Var.y(p85Var, n65Var, null, 0, "Request expired or wallet changed", v65Var);
                                    return;
                                }
                            } else if ("signMessage".equals(p85Var.e)) {
                                WalletEngine2 walletEngine2 = t85Var.b.b;
                                if (walletEngine2 != null && t85Var.A(p85Var) && !t85Var.i(p85Var)) {
                                    s85 s85Var = p85Var.f;
                                    walletEngine2.signMessage(n65Var, s85Var, "ton-connect:" + p85Var.a.id + ":" + p85Var.b, new mv0(t85Var, p85Var, n65Var, v65Var, (byte) 8));
                                    return;
                                }
                                t85Var.y(p85Var, n65Var, null, 0, "Wallet unavailable or request expired", v65Var);
                                return;
                            } else {
                                t85Var.B(p85Var, n65Var, v65Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = p85Var.l;
                            str = p85Var.j;
                        }
                        t85Var.y(p85Var, n65Var, null, i, str, v65Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    p85Var.n = true;
                }
                v65Var.a(t85.z(tL_error, "claimRequest"));
                return;
            default:
                boolean z2 = this.b;
                z6d z6dVar = (z6d) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                yn3 yn3Var = (yn3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    c7d.k[z6dVar.b] = true;
                    c7d.z(z6dVar, widgetQueryType, bArr2, iArr, yn3Var);
                    return;
                }
                yn3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                return;
        }
    }

    public k85(boolean z, z6d z6dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, yn3 yn3Var) {
        this.b = z;
        this.d = z6dVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = yn3Var;
    }
}
