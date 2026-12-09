package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class g75 implements Runnable {
    public final glc E;
    public final la5 F;
    public final byte a;
    public final c b;
    public final String c;
    public final glc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final f85 s;
    public final la5 w;
    public final TLRPC.User x;
    public final String y;

    public g75(c cVar, String str, glc glcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, f85 f85Var, la5 la5Var, TLRPC.User user, String str4, glc glcVar2, la5 la5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = glcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = f85Var;
        this.w = la5Var;
        this.x = user;
        this.y = str4;
        this.E = glcVar2;
        this.F = la5Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                glc glcVar = this.d;
                g75 g75Var = new g75(cVar, str, glcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.V() && !cVar.U()) {
                    c.S("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S == 0) {
                        glcVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    w75 w75Var = new w75(zArr, glcVar);
                    w75Var.W = new di4(zArr, g75Var, (byte) 21);
                    S.showAsSheet(w75Var, obj);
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
                final glc glcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final f85 f85Var = this.s;
                final la5 la5Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final glc glcVar3 = this.E;
                final la5 la5Var2 = this.F;
                cVar2.F(false, true, true, new zkc() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.i75.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
