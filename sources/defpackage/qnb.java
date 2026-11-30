package defpackage;

import android.content.Context;
public final class qnb extends s76 {
    public final byte M;
    public final rnb N;

    public qnb(rnb rnbVar, Context context, kqb kqbVar, byte b) {
        super(context, kqbVar);
        this.M = b;
        this.N = rnbVar;
    }

    @Override
    public final int c() {
        byte b = this.M;
        rnb rnbVar = this.N;
        switch (b) {
            case 0:
                return rnbVar.a(super.c());
            default:
                return rnbVar.a(super.c());
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.M;
        rnb rnbVar = this.N;
        switch (b) {
            case 0:
                return rnbVar.a(i);
            default:
                return rnbVar.a(i);
        }
    }
}
