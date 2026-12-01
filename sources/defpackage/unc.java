package defpackage;

import android.view.View;
public final class unc implements jb9, kb9 {
    public final aoc a;

    public unc(aoc aocVar) {
        this.a = aocVar;
    }

    @Override
    public final boolean c(int i, View view) {
        phc phcVar = this.a.b;
        if (phcVar == null) {
            return false;
        }
        return ((Boolean) phcVar.g(Integer.valueOf(((ync) view).a.a), view)).booleanValue();
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        aoc aocVar = this.a;
        znc zncVar = aocVar.E;
        if (zncVar == null || zncVar.b()) {
            ync yncVar = (ync) view;
            if (i == aocVar.G && aocVar.E != null) {
                return;
            }
            phc phcVar = aocVar.m0;
            if (phcVar != null && ((Boolean) phcVar.g(Integer.valueOf(yncVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            aocVar.e(yncVar.a.a, i);
        }
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
