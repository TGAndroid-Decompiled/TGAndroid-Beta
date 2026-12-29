package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.s;
public final class ogb extends i58 {
    public final Context c;
    public final lmb d;
    public final y73 e;
    public final bmb f;

    public ogb(bmb bmbVar, Context context, lmb lmbVar, y73 y73Var) {
        this.f = bmbVar;
        this.c = context;
        this.d = lmbVar;
        this.e = y73Var;
    }

    @Override
    public final void a(ajf ajfVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        ajfVar.removeView(frameLayout);
        tg8 tg8Var = (tg8) frameLayout.getChildAt(0);
        nm.F2(tg8Var);
        this.f.T0.add(tg8Var);
    }

    @Override
    public final int b() {
        bmb bmbVar = this.f;
        ArrayList arrayList = bmbVar.B0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return bmbVar.E0.size();
    }

    @Override
    public final Object e(ajf ajfVar, int i) {
        tg8 ngbVar;
        long E0;
        Context context = this.c;
        bmb bmbVar = this.f;
        pgb pgbVar = new pgb(bmbVar, context);
        ArrayList arrayList = bmbVar.T0;
        boolean isEmpty = arrayList.isEmpty();
        lmb lmbVar = this.d;
        if (!isEmpty) {
            ngbVar = (tg8) arrayList.remove(0);
            ngbVar.S0.a.getImageReceiver().t0(true, true);
            if (ngbVar.I1 != null) {
                ngbVar.F1.F1();
                ngbVar.F1.setAlpha(1.0f - ngbVar.H3);
            }
            ne9 ne9Var = ngbVar.J1;
            if (ne9Var != null) {
                ne9Var.k();
            }
            ne9 ne9Var2 = ngbVar.V2;
            if (ne9Var2 != null) {
                ne9Var2.k();
            }
            s sVar = ngbVar.n2;
            if (sVar != null) {
                nm.F2(sVar);
                ngbVar.n2.v();
                ngbVar.n2 = null;
            }
            ngbVar.setActive(false);
            ngbVar.setIsVisible(false);
            ngbVar.p2 = false;
            ngbVar.s2.f(false, 0.0f);
            ngbVar.P0 = null;
            ngbVar.M2 = false;
            ngbVar.Z();
        } else {
            ngbVar = new ngb(this, this.c, lmbVar, bmbVar.L0, this.e);
        }
        pgbVar.a = ngbVar;
        ngbVar.setAccount(bmbVar.C0);
        ngbVar.setDelegate(bmbVar.F0);
        ngbVar.setLongpressed(lmbVar.d1);
        pgbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = bmbVar.B0;
        if (arrayList2 != null) {
            if (lmbVar.U0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            pgbVar.c = arrayList3;
            pfb pfbVar = lmbVar.R0;
            if (!(pfbVar instanceof kfb) && !(pfbVar instanceof rfb)) {
                pgbVar.b = bmbVar.A0;
            } else {
                dc7 f = pfbVar.f(((Integer) arrayList3.get(0)).intValue());
                if (f == null) {
                    E0 = bmbVar.A0;
                } else {
                    E0 = dc7.E0(f.k);
                }
                pgbVar.b = E0;
            }
        } else {
            pgbVar.c = null;
            pgbVar.b = ((Long) bmbVar.E0.get(i)).longValue();
        }
        pgbVar.addView(ngbVar);
        ngbVar.requestLayout();
        ajfVar.addView(pgbVar);
        return pgbVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
