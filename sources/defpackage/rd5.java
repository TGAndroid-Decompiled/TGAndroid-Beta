package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class rd5 implements Runnable {
    public final qhe H;
    public final vg5 I;
    public final byte a;
    public final c b;
    public final String c;
    public final qhe d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final pe5 s;
    public final vg5 w;
    public final TLRPC.User x;
    public final String y;

    public rd5(c cVar, String str, qhe qheVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, pe5 pe5Var, vg5 vg5Var, TLRPC.User user, String str4, qhe qheVar2, vg5 vg5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = qheVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = pe5Var;
        this.w = vg5Var;
        this.x = user;
        this.y = str4;
        this.H = qheVar2;
        this.I = vg5Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                qhe qheVar = this.d;
                rd5 rd5Var = new rd5(cVar, str, qheVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.H, this.I, (byte) 1);
                if (cVar.Y() && !cVar.X()) {
                    c.V("send " + str + ": asking passcode");
                    e T = LaunchActivity.T();
                    if (T == 0) {
                        qheVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    ge5 ge5Var = new ge5(zArr, qheVar);
                    ge5Var.Z = new en4(zArr, rd5Var, (byte) 29);
                    T.showAsSheet(ge5Var, obj);
                    return;
                }
                rd5Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.V(sb.toString());
                final c cVar2 = this.b;
                final qhe qheVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final pe5 pe5Var = this.s;
                final vg5 vg5Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final qhe qheVar3 = this.H;
                final vg5 vg5Var2 = this.I;
                cVar2.H(false, true, true, new jhe() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.td5.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
