package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class j65 implements kfc {
    public final byte a = 0;
    public final boolean b;
    public final byte[] c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public j65(s65 s65Var, byte[] bArr, o65 o65Var, i45 i45Var, boolean z, v45 v45Var) {
        this.d = s65Var;
        this.c = bArr;
        this.e = o65Var;
        this.f = i45Var;
        this.b = z;
        this.g = v45Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                s65 s65Var = (s65) this.d;
                byte[] bArr = this.c;
                o65 o65Var = (o65) this.e;
                i45 i45Var = (i45) this.f;
                boolean z = this.b;
                v45 v45Var = (v45) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        o65Var.o = true;
                        if (!z && o65Var.l < 0) {
                            if ("disconnect".equals(o65Var.e)) {
                                s65Var.y(o65Var, v45Var, new JSONObject(), -1, null, i45Var);
                                return;
                            } else if ("signData".equals(o65Var.e)) {
                                if (s65Var.A(o65Var) && !s65Var.i(o65Var)) {
                                    Utilities.e.c(new bp1(s65Var, v45Var, o65Var, i45Var, (byte) 26));
                                    return;
                                } else {
                                    s65Var.y(o65Var, v45Var, null, 0, "Request expired or wallet changed", i45Var);
                                    return;
                                }
                            } else if ("signMessage".equals(o65Var.e)) {
                                WalletEngine2 walletEngine2 = s65Var.b.b;
                                if (walletEngine2 != null && s65Var.A(o65Var) && !s65Var.i(o65Var)) {
                                    r65 r65Var = o65Var.f;
                                    walletEngine2.signMessage(v45Var, r65Var, "ton-connect:" + o65Var.a.id + ":" + o65Var.b, new nv0(s65Var, o65Var, v45Var, i45Var, (byte) 8));
                                    return;
                                }
                                s65Var.y(o65Var, v45Var, null, 0, "Wallet unavailable or request expired", i45Var);
                                return;
                            } else {
                                s65Var.B(o65Var, v45Var, i45Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = o65Var.l;
                            str = o65Var.j;
                        }
                        s65Var.y(o65Var, v45Var, null, i, str, i45Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    o65Var.n = true;
                }
                i45Var.a(s65.z(tL_error, "claimRequest"));
                return;
            default:
                boolean z2 = this.b;
                o3d o3dVar = (o3d) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                hn3 hn3Var = (hn3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    r3d.k[o3dVar.b] = true;
                    r3d.z(o3dVar, widgetQueryType, bArr2, iArr, hn3Var);
                    return;
                }
                hn3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                return;
        }
    }

    public j65(boolean z, o3d o3dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, hn3 hn3Var) {
        this.b = z;
        this.d = o3dVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = hn3Var;
    }
}
