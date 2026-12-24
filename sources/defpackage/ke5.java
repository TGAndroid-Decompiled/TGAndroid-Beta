package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_tonConnectRegisterKey;
import org.telegram.ui.Wallet.c;
public final class ke5 implements dyc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ke5(lxc lxcVar, boolean z, TLObject tLObject, String str) {
        this.a = (byte) 2;
        this.c = lxcVar;
        this.b = z;
        this.d = tLObject;
        this.e = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        long j;
        x88 x88Var;
        String str2 = null;
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                ye5 ye5Var = (ye5) this.d;
                dyc dycVar = (dyc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    ye5Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    dycVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                ax2.w(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.V(sb.toString());
                Utilities.d.b(new me5(cVar, z, ye5Var, proofchallenge, currentTime, dycVar));
                return;
            case 1:
                fh5 fh5Var = (fh5) this.c;
                se seVar = (se) this.d;
                bh5 bh5Var = (bh5) this.e;
                boolean z2 = this.b;
                ye5 ye5Var2 = (ye5) obj;
                String str3 = (String) obj2;
                if (ye5Var2 != null && str3 == null) {
                    ye5 b = ye5Var2.b();
                    je5 je5Var = new je5(b, seVar, (byte) 8);
                    String str4 = bh5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = bh5Var.a;
                    if ("sendTransaction".equals(str4) && pq7.v1(fh5Var.a).d4.contains(fh5.k(tonconnectsession.id, bh5Var.b).concat(".transfer"))) {
                        fh5Var.B(bh5Var, b, je5Var);
                        return;
                    }
                    xg5 xg5Var = new xg5(fh5Var, bh5Var, je5Var, z2, b);
                    if (tonconnectsession.closed) {
                        xg5Var.a(null);
                        return;
                    }
                    TLMethod_wallet_tonConnectRegisterKey tLMethod_wallet_tonConnectRegisterKey = new TLMethod_wallet_tonConnectRegisterKey();
                    tLMethod_wallet_tonConnectRegisterKey.session_id = tonconnectsession.id;
                    tLMethod_wallet_tonConnectRegisterKey.client_id = tonconnectsession.client_id;
                    fh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectRegisterKey, new oc((byte) 0), new jx0(je5Var, b, bh5Var, xg5Var, (byte) 10));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                seVar.a(str3);
                return;
            default:
                lxc lxcVar = (lxc) this.c;
                boolean z3 = this.b;
                TLObject tLObject = (TLObject) this.d;
                String str5 = (String) this.e;
                TLObject tLObject2 = (TLObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                lxcVar.p = false;
                String str6 = lxcVar.d;
                int i = lxcVar.b;
                if (z3 && (tLObject2 instanceof TL_fragment.TL_assignUsernameResultWallet)) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) tLObject2;
                    if (oxc.c(i, str6)) {
                        oxc.h(i, str6, user.id);
                        y50.w(xo6.a0(null, null, 2131750418, "@".concat(str6), nxc.e(user)), lxcVar.o, 2131623990, 36);
                        hxc hxcVar = lxcVar.m;
                        if (hxcVar != null) {
                            hxcVar.run();
                            return;
                        }
                        return;
                    } else if (!c.F(i).R()) {
                        nxc.j(lxcVar.o, "WALLET_UNAVAILABLE");
                        return;
                    } else {
                        Activity activity = lxcVar.a;
                        int i2 = lxcVar.b;
                        String str7 = lxcVar.d;
                        h8c h8cVar = lxcVar.f;
                        fxc fxcVar = lxcVar.n;
                        hxc hxcVar2 = lxcVar.m;
                        String i3 = y50.i("@", str7);
                        String r = uwc.r(user);
                        we5 we5Var = new we5(tL_assignUsernameResultWallet.nft_address, tL_assignUsernameResultWallet.amount, tL_assignUsernameResultWallet.payload, null, 3);
                        boolean[] zArr = new boolean[1];
                        WeakReference weakReference = oxc.c;
                        if (weakReference == null) {
                            x88Var = null;
                        } else {
                            x88Var = (x88) weakReference.get();
                        }
                        if (x88Var == null || !x88Var.isShowing()) {
                            x88 x88Var2 = new x88(activity, i2, null, h8cVar);
                            r3c r3cVar = x88Var2.X1;
                            oxc.c = new WeakReference(x88Var2);
                            x88Var2.c1(cn.W2(xo6.a0(null, null, 2131750421, i3)), xo6.M0(2131750420, null));
                            r3cVar.g(xo6.M0(2131750419, null), i3, null, null);
                            r3cVar.g(xo6.M0(2131750429, null), r, null, null);
                            r3cVar.g(xo6.M0(2131749393, null), z98.l(tL_assignUsernameResultWallet.amount), null, null);
                            x88Var2.Z0(xo6.M0(2131750426, null));
                            x88Var2.o2 = 2131750424;
                            x88Var2.a1(we5Var);
                            x88Var2.w2 = new st2(i2, str7, x88Var2, we5Var, (byte) 10);
                            x88Var2.p2 = new fec(i2, str7, user, (byte) 3);
                            x88Var2.s2 = new qxa((Object) zArr, i2, str7, (Object) user, (byte) 18);
                            x88Var2.Y0(new fpb(fxcVar, i3, r, (byte) 24), new um7(i2, str7, zArr, we5Var, user, i3), new me6(i2, str7, user, hxcVar2, x88Var2));
                            x88Var2.show();
                            return;
                        }
                        return;
                    }
                } else if (!(tLObject2 instanceof TL_fragment.TL_assignUsernameResultAssigned)) {
                    d61 d61Var = lxcVar.o;
                    if (tL_error2 != null) {
                        str2 = tL_error2.text;
                    }
                    nxc.j(d61Var, str2);
                    return;
                } else {
                    if (z3) {
                        oxc.a(i, str6);
                    } else if (oxc.c(i, str6)) {
                        oxc.h(i, str6, 0L);
                    }
                    if (tLObject instanceof TLRPC.User) {
                        j = ((TLRPC.User) tLObject).id;
                    } else {
                        j = -((TLRPC.Chat) tLObject).id;
                    }
                    long j2 = j;
                    fxc fxcVar2 = lxcVar.n;
                    if (fxcVar2 != null) {
                        fxcVar2.run();
                    }
                    nxc.i(lxcVar.b, lxcVar.c, lxcVar.d, j2, xo6.a0(null, null, 2131750428, str5, nxc.e(tLObject)));
                    return;
                }
        }
    }

    public ke5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
