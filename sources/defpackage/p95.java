package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class p95 implements Runnable {
    public final ubf H;
    public final tc5 I;
    public final byte a;
    public final c b;
    public final String c;
    public final ubf d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final na5 s;
    public final tc5 w;
    public final k2d x;
    public final String y;

    public p95(c cVar, String str, ubf ubfVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, na5 na5Var, tc5 tc5Var, k2d k2dVar, String str4, ubf ubfVar2, tc5 tc5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = ubfVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = na5Var;
        this.w = tc5Var;
        this.x = k2dVar;
        this.y = str4;
        this.H = ubfVar2;
        this.I = tc5Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                ubf ubfVar = this.d;
                p95 p95Var = new p95(cVar, str, ubfVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.H, this.I, (byte) 1);
                if (cVar.Y() && !cVar.X()) {
                    c.V("send " + str + ": asking passcode");
                    e T = LaunchActivity.T();
                    if (T == 0) {
                        ubfVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    ea5 ea5Var = new ea5(zArr, ubfVar);
                    ea5Var.Z = new nj4(zArr, p95Var, (byte) 29);
                    T.showAsSheet(ea5Var, obj);
                    return;
                }
                p95Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.V(sb.toString());
                final c cVar2 = this.b;
                final ubf ubfVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final na5 na5Var = this.s;
                final tc5 tc5Var = this.w;
                final k2d k2dVar = this.x;
                final String str5 = this.y;
                final ubf ubfVar3 = this.H;
                final tc5 tc5Var2 = this.I;
                cVar2.H(false, true, true, new nbf() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.s95.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
