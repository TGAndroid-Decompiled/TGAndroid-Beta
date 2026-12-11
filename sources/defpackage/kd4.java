package defpackage;

import java.util.ArrayList;
public final class kd4 implements Runnable {
    public final byte a;
    public final vf b;

    public kd4(vf vfVar, byte b) {
        this.a = b;
        this.b = vfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vf vfVar = this.b;
        switch (b) {
            case 0:
                ((sd4) vfVar.c).a(vfVar.b, -4, (ArrayList) vfVar.d);
                return;
            case 1:
                ((sd4) vfVar.c).a(vfVar.b, -3, (ArrayList) vfVar.d);
                return;
            default:
                ((sd4) vfVar.c).a(vfVar.b, -4, (ArrayList) vfVar.d);
                return;
        }
    }
}
