package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class pc5 implements Runnable {
    public final yvc H;
    public final vf5 I;
    public final byte a;
    public final c b;
    public final String c;
    public final yvc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final nd5 s;
    public final vf5 w;
    public final TLRPC.User x;
    public final String y;

    public pc5(c cVar, String str, yvc yvcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, nd5 nd5Var, vf5 vf5Var, TLRPC.User user, String str4, yvc yvcVar2, vf5 vf5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = yvcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = nd5Var;
        this.w = vf5Var;
        this.x = user;
        this.y = str4;
        this.H = yvcVar2;
        this.I = vf5Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                yvc yvcVar = this.d;
                pc5 pc5Var = new pc5(cVar, str, yvcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.H, this.I, (byte) 1);
                if (cVar.V() && !cVar.U()) {
                    c.S("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S == 0) {
                        yvcVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    ed5 ed5Var = new ed5(zArr, yvcVar);
                    ed5Var.Z = new hm4(zArr, pc5Var, (byte) 27);
                    S.showAsSheet(ed5Var, obj);
                    return;
                }
                pc5Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.S(sb.toString());
                final c cVar2 = this.b;
                final yvc yvcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final nd5 nd5Var = this.s;
                final vf5 vf5Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final yvc yvcVar3 = this.H;
                final vf5 vf5Var2 = this.I;
                cVar2.F(false, true, true, new rvc() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc5.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
