package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_wallet_tonConnectClaimRequest;
import org.telegram.ui.Wallet.WalletEngine2;
public final class hb5 implements cqc {
    public final byte a = 1;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public hb5(pb5 pb5Var, lb5 lb5Var, w85 w85Var, boolean z, j95 j95Var) {
        this.c = pb5Var;
        this.d = lb5Var;
        this.e = w85Var;
        this.b = z;
        this.f = j95Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                final pb5 pb5Var = (pb5) obj5;
                final lb5 lb5Var = (lb5) obj4;
                final w85 w85Var = (w85) obj3;
                final j95 j95Var = (j95) obj2;
                final byte[] bArr = (byte[]) obj;
                if (!pb5Var.i(lb5Var) && pb5Var.A(lb5Var)) {
                    TLMethod_wallet_tonConnectClaimRequest tLMethod_wallet_tonConnectClaimRequest = new TLMethod_wallet_tonConnectClaimRequest();
                    tLMethod_wallet_tonConnectClaimRequest.session_id = lb5Var.a.id;
                    tLMethod_wallet_tonConnectClaimRequest.msg_id = lb5Var.b;
                    tLMethod_wallet_tonConnectClaimRequest.app_request_id = lb5Var.d;
                    final boolean z = this.b;
                    tLMethod_wallet_tonConnectClaimRequest.declined = z;
                    tLMethod_wallet_tonConnectClaimRequest.challenge_answer = bArr;
                    pb5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectClaimRequest, new tc((byte) 0), new vpc() {
                        @Override
                        public final void a(Object obj6, Object obj7) {
                            int i;
                            String str;
                            pb5 pb5Var2 = pb5.this;
                            byte[] bArr2 = bArr;
                            lb5 lb5Var2 = lb5Var;
                            w85 w85Var2 = w85Var;
                            boolean z2 = z;
                            j95 j95Var2 = j95Var;
                            TLRPC.Bool bool = (TLRPC.Bool) obj6;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj7;
                            if (bArr2 != null) {
                                Arrays.fill(bArr2, (byte) 0);
                            }
                            if (tL_error == null) {
                                if (bool instanceof TLRPC.TL_boolTrue) {
                                    lb5Var2.o = true;
                                    if (!z2 && lb5Var2.l < 0) {
                                        if ("disconnect".equals(lb5Var2.e)) {
                                            pb5Var2.y(lb5Var2, j95Var2, new JSONObject(), -1, null, w85Var2);
                                            return;
                                        } else if ("signData".equals(lb5Var2.e)) {
                                            if (pb5Var2.A(lb5Var2) && !pb5Var2.i(lb5Var2)) {
                                                Utilities.e.b(new hp1(pb5Var2, j95Var2, lb5Var2, w85Var2, (byte) 24));
                                                return;
                                            } else {
                                                pb5Var2.y(lb5Var2, j95Var2, null, 0, "Request expired or wallet changed", w85Var2);
                                                return;
                                            }
                                        } else if ("signMessage".equals(lb5Var2.e)) {
                                            WalletEngine2 walletEngine2 = pb5Var2.b.b;
                                            if (walletEngine2 != null && pb5Var2.A(lb5Var2) && !pb5Var2.i(lb5Var2)) {
                                                ob5 ob5Var = lb5Var2.f;
                                                walletEngine2.signMessage(j95Var2, ob5Var, "ton-connect:" + lb5Var2.a.id + ":" + lb5Var2.b, new sv0(pb5Var2, lb5Var2, j95Var2, w85Var2, (byte) 8));
                                                return;
                                            }
                                            pb5Var2.y(lb5Var2, j95Var2, null, 0, "Wallet unavailable or request expired", w85Var2);
                                            return;
                                        } else {
                                            pb5Var2.B(lb5Var2, j95Var2, w85Var2);
                                            return;
                                        }
                                    }
                                    if (z2) {
                                        i = 300;
                                        str = "User declined the request";
                                    } else {
                                        i = lb5Var2.l;
                                        str = lb5Var2.j;
                                    }
                                    pb5Var2.y(lb5Var2, j95Var2, null, i, str, w85Var2);
                                    return;
                                }
                            } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                                lb5Var2.n = true;
                            }
                            w85Var2.a(pb5.z(tL_error, "claimRequest"));
                        }
                    });
                    return;
                }
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                w85Var.a("Request expired or wallet changed");
                return;
            default:
                o6b o6bVar = (o6b) obj5;
                r11 r11Var = (r11) obj4;
                Runnable runnable = (Runnable) obj3;
                de deVar = (de) obj2;
                if (((Boolean) obj).booleanValue()) {
                    znc h = znc.h(o6bVar.a);
                    h.y = null;
                    h.u(false);
                    o6bVar.Z1(this.b, r11Var, runnable);
                    return;
                }
                r11Var.c(false);
                deVar.dismiss();
                runnable.run();
                return;
        }
    }

    public hb5(o6b o6bVar, boolean z, r11 r11Var, Runnable runnable, de deVar) {
        this.c = o6bVar;
        this.b = z;
        this.d = r11Var;
        this.e = runnable;
        this.f = deVar;
    }
}
