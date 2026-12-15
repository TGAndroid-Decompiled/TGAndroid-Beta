package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ProfileActivity;
public final class v19 extends View {
    public static final String[] s = {"🎉", "🎆", "🎈"};
    public final ProfileActivity a;
    public s19 b;
    public s19 c;
    public final PointF d;
    public boolean e;
    public boolean f;
    public float h;
    public long n;
    public boolean r;

    public v19(ProfileActivity profileActivity, s19 s19Var) {
        super(profileActivity.getParentActivity());
        this.d = new PointF();
        this.h = 1.0f;
        this.r = false;
        this.a = profileActivity;
        this.b = s19Var;
    }

    public final boolean a() {
        s19 s19Var = this.b;
        if (!s19Var.b || this.h < 1.0f) {
            return false;
        }
        if (s19Var.c.y() != null) {
            this.b.c.y().J(0, false, false);
            this.b.c.y().D(true);
        }
        this.r = true;
        this.h = 0.0f;
        invalidate();
        return true;
    }

    public final void b(s19 s19Var) {
        if (this.b != s19Var && s19Var != null) {
            ArrayList arrayList = s19Var.e;
            if (this.r) {
                this.c = s19Var;
                return;
            }
            if (this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((u19) this.b.e.get(i)).p0(null);
                }
                this.f = false;
            }
            s19 s19Var2 = this.b;
            ArrayList arrayList2 = s19Var2.j;
            arrayList2.remove(this);
            if (arrayList2.isEmpty() && s19Var2.i) {
                s19Var2.b(true);
                s19Var2.i = false;
            }
            this.b = s19Var;
            if (!this.f) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((u19) arrayList.get(i2)).p0(this);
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
                ((u19) this.b.e.get(i)).p0(null);
            }
            this.f = false;
        }
        s19 s19Var = this.b;
        ArrayList arrayList = s19Var.j;
        arrayList.remove(this);
        if (arrayList.isEmpty() && s19Var.i) {
            s19Var.b(true);
            s19Var.i = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b.b) {
            boolean z = true;
            if (!this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((u19) this.b.e.get(i)).p0(this);
                }
                this.f = true;
                if (!this.e) {
                    this.e = true;
                    post(new il8(this, (byte) 26));
                }
            }
            if (!this.r) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            this.h = Utilities.i(this.h + (((float) Utilities.k(currentTimeMillis - this.n, 20L, 0L)) / 4200.0f), 1.0f, 0.0f);
            this.n = currentTimeMillis;
            ProfileActivity profileActivity = this.a;
            bz8 bz8Var = profileActivity.a;
            int i2 = profileActivity.V2;
            PointF pointF = this.d;
            float f = 2.0f;
            if (i2 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= bz8Var.getChildCount()) {
                        break;
                    }
                    View childAt = bz8Var.getChildAt(i3);
                    if (i2 == RecyclerView.T(childAt) && (childAt instanceof kvb)) {
                        nza nzaVar = ((kvb) childAt).a;
                        pointF.set(nzaVar.getX() + childAt.getX() + bz8Var.getX() + bm.M(12.0f), (nzaVar.getMeasuredHeight() / 2.0f) + nzaVar.getY() + childAt.getY() + bz8Var.getY());
                        break;
                    }
                    i3++;
                }
            }
            float f2 = vy3.f();
            this.b.c.i0((getWidth() - bm.M(f2)) / 2.0f, Math.max(0.0f, pointF.y - (bm.M(f2) * 0.5f)), bm.M(f2), bm.M(f2));
            canvas.save();
            canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, 0.0f);
            s19 s19Var = null;
            this.b.c.h(canvas, null);
            this.b.c.setAlpha(1.0f - ((this.h - 0.9f) / 0.1f));
            canvas.restore();
            int M = bm.M(110.0f);
            int size = this.b.d.size() - 1;
            while (size >= 0) {
                u19 u19Var = (u19) this.b.d.get(size);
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
                u19Var.i0(f9 - f10, (f8 - ((f8 + f4) * ((float) Math.pow(d, 2.0d)))) - f10, f11, f11);
                u19Var.h(canvas, null);
                size--;
                s19Var = null;
                pointF = pointF2;
                z = z2;
                f = f7;
            }
            s19 s19Var2 = s19Var;
            if (this.h >= 1.0f) {
                this.r = false;
                b(this.c);
                this.c = s19Var2;
                return;
            }
            invalidate();
        }
    }
}
