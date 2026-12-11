package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class g75 implements Runnable {
    public final xkc E;
    public final ka5 F;
    public final byte a;
    public final c b;
    public final String c;
    public final xkc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final e85 s;
    public final ka5 w;
    public final TLRPC.User x;
    public final String y;

    public g75(c cVar, String str, xkc xkcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, e85 e85Var, ka5 ka5Var, TLRPC.User user, String str4, xkc xkcVar2, ka5 ka5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = xkcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = e85Var;
        this.w = ka5Var;
        this.x = user;
        this.y = str4;
        this.E = xkcVar2;
        this.F = ka5Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                xkc xkcVar = this.d;
                g75 g75Var = new g75(cVar, str, xkcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.V() && !cVar.U()) {
                    c.S("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S == 0) {
                        xkcVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    v75 v75Var = new v75(zArr, xkcVar);
                    v75Var.W = new ci4(zArr, g75Var, (byte) 21);
                    S.showAsSheet(v75Var, obj);
                    return;
                }
                g75Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.S(sb.toString());
                final c cVar2 = this.b;
                final xkc xkcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final e85 e85Var = this.s;
                final ka5 ka5Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final xkc xkcVar3 = this.E;
                final ka5 ka5Var2 = this.F;
                cVar2.F(false, true, true, new qkc() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.i75.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
