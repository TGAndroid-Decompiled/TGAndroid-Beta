package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class k51 extends bx3 {
    public final byte F;
    public final e G;

    public k51(m51 m51Var, Context context, String str, int i, k0c k0cVar, byte b) {
        super(context, str, false, false, i, k0cVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = m51Var;
                super(context, str, true, false, i, k0cVar);
                return;
            default:
                this.G = m51Var;
                return;
        }
    }

    @Override
    public final void a(boolean z) {
        za zaVar;
        za zaVar2;
        byte b = this.F;
        e eVar = this.G;
        switch (b) {
            case 0:
                if (z && (zaVar = ((m51) eVar).a) != null) {
                    zaVar.E0(2);
                    return;
                }
                return;
            case 1:
                if (z && (zaVar2 = ((m51) eVar).a) != null) {
                    zaVar2.E0(3);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void b(Editable editable) {
        k51 k51Var;
        byte b = this.F;
        e eVar = this.G;
        switch (b) {
            case 0:
                m51 m51Var = (m51) eVar;
                m51Var.n.c(m51Var.s.getText().toString(), m51Var.w.getText().toString());
                m51Var.g0(true);
                return;
            case 1:
                m51 m51Var2 = (m51) eVar;
                m51Var2.n.c(m51Var2.s.getText().toString(), m51Var2.w.getText().toString());
                m51Var2.g0(true);
                return;
            default:
                sf1 sf1Var = (sf1) eVar;
                gxa gxaVar = sf1Var.c;
                if (gxaVar != null && (k51Var = sf1Var.a) != null) {
                    gxaVar.a(!TextUtils.isEmpty(k51Var.getText()), true);
                    return;
                }
                return;
        }
    }

    public k51(sf1 sf1Var, Context context, String str, k0c k0cVar) {
        super(context, str, false, false, -1, k0cVar);
        this.F = (byte) 2;
        this.G = sf1Var;
    }
}
