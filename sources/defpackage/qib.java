package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
public final class qib extends y48 {
    public final Context c;
    public final qob d;
    public final n83 e;
    public final gob f;

    public qib(gob gobVar, Context context, qob qobVar, n83 n83Var) {
        this.f = gobVar;
        this.c = context;
        this.d = qobVar;
        this.e = n83Var;
    }

    @Override
    public final void a(yvc yvcVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        yvcVar.removeView(frameLayout);
        vg8 vg8Var = (vg8) frameLayout.getChildAt(0);
        bm.F2(vg8Var);
        this.f.Q0.add(vg8Var);
    }

    @Override
    public final int b() {
        gob gobVar = this.f;
        ArrayList arrayList = gobVar.y0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return gobVar.B0.size();
    }

    @Override
    public final Object e(yvc yvcVar, int i) {
        vg8 pibVar;
        long E0;
        Context context = this.c;
        gob gobVar = this.f;
        rib ribVar = new rib(gobVar, context);
        ArrayList arrayList = gobVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        qob qobVar = this.d;
        if (!isEmpty) {
            pibVar = (vg8) arrayList.remove(0);
            pibVar.P0.a.getImageReceiver().t0(true, true);
            if (pibVar.F1 != null) {
                pibVar.C1.z1();
                pibVar.C1.setAlpha(1.0f - pibVar.E3);
            }
            hf9 hf9Var = pibVar.G1;
            if (hf9Var != null) {
                hf9Var.k();
            }
            hf9 hf9Var2 = pibVar.S2;
            if (hf9Var2 != null) {
                hf9Var2.k();
            }
            r rVar = pibVar.k2;
            if (rVar != null) {
                bm.F2(rVar);
                pibVar.k2.m();
                pibVar.k2 = null;
            }
            pibVar.setActive(false);
            pibVar.setIsVisible(false);
            pibVar.m2 = false;
            pibVar.p2.f(false, 0.0f);
            pibVar.M0 = null;
            pibVar.J2 = false;
            pibVar.Z();
        } else {
            pibVar = new pib(this, this.c, qobVar, gobVar.I0, this.e);
        }
        ribVar.a = pibVar;
        pibVar.setAccount(gobVar.z0);
        pibVar.setDelegate(gobVar.C0);
        pibVar.setLongpressed(qobVar.a1);
        ribVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = gobVar.y0;
        if (arrayList2 != null) {
            if (qobVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            ribVar.c = arrayList3;
            rhb rhbVar = qobVar.O0;
            if (!(rhbVar instanceof mhb) && !(rhbVar instanceof thb)) {
                ribVar.b = gobVar.x0;
            } else {
                fc7 f = rhbVar.f(((Integer) arrayList3.get(0)).intValue());
                if (f == null) {
                    E0 = gobVar.x0;
                } else {
                    E0 = fc7.E0(f.k);
                }
                ribVar.b = E0;
            }
        } else {
            ribVar.c = null;
            ribVar.b = ((Long) gobVar.B0.get(i)).longValue();
        }
        ribVar.addView(pibVar);
        pibVar.requestLayout();
        yvcVar.addView(ribVar);
        return ribVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
