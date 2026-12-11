package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class js extends jf9 {
    public final byte a;
    public final Object b;

    public js(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        byte b = this.a;
        int i4 = 0;
        boolean z4 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                ns nsVar = (ns) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = am.M(18.0f);
                }
                if (b2 == nsVar.getAdapter().b() - 1) {
                    rect.right = am.M(18.0f);
                    return;
                }
                int b3 = nsVar.getAdapter().b();
                if (b3 == 4) {
                    rect.right = ((nsVar.getWidth() - am.M(36.0f)) - (am.M(58.0f) * b3)) / (b3 - 1);
                    return;
                } else {
                    rect.right = am.M(24.0f);
                    return;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = am.M(4.0f);
                    return;
                }
                return;
            case 2:
                kp3 kp3Var = (kp3) obj;
                if (kp3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) kp3Var.G0;
                    return;
                }
                return;
            case 3:
                if (!((ty3) obj).e.C1(RecyclerView.S(view))) {
                    i4 = am.M(4.0f);
                }
                rect.right = i4;
                rect.bottom = am.M(4.0f);
                return;
            case 4:
                boolean z5 = view instanceof v04;
                dx dxVar = ((w04) obj).m1;
                if (z5) {
                    rect.left = -dxVar.getPaddingLeft();
                    rect.right = -dxVar.getPaddingRight();
                    return;
                }
                dxVar.getClass();
                if (RecyclerView.S(view) == 1) {
                    rect.top = am.M(14.0f);
                    return;
                }
                return;
            case 5:
                y44 y44Var = (y44) obj;
                l34 l34Var = y44Var.Q;
                if (view instanceof bcb) {
                    rect.left = am.M(5.0f);
                    rect.right = am.M(5.0f);
                    if (RecyclerView.S(view) + 1 > y44Var.S.F && !djc.h(y44Var.d1).p() && !y44Var.V0) {
                        rect.top = am.M(10.0f);
                        return;
                    }
                    return;
                } else if (!(view instanceof ye9) && !(view instanceof q34)) {
                    if (view instanceof lf0) {
                        rect.bottom = am.M(12.0f);
                        return;
                    }
                    return;
                } else {
                    rect.left = -l34Var.getPaddingLeft();
                    rect.right = -l34Var.getPaddingRight();
                    if (view instanceof q34) {
                        rect.top = am.M(8.0f);
                        return;
                    }
                    return;
                }
            case 6:
                if (RecyclerView.S(view) == ((nb7) obj).c.size() - 1) {
                    rect.bottom = am.M(4.0f);
                    return;
                }
                return;
            case 7:
                super.d(rect, view, recyclerView, wf9Var);
                co7 co7Var = (co7) obj;
                if (RecyclerView.S(view) == co7Var.T1.size()) {
                    rect.bottom = co7Var.c2;
                    return;
                }
                return;
            case 8:
                int S = RecyclerView.S(view);
                lb8 lb8Var = (lb8) obj;
                int i5 = lb8Var.c0;
                if (S >= i5) {
                    int i6 = lb8Var.g0;
                    if (S < i5 + i6) {
                        int i7 = S - i5;
                        int i8 = i7 / 3;
                        if (i8 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i8 == (i6 - 1) / 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int i9 = i7 % 3;
                        if (i9 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i9 != 2) {
                            z4 = false;
                        }
                        if (z) {
                            i = am.M(8.0f);
                        } else {
                            i = 0;
                        }
                        rect.top = i;
                        if (z2) {
                            i2 = am.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        rect.bottom = i2;
                        if (z3) {
                            i3 = am.M(10.0f);
                        } else {
                            i3 = 0;
                        }
                        rect.left = i3;
                        if (z4) {
                            i4 = am.M(10.0f);
                        }
                        rect.right = i4;
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.d(rect, view, recyclerView, wf9Var);
                jaa jaaVar = (jaa) obj;
                if (RecyclerView.S(view) == jaaVar.U1.size()) {
                    rect.bottom = jaaVar.g2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, wf9Var);
                yjc yjcVar = (yjc) obj;
                if (RecyclerView.S(view) == yjcVar.W1.size()) {
                    rect.bottom = yjcVar.g2;
                    return;
                }
                return;
        }
    }
}
