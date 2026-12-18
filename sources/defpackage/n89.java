package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ProfileActivity;
public final class n89 extends View {
    public static final String[] s = {"🎉", "🎆", "🎈"};
    public final ProfileActivity a;
    public k89 b;
    public k89 c;
    public final PointF d;
    public boolean e;
    public boolean f;
    public float h;
    public long n;
    public boolean r;

    public n89(ProfileActivity profileActivity, k89 k89Var) {
        super(profileActivity.getParentActivity());
        this.d = new PointF();
        this.h = 1.0f;
        this.r = false;
        this.a = profileActivity;
        this.b = k89Var;
    }

    public final boolean a() {
        k89 k89Var = this.b;
        if (!k89Var.b || this.h < 1.0f) {
            return false;
        }
        if (k89Var.c.x() != null) {
            this.b.c.x().J(0, false, false);
            this.b.c.x().D(true);
        }
        this.r = true;
        this.h = 0.0f;
        invalidate();
        return true;
    }

    public final void b(k89 k89Var) {
        if (this.b != k89Var && k89Var != null) {
            ArrayList arrayList = k89Var.e;
            if (this.r) {
                this.c = k89Var;
                return;
            }
            if (this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((m89) this.b.e.get(i)).o0(null);
                }
                this.f = false;
            }
            k89 k89Var2 = this.b;
            ArrayList arrayList2 = k89Var2.j;
            arrayList2.remove(this);
            if (arrayList2.isEmpty() && k89Var2.i) {
                k89Var2.b(true);
                k89Var2.i = false;
            }
            this.b = k89Var;
            if (!this.f) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((m89) arrayList.get(i2)).o0(this);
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
                ((m89) this.b.e.get(i)).o0(null);
            }
            this.f = false;
        }
        k89 k89Var = this.b;
        ArrayList arrayList = k89Var.j;
        arrayList.remove(this);
        if (arrayList.isEmpty() && k89Var.i) {
            k89Var.b(true);
            k89Var.i = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b.b) {
            boolean z = true;
            if (!this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((m89) this.b.e.get(i)).o0(this);
                }
                this.f = true;
                if (!this.e) {
                    this.e = true;
                    post(new pr8(this, (byte) 26));
                }
            }
            if (!this.r) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            this.h = Utilities.i(this.h + (((float) Utilities.k(currentTimeMillis - this.n, 20L, 0L)) / 4200.0f), 1.0f, 0.0f);
            this.n = currentTimeMillis;
            ProfileActivity profileActivity = this.a;
            u59 u59Var = profileActivity.a;
            int i2 = profileActivity.Y2;
            PointF pointF = this.d;
            float f = 2.0f;
            if (i2 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= u59Var.getChildCount()) {
                        break;
                    }
                    View childAt = u59Var.getChildAt(i3);
                    if (i2 == RecyclerView.U(childAt) && (childAt instanceof l3c)) {
                        h7b h7bVar = ((l3c) childAt).a;
                        pointF.set(h7bVar.getX() + childAt.getX() + u59Var.getX() + cm.M(12.0f), (h7bVar.getMeasuredHeight() / 2.0f) + h7bVar.getY() + childAt.getY() + u59Var.getY());
                        break;
                    }
                    i3++;
                }
            }
            float f2 = q14.f();
            this.b.c.h0((getWidth() - cm.M(f2)) / 2.0f, Math.max(0.0f, pointF.y - (cm.M(f2) * 0.5f)), cm.M(f2), cm.M(f2));
            canvas.save();
            canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, 0.0f);
            this.b.c.g(canvas);
            this.b.c.setAlpha(1.0f - ((this.h - 0.9f) / 0.1f));
            canvas.restore();
            int M = cm.M(110.0f);
            int size = this.b.d.size() - 1;
            while (size >= 0) {
                m89 m89Var = (m89) this.b.d.get(size);
                float f3 = size;
                float s2 = cm.s(this.h, f3, this.b.d.size(), 1.8f);
                float f4 = M;
                float f5 = 0.88f * f4;
                boolean z2 = z;
                float c = y40.c(f5, this.b.d.size() - 1, getWidth(), f);
                float f6 = pointF.x;
                float f7 = f;
                float f8 = pointF.y;
                float f9 = ((c - f6) * s2) + (f5 * f3) + f6;
                float interpolation = i83.h.getInterpolation(Utilities.i(s2 / 0.4f, 1.0f, 0.0f));
                float f10 = (f4 / f7) * interpolation;
                float f11 = f4 * interpolation;
                m89Var.h0(f9 - f10, (f8 - ((f8 + f4) * ((float) Math.pow(this.h, 2.0d)))) - f10, f11, f11);
                m89Var.g(canvas);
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
