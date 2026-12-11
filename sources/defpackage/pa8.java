package defpackage;
public final class pa8 implements xkc {
    public final byte a;
    public final sb8 b;

    public pa8(sb8 sb8Var, byte b) {
        this.a = b;
        this.b = sb8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        sb8 sb8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                rs1 rs1Var = sb8Var.J;
                if (rs1Var != null) {
                    rs1Var.C(num.intValue());
                    return;
                }
                return;
            default:
                sb8Var.r = false;
                sb8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    sb8Var.B0();
                    sb8Var.finishFragment();
                    sb8Var.J0();
                    return;
                }
                return;
        }
    }
}
