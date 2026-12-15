package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ProfileActivity;
public final class t19 extends View {
    public static final String[] s = {"🎉", "🎆", "🎈"};
    public final ProfileActivity a;
    public q19 b;
    public q19 c;
    public final PointF d;
    public boolean e;
    public boolean f;
    public float h;
    public long n;
    public boolean r;

    public t19(ProfileActivity profileActivity, q19 q19Var) {
        super(profileActivity.getParentActivity());
        this.d = new PointF();
        this.h = 1.0f;
        this.r = false;
        this.a = profileActivity;
        this.b = q19Var;
    }

    public final boolean a() {
        q19 q19Var = this.b;
        if (!q19Var.b || this.h < 1.0f) {
            return false;
        }
        if (q19Var.c.y() != null) {
            this.b.c.y().J(0, false, false);
            this.b.c.y().D(true);
        }
        this.r = true;
        this.h = 0.0f;
        invalidate();
        return true;
    }

    public final void b(q19 q19Var) {
        if (this.b != q19Var && q19Var != null) {
            ArrayList arrayList = q19Var.e;
            if (this.r) {
                this.c = q19Var;
                return;
            }
            if (this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((s19) this.b.e.get(i)).p0(null);
                }
                this.f = false;
            }
            q19 q19Var2 = this.b;
            ArrayList arrayList2 = q19Var2.j;
            arrayList2.remove(this);
            if (arrayList2.isEmpty() && q19Var2.i) {
                q19Var2.b(true);
                q19Var2.i = false;
            }
            this.b = q19Var;
            if (!this.f) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((s19) arrayList.get(i2)).p0(this);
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
                ((s19) this.b.e.get(i)).p0(null);
            }
            this.f = false;
        }
        q19 q19Var = this.b;
        ArrayList arrayList = q19Var.j;
        arrayList.remove(this);
        if (arrayList.isEmpty() && q19Var.i) {
            q19Var.b(true);
            q19Var.i = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b.b) {
            boolean z = true;
            if (!this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((s19) this.b.e.get(i)).p0(this);
                }
                this.f = true;
                if (!this.e) {
                    this.e = true;
                    post(new hl8(this, (byte) 25));
                }
            }
            if (!this.r) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            this.h = Utilities.i(this.h + (((float) Utilities.k(currentTimeMillis - this.n, 20L, 0L)) / 4200.0f), 1.0f, 0.0f);
            this.n = currentTimeMillis;
            ProfileActivity profileActivity = this.a;
            zy8 zy8Var = profileActivity.a;
            int i2 = profileActivity.V2;
            PointF pointF = this.d;
            float f = 2.0f;
            if (i2 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= zy8Var.getChildCount()) {
                        break;
                    }
                    View childAt = zy8Var.getChildAt(i3);
                    if (i2 == RecyclerView.T(childAt) && (childAt instanceof ivb)) {
                        lza lzaVar = ((ivb) childAt).a;
                        pointF.set(lzaVar.getX() + childAt.getX() + zy8Var.getX() + bm.M(12.0f), (lzaVar.getMeasuredHeight() / 2.0f) + lzaVar.getY() + childAt.getY() + zy8Var.getY());
                        break;
                    }
                    i3++;
                }
            }
            float f2 = vy3.f();
            this.b.c.i0((getWidth() - bm.M(f2)) / 2.0f, Math.max(0.0f, pointF.y - (bm.M(f2) * 0.5f)), bm.M(f2), bm.M(f2));
            canvas.save();
            canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, 0.0f);
            q19 q19Var = null;
            this.b.c.h(canvas, null);
            this.b.c.setAlpha(1.0f - ((this.h - 0.9f) / 0.1f));
            canvas.restore();
            int M = bm.M(110.0f);
            int size = this.b.d.size() - 1;
            while (size >= 0) {
                s19 s19Var = (s19) this.b.d.get(size);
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
                s19Var.i0(f9 - f10, (f8 - ((f8 + f4) * ((float) Math.pow(d, 2.0d)))) - f10, f11, f11);
                s19Var.h(canvas, null);
                size--;
                q19Var = null;
                pointF = pointF2;
                z = z2;
                f = f7;
            }
            q19 q19Var2 = q19Var;
            if (this.h >= 1.0f) {
                this.r = false;
                b(this.c);
                this.c = q19Var2;
                return;
            }
            invalidate();
        }
    }
}
