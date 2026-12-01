package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class jr extends ic9 {
    public final byte a;
    public final Object b;

    public jr(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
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
                nr nrVar = (nr) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = gl.M(18.0f);
                }
                if (b2 == nrVar.getAdapter().b() - 1) {
                    rect.right = gl.M(18.0f);
                    return;
                }
                int b3 = nrVar.getAdapter().b();
                if (b3 == 4) {
                    rect.right = ((nrVar.getWidth() - gl.M(36.0f)) - (gl.M(58.0f) * b3)) / (b3 - 1);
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
                ho3 ho3Var = (ho3) obj;
                if (ho3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) ho3Var.G0;
                    return;
                }
                return;
            case 3:
                if (!((rx3) obj).e.C1(RecyclerView.S(view))) {
                    i4 = gl.M(4.0f);
                }
                rect.right = i4;
                rect.bottom = gl.M(4.0f);
                return;
            case 4:
                boolean z5 = view instanceof sz3;
                gw gwVar = ((tz3) obj).m1;
                if (z5) {
                    rect.left = -gwVar.getPaddingLeft();
                    rect.right = -gwVar.getPaddingRight();
                    return;
                }
                gwVar.getClass();
                if (RecyclerView.S(view) == 1) {
                    rect.top = gl.M(14.0f);
                    return;
                }
                return;
            case 5:
                w34 w34Var = (w34) obj;
                j24 j24Var = w34Var.Q;
                if (view instanceof v8b) {
                    rect.left = gl.M(5.0f);
                    rect.right = gl.M(5.0f);
                    if (RecyclerView.S(view) + 1 > w34Var.S.F && !dgc.h(w34Var.d1).p() && !w34Var.V0) {
                        rect.top = gl.M(10.0f);
                        return;
                    }
                    return;
                } else if (!(view instanceof ub9) && !(view instanceof o24)) {
                    if (view instanceof ne0) {
                        rect.bottom = gl.M(12.0f);
                        return;
                    }
                    return;
                } else {
                    rect.left = -j24Var.getPaddingLeft();
                    rect.right = -j24Var.getPaddingRight();
                    if (view instanceof o24) {
                        rect.top = gl.M(8.0f);
                        return;
                    }
                    return;
                }
            case 6:
                if (RecyclerView.S(view) == ((j97) obj).c.size() - 1) {
                    rect.bottom = gl.M(4.0f);
                    return;
                }
                return;
            case 7:
                super.d(rect, view, recyclerView, wc9Var);
                bm7 bm7Var = (bm7) obj;
                if (RecyclerView.S(view) == bm7Var.T1.size()) {
                    rect.bottom = bm7Var.c2;
                    return;
                }
                return;
            case 8:
                int S = RecyclerView.S(view);
                k88 k88Var = (k88) obj;
                int i5 = k88Var.c0;
                if (S >= i5) {
                    int i6 = k88Var.g0;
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
                super.d(rect, view, recyclerView, wc9Var);
                p7a p7aVar = (p7a) obj;
                if (RecyclerView.S(view) == p7aVar.U1.size()) {
                    rect.bottom = p7aVar.g2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, wc9Var);
                ygc ygcVar = (ygc) obj;
                if (RecyclerView.S(view) == ygcVar.W1.size()) {
                    rect.bottom = ygcVar.g2;
                    return;
                }
                return;
        }
    }
}
