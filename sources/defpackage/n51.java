package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class n51 extends zw3 {
    public final byte F;
    public final e G;

    public n51(p51 p51Var, Context context, String str, int i, yxb yxbVar, byte b) {
        super(context, str, false, false, i, yxbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = p51Var;
                super(context, str, true, false, i, yxbVar);
                return;
            default:
                this.G = p51Var;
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
                if (z && (zaVar = ((p51) eVar).a) != null) {
                    zaVar.D0(2);
                    return;
                }
                return;
            case 1:
                if (z && (zaVar2 = ((p51) eVar).a) != null) {
                    zaVar2.D0(3);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void b(Editable editable) {
        n51 n51Var;
        byte b = this.F;
        e eVar = this.G;
        switch (b) {
            case 0:
                p51 p51Var = (p51) eVar;
                p51Var.n.c(p51Var.s.getText().toString(), p51Var.w.getText().toString());
                p51Var.h0(true);
                return;
            case 1:
                p51 p51Var2 = (p51) eVar;
                p51Var2.n.c(p51Var2.s.getText().toString(), p51Var2.w.getText().toString());
                p51Var2.h0(true);
                return;
            default:
                vf1 vf1Var = (vf1) eVar;
                eva evaVar = vf1Var.c;
                if (evaVar != null && (n51Var = vf1Var.a) != null) {
                    evaVar.a(!TextUtils.isEmpty(n51Var.getText()), true);
                    return;
                }
                return;
        }
    }

    public n51(vf1 vf1Var, Context context, String str, yxb yxbVar) {
        super(context, str, false, false, -1, yxbVar);
        this.F = (byte) 2;
        this.G = vf1Var;
    }
}
