package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class b85 implements Runnable {
    public final cnc E;
    public final hb5 F;
    public final byte a;
    public final c b;
    public final String c;
    public final cnc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final z85 s;
    public final hb5 w;
    public final TLRPC.User x;
    public final String y;

    public b85(c cVar, String str, cnc cncVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, z85 z85Var, hb5 hb5Var, TLRPC.User user, String str4, cnc cncVar2, hb5 hb5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = cncVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = z85Var;
        this.w = hb5Var;
        this.x = user;
        this.y = str4;
        this.E = cncVar2;
        this.F = hb5Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                cnc cncVar = this.d;
                b85 b85Var = new b85(cVar, str, cncVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.V() && !cVar.U()) {
                    c.S("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S == 0) {
                        cncVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    q85 q85Var = new q85(zArr, cncVar);
                    q85Var.W = new si4(zArr, b85Var, (byte) 20);
                    S.showAsSheet(q85Var, obj);
                    return;
                }
                b85Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.S(sb.toString());
                final c cVar2 = this.b;
                final cnc cncVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final z85 z85Var = this.s;
                final hb5 hb5Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final cnc cncVar3 = this.E;
                final hb5 hb5Var2 = this.F;
                cVar2.F(false, true, true, new vmc() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.d85.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
