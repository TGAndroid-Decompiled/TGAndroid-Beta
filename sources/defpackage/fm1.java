package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class fm1 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public fm1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        TextView textView;
        TextView textView2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gm1 gm1Var = (gm1) obj;
                gm1Var.c.setPivotX(textView.getMeasuredWidth() * 0.7f);
                gm1Var.b.setPivotX(textView2.getMeasuredWidth() * 0.7f);
                return;
            case 1:
                view.post((yh7) obj);
                return;
            case 2:
                ((yv1) obj).ld();
                return;
            case 3:
                uz uzVar = ((w22) obj).b;
                if (uzVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        uzVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                a45 a45Var = (a45) obj;
                if (i4 - i2 != i8 - i6) {
                    nm.h3(new q35(a45Var, (byte) 3));
                    return;
                }
                return;
            case 5:
                g73 g73Var = (g73) obj;
                if (i4 - i2 != i8 - i6) {
                    g73Var.post(new s45(g73Var, (byte) 26));
                    return;
                }
                return;
            case 6:
                h16 h16Var = (h16) obj;
                if (h16Var.G()) {
                    h16Var.R();
                    return;
                }
                return;
            case 7:
                ((o46) obj).d();
                return;
            case 8:
                ((e49) obj).run();
                return;
            case 9:
                ((ix9) obj).f0();
                return;
            case 10:
                ((ula) obj).x0();
                return;
            case 11:
                nsa nsaVar = (nsa) obj;
                if (i4 - i2 != i8 - i6 && nsaVar.D1 != 0) {
                    view.post(new jpa(nsaVar, (byte) 1));
                    return;
                }
                return;
            case 12:
                pdb pdbVar = (pdb) obj;
                r87 r87Var = pdbVar.h;
                if (r87Var != null && r87Var.getLayout() != null) {
                    pdbVar.J = r87Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 13:
                xaf xafVar = (xaf) obj;
                if (i4 - i2 != i8 - i6) {
                    nm.h3(new raf(xafVar, (byte) 1));
                    return;
                }
                return;
            case 14:
                auf aufVar = (auf) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (ztf ztfVar : aufVar.f.values()) {
                        ztfVar.K = false;
                    }
                    aufVar.h0();
                    return;
                }
                return;
            default:
                euf eufVar = (euf) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = eufVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        jwf jwfVar = (jwf) obj2;
                        if (jwfVar.hasFocus()) {
                            jwfVar.requestRectangleOnScreen(new Rect(0, 0, jwfVar.getWidth(), jwfVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
