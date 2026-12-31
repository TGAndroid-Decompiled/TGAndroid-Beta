package defpackage;

import java.util.ArrayList;
public final class mz6 implements Runnable {
    public final byte a;
    public final b93 b;
    public final ty6 c;
    public final ArrayList d;
    public final oz6 e;

    public mz6(oz6 oz6Var, b93 b93Var, ty6 ty6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = oz6Var;
        this.b = b93Var;
        this.c = ty6Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        ty6 ty6Var = this.c;
        oz6 oz6Var = this.e;
        b93 b93Var = this.b;
        switch (b) {
            case 0:
                b93Var.t(oz6Var, ty6Var, arrayList);
                return;
            default:
                b93Var.t(oz6Var, ty6Var, arrayList);
                return;
        }
    }
}
