package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
public final class oeb extends h18 {
    public final Context c;
    public final dkb d;
    public final b83 e;
    public final tjb f;

    public oeb(tjb tjbVar, Context context, dkb dkbVar, b83 b83Var) {
        this.f = tjbVar;
        this.c = context;
        this.d = dkbVar;
        this.e = b83Var;
    }

    @Override
    public final void a(cqc cqcVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        cqcVar.removeView(frameLayout);
        dd8 dd8Var = (dd8) frameLayout.getChildAt(0);
        ul.D2(dd8Var);
        this.f.Q0.add(dd8Var);
    }

    @Override
    public final int b() {
        tjb tjbVar = this.f;
        ArrayList arrayList = tjbVar.y0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return tjbVar.B0.size();
    }

    @Override
    public final Object e(cqc cqcVar, int i) {
        dd8 nebVar;
        long B0;
        Context context = this.c;
        tjb tjbVar = this.f;
        peb pebVar = new peb(tjbVar, context);
        ArrayList arrayList = tjbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        dkb dkbVar = this.d;
        if (!isEmpty) {
            nebVar = (dd8) arrayList.remove(0);
            nebVar.O0.a.getImageReceiver().v0(true, true);
            if (nebVar.E1 != null) {
                nebVar.B1.y1();
                nebVar.B1.setAlpha(1.0f - nebVar.D3);
            }
            ib9 ib9Var = nebVar.F1;
            if (ib9Var != null) {
                ib9Var.k();
            }
            ib9 ib9Var2 = nebVar.R2;
            if (ib9Var2 != null) {
                ib9Var2.k();
            }
            r rVar = nebVar.j2;
            if (rVar != null) {
                ul.D2(rVar);
                nebVar.j2.m();
                nebVar.j2 = null;
            }
            nebVar.setActive(false);
            nebVar.setIsVisible(false);
            nebVar.l2 = false;
            nebVar.o2.e(false, 0.0f);
            nebVar.L0 = null;
            nebVar.I2 = false;
            nebVar.Z();
        } else {
            nebVar = new neb(this, this.c, dkbVar, tjbVar.I0, this.e);
        }
        pebVar.a = nebVar;
        nebVar.setAccount(tjbVar.z0);
        nebVar.setDelegate(tjbVar.C0);
        nebVar.setLongpressed(dkbVar.a1);
        pebVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = tjbVar.y0;
        if (arrayList2 != null) {
            if (dkbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            pebVar.c = arrayList3;
            odb odbVar = dkbVar.O0;
            if (!(odbVar instanceof jdb) && !(odbVar instanceof qdb)) {
                pebVar.b = tjbVar.x0;
            } else {
                k97 f = odbVar.f(((Integer) arrayList3.get(0)).intValue());
                if (f == null) {
                    B0 = tjbVar.x0;
                } else {
                    B0 = k97.B0(f.k);
                }
                pebVar.b = B0;
            }
        } else {
            pebVar.c = null;
            pebVar.b = ((Long) tjbVar.B0.get(i)).longValue();
        }
        pebVar.addView(nebVar);
        nebVar.requestLayout();
        cqcVar.addView(pebVar);
        return pebVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
