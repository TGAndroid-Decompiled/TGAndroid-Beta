package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ProfileActivity;
public final class a19 extends View {
    public static final String[] s = {"🎉", "🎆", "🎈"};
    public final ProfileActivity a;
    public x09 b;
    public x09 c;
    public final PointF d;
    public boolean e;
    public boolean f;
    public float h;
    public long n;
    public boolean r;

    public a19(ProfileActivity profileActivity, x09 x09Var) {
        super(profileActivity.getParentActivity());
        this.d = new PointF();
        this.h = 1.0f;
        this.r = false;
        this.a = profileActivity;
        this.b = x09Var;
    }

    public final boolean a() {
        x09 x09Var = this.b;
        if (!x09Var.b || this.h < 1.0f) {
            return false;
        }
        if (x09Var.c.x() != null) {
            this.b.c.x().J(0, false, false);
            this.b.c.x().D(true);
        }
        this.r = true;
        this.h = 0.0f;
        invalidate();
        return true;
    }

    public final void b(x09 x09Var) {
        if (this.b != x09Var && x09Var != null) {
            ArrayList arrayList = x09Var.e;
            if (this.r) {
                this.c = x09Var;
                return;
            }
            if (this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((z09) this.b.e.get(i)).n0(null);
                }
                this.f = false;
            }
            x09 x09Var2 = this.b;
            ArrayList arrayList2 = x09Var2.j;
            arrayList2.remove(this);
            if (arrayList2.isEmpty() && x09Var2.i) {
                x09Var2.b(true);
                x09Var2.i = false;
            }
            this.b = x09Var;
            if (!this.f) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((z09) arrayList.get(i2)).n0(this);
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
                ((z09) this.b.e.get(i)).n0(null);
            }
            this.f = false;
        }
        x09 x09Var = this.b;
        ArrayList arrayList = x09Var.j;
        arrayList.remove(this);
        if (arrayList.isEmpty() && x09Var.i) {
            x09Var.b(true);
            x09Var.i = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b.b) {
            boolean z = true;
            if (!this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((z09) this.b.e.get(i)).n0(this);
                }
                this.f = true;
                if (!this.e) {
                    this.e = true;
                    post(new qy8(this, (byte) 4));
                }
            }
            if (!this.r) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            this.h = Utilities.i(this.h + (((float) Utilities.k(currentTimeMillis - this.n, 20L, 0L)) / 4200.0f), 1.0f, 0.0f);
            this.n = currentTimeMillis;
            ProfileActivity profileActivity = this.a;
            oy8 oy8Var = profileActivity.a;
            int i2 = profileActivity.Y2;
            PointF pointF = this.d;
            float f = 2.0f;
            if (i2 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= oy8Var.getChildCount()) {
                        break;
                    }
                    View childAt = oy8Var.getChildAt(i3);
                    if (i2 == RecyclerView.U(childAt) && (childAt instanceof dge)) {
                        vxa vxaVar = ((dge) childAt).a;
                        pointF.set(vxaVar.getX() + childAt.getX() + oy8Var.getX() + nm.M(12.0f), (vxaVar.getMeasuredHeight() / 2.0f) + vxaVar.getY() + childAt.getY() + oy8Var.getY());
                        break;
                    }
                    i3++;
                }
            }
            float f2 = rz3.f();
            this.b.c.g0((getWidth() - nm.M(f2)) / 2.0f, Math.max(0.0f, pointF.y - (nm.M(f2) * 0.5f)), nm.M(f2), nm.M(f2));
            canvas.save();
            canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, 0.0f);
            this.b.c.g(canvas);
            this.b.c.setAlpha(1.0f - ((this.h - 0.9f) / 0.1f));
            canvas.restore();
            int M = nm.M(110.0f);
            int size = this.b.d.size() - 1;
            while (size >= 0) {
                z09 z09Var = (z09) this.b.d.get(size);
                float f3 = size;
                float s2 = nm.s(this.h, f3, this.b.d.size(), 1.8f);
                float f4 = M;
                float f5 = 0.88f * f4;
                boolean z2 = z;
                float c = h50.c(f5, this.b.d.size() - 1, getWidth(), f);
                float f6 = pointF.x;
                float f7 = f;
                float f8 = pointF.y;
                float f9 = ((c - f6) * s2) + (f5 * f3) + f6;
                float interpolation = h63.h.getInterpolation(Utilities.i(s2 / 0.4f, 1.0f, 0.0f));
                float f10 = (f4 / f7) * interpolation;
                float f11 = f4 * interpolation;
                z09Var.g0(f9 - f10, (f8 - ((f8 + f4) * ((float) Math.pow(this.h, 2.0d)))) - f10, f11, f11);
                z09Var.g(canvas);
                size--;
                z = z2;
                f = f7;
            }
            if (this.h >= 1.0f) {
                this.r = false;
                b(this.c);
                this.c = null;
                return;
            }
            invalidate();
        }
    }
}
