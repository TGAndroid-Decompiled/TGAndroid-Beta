package defpackage;

import android.content.Context;
import android.view.View;
public final class eoa extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    public static iic i(ku6 ku6Var, anc ancVar) {
        iic M = iic.M(eoa.class);
        M.H = ku6Var;
        M.I = ancVar;
        return M;
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        foa foaVar = (foa) view;
        Object obj = iicVar.H;
        if (obj instanceof bb7) {
            foaVar.f((bb7) obj, z);
        } else if (obj instanceof ku6) {
            ku6 ku6Var = (ku6) obj;
            foaVar.setTag(ku6Var);
            foaVar.f(ku6Var.e, z);
        }
        Object obj2 = iicVar.I;
        if (obj2 instanceof anc) {
            foaVar.setNeedPlayMessageListener((anc) obj2);
        }
        foaVar.e(iicVar.e, false);
    }

    @Override
    public final boolean c(iic iicVar, iic iicVar2) {
        if (iicVar.d == iicVar2.d && iicVar.H == iicVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        foa foaVar = new foa(0, aybVar, context);
        foaVar.setCheckForButtonPress(true);
        return foaVar;
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.d == iicVar2.d && iicVar.H == iicVar2.H) {
            return true;
        }
        return false;
    }
}
