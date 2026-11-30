package defpackage;

import android.content.Context;
import android.view.View;
public final class uk7 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        vk7 vk7Var = (vk7) view;
        vk7Var.a(tacVar.d, tacVar.A, (rab) tacVar.H);
        vk7Var.b(tacVar.e, false);
        boolean z2 = tacVar.f;
        if (vk7Var.h != z2) {
            vk7Var.h = z2;
            vk7Var.G.a(z2);
            vk7Var.invalidate();
        }
        vk7Var.setOnCheckboxClick(tacVar.E);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new vk7(context, kqbVar);
    }
}
