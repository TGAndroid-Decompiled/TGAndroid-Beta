package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class o95 implements Runnable {
    public final d8f H;
    public final rc5 I;
    public final byte a;
    public final c b;
    public final String c;
    public final d8f d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final ma5 s;
    public final rc5 w;
    public final qzc x;
    public final String y;

    public o95(c cVar, String str, d8f d8fVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, ma5 ma5Var, rc5 rc5Var, qzc qzcVar, String str4, d8f d8fVar2, rc5 rc5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = d8fVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = ma5Var;
        this.w = rc5Var;
        this.x = qzcVar;
        this.y = str4;
        this.H = d8fVar2;
        this.I = rc5Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                d8f d8fVar = this.d;
                o95 o95Var = new o95(cVar, str, d8fVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.H, this.I, (byte) 1);
                if (cVar.Y() && !cVar.X()) {
                    c.V("send " + str + ": asking passcode");
                    e T = LaunchActivity.T();
                    if (T == 0) {
                        d8fVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    da5 da5Var = new da5(zArr, d8fVar);
                    da5Var.Z = new mj4(zArr, o95Var, (byte) 29);
                    T.showAsSheet(da5Var, obj);
                    return;
                }
                o95Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.V(sb.toString());
                final c cVar2 = this.b;
                final d8f d8fVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final ma5 ma5Var = this.s;
                final rc5 rc5Var = this.w;
                final qzc qzcVar = this.x;
                final String str5 = this.y;
                final d8f d8fVar3 = this.H;
                final rc5 rc5Var2 = this.I;
                cVar2.H(false, true, true, new w7f() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.r95.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
