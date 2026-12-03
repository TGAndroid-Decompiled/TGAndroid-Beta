package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class m55 implements Runnable {
    public final pic E;
    public final q85 F;
    public final byte a;
    public final c b;
    public final String c;
    public final pic d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final j65 s;
    public final q85 w;
    public final TLRPC.User x;
    public final String y;

    public m55(c cVar, String str, pic picVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, j65 j65Var, q85 q85Var, TLRPC.User user, String str4, pic picVar2, q85 q85Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = picVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = j65Var;
        this.w = q85Var;
        this.x = user;
        this.y = str4;
        this.E = picVar2;
        this.F = q85Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                pic picVar = this.d;
                m55 m55Var = new m55(cVar, str, picVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.V() && !cVar.U()) {
                    c.S("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S == 0) {
                        picVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    a65 a65Var = new a65(zArr, picVar);
                    a65Var.W = new ii4(zArr, m55Var, (byte) 16);
                    S.showAsSheet(a65Var, obj);
                    return;
                }
                m55Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.S(sb.toString());
                final c cVar2 = this.b;
                final pic picVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final j65 j65Var = this.s;
                final q85 q85Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final pic picVar3 = this.E;
                final q85 q85Var2 = this.F;
                cVar2.F(false, true, true, new iic() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.o55.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
