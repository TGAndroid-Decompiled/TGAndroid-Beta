package defpackage;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class vc9 implements gc9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final uc9 k;
    public int b = -1;
    public final int j = pm.M(80.0f);
    public final js6 l = new js6(this, (byte) 19);

    public vc9(uc9 uc9Var) {
        this.k = uc9Var;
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
        uc9 uc9Var = this.k;
        js6 js6Var = this.l;
        if (action != 1) {
            if (action == 2) {
                if (this.j > -1) {
                    if (y >= 0.0f && y <= this.d) {
                        this.h = false;
                        if (!this.g) {
                            this.g = true;
                            pm.r(js6Var);
                            pm.h3(js6Var);
                        }
                        this.i = ((int) (this.d - (y - 0.0f))) / 2;
                    } else if (y >= this.e && y <= this.f) {
                        this.g = false;
                        if (!this.h) {
                            this.h = true;
                            pm.r(js6Var);
                            pm.h3(js6Var);
                        }
                        this.i = ((int) ((y + this.f) - (this.e + i2))) / 2;
                    } else if (this.g || this.h) {
                        pm.r(js6Var);
                        this.g = false;
                        this.h = false;
                    }
                }
                if (i != -1 && this.b != i) {
                    this.b = i;
                    uc9Var.C(H, !uc9Var.o0(i));
                    return;
                }
                return;
            }
            return;
        }
        this.c = false;
        this.g = false;
        this.h = false;
        pm.r(js6Var);
        uc9Var.e(false);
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
            pm.r(this.l);
            this.k.e(false);
        }
        return z2;
    }

    public final void d(int i, View view, boolean z) {
        if (this.c) {
            return;
        }
        this.b = -1;
        pm.r(this.l);
        this.g = false;
        this.h = false;
        uc9 uc9Var = this.k;
        if (!uc9Var.j(i)) {
            this.c = false;
            return;
        }
        uc9Var.e(true);
        uc9Var.C(view, z);
        this.c = true;
        this.b = i;
    }

    @Override
    public final void c(boolean z) {
    }
}
