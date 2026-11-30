package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class kr extends x99 {
    public final byte a;
    public final Object b;

    public kr(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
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
                or orVar = (or) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = gl.M(18.0f);
                }
                if (b2 == orVar.getAdapter().b() - 1) {
                    rect.right = gl.M(18.0f);
                    return;
                }
                int b3 = orVar.getAdapter().b();
                if (b3 == 4) {
                    rect.right = ((orVar.getWidth() - gl.M(36.0f)) - (gl.M(58.0f) * b3)) / (b3 - 1);
                    return;
                } else {
                    rect.right = gl.M(24.0f);
                    return;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = gl.M(4.0f);
                    return;
                }
                return;
            case 2:
                ln3 ln3Var = (ln3) obj;
                if (ln3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) ln3Var.G0;
                    return;
                }
                return;
            case 3:
                if (!((qw3) obj).e.C1(RecyclerView.S(view))) {
                    i4 = gl.M(4.0f);
                }
                rect.right = i4;
                rect.bottom = gl.M(4.0f);
                return;
            case 4:
                boolean z5 = view instanceof ty3;
                hw hwVar = ((uy3) obj).q1;
                if (z5) {
                    rect.left = -hwVar.getPaddingLeft();
                    rect.right = -hwVar.getPaddingRight();
                    return;
                }
                hwVar.getClass();
                if (RecyclerView.S(view) == 1) {
                    rect.top = gl.M(14.0f);
                    return;
                }
                return;
            case 5:
                x24 x24Var = (x24) obj;
                k14 k14Var = x24Var.Q;
                if (view instanceof j6b) {
                    rect.left = gl.M(5.0f);
                    rect.right = gl.M(5.0f);
                    if (RecyclerView.S(view) + 1 > x24Var.S.F && !pdc.h(x24Var.d1).p() && !x24Var.V0) {
                        rect.top = gl.M(10.0f);
                        return;
                    }
                    return;
                } else if (!(view instanceof l99) && !(view instanceof p14)) {
                    if (view instanceof de0) {
                        rect.bottom = gl.M(12.0f);
                        return;
                    }
                    return;
                } else {
                    rect.left = -k14Var.getPaddingLeft();
                    rect.right = -k14Var.getPaddingRight();
                    if (view instanceof p14) {
                        rect.top = gl.M(8.0f);
                        return;
                    }
                    return;
                }
            case 6:
                if (RecyclerView.S(view) == ((h77) obj).c.size() - 1) {
                    rect.bottom = gl.M(4.0f);
                    return;
                }
                return;
            case 7:
                super.d(rect, view, recyclerView, ka9Var);
                zj7 zj7Var = (zj7) obj;
                if (RecyclerView.S(view) == zj7Var.X1.size()) {
                    rect.bottom = zj7Var.g2;
                    return;
                }
                return;
            case 8:
                int S = RecyclerView.S(view);
                z58 z58Var = (z58) obj;
                int i5 = z58Var.c0;
                if (S >= i5) {
                    int i6 = z58Var.g0;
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
                            i = gl.M(8.0f);
                        } else {
                            i = 0;
                        }
                        rect.top = i;
                        if (z2) {
                            i2 = gl.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        rect.bottom = i2;
                        if (z3) {
                            i3 = gl.M(10.0f);
                        } else {
                            i3 = 0;
                        }
                        rect.left = i3;
                        if (z4) {
                            i4 = gl.M(10.0f);
                        }
                        rect.right = i4;
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.d(rect, view, recyclerView, ka9Var);
                e5a e5aVar = (e5a) obj;
                if (RecyclerView.S(view) == e5aVar.Y1.size()) {
                    rect.bottom = e5aVar.k2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, ka9Var);
                jec jecVar = (jec) obj;
                if (RecyclerView.S(view) == jecVar.a2.size()) {
                    rect.bottom = jecVar.k2;
                    return;
                }
                return;
        }
    }
}
