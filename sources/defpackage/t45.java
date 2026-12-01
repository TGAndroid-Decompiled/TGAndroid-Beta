package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class t45 implements Runnable {
    public final shc E;
    public final x75 F;
    public final byte a;
    public final c b;
    public final String c;
    public final shc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final q55 s;
    public final x75 w;
    public final TLRPC.User x;
    public final String y;

    public t45(c cVar, String str, shc shcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, q55 q55Var, x75 x75Var, TLRPC.User user, String str4, shc shcVar2, x75 x75Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = shcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = q55Var;
        this.w = x75Var;
        this.x = user;
        this.y = str4;
        this.E = shcVar2;
        this.F = x75Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                shc shcVar = this.d;
                t45 t45Var = new t45(cVar, str, shcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.V() && !cVar.U()) {
                    c.S("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S == 0) {
                        shcVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    h55 h55Var = new h55(zArr, shcVar);
                    h55Var.W = new oh4(zArr, t45Var, (byte) 16);
                    S.showAsSheet(h55Var, obj);
                    return;
                }
                t45Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.S(sb.toString());
                final c cVar2 = this.b;
                final shc shcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final q55 q55Var = this.s;
                final x75 x75Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final shc shcVar3 = this.E;
                final x75 x75Var2 = this.F;
                cVar2.F(false, true, true, new lhc() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.v45.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
