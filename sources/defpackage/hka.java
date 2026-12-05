package defpackage;
public final class hka extends lp {
    public final byte c;
    public final fla d;

    public hka(fla flaVar, byte b) {
        this.c = b;
        this.d = flaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        fla flaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return flaVar.y1.J;
            case 1:
                cla claVar = flaVar.D1;
                if (i != claVar.x && i != claVar.y && i != claVar.E && i != claVar.G && claVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return flaVar.z1.J;
        }
    }
}
