package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class k8b extends kqc {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final FrameLayout d;
    public final l9b e;

    public k8b(l9b l9bVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = l9bVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override
    public final View d(int i) {
        l9b l9bVar = this.e;
        if (l9bVar.o0) {
            return l9bVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return l9bVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return l9bVar.k0;
        }
        return this.d;
    }

    @Override
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override
    public final int h(int i) {
        return i;
    }

    @Override
    public final void b(View view, int i, int i2) {
    }
}
