package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class og5 implements jhe {
    public final byte a = 0;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public og5(wg5 wg5Var, byte[] bArr, tg5 tg5Var, ee5 ee5Var, boolean z, re5 re5Var) {
        this.c = wg5Var;
        this.d = bArr;
        this.e = tg5Var;
        this.f = ee5Var;
        this.b = z;
        this.g = re5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        long j;
        s88 s88Var;
        switch (this.a) {
            case 0:
                wg5 wg5Var = (wg5) this.c;
                byte[] bArr = (byte[]) this.d;
                tg5 tg5Var = (tg5) this.e;
                ee5 ee5Var = (ee5) this.f;
                boolean z = this.b;
                re5 re5Var = (re5) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        tg5Var.o = true;
                        if (!z && tg5Var.l < 0) {
                            if ("disconnect".equals(tg5Var.e)) {
                                wg5Var.y(tg5Var, re5Var, new JSONObject(), -1, null, ee5Var);
                                return;
                            } else if ("signData".equals(tg5Var.e)) {
                                if (wg5Var.A(tg5Var) && !wg5Var.i(tg5Var)) {
                                    Utilities.e.b(new xq1(wg5Var, re5Var, tg5Var, ee5Var, (byte) 25));
                                    return;
                                } else {
                                    wg5Var.y(tg5Var, re5Var, null, 0, "Request expired or wallet changed", ee5Var);
                                    return;
                                }
                            } else if ("signMessage".equals(tg5Var.e)) {
                                WalletEngine2 walletEngine2 = wg5Var.b.b;
                                if (walletEngine2 != null && wg5Var.A(tg5Var) && !wg5Var.i(tg5Var)) {
                                    walletEngine2.signMessage(re5Var, tg5Var.f, "ton-connect:" + tg5Var.a.id + ":" + tg5Var.b, new ex0(wg5Var, tg5Var, re5Var, ee5Var, (byte) 8));
                                    return;
                                }
                                wg5Var.y(tg5Var, re5Var, null, 0, "Wallet unavailable or request expired", ee5Var);
                                return;
                            } else {
                                wg5Var.B(tg5Var, re5Var, ee5Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = tg5Var.l;
                            str = tg5Var.j;
                        }
                        wg5Var.y(tg5Var, re5Var, null, i, str, ee5Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    tg5Var.n = true;
                }
                ee5Var.a(wg5.z(tL_error, "claimRequest"));
                return;
            default:
                df dfVar = (df) this.d;
                boolean z2 = this.b;
                rge rgeVar = (rge) this.e;
                String str2 = rgeVar.d;
                int i2 = rgeVar.b;
                TLObject tLObject = (TLObject) this.f;
                String str3 = (String) this.g;
                TLObject tLObject2 = (TLObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!((boolean[]) this.c)[0]) {
                    dfVar.dismiss();
                    String str4 = null;
                    if (z2 && (tLObject2 instanceof akc)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        akc akcVar = (akc) tLObject2;
                        if (uge.c(i2, str2)) {
                            uge.h(i2, str2, user.id);
                            w50.w(qo6.a0(null, null, 2131750417, "@".concat(str2), tge.e(user)), tge.k(), 2131623990, 36);
                            return;
                        } else if (!c.F(i2).R()) {
                            tge.j(tge.k(), "WALLET_UNAVAILABLE");
                            return;
                        } else {
                            Activity activity = rgeVar.a;
                            int i3 = rgeVar.b;
                            String str5 = rgeVar.d;
                            krd krdVar = rgeVar.f;
                            String i4 = w50.i("@", str5);
                            String r = zfe.r(user);
                            pe5 pe5Var = new pe5(akcVar.nft_address, akcVar.amount, akcVar.payload, null, 3);
                            boolean[] zArr = new boolean[1];
                            WeakReference weakReference = uge.c;
                            if (weakReference == null) {
                                s88Var = null;
                            } else {
                                s88Var = (s88) weakReference.get();
                            }
                            if (s88Var == null || !s88Var.isShowing()) {
                                s88 s88Var2 = new s88(activity, i3, null, krdVar);
                                wmd wmdVar = s88Var2.X1;
                                uge.c = new WeakReference(s88Var2);
                                s88Var2.c1(an.X2(qo6.a0(null, null, 2131750420, i4)), qo6.M0(2131750419, null));
                                wmdVar.g(qo6.M0(2131750418, null), i4, null, null);
                                wmdVar.g(qo6.M0(2131750421, null), r, null, null);
                                wmdVar.g(qo6.M0(2131749396, null), u98.l(akcVar.amount), null, null);
                                s88Var2.Z0(qo6.M0(2131750426, null));
                                s88Var2.o2 = 2131750424;
                                s88Var2.a1(pe5Var);
                                s88Var2.w2 = new kt2(i3, str5, s88Var2, pe5Var, (byte) 10);
                                s88Var2.p2 = new uud(i3, str5, user, (byte) 5);
                                s88Var2.s2 = new ixa((Object) zArr, i3, str5, (Object) user, (byte) 18);
                                s88Var2.Y0(new mge(i4, r, (byte) 3), new mm7(i3, str5, zArr, pe5Var, user, i4), new kt2(i3, str5, user, s88Var2, (byte) 11));
                                s88Var2.show();
                                return;
                            }
                            return;
                        }
                    } else if (!(tLObject2 instanceof zjc)) {
                        x51 k = tge.k();
                        if (tL_error2 != null) {
                            str4 = tL_error2.text;
                        }
                        tge.j(k, str4);
                        return;
                    } else {
                        if (z2) {
                            uge.a(i2, str2);
                        } else if (uge.c(i2, str2)) {
                            uge.h(i2, str2, 0L);
                        }
                        if (tLObject instanceof TLRPC.User) {
                            j = ((TLRPC.User) tLObject).id;
                        } else {
                            j = -((TLRPC.Chat) tLObject).id;
                        }
                        tge.i(rgeVar.b, rgeVar.c, rgeVar.d, j, qo6.a0(null, null, 2131750428, str3, tge.e(tLObject)));
                        return;
                    }
                }
                return;
        }
    }

    public og5(boolean[] zArr, df dfVar, boolean z, rge rgeVar, TLObject tLObject, String str) {
        this.c = zArr;
        this.d = dfVar;
        this.b = z;
        this.e = rgeVar;
        this.f = tLObject;
        this.g = str;
    }
}
