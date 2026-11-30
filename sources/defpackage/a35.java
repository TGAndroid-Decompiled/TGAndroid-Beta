package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class a35 implements Runnable {
    public final gfc E;
    public final w55 F;
    public final byte a;
    public final c b;
    public final String c;
    public final gfc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final x35 s;
    public final w55 w;
    public final TLRPC.User x;
    public final String y;

    public a35(c cVar, String str, gfc gfcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, x35 x35Var, w55 w55Var, TLRPC.User user, String str4, gfc gfcVar2, w55 w55Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = gfcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = x35Var;
        this.w = w55Var;
        this.x = user;
        this.y = str4;
        this.E = gfcVar2;
        this.F = w55Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                gfc gfcVar = this.d;
                a35 a35Var = new a35(cVar, str, gfcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.S() && !cVar.R()) {
                    c.P("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S == 0) {
                        gfcVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    o35 o35Var = new o35(zArr, gfcVar);
                    o35Var.W = new pf4(zArr, a35Var, (byte) 17);
                    S.showAsSheet(o35Var, obj);
                    return;
                }
                a35Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.P(sb.toString());
                final c cVar2 = this.b;
                final gfc gfcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final x35 x35Var = this.s;
                final w55 w55Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final gfc gfcVar3 = this.E;
                final w55 w55Var2 = this.F;
                cVar2.E(false, true, true, new zec() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.c35.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
