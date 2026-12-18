package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ls extends mn9 {
    public final byte a;
    public final Object b;

    public ls(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        int i5 = 0;
        boolean z4 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                ps psVar = (ps) obj;
                int b2 = recyclerView.W(view).b();
                if (b2 == 0) {
                    rect.left = cm.M(18.0f);
                }
                if (b2 == psVar.getAdapter().b() - 1) {
                    rect.right = cm.M(18.0f);
                    return;
                }
                int b3 = psVar.getAdapter().b();
                if (b3 == 4) {
                    rect.right = ((psVar.getWidth() - cm.M(36.0f)) - (cm.M(58.0f) * b3)) / (b3 - 1);
                    return;
                } else {
                    rect.right = cm.M(24.0f);
                    return;
                }
            case 1:
                dt0 dt0Var = (dt0) obj;
                if (view instanceof p0b) {
                    dt0Var.a((p0b) view);
                    int i6 = dt0Var.f.b;
                    rect.set(0, 0, i6, i6);
                    return;
                }
                rect.left = 0;
                rect.top = 0;
                rect.bottom = 0;
                rect.right = 0;
                return;
            case 2:
                if (RecyclerView.U(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = cm.M(4.0f);
                    return;
                }
                return;
            case 3:
                ns3 ns3Var = (ns3) obj;
                if (ns3Var.J0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) ns3Var.J0;
                    return;
                }
                return;
            case 4:
                if (!((e24) obj).e.C1(RecyclerView.U(view))) {
                    i5 = cm.M(4.0f);
                }
                rect.right = i5;
                rect.bottom = cm.M(4.0f);
                return;
            case 5:
                boolean z5 = view instanceof g44;
                gx gxVar = ((h44) obj).p1;
                if (z5) {
                    rect.left = -gxVar.getPaddingLeft();
                    rect.right = -gxVar.getPaddingRight();
                    return;
                }
                gxVar.getClass();
                if (RecyclerView.U(view) == 1) {
                    rect.top = cm.M(14.0f);
                    return;
                }
                return;
            case 6:
                i84 i84Var = (i84) obj;
                v64 v64Var = i84Var.T;
                if (view instanceof mlb) {
                    rect.left = cm.M(5.0f);
                    rect.right = cm.M(5.0f);
                    if (RecyclerView.U(view) + 1 > i84Var.V.I && !ztc.h(i84Var.g1).p() && !i84Var.Y0) {
                        rect.top = cm.M(10.0f);
                        return;
                    }
                    return;
                } else if (!(view instanceof bn9) && !(view instanceof a74)) {
                    if (view instanceof xf0) {
                        rect.bottom = cm.M(12.0f);
                        return;
                    }
                    return;
                } else {
                    rect.left = -v64Var.getPaddingLeft();
                    rect.right = -v64Var.getPaddingRight();
                    if (view instanceof a74) {
                        rect.top = cm.M(8.0f);
                        return;
                    }
                    return;
                }
            case 7:
                z32 z32Var = (z32) obj;
                int i7 = z32Var.b;
                if ((view.getLayoutParams() instanceof sg5) && ((sg5) view.getLayoutParams()).f != 1) {
                    i = 0;
                } else {
                    i = z32Var.b;
                }
                rect.set(0, 0, i7, i);
                return;
            case 8:
                if (RecyclerView.U(view) == ((di7) obj).c.size() - 1) {
                    rect.bottom = cm.M(4.0f);
                    return;
                }
                return;
            case 9:
                super.d(rect, view, recyclerView, zn9Var);
                zu7 zu7Var = (zu7) obj;
                if (RecyclerView.U(view) == zu7Var.W1.size()) {
                    rect.bottom = zu7Var.f2;
                    return;
                }
                return;
            case 10:
                int U = RecyclerView.U(view);
                jj8 jj8Var = (jj8) obj;
                int i8 = jj8Var.f0;
                if (U >= i8) {
                    int i9 = jj8Var.j0;
                    if (U < i8 + i9) {
                        int i10 = U - i8;
                        int i11 = i10 / 3;
                        if (i11 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i11 == (i9 - 1) / 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int i12 = i10 % 3;
                        if (i12 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i12 != 2) {
                            z4 = false;
                        }
                        if (z) {
                            i2 = cm.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        rect.top = i2;
                        if (z2) {
                            i3 = cm.M(8.0f);
                        } else {
                            i3 = 0;
                        }
                        rect.bottom = i3;
                        if (z3) {
                            i4 = cm.M(10.0f);
                        } else {
                            i4 = 0;
                        }
                        rect.left = i4;
                        if (z4) {
                            i5 = cm.M(10.0f);
                        }
                        rect.right = i5;
                        return;
                    }
                    return;
                }
                return;
            case 11:
                super.d(rect, view, recyclerView, zn9Var);
                nja njaVar = (nja) obj;
                if (RecyclerView.U(view) == njaVar.X1.size()) {
                    rect.bottom = njaVar.j2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, zn9Var);
                tuc tucVar = (tuc) obj;
                if (RecyclerView.U(view) == tucVar.Z1.size()) {
                    rect.bottom = tucVar.j2;
                    return;
                }
                return;
        }
    }
}
