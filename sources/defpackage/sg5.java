package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class sg5 implements vwc {
    public final byte a = 0;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public sg5(bh5 bh5Var, byte[] bArr, xg5 xg5Var, fe5 fe5Var, boolean z, ue5 ue5Var) {
        this.c = bh5Var;
        this.d = bArr;
        this.e = xg5Var;
        this.f = fe5Var;
        this.b = z;
        this.g = ue5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        long j;
        a88 a88Var;
        switch (this.a) {
            case 0:
                bh5 bh5Var = (bh5) this.c;
                byte[] bArr = (byte[]) this.d;
                xg5 xg5Var = (xg5) this.e;
                fe5 fe5Var = (fe5) this.f;
                boolean z = this.b;
                ue5 ue5Var = (ue5) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        xg5Var.o = true;
                        if (!z && xg5Var.l < 0) {
                            if ("disconnect".equals(xg5Var.e)) {
                                bh5Var.y(xg5Var, ue5Var, new JSONObject(), -1, null, fe5Var);
                                return;
                            } else if ("signData".equals(xg5Var.e)) {
                                if (bh5Var.A(xg5Var) && !bh5Var.i(xg5Var)) {
                                    Utilities.e.b(new br1(bh5Var, ue5Var, xg5Var, fe5Var, (byte) 24));
                                    return;
                                } else {
                                    bh5Var.y(xg5Var, ue5Var, null, 0, "Request expired or wallet changed", fe5Var);
                                    return;
                                }
                            } else if ("signMessage".equals(xg5Var.e)) {
                                WalletEngine2 walletEngine2 = bh5Var.b.b;
                                if (walletEngine2 != null && bh5Var.A(xg5Var) && !bh5Var.i(xg5Var)) {
                                    walletEngine2.signMessage(ue5Var, xg5Var.f, "ton-connect:" + xg5Var.a.id + ":" + xg5Var.b, new ix0(bh5Var, xg5Var, ue5Var, fe5Var, (byte) 8));
                                    return;
                                }
                                bh5Var.y(xg5Var, ue5Var, null, 0, "Wallet unavailable or request expired", fe5Var);
                                return;
                            } else {
                                bh5Var.B(xg5Var, ue5Var, fe5Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = xg5Var.l;
                            str = xg5Var.j;
                        }
                        bh5Var.y(xg5Var, ue5Var, null, i, str, fe5Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    xg5Var.n = true;
                }
                fe5Var.a(bh5.z(tL_error, "claimRequest"));
                return;
            default:
                ef efVar = (ef) this.d;
                boolean z2 = this.b;
                dwc dwcVar = (dwc) this.e;
                String str2 = dwcVar.d;
                int i2 = dwcVar.b;
                TLObject tLObject = (TLObject) this.f;
                String str3 = (String) this.g;
                TLObject tLObject2 = (TLObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!((boolean[]) this.c)[0]) {
                    efVar.dismiss();
                    String str4 = null;
                    if (z2 && (tLObject2 instanceof TL_fragment.TL_assignUsernameResultWallet)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) tLObject2;
                        if (gwc.c(i2, str2)) {
                            gwc.h(i2, str2, user.id);
                            y50.w(uo6.a0(null, null, 2131750417, "@".concat(str2), fwc.e(user)), fwc.k(), 2131623990, 36);
                            return;
                        } else if (!c.F(i2).R()) {
                            fwc.j(fwc.k(), "WALLET_UNAVAILABLE");
                            return;
                        } else {
                            Activity activity = dwcVar.a;
                            int i3 = dwcVar.b;
                            String str5 = dwcVar.d;
                            z6c z6cVar = dwcVar.f;
                            String i4 = y50.i("@", str5);
                            String r = lvc.r(user);
                            se5 se5Var = new se5(tL_assignUsernameResultWallet.nft_address, tL_assignUsernameResultWallet.amount, tL_assignUsernameResultWallet.payload, null, 3);
                            boolean[] zArr = new boolean[1];
                            WeakReference weakReference = gwc.c;
                            if (weakReference == null) {
                                a88Var = null;
                            } else {
                                a88Var = (a88) weakReference.get();
                            }
                            if (a88Var == null || !a88Var.isShowing()) {
                                a88 a88Var2 = new a88(activity, i3, null, z6cVar);
                                l2c l2cVar = a88Var2.X1;
                                gwc.c = new WeakReference(a88Var2);
                                a88Var2.c1(cn.W2(uo6.a0(null, null, 2131750420, i4)), uo6.M0(2131750419, null));
                                l2cVar.g(uo6.M0(2131750418, null), i4, null, null);
                                l2cVar.g(uo6.M0(2131750421, null), r, null, null);
                                l2cVar.g(uo6.M0(2131749396, null), b98.l(tL_assignUsernameResultWallet.amount), null, null);
                                a88Var2.Z0(uo6.M0(2131750426, null));
                                a88Var2.o2 = 2131750424;
                                a88Var2.a1(se5Var);
                                a88Var2.w2 = new qt2(i3, str5, a88Var2, se5Var, (byte) 10);
                                a88Var2.p2 = new vcc(i3, str5, user, (byte) 3);
                                a88Var2.s2 = new qwa((Object) zArr, i3, str5, (Object) user, (byte) 18);
                                a88Var2.Y0(new yvc(i4, r), new fm7(i3, str5, zArr, se5Var, user, i4), new qt2(i3, str5, user, a88Var2, (byte) 11));
                                a88Var2.show();
                                return;
                            }
                            return;
                        }
                    } else if (!(tLObject2 instanceof TL_fragment.TL_assignUsernameResultAssigned)) {
                        b61 k = fwc.k();
                        if (tL_error2 != null) {
                            str4 = tL_error2.text;
                        }
                        fwc.j(k, str4);
                        return;
                    } else {
                        if (z2) {
                            gwc.a(i2, str2);
                        } else if (gwc.c(i2, str2)) {
                            gwc.h(i2, str2, 0L);
                        }
                        if (tLObject instanceof TLRPC.User) {
                            j = ((TLRPC.User) tLObject).id;
                        } else {
                            j = -((TLRPC.Chat) tLObject).id;
                        }
                        fwc.i(dwcVar.b, dwcVar.c, dwcVar.d, j, uo6.a0(null, null, 2131750428, str3, fwc.e(tLObject)));
                        return;
                    }
                }
                return;
        }
    }

    public sg5(boolean[] zArr, ef efVar, boolean z, dwc dwcVar, TLObject tLObject, String str) {
        this.c = zArr;
        this.d = efVar;
        this.b = z;
        this.e = dwcVar;
        this.f = tLObject;
        this.g = str;
    }
}
