package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class j85 implements jic {
    public final byte a = 0;
    public final boolean b;
    public final byte[] c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public j85(s85 s85Var, byte[] bArr, o85 o85Var, u65 u65Var, boolean z, m65 m65Var) {
        this.d = s85Var;
        this.c = bArr;
        this.e = o85Var;
        this.f = u65Var;
        this.b = z;
        this.g = m65Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                s85 s85Var = (s85) this.d;
                byte[] bArr = this.c;
                o85 o85Var = (o85) this.e;
                u65 u65Var = (u65) this.f;
                boolean z = this.b;
                m65 m65Var = (m65) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        o85Var.o = true;
                        if (!z && o85Var.l < 0) {
                            if ("disconnect".equals(o85Var.e)) {
                                s85Var.y(o85Var, m65Var, new JSONObject(), -1, null, u65Var);
                                return;
                            } else if ("signData".equals(o85Var.e)) {
                                if (s85Var.A(o85Var) && !s85Var.i(o85Var)) {
                                    Utilities.e.c(new cp1(s85Var, m65Var, o85Var, u65Var, (byte) 26));
                                    return;
                                } else {
                                    s85Var.y(o85Var, m65Var, null, 0, "Request expired or wallet changed", u65Var);
                                    return;
                                }
                            } else if ("signMessage".equals(o85Var.e)) {
                                WalletEngine2 walletEngine2 = s85Var.b.b;
                                if (walletEngine2 != null && s85Var.A(o85Var) && !s85Var.i(o85Var)) {
                                    r85 r85Var = o85Var.f;
                                    walletEngine2.signMessage(m65Var, r85Var, "ton-connect:" + o85Var.a.id + ":" + o85Var.b, new lv0(s85Var, o85Var, m65Var, u65Var, (byte) 8));
                                    return;
                                }
                                s85Var.y(o85Var, m65Var, null, 0, "Wallet unavailable or request expired", u65Var);
                                return;
                            } else {
                                s85Var.B(o85Var, m65Var, u65Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = o85Var.l;
                            str = o85Var.j;
                        }
                        s85Var.y(o85Var, m65Var, null, i, str, u65Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    o85Var.n = true;
                }
                u65Var.a(s85.z(tL_error, "claimRequest"));
                return;
            default:
                boolean z2 = this.b;
                y6d y6dVar = (y6d) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                xn3 xn3Var = (xn3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    c7d.k[y6dVar.b] = true;
                    c7d.z(y6dVar, widgetQueryType, bArr2, iArr, xn3Var);
                    return;
                }
                xn3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                return;
        }
    }

    public j85(boolean z, y6d y6dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, xn3 xn3Var) {
        this.b = z;
        this.d = y6dVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = xn3Var;
    }
}
