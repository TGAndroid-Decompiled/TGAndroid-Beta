package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class r95 implements rjf {
    public final byte a = 0;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public r95(aa5 aa5Var, byte[] bArr, x95 x95Var, i75 i75Var, boolean z, v75 v75Var) {
        this.c = aa5Var;
        this.d = bArr;
        this.e = x95Var;
        this.f = i75Var;
        this.b = z;
        this.g = v75Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        long j;
        ly7 ly7Var;
        switch (this.a) {
            case 0:
                aa5 aa5Var = (aa5) this.c;
                byte[] bArr = (byte[]) this.d;
                x95 x95Var = (x95) this.e;
                i75 i75Var = (i75) this.f;
                boolean z = this.b;
                v75 v75Var = (v75) this.g;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                jxb jxbVar = (jxb) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (jxbVar == null) {
                    if (loa.d(flb.boolTrue, tLEnumObject)) {
                        x95Var.o = true;
                        if (!z && x95Var.l < 0) {
                            if ("disconnect".equals(x95Var.e)) {
                                aa5Var.y(x95Var, v75Var, new JSONObject(), -1, null, i75Var);
                                return;
                            } else if ("signData".equals(x95Var.e)) {
                                if (aa5Var.A(x95Var) && !aa5Var.i(x95Var)) {
                                    Utilities.e.b(new wo1(aa5Var, v75Var, x95Var, i75Var, (byte) 25));
                                    return;
                                } else {
                                    aa5Var.y(x95Var, v75Var, null, 0, "Request expired or wallet changed", i75Var);
                                    return;
                                }
                            } else if ("signMessage".equals(x95Var.e)) {
                                WalletEngine2 walletEngine2 = aa5Var.b.b;
                                if (walletEngine2 != null && aa5Var.A(x95Var) && !aa5Var.i(x95Var)) {
                                    walletEngine2.signMessage(v75Var, x95Var.f, "ton-connect:" + x95Var.a.id + ":" + x95Var.b, new tv0(aa5Var, x95Var, v75Var, i75Var, (byte) 8));
                                    return;
                                }
                                aa5Var.y(x95Var, v75Var, null, 0, "Wallet unavailable or request expired", i75Var);
                                return;
                            } else {
                                aa5Var.B(x95Var, v75Var, i75Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = x95Var.l;
                            str = x95Var.j;
                        }
                        aa5Var.y(x95Var, v75Var, null, i, str, i75Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(jxbVar.text) || "TONCONNECT_REQUEST_EXPIRED".equals(jxbVar.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(jxbVar.text)) {
                    x95Var.n = true;
                }
                i75Var.a(aa5.z(jxbVar, "claimRequest"));
                return;
            default:
                bf bfVar = (bf) this.d;
                boolean z2 = this.b;
                zif zifVar = (zif) this.e;
                String str2 = zifVar.d;
                int i2 = zifVar.b;
                TLObject tLObject = (TLObject) this.f;
                String str3 = (String) this.g;
                TLObject tLObject2 = (TLObject) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (!((boolean[]) this.c)[0]) {
                    bfVar.dismiss();
                    String str4 = null;
                    if (z2 && (tLObject2 instanceof fjd)) {
                        s8d s8dVar = (s8d) tLObject;
                        fjd fjdVar = (fjd) tLObject2;
                        if (cjf.c(i2, str2)) {
                            cjf.h(i2, str2, s8dVar.id);
                            c50.w(rf6.a0(null, null, 2131750417, "@".concat(str2), bjf.e(s8dVar)), bjf.k(), 2131623990, 36);
                            return;
                        } else if (!c.F(i2).R()) {
                            bjf.j(bjf.k(), "WALLET_UNAVAILABLE");
                            return;
                        } else {
                            Activity activity = zifVar.a;
                            int i3 = zifVar.b;
                            String str5 = zifVar.d;
                            wue wueVar = zifVar.f;
                            String i4 = c50.i("@", str5);
                            String r = iif.r(s8dVar);
                            t75 t75Var = new t75(fjdVar.nft_address, fjdVar.amount, fjdVar.payload, null, 3);
                            boolean[] zArr = new boolean[1];
                            WeakReference weakReference = cjf.c;
                            if (weakReference == null) {
                                ly7Var = null;
                            } else {
                                ly7Var = (ly7) weakReference.get();
                            }
                            if (ly7Var == null || !ly7Var.isShowing()) {
                                ly7 ly7Var2 = new ly7(activity, i3, null, wueVar);
                                mqe mqeVar = ly7Var2.X1;
                                cjf.c = new WeakReference(ly7Var2);
                                ly7Var2.c1(pm.X2(rf6.a0(null, null, 2131750420, i4)), rf6.M0(2131750419, null));
                                mqeVar.g(rf6.M0(2131750418, null), i4, null, null);
                                mqeVar.g(rf6.M0(2131750421, null), r, null, null);
                                mqeVar.g(rf6.M0(2131749396, null), mz7.l(fjdVar.amount), null, null);
                                ly7Var2.Z0(rf6.M0(2131750426, null));
                                ly7Var2.o2 = 2131750424;
                                ly7Var2.a1(t75Var);
                                ly7Var2.w2 = new hp2(i3, str5, ly7Var2, t75Var, (byte) 11);
                                ly7Var2.p2 = new i0f(i3, str5, s8dVar, (byte) 4);
                                ly7Var2.s2 = new mga(zArr, i3, str5, s8dVar, (byte) 21);
                                ly7Var2.Y0(new nif(i4, r, (byte) 6), new dc7(i3, str5, zArr, t75Var, s8dVar, i4), new hp2(i3, str5, s8dVar, ly7Var2, (byte) 12));
                                ly7Var2.show();
                                return;
                            }
                            return;
                        }
                    } else if (!(tLObject2 instanceof ejd)) {
                        j41 k = bjf.k();
                        if (jxbVar2 != null) {
                            str4 = jxbVar2.text;
                        }
                        bjf.j(k, str4);
                        return;
                    } else {
                        if (z2) {
                            cjf.a(i2, str2);
                        } else if (cjf.c(i2, str2)) {
                            cjf.h(i2, str2, 0L);
                        }
                        if (tLObject instanceof s8d) {
                            j = ((s8d) tLObject).id;
                        } else {
                            j = -((iqb) tLObject).id;
                        }
                        bjf.i(zifVar.b, zifVar.c, zifVar.d, j, rf6.a0(null, null, 2131750428, str3, bjf.e(tLObject)));
                        return;
                    }
                }
                return;
        }
    }

    public r95(boolean[] zArr, bf bfVar, boolean z, zif zifVar, TLObject tLObject, String str) {
        this.c = zArr;
        this.d = bfVar;
        this.b = z;
        this.e = zifVar;
        this.f = tLObject;
        this.g = str;
    }
}
