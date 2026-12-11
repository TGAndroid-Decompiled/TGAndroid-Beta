package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ProfileActivity;
public final class n09 extends View {
    public static final String[] s = {"🎉", "🎆", "🎈"};
    public final ProfileActivity a;
    public k09 b;
    public k09 c;
    public final PointF d;
    public boolean e;
    public boolean f;
    public float h;
    public long n;
    public boolean r;

    public n09(ProfileActivity profileActivity, k09 k09Var) {
        super(profileActivity.getParentActivity());
        this.d = new PointF();
        this.h = 1.0f;
        this.r = false;
        this.a = profileActivity;
        this.b = k09Var;
    }

    public final boolean a() {
        k09 k09Var = this.b;
        if (!k09Var.b || this.h < 1.0f) {
            return false;
        }
        if (k09Var.c.y() != null) {
            this.b.c.y().J(0, false, false);
            this.b.c.y().D(true);
        }
        this.r = true;
        this.h = 0.0f;
        invalidate();
        return true;
    }

    public final void b(k09 k09Var) {
        if (this.b != k09Var && k09Var != null) {
            ArrayList arrayList = k09Var.e;
            if (this.r) {
                this.c = k09Var;
                return;
            }
            if (this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((m09) this.b.e.get(i)).p0(null);
                }
                this.f = false;
            }
            k09 k09Var2 = this.b;
            ArrayList arrayList2 = k09Var2.j;
            arrayList2.remove(this);
            if (arrayList2.isEmpty() && k09Var2.i) {
                k09Var2.b(true);
                k09Var2.i = false;
            }
            this.b = k09Var;
            if (!this.f) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((m09) arrayList.get(i2)).p0(this);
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
                ((m09) this.b.e.get(i)).p0(null);
            }
            this.f = false;
        }
        k09 k09Var = this.b;
        ArrayList arrayList = k09Var.j;
        arrayList.remove(this);
        if (arrayList.isEmpty() && k09Var.i) {
            k09Var.b(true);
            k09Var.i = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b.b) {
            boolean z = true;
            if (!this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((m09) this.b.e.get(i)).p0(this);
                }
                this.f = true;
                if (!this.e) {
                    this.e = true;
                    post(new ok8(this, (byte) 23));
                }
            }
            if (!this.r) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            this.h = Utilities.i(this.h + (((float) Utilities.k(currentTimeMillis - this.n, 20L, 0L)) / 4200.0f), 1.0f, 0.0f);
            this.n = currentTimeMillis;
            ProfileActivity profileActivity = this.a;
            ux8 ux8Var = profileActivity.a;
            int i2 = profileActivity.V2;
            PointF pointF = this.d;
            float f = 2.0f;
            if (i2 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= ux8Var.getChildCount()) {
                        break;
                    }
                    View childAt = ux8Var.getChildAt(i3);
                    if (i2 == RecyclerView.S(childAt) && (childAt instanceof ltb)) {
                        xxa xxaVar = ((ltb) childAt).a;
                        pointF.set(xxaVar.getX() + childAt.getX() + ux8Var.getX() + am.M(12.0f), (xxaVar.getMeasuredHeight() / 2.0f) + xxaVar.getY() + childAt.getY() + ux8Var.getY());
                        break;
                    }
                    i3++;
                }
            }
            float f2 = ey3.f();
            this.b.c.i0((getWidth() - am.M(f2)) / 2.0f, Math.max(0.0f, pointF.y - (am.M(f2) * 0.5f)), am.M(f2), am.M(f2));
            canvas.save();
            canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, 0.0f);
            k09 k09Var = null;
            this.b.c.h(canvas, null);
            this.b.c.setAlpha(1.0f - ((this.h - 0.9f) / 0.1f));
            canvas.restore();
            int M = am.M(110.0f);
            int size = this.b.d.size() - 1;
            while (size >= 0) {
                m09 m09Var = (m09) this.b.d.get(size);
                float f3 = size;
                float s2 = am.s(this.h, f3, this.b.d.size(), 1.8f);
                float f4 = M;
                boolean z2 = z;
                float f5 = f4 * 0.88f;
                float c = j10.c(f5, this.b.d.size() - 1, getWidth(), f);
                float f6 = pointF.x;
                float f7 = f;
                float f8 = pointF.y;
                float f9 = ((c - f6) * s2) + (f5 * f3) + f6;
                double d = this.h;
                PointF pointF2 = pointF;
                float interpolation = r63.h.getInterpolation(Utilities.i(s2 / 0.4f, 1.0f, 0.0f));
                float f10 = (f4 / f7) * interpolation;
                float f11 = f4 * interpolation;
                m09Var.i0(f9 - f10, (f8 - ((f8 + f4) * ((float) Math.pow(d, 2.0d)))) - f10, f11, f11);
                m09Var.h(canvas, null);
                size--;
                k09Var = null;
                pointF = pointF2;
                z = z2;
                f = f7;
            }
            k09 k09Var2 = k09Var;
            if (this.h >= 1.0f) {
                this.r = false;
                b(this.c);
                this.c = k09Var2;
                return;
            }
            invalidate();
        }
    }
}
