package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
public final class qgb extends c38 {
    public final Context c;
    public final gmb d;
    public final s83 e;
    public final wlb f;

    public qgb(wlb wlbVar, Context context, gmb gmbVar, s83 s83Var) {
        this.f = wlbVar;
        this.c = context;
        this.d = gmbVar;
        this.e = s83Var;
    }

    @Override
    public final void a(fsc fscVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        fscVar.removeView(frameLayout);
        bf8 bf8Var = (bf8) frameLayout.getChildAt(0);
        bm.E2(bf8Var);
        this.f.Q0.add(bf8Var);
    }

    @Override
    public final int b() {
        wlb wlbVar = this.f;
        ArrayList arrayList = wlbVar.y0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return wlbVar.B0.size();
    }

    @Override
    public final Object e(fsc fscVar, int i) {
        bf8 pgbVar;
        long B0;
        Context context = this.c;
        wlb wlbVar = this.f;
        rgb rgbVar = new rgb(wlbVar, context);
        ArrayList arrayList = wlbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        gmb gmbVar = this.d;
        if (!isEmpty) {
            pgbVar = (bf8) arrayList.remove(0);
            pgbVar.P0.a.getImageReceiver().v0(true, true);
            if (pgbVar.F1 != null) {
                pgbVar.C1.y1();
                pgbVar.C1.setAlpha(1.0f - pgbVar.E3);
            }
            gd9 gd9Var = pgbVar.G1;
            if (gd9Var != null) {
                gd9Var.k();
            }
            gd9 gd9Var2 = pgbVar.S2;
            if (gd9Var2 != null) {
                gd9Var2.k();
            }
            r rVar = pgbVar.k2;
            if (rVar != null) {
                bm.E2(rVar);
                pgbVar.k2.m();
                pgbVar.k2 = null;
            }
            pgbVar.setActive(false);
            pgbVar.setIsVisible(false);
            pgbVar.m2 = false;
            pgbVar.p2.e(false, 0.0f);
            pgbVar.M0 = null;
            pgbVar.J2 = false;
            pgbVar.Z();
        } else {
            pgbVar = new pgb(this, this.c, gmbVar, wlbVar.I0, this.e);
        }
        rgbVar.a = pgbVar;
        pgbVar.setAccount(wlbVar.z0);
        pgbVar.setDelegate(wlbVar.C0);
        pgbVar.setLongpressed(gmbVar.a1);
        rgbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = wlbVar.y0;
        if (arrayList2 != null) {
            if (gmbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            rgbVar.c = arrayList3;
            rfb rfbVar = gmbVar.O0;
            if (!(rfbVar instanceof mfb) && !(rfbVar instanceof tfb)) {
                rgbVar.b = wlbVar.x0;
            } else {
                xa7 f = rfbVar.f(((Integer) arrayList3.get(0)).intValue());
                if (f == null) {
                    B0 = wlbVar.x0;
                } else {
                    B0 = xa7.B0(f.k);
                }
                rgbVar.b = B0;
            }
        } else {
            rgbVar.c = null;
            rgbVar.b = ((Long) wlbVar.B0.get(i)).longValue();
        }
        rgbVar.addView(pgbVar);
        pgbVar.requestLayout();
        fscVar.addView(rgbVar);
        return rgbVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
