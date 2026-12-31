package defpackage;

import android.content.Context;
import android.text.Editable;
public final class k51 extends zv3 {
    public final byte I;
    public final m51 J;

    public k51(m51 m51Var, Context context, String str, int i, wue wueVar, byte b) {
        super(context, str, false, false, i, wueVar);
        this.I = b;
        switch (b) {
            case 1:
                this.J = m51Var;
                super(context, str, true, false, i, wueVar);
                return;
            default:
                this.J = m51Var;
                return;
        }
    }

    @Override
    public final void a(boolean z) {
        za zaVar;
        za zaVar2;
        byte b = this.I;
        m51 m51Var = this.J;
        switch (b) {
            case 0:
                if (z && (zaVar = m51Var.a) != null) {
                    zaVar.E0(2);
                    return;
                }
                return;
            default:
                if (z && (zaVar2 = m51Var.a) != null) {
                    zaVar2.E0(3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.I;
        m51 m51Var = this.J;
        switch (b) {
            case 0:
                m51Var.n.c(m51Var.s.getText().toString(), m51Var.w.getText().toString());
                m51Var.n0(true);
                return;
            default:
                m51Var.n.c(m51Var.s.getText().toString(), m51Var.w.getText().toString());
                m51Var.n0(true);
                return;
        }
    }
}
