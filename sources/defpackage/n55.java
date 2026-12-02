package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class n55 implements Runnable {
    public final qic E;
    public final r85 F;
    public final byte a;
    public final c b;
    public final String c;
    public final qic d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final k65 s;
    public final r85 w;
    public final TLRPC.User x;
    public final String y;

    public n55(c cVar, String str, qic qicVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, k65 k65Var, r85 r85Var, TLRPC.User user, String str4, qic qicVar2, r85 r85Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = qicVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = k65Var;
        this.w = r85Var;
        this.x = user;
        this.y = str4;
        this.E = qicVar2;
        this.F = r85Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                qic qicVar = this.d;
                n55 n55Var = new n55(cVar, str, qicVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.V() && !cVar.U()) {
                    c.S("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S == 0) {
                        qicVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    b65 b65Var = new b65(zArr, qicVar);
                    b65Var.W = new ji4(zArr, n55Var, (byte) 16);
                    S.showAsSheet(b65Var, obj);
                    return;
                }
                n55Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.S(sb.toString());
                final c cVar2 = this.b;
                final qic qicVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final k65 k65Var = this.s;
                final r85 r85Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final qic qicVar3 = this.E;
                final r85 r85Var2 = this.F;
                cVar2.F(false, true, true, new jic() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.p55.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
