package defpackage;
public final class m98 implements fkc {
    public final byte a;
    public final pa8 b;

    public m98(pa8 pa8Var, byte b) {
        this.a = b;
        this.b = pa8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pa8 pa8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                is1 is1Var = pa8Var.J;
                if (is1Var != null) {
                    is1Var.D(num.intValue());
                    return;
                }
                return;
            default:
                pa8Var.r = false;
                pa8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    pa8Var.A0();
                    pa8Var.finishFragment();
                    pa8Var.I0();
                    return;
                }
                return;
        }
    }
}
