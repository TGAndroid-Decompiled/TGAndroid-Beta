package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class s45 implements Runnable {
    public final phc E;
    public final w75 F;
    public final byte a;
    public final c b;
    public final String c;
    public final phc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final p55 s;
    public final w75 w;
    public final TLRPC.User x;
    public final String y;

    public s45(c cVar, String str, phc phcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, p55 p55Var, w75 w75Var, TLRPC.User user, String str4, phc phcVar2, w75 w75Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = phcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = p55Var;
        this.w = w75Var;
        this.x = user;
        this.y = str4;
        this.E = phcVar2;
        this.F = w75Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                phc phcVar = this.d;
                s45 s45Var = new s45(cVar, str, phcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.V() && !cVar.U()) {
                    c.S("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S == 0) {
                        phcVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    g55 g55Var = new g55(zArr, phcVar);
                    g55Var.W = new nh4(zArr, s45Var, (byte) 16);
                    S.showAsSheet(g55Var, obj);
                    return;
                }
                s45Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.S(sb.toString());
                final c cVar2 = this.b;
                final phc phcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final p55 p55Var = this.s;
                final w75 w75Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final phc phcVar3 = this.E;
                final w75 w75Var2 = this.F;
                cVar2.F(false, true, true, new ihc() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.u45.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
