package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class f4a extends ue9 {
    public final byte a;
    public final xl3 b;
    public final el3 c;

    public f4a(el3 el3Var, xl3 xl3Var, byte b) {
        this.a = b;
        this.c = el3Var;
        this.b = xl3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    ul.v1(xl3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    ul.v1(xl3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            case 2:
                if (i == 1) {
                    ul.v1(xl3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    ul.v1(xl3Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        gl3 gl3Var;
        int i3;
        ce9 ce9Var;
        byte b = this.a;
        el3 el3Var = this.c;
        switch (b) {
            case 0:
                el3Var.r0.W();
                el3Var.T();
                return;
            case 1:
                el3Var.y0.X();
                el3Var.T();
                return;
            case 2:
                j4a j4aVar = el3Var.e0;
                l96 l96Var = el3Var.f0;
                int K0 = l96Var.K0();
                int M0 = l96Var.M0();
                int abs = Math.abs(l96Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((j4aVar.V.a() != 0 && !j4aVar.Y) || !j4aVar.X) && (M0 == b2 - 1 || ((gl3Var = j4aVar.V) != null && gl3Var.a() != 0 && (i3 = j4aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    j4aVar.P();
                }
                el3Var.T();
                return;
            default:
                l4a l4aVar = el3Var.m0;
                if (l4aVar.b0 && !l4aVar.Z && !TextUtils.isEmpty(l4aVar.e0) && (ce9Var = l4aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < ce9Var.getChildCount()) {
                            if (ce9Var.getChildAt(i4) instanceof wn4) {
                                if (l4aVar.b0 && !l4aVar.Z && !TextUtils.isEmpty(l4aVar.e0)) {
                                    l4aVar.W(true);
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                el3Var.T();
                return;
        }
    }
}
