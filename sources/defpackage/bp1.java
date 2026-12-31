package defpackage;

import android.text.style.URLSpan;
import android.view.View;
public final class bp1 implements zjf {
    public final byte a;
    public final Object b;
    public final Object c;

    public bp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        ywa[] ywaVarArr;
        byte b = this.a;
        hc2 hc2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                wu1 wu1Var = (wu1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                z77 z77Var = wu1Var.A5;
                if (view instanceof hc2) {
                    hc2Var = (hc2) view;
                }
                wu1Var.t6(uRLSpan, false, z77Var, hc2Var);
                return Boolean.TRUE;
            case 1:
                return mm8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                zxa zxaVar = (zxa) obj3;
                fwc fwcVar = (fwc) obj;
                ((yjf) obj2).a(fwcVar);
                axa axaVar = zxaVar.Z1.Q;
                for (ywa ywaVar : axaVar.n) {
                    if (ywaVar != null) {
                        fwc fwcVar2 = ywaVar.r;
                        if (fwcVar2 == null) {
                            fwcVar2 = null;
                        }
                        if (fwcVar2 == fwcVar) {
                            ywaVar.c(true);
                        }
                    }
                }
                return new av6(zxaVar, fwcVar, new li9(axaVar, fwcVar, (byte) 18), (byte) 12);
        }
    }
}
