package defpackage;

import android.view.View;
public final class flc implements a99, b99 {
    public final llc a;

    public flc(llc llcVar) {
        this.a = llcVar;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        llc llcVar = this.a;
        klc klcVar = llcVar.E;
        if (klcVar == null || klcVar.b()) {
            jlc jlcVar = (jlc) view;
            if (i == llcVar.G && llcVar.E != null) {
                return;
            }
            afc afcVar = llcVar.m0;
            if (afcVar != null && ((Boolean) afcVar.h(Integer.valueOf(jlcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            llcVar.e(jlcVar.a.a, i);
        }
    }

    @Override
    public final boolean e(int i, View view) {
        afc afcVar = this.a.b;
        if (afcVar == null) {
            return false;
        }
        return ((Boolean) afcVar.h(Integer.valueOf(((jlc) view).a.a), view)).booleanValue();
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
