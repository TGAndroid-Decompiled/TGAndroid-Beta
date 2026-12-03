package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class os6 extends ds6 {
    public String B;
    public String C;
    public String D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public CharSequence I;
    public TLRPC.Document J;
    public TLRPC.Photo K;
    public TLRPC.PhotoSize L;
    public TLRPC.PhotoSize M;
    public TLRPC.BotInlineResult N;
    public HashMap O;

    @Override
    public final String a() {
        if (this.L != null) {
            pe4.H(xgc.t0);
            return pe4.L(this.L, null, true, true).getAbsolutePath();
        } else if (this.J != null) {
            pe4.H(xgc.t0);
            return pe4.L(this.J, null, true, true).getAbsolutePath();
        } else {
            return br5.w(this.C).getAbsolutePath();
        }
    }

    public final os6 clone() {
        ?? obj = new Object();
        obj.B = this.B;
        obj.C = this.C;
        obj.D = this.D;
        obj.E = this.E;
        obj.F = this.F;
        obj.G = this.G;
        obj.H = this.H;
        obj.I = this.I;
        obj.J = this.J;
        obj.K = this.K;
        obj.L = this.L;
        obj.M = this.M;
        obj.N = this.N;
        obj.O = this.O;
        return obj;
    }

    public final String g() {
        if (this.L != null) {
            pe4.H(xgc.t0);
            return pe4.L(this.L, null, true, true).getAbsolutePath();
        } else if (this.J != null) {
            pe4.H(xgc.t0);
            return pe4.L(this.J, null, true, true).getAbsolutePath();
        } else {
            return this.C;
        }
    }
}
