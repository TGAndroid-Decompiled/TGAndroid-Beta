package defpackage;
public final class eha extends mq {
    public final byte c;
    public final bia d;

    public eha(bia biaVar, byte b) {
        this.c = b;
        this.d = biaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        bia biaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return biaVar.B1.J;
            case 1:
                yha yhaVar = biaVar.G1;
                if (i != yhaVar.x && i != yhaVar.y && i != yhaVar.H && i != yhaVar.J && yhaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return biaVar.C1.J;
        }
    }
}
