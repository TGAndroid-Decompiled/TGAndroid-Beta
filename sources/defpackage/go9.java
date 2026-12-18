package defpackage;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class go9 implements rn9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final fo9 k;
    public int b = -1;
    public final int j = cm.M(80.0f);
    public final zi7 l = new zi7(this, (byte) 15);

    public go9(fo9 fo9Var) {
        this.k = fo9Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i;
        int i2;
        View H = recyclerView.H(motionEvent.getX(), motionEvent.getY());
        if (H != null) {
            i = RecyclerView.U(H);
        } else {
            i = -1;
        }
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        fo9 fo9Var = this.k;
        zi7 zi7Var = this.l;
        if (action != 1) {
            if (action == 2) {
                if (this.j > -1) {
                    if (y >= 0.0f && y <= this.d) {
                        this.h = false;
                        if (!this.g) {
                            this.g = true;
                            cm.r(zi7Var);
                            cm.f3(zi7Var);
                        }
                        this.i = ((int) (this.d - (y - 0.0f))) / 2;
                    } else if (y >= this.e && y <= this.f) {
                        this.g = false;
                        if (!this.h) {
                            this.h = true;
                            cm.r(zi7Var);
                            cm.f3(zi7Var);
                        }
                        this.i = ((int) ((y + this.f) - (this.e + i2))) / 2;
                    } else if (this.g || this.h) {
                        cm.r(zi7Var);
                        this.g = false;
                        this.h = false;
                    }
                }
                if (i != -1 && this.b != i) {
                    this.b = i;
                    fo9Var.P(H, !fo9Var.U(i));
                    return;
                }
                return;
            }
            return;
        }
        this.c = false;
        this.g = false;
        this.h = false;
        cm.r(zi7Var);
        fo9Var.g(false);
    }

    @Override
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (recyclerView.getAdapter() != null && recyclerView.getAdapter().b() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (this.c && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.a = recyclerView;
            int i = this.j;
            if (i > -1) {
                this.d = i;
                this.e = recyclerView.getMeasuredHeight() - i;
                this.f = recyclerView.getMeasuredHeight();
            }
        }
        if (z2 && motionEvent.getAction() == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            cm.r(this.l);
            this.k.g(false);
        }
        return z2;
    }

    public final void d(int i, View view, boolean z) {
        if (this.c) {
            return;
        }
        this.b = -1;
        cm.r(this.l);
        this.g = false;
        this.h = false;
        fo9 fo9Var = this.k;
        if (!fo9Var.t(i)) {
            this.c = false;
            return;
        }
        fo9Var.g(true);
        fo9Var.P(view, z);
        this.c = true;
        this.b = i;
    }

    @Override
    public final void c(boolean z) {
    }
}
