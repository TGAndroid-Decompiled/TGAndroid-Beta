package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ProfileActivity;
public final class r29 extends View {
    public static final String[] s = {"🎉", "🎆", "🎈"};
    public final ProfileActivity a;
    public o29 b;
    public o29 c;
    public final PointF d;
    public boolean e;
    public boolean f;
    public float h;
    public long n;
    public boolean r;

    public r29(ProfileActivity profileActivity, o29 o29Var) {
        super(profileActivity.getParentActivity());
        this.d = new PointF();
        this.h = 1.0f;
        this.r = false;
        this.a = profileActivity;
        this.b = o29Var;
    }

    public final boolean a() {
        o29 o29Var = this.b;
        if (!o29Var.b || this.h < 1.0f) {
            return false;
        }
        if (o29Var.c.x() != null) {
            this.b.c.x().J(0, false, false);
            this.b.c.x().D(true);
        }
        this.r = true;
        this.h = 0.0f;
        invalidate();
        return true;
    }

    public final void b(o29 o29Var) {
        if (this.b != o29Var && o29Var != null) {
            ArrayList arrayList = o29Var.e;
            if (this.r) {
                this.c = o29Var;
                return;
            }
            if (this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((q29) this.b.e.get(i)).n0(null);
                }
                this.f = false;
            }
            o29 o29Var2 = this.b;
            ArrayList arrayList2 = o29Var2.j;
            arrayList2.remove(this);
            if (arrayList2.isEmpty() && o29Var2.i) {
                o29Var2.b(true);
                o29Var2.i = false;
            }
            this.b = o29Var;
            if (!this.f) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((q29) arrayList.get(i2)).n0(this);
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
                ((q29) this.b.e.get(i)).n0(null);
            }
            this.f = false;
        }
        o29 o29Var = this.b;
        ArrayList arrayList = o29Var.j;
        arrayList.remove(this);
        if (arrayList.isEmpty() && o29Var.i) {
            o29Var.b(true);
            o29Var.i = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b.b) {
            boolean z = true;
            if (!this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((q29) this.b.e.get(i)).n0(this);
                }
                this.f = true;
                if (!this.e) {
                    this.e = true;
                    post(new gz8(this, (byte) 6));
                }
            }
            if (!this.r) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            this.h = Utilities.i(this.h + (((float) Utilities.k(currentTimeMillis - this.n, 20L, 0L)) / 4200.0f), 1.0f, 0.0f);
            this.n = currentTimeMillis;
            ProfileActivity profileActivity = this.a;
            g09 g09Var = profileActivity.a;
            int i2 = profileActivity.Y2;
            PointF pointF = this.d;
            float f = 2.0f;
            if (i2 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= g09Var.getChildCount()) {
                        break;
                    }
                    View childAt = g09Var.getChildAt(i3);
                    if (i2 == RecyclerView.U(childAt) && (childAt instanceof zie)) {
                        qza qzaVar = ((zie) childAt).a;
                        pointF.set(qzaVar.getX() + childAt.getX() + g09Var.getX() + nm.M(12.0f), (qzaVar.getMeasuredHeight() / 2.0f) + qzaVar.getY() + childAt.getY() + g09Var.getY());
                        break;
                    }
                    i3++;
                }
            }
            float f2 = sz3.f();
            this.b.c.g0((getWidth() - nm.M(f2)) / 2.0f, Math.max(0.0f, pointF.y - (nm.M(f2) * 0.5f)), nm.M(f2), nm.M(f2));
            canvas.save();
            canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, 0.0f);
            this.b.c.g(canvas);
            this.b.c.setAlpha(1.0f - ((this.h - 0.9f) / 0.1f));
            canvas.restore();
            int M = nm.M(110.0f);
            int size = this.b.d.size() - 1;
            while (size >= 0) {
                q29 q29Var = (q29) this.b.d.get(size);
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
                float interpolation = i63.h.getInterpolation(Utilities.i(s2 / 0.4f, 1.0f, 0.0f));
                float f10 = (f4 / f7) * interpolation;
                float f11 = f4 * interpolation;
                q29Var.g0(f9 - f10, (f8 - ((f8 + f4) * ((float) Math.pow(this.h, 2.0d)))) - f10, f11, f11);
                q29Var.g(canvas);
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
