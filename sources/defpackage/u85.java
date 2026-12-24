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
public final class u85 implements vpc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public u85(cpc cpcVar, boolean z, TLObject tLObject, String str) {
        this.a = (byte) 2;
        this.c = cpcVar;
        this.b = z;
        this.d = tLObject;
        this.e = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        long j;
        k28 k28Var;
        String str2 = null;
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                j95 j95Var = (j95) this.d;
                vpc vpcVar = (vpc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    j95Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    vpcVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                xu2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.V(sb.toString());
                Utilities.d.b(new x85(cVar, z, j95Var, proofchallenge, currentTime, vpcVar));
                return;
            case 1:
                pb5 pb5Var = (pb5) this.c;
                rd rdVar = (rd) this.d;
                lb5 lb5Var = (lb5) this.e;
                boolean z2 = this.b;
                j95 j95Var2 = (j95) obj;
                String str3 = (String) obj2;
                if (j95Var2 != null && str3 == null) {
                    j95 b = j95Var2.b();
                    w85 w85Var = new w85(b, rdVar, (byte) 7);
                    String str4 = lb5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = lb5Var.a;
                    if ("sendTransaction".equals(str4) && pk7.u1(pb5Var.a).a4.contains(pb5.k(tonconnectsession.id, lb5Var.b).concat(".transfer"))) {
                        pb5Var.B(lb5Var, b, w85Var);
                        return;
                    }
                    hb5 hb5Var = new hb5(pb5Var, lb5Var, w85Var, z2, b);
                    if (tonconnectsession.closed) {
                        hb5Var.a(null);
                        return;
                    }
                    TLMethod_wallet_tonConnectRegisterKey tLMethod_wallet_tonConnectRegisterKey = new TLMethod_wallet_tonConnectRegisterKey();
                    tLMethod_wallet_tonConnectRegisterKey.session_id = tonconnectsession.id;
                    tLMethod_wallet_tonConnectRegisterKey.client_id = tonconnectsession.client_id;
                    pb5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectRegisterKey, new tc((byte) 0), new sv0(w85Var, b, lb5Var, hb5Var, (byte) 10));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                rdVar.a(str3);
                return;
            default:
                cpc cpcVar = (cpc) this.c;
                boolean z3 = this.b;
                TLObject tLObject = (TLObject) this.d;
                String str5 = (String) this.e;
                TLObject tLObject2 = (TLObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                cpcVar.p = false;
                String str6 = cpcVar.d;
                int i = cpcVar.b;
                if (z3 && (tLObject2 instanceof TL_fragment.TL_assignUsernameResultWallet)) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) tLObject2;
                    if (fpc.c(i, str6)) {
                        fpc.h(i, str6, user.id);
                        o40.w(wi6.a0(null, null, 2131750451, "@".concat(str6), epc.e(user)), cpcVar.o, 2131623990, 36);
                        yoc yocVar = cpcVar.m;
                        if (yocVar != null) {
                            yocVar.run();
                            return;
                        }
                        return;
                    } else if (!c.F(i).R()) {
                        epc.j(cpcVar.o, "WALLET_UNAVAILABLE");
                        return;
                    } else {
                        Activity activity = cpcVar.a;
                        int i2 = cpcVar.b;
                        String str7 = cpcVar.d;
                        k0c k0cVar = cpcVar.f;
                        pfc pfcVar = cpcVar.n;
                        yoc yocVar2 = cpcVar.m;
                        String j2 = o40.j("@", str7);
                        String r = moc.r(user);
                        h95 h95Var = new h95(tL_assignUsernameResultWallet.nft_address, tL_assignUsernameResultWallet.amount, tL_assignUsernameResultWallet.payload, null, 3);
                        boolean[] zArr = new boolean[1];
                        WeakReference weakReference = fpc.c;
                        if (weakReference == null) {
                            k28Var = null;
                        } else {
                            k28Var = (k28) weakReference.get();
                        }
                        if (k28Var == null || !k28Var.isShowing()) {
                            k28 k28Var2 = new k28(activity, i2, null, k0cVar);
                            vvb vvbVar = k28Var2.U1;
                            fpc.c = new WeakReference(k28Var2);
                            k28Var2.c1(bm.W2(wi6.a0(null, null, 2131750454, j2)), wi6.M0(2131750453, null));
                            vvbVar.g(wi6.M0(2131750452, null), j2, null, null);
                            vvbVar.g(wi6.M0(2131750462, null), r, null, null);
                            vvbVar.g(wi6.M0(2131749426, null), l38.l(tL_assignUsernameResultWallet.amount), null, null);
                            k28Var2.Z0(wi6.M0(2131750459, null));
                            k28Var2.l2 = 2131750457;
                            k28Var2.a1(h95Var);
                            k28Var2.t2 = new ir2(i2, str7, k28Var2, h95Var, (byte) 10);
                            k28Var2.m2 = new h6c(i2, str7, user, (byte) 3);
                            k28Var2.p2 = new aqa((Object) zArr, i2, str7, (Object) user, (byte) 18);
                            k28Var2.Y0(new djb(pfcVar, j2, r, (byte) 21), new ug7(i2, str7, zArr, h95Var, user, j2), new k86(i2, str7, user, yocVar2, k28Var2));
                            k28Var2.show();
                            return;
                        }
                        return;
                    }
                } else if (!(tLObject2 instanceof TL_fragment.TL_assignUsernameResultAssigned)) {
                    j41 j41Var = cpcVar.o;
                    if (tL_error2 != null) {
                        str2 = tL_error2.text;
                    }
                    epc.j(j41Var, str2);
                    return;
                } else {
                    if (z3) {
                        fpc.a(i, str6);
                    } else if (fpc.c(i, str6)) {
                        fpc.h(i, str6, 0L);
                    }
                    if (tLObject instanceof TLRPC.User) {
                        j = ((TLRPC.User) tLObject).id;
                    } else {
                        j = -((TLRPC.Chat) tLObject).id;
                    }
                    long j3 = j;
                    pfc pfcVar2 = cpcVar.n;
                    if (pfcVar2 != null) {
                        pfcVar2.run();
                    }
                    epc.i(cpcVar.b, cpcVar.c, cpcVar.d, j3, wi6.a0(null, null, 2131750461, str5, epc.e(tLObject)));
                    return;
                }
        }
    }

    public u85(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
