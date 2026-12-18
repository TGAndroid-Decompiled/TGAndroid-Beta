package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class nf5 implements rvc {
    public final byte a = 0;
    public final boolean b;
    public final byte[] c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public nf5(wf5 wf5Var, byte[] bArr, sf5 sf5Var, cd5 cd5Var, boolean z, pd5 pd5Var) {
        this.d = wf5Var;
        this.c = bArr;
        this.e = sf5Var;
        this.f = cd5Var;
        this.b = z;
        this.g = pd5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                wf5 wf5Var = (wf5) this.d;
                byte[] bArr = this.c;
                sf5 sf5Var = (sf5) this.e;
                cd5 cd5Var = (cd5) this.f;
                boolean z = this.b;
                pd5 pd5Var = (pd5) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        sf5Var.o = true;
                        if (!z && sf5Var.l < 0) {
                            if ("disconnect".equals(sf5Var.e)) {
                                wf5Var.y(sf5Var, pd5Var, new JSONObject(), -1, null, cd5Var);
                                return;
                            } else if ("signData".equals(sf5Var.e)) {
                                if (wf5Var.A(sf5Var) && !wf5Var.i(sf5Var)) {
                                    Utilities.e.b(new eq1(wf5Var, pd5Var, sf5Var, cd5Var, (byte) 27));
                                    return;
                                } else {
                                    wf5Var.y(sf5Var, pd5Var, null, 0, "Request expired or wallet changed", cd5Var);
                                    return;
                                }
                            } else if ("signMessage".equals(sf5Var.e)) {
                                WalletEngine2 walletEngine2 = wf5Var.b.b;
                                if (walletEngine2 != null && wf5Var.A(sf5Var) && !wf5Var.i(sf5Var)) {
                                    vf5 vf5Var = sf5Var.f;
                                    walletEngine2.signMessage(pd5Var, vf5Var, "ton-connect:" + sf5Var.a.id + ":" + sf5Var.b, new kw0(wf5Var, sf5Var, pd5Var, cd5Var, (byte) 8));
                                    return;
                                }
                                wf5Var.y(sf5Var, pd5Var, null, 0, "Wallet unavailable or request expired", cd5Var);
                                return;
                            } else {
                                wf5Var.B(sf5Var, pd5Var, cd5Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = sf5Var.l;
                            str = sf5Var.j;
                        }
                        wf5Var.y(sf5Var, pd5Var, null, i, str, cd5Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    sf5Var.n = true;
                }
                cd5Var.a(wf5.z(tL_error, "claimRequest"));
                return;
            default:
                boolean z2 = this.b;
                xld xldVar = (xld) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                hr3 hr3Var = (hr3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    amd.k[xldVar.b] = true;
                    amd.z(xldVar, widgetQueryType, bArr2, iArr, hr3Var);
                    return;
                }
                hr3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                return;
        }
    }

    public nf5(boolean z, xld xldVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, hr3 hr3Var) {
        this.b = z;
        this.d = xldVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = hr3Var;
    }
}
