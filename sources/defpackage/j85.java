package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class j85 implements Runnable {
    public final cqc E;
    public final ob5 F;
    public final byte a;
    public final c b;
    public final String c;
    public final cqc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final h95 s;
    public final ob5 w;
    public final TLRPC.User x;
    public final String y;

    public j85(c cVar, String str, cqc cqcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, h95 h95Var, ob5 ob5Var, TLRPC.User user, String str4, cqc cqcVar2, ob5 ob5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = cqcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = h95Var;
        this.w = ob5Var;
        this.x = user;
        this.y = str4;
        this.E = cqcVar2;
        this.F = ob5Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                cqc cqcVar = this.d;
                j85 j85Var = new j85(cVar, str, cqcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.Y() && !cVar.X()) {
                    c.V("send " + str + ": asking passcode");
                    e T = LaunchActivity.T();
                    if (T == 0) {
                        cqcVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    y85 y85Var = new y85(zArr, cqcVar);
                    y85Var.W = new pi4(zArr, j85Var, (byte) 21);
                    T.showAsSheet(y85Var, obj);
                    return;
                }
                j85Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.V(sb.toString());
                final c cVar2 = this.b;
                final cqc cqcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final h95 h95Var = this.s;
                final ob5 ob5Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final cqc cqcVar3 = this.E;
                final ob5 ob5Var2 = this.F;
                cVar2.H(false, true, true, new vpc() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.l85.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
