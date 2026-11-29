package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class v35 implements Runnable {
    public final rfc E;
    public final r65 F;
    public final byte a;
    public final c b;
    public final String c;
    public final rfc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final t45 s;
    public final r65 w;
    public final TLRPC.User x;
    public final String y;

    public v35(c cVar, String str, rfc rfcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, t45 t45Var, r65 r65Var, TLRPC.User user, String str4, rfc rfcVar2, r65 r65Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = rfcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = t45Var;
        this.w = r65Var;
        this.x = user;
        this.y = str4;
        this.E = rfcVar2;
        this.F = r65Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                rfc rfcVar = this.d;
                v35 v35Var = new v35(cVar, str, rfcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.S() && !cVar.R()) {
                    c.P("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S == 0) {
                        rfcVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    k45 k45Var = new k45(zArr, rfcVar);
                    k45Var.W = new vf4(zArr, v35Var, (byte) 18);
                    S.showAsSheet(k45Var, obj);
                    return;
                }
                v35Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.P(sb.toString());
                final c cVar2 = this.b;
                final rfc rfcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final t45 t45Var = this.s;
                final r65 r65Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final rfc rfcVar3 = this.E;
                final r65 r65Var2 = this.F;
                cVar2.E(false, true, true, new kfc() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.x35.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
