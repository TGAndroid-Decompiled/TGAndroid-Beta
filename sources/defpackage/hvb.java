package defpackage;

import android.content.Context;
public final class hvb extends gd6 {
    public final byte M;
    public final ivb N;

    public hvb(ivb ivbVar, Context context, ayb aybVar, byte b) {
        super(context, aybVar);
        this.M = b;
        this.N = ivbVar;
    }

    @Override
    public final int c() {
        byte b = this.M;
        ivb ivbVar = this.N;
        switch (b) {
            case 0:
                return ivbVar.a(super.c());
            default:
                return ivbVar.a(super.c());
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.M;
        ivb ivbVar = this.N;
        switch (b) {
            case 0:
                return ivbVar.a(i);
            default:
                return ivbVar.a(i);
        }
    }
}
