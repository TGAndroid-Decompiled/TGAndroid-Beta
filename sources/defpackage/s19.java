package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ProfileActivity;
public final class s19 extends View {
    public static final String[] s = {"🎉", "🎆", "🎈"};
    public final ProfileActivity a;
    public p19 b;
    public p19 c;
    public final PointF d;
    public boolean e;
    public boolean f;
    public float h;
    public long n;
    public boolean r;

    public s19(ProfileActivity profileActivity, p19 p19Var) {
        super(profileActivity.getParentActivity());
        this.d = new PointF();
        this.h = 1.0f;
        this.r = false;
        this.a = profileActivity;
        this.b = p19Var;
    }

    public final boolean a() {
        p19 p19Var = this.b;
        if (!p19Var.b || this.h < 1.0f) {
            return false;
        }
        if (p19Var.c.y() != null) {
            this.b.c.y().J(0, false, false);
            this.b.c.y().D(true);
        }
        this.r = true;
        this.h = 0.0f;
        invalidate();
        return true;
    }

    public final void b(p19 p19Var) {
        if (this.b != p19Var && p19Var != null) {
            ArrayList arrayList = p19Var.e;
            if (this.r) {
                this.c = p19Var;
                return;
            }
            if (this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((r19) this.b.e.get(i)).p0(null);
                }
                this.f = false;
            }
            p19 p19Var2 = this.b;
            ArrayList arrayList2 = p19Var2.j;
            arrayList2.remove(this);
            if (arrayList2.isEmpty() && p19Var2.i) {
                p19Var2.b(true);
                p19Var2.i = false;
            }
            this.b = p19Var;
            if (!this.f) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((r19) arrayList.get(i2)).p0(this);
                }
                this.f = true;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.j.add(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f) {
            for (int i = 0; i < this.b.e.size(); i++) {
                ((r19) this.b.e.get(i)).p0(null);
            }
            this.f = false;
        }
        p19 p19Var = this.b;
        ArrayList arrayList = p19Var.j;
        arrayList.remove(this);
        if (arrayList.isEmpty() && p19Var.i) {
            p19Var.b(true);
            p19Var.i = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b.b) {
            boolean z = true;
            if (!this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((r19) this.b.e.get(i)).p0(this);
                }
                this.f = true;
                if (!this.e) {
                    this.e = true;
                    post(new gl8(this, (byte) 25));
                }
            }
            if (!this.r) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            this.h = Utilities.i(this.h + (((float) Utilities.k(currentTimeMillis - this.n, 20L, 0L)) / 4200.0f), 1.0f, 0.0f);
            this.n = currentTimeMillis;
            ProfileActivity profileActivity = this.a;
            yy8 yy8Var = profileActivity.a;
            int i2 = profileActivity.V2;
            PointF pointF = this.d;
            float f = 2.0f;
            if (i2 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= yy8Var.getChildCount()) {
                        break;
                    }
                    View childAt = yy8Var.getChildAt(i3);
                    if (i2 == RecyclerView.T(childAt) && (childAt instanceof gvb)) {
                        kza kzaVar = ((gvb) childAt).a;
                        pointF.set(kzaVar.getX() + childAt.getX() + yy8Var.getX() + bm.M(12.0f), (kzaVar.getMeasuredHeight() / 2.0f) + kzaVar.getY() + childAt.getY() + yy8Var.getY());
                        break;
                    }
                    i3++;
                }
            }
            float f2 = uy3.f();
            this.b.c.i0((getWidth() - bm.M(f2)) / 2.0f, Math.max(0.0f, pointF.y - (bm.M(f2) * 0.5f)), bm.M(f2), bm.M(f2));
            canvas.save();
            canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, 0.0f);
            p19 p19Var = null;
            this.b.c.h(canvas, null);
            this.b.c.setAlpha(1.0f - ((this.h - 0.9f) / 0.1f));
            canvas.restore();
            int M = bm.M(110.0f);
            int size = this.b.d.size() - 1;
            while (size >= 0) {
                r19 r19Var = (r19) this.b.d.get(size);
                float f3 = size;
                float s2 = bm.s(this.h, f3, this.b.d.size(), 1.8f);
                float f4 = M;
                boolean z2 = z;
                float f5 = f4 * 0.88f;
                float c = o40.c(f5, this.b.d.size() - 1, getWidth(), f);
                float f6 = pointF.x;
                float f7 = f;
                float f8 = pointF.y;
                float f9 = ((c - f6) * s2) + (f5 * f3) + f6;
                double d = this.h;
                PointF pointF2 = pointF;
                float interpolation = f73.h.getInterpolation(Utilities.i(s2 / 0.4f, 1.0f, 0.0f));
                float f10 = (f4 / f7) * interpolation;
                float f11 = f4 * interpolation;
                r19Var.i0(f9 - f10, (f8 - ((f8 + f4) * ((float) Math.pow(d, 2.0d)))) - f10, f11, f11);
                r19Var.h(canvas, null);
                size--;
                p19Var = null;
                pointF = pointF2;
                z = z2;
                f = f7;
            }
            p19 p19Var2 = p19Var;
            if (this.h >= 1.0f) {
                this.r = false;
                b(this.c);
                this.c = p19Var2;
                return;
            }
            invalidate();
        }
    }
}
