package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class ud5 implements Runnable {
    public final cxc H;
    public final ah5 I;
    public final byte a;
    public final c b;
    public final String c;
    public final cxc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final se5 s;
    public final ah5 w;
    public final TLRPC.User x;
    public final String y;

    public ud5(c cVar, String str, cxc cxcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, se5 se5Var, ah5 ah5Var, TLRPC.User user, String str4, cxc cxcVar2, ah5 ah5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = cxcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = se5Var;
        this.w = ah5Var;
        this.x = user;
        this.y = str4;
        this.H = cxcVar2;
        this.I = ah5Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                cxc cxcVar = this.d;
                ud5 ud5Var = new ud5(cVar, str, cxcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.H, this.I, (byte) 1);
                if (cVar.Y() && !cVar.X()) {
                    c.V("send " + str + ": asking passcode");
                    e T = LaunchActivity.T();
                    if (T == 0) {
                        cxcVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    je5 je5Var = new je5(zArr, cxcVar);
                    je5Var.Z = new jn4(zArr, ud5Var, (byte) 29);
                    T.showAsSheet(je5Var, obj);
                    return;
                }
                ud5Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.V(sb.toString());
                final c cVar2 = this.b;
                final cxc cxcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final se5 se5Var = this.s;
                final ah5 ah5Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final cxc cxcVar3 = this.H;
                final ah5 ah5Var2 = this.I;
                cVar2.H(false, true, true, new vwc() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd5.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
