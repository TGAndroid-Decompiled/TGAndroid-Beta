package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class v65 implements Runnable {
    public final yjf H;
    public final z95 I;
    public final byte a;
    public final c b;
    public final String c;
    public final yjf d;
    public final wud e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final t75 s;
    public final z95 w;
    public final s8d x;
    public final String y;

    public v65(c cVar, String str, yjf yjfVar, wud wudVar, String str2, String str3, byte[] bArr, long j, t75 t75Var, z95 z95Var, s8d s8dVar, String str4, yjf yjfVar2, z95 z95Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = yjfVar;
        this.e = wudVar;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = t75Var;
        this.w = z95Var;
        this.x = s8dVar;
        this.y = str4;
        this.H = yjfVar2;
        this.I = z95Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                yjf yjfVar = this.d;
                v65 v65Var = new v65(cVar, str, yjfVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.H, this.I, (byte) 1);
                if (cVar.Y() && !cVar.X()) {
                    c.V("send " + str + ": asking passcode");
                    e T = LaunchActivity.T();
                    if (T == 0) {
                        yjfVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    k75 k75Var = new k75(zArr, yjfVar);
                    k75Var.Z = new hh4(zArr, v65Var, (byte) 29);
                    T.showAsSheet(k75Var, obj);
                    return;
                }
                v65Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.V(sb.toString());
                final c cVar2 = this.b;
                final yjf yjfVar2 = this.d;
                final wud wudVar = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final t75 t75Var = this.s;
                final z95 z95Var = this.w;
                final s8d s8dVar = this.x;
                final String str5 = this.y;
                final yjf yjfVar3 = this.H;
                final z95 z95Var2 = this.I;
                cVar2.H(false, true, true, new rjf() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.y65.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
