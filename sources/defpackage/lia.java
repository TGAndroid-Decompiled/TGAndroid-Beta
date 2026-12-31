package defpackage;

import android.content.Context;
import android.view.View;
public final class lia extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    public static aff i(vr6 vr6Var, zjf zjfVar) {
        aff M = aff.M(lia.class);
        M.H = vr6Var;
        M.I = zjfVar;
        return M;
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        mia miaVar = (mia) view;
        Object obj = affVar.H;
        if (obj instanceof z77) {
            miaVar.f((z77) obj, z);
        } else if (obj instanceof vr6) {
            vr6 vr6Var = (vr6) obj;
            miaVar.setTag(vr6Var);
            miaVar.f(vr6Var.e, z);
        }
        Object obj2 = affVar.I;
        if (obj2 instanceof zjf) {
            miaVar.setNeedPlayMessageListener((zjf) obj2);
        }
        miaVar.e(affVar.e, false);
    }

    @Override
    public final boolean c(aff affVar, aff affVar2) {
        if (affVar.d == affVar2.d && affVar.H == affVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        mia miaVar = new mia(0, wueVar, context);
        miaVar.setCheckForButtonPress(true);
        return miaVar;
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.d == affVar2.d && affVar.H == affVar2.H) {
            return true;
        }
        return false;
    }
}
