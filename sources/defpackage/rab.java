package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
public final class rab extends yx7 {
    public final Context c;
    public final jgb d;
    public final j63 e;
    public final zfb f;

    public rab(zfb zfbVar, Context context, jgb jgbVar, j63 j63Var) {
        this.f = zfbVar;
        this.c = context;
        this.d = jgbVar;
        this.e = j63Var;
    }

    @Override
    public final void a(emc emcVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        emcVar.removeView(frameLayout);
        t98 t98Var = (t98) frameLayout.getChildAt(0);
        hl.C2(t98Var);
        this.f.Q0.add(t98Var);
    }

    @Override
    public final int b() {
        zfb zfbVar = this.f;
        ArrayList arrayList = zfbVar.y0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return zfbVar.B0.size();
    }

    @Override
    public final Object e(emc emcVar, int i) {
        t98 qabVar;
        long B0;
        Context context = this.c;
        zfb zfbVar = this.f;
        sab sabVar = new sab(zfbVar, context);
        ArrayList arrayList = zfbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        jgb jgbVar = this.d;
        if (!isEmpty) {
            qabVar = (t98) arrayList.remove(0);
            qabVar.e1.a.getImageReceiver().v0(true, true);
            if (qabVar.U1 != null) {
                qabVar.R1.z1();
                qabVar.R1.setAlpha(1.0f - qabVar.T3);
            }
            w79 w79Var = qabVar.V1;
            if (w79Var != null) {
                w79Var.k();
            }
            w79 w79Var2 = qabVar.h3;
            if (w79Var2 != null) {
                w79Var2.k();
            }
            r rVar = qabVar.z2;
            if (rVar != null) {
                hl.C2(rVar);
                qabVar.z2.m();
                qabVar.z2 = null;
            }
            qabVar.setActive(false);
            qabVar.setIsVisible(false);
            qabVar.B2 = false;
            qabVar.E2.e(false, 0.0f);
            qabVar.b1 = null;
            qabVar.Y2 = false;
            qabVar.f0();
        } else {
            qabVar = new qab(this, this.c, jgbVar, zfbVar.I0, this.e);
        }
        sabVar.a = qabVar;
        qabVar.setAccount(zfbVar.z0);
        qabVar.setDelegate(zfbVar.C0);
        qabVar.setLongpressed(jgbVar.a1);
        sabVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = zfbVar.y0;
        if (arrayList2 != null) {
            if (jgbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            sabVar.c = arrayList3;
            s9b s9bVar = jgbVar.O0;
            if (!(s9bVar instanceof n9b) && !(s9bVar instanceof u9b)) {
                sabVar.b = zfbVar.x0;
            } else {
                a77 f = s9bVar.f(((Integer) arrayList3.get(0)).intValue());
                if (f == null) {
                    B0 = zfbVar.x0;
                } else {
                    B0 = a77.B0(f.k);
                }
                sabVar.b = B0;
            }
        } else {
            sabVar.c = null;
            sabVar.b = ((Long) zfbVar.B0.get(i)).longValue();
        }
        sabVar.addView(qabVar);
        qabVar.requestLayout();
        emcVar.addView(sabVar);
        return sabVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
