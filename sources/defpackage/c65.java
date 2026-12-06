package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class c65 implements Runnable {
    public final mkc E;
    public final g95 F;
    public final byte a;
    public final c b;
    public final String c;
    public final mkc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final z65 s;
    public final g95 w;
    public final TLRPC.User x;
    public final String y;

    public c65(c cVar, String str, mkc mkcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, z65 z65Var, g95 g95Var, TLRPC.User user, String str4, mkc mkcVar2, g95 g95Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = mkcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = z65Var;
        this.w = g95Var;
        this.x = user;
        this.y = str4;
        this.E = mkcVar2;
        this.F = g95Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                mkc mkcVar = this.d;
                c65 c65Var = new c65(cVar, str, mkcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.V() && !cVar.U()) {
                    c.S("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S == 0) {
                        mkcVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    q65 q65Var = new q65(zArr, mkcVar);
                    q65Var.W = new zh4(zArr, c65Var, (byte) 18);
                    S.showAsSheet(q65Var, obj);
                    return;
                }
                c65Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.S(sb.toString());
                final c cVar2 = this.b;
                final mkc mkcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final z65 z65Var = this.s;
                final g95 g95Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final mkc mkcVar3 = this.E;
                final g95 g95Var2 = this.F;
                cVar2.F(false, true, true, new fkc() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.e65.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
