package defpackage;
public final class j71 implements z26 {
    public final byte a;
    public final m71 b;
    public final d71 c;

    public j71(m71 m71Var, d71 d71Var, byte b) {
        this.a = b;
        this.b = m71Var;
        this.c = d71Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        d71 d71Var = this.c;
        m71 m71Var = this.b;
        switch (b) {
            case 0:
                d71Var.b = i;
                m71Var.getMessagesController().k4.h(m71Var.e, m71Var.d);
                am.Y3(m71Var.b);
                return;
            default:
                if (i == 4) {
                    m71Var.d.remove(d71Var);
                    m71Var.a0();
                } else {
                    d71Var.b = i;
                    am.Y3(m71Var.b);
                }
                m71Var.getMessagesController().k4.h(m71Var.e, m71Var.d);
                return;
        }
    }
}
