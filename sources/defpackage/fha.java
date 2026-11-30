package defpackage;
public final class fha extends yo {
    public final byte c;
    public final dia d;

    public fha(dia diaVar, byte b) {
        this.c = b;
        this.d = diaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        dia diaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return diaVar.C1.J;
            case 1:
                aia aiaVar = diaVar.H1;
                if (i != aiaVar.x && i != aiaVar.y && i != aiaVar.E && i != aiaVar.G && aiaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return diaVar.D1.J;
        }
    }
}
