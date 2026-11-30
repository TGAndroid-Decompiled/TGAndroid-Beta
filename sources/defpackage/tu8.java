package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ProfileActivity;
public final class tu8 extends View {
    public static final String[] s = {"🎉", "🎆", "🎈"};
    public final ProfileActivity a;
    public qu8 b;
    public qu8 c;
    public final PointF d;
    public boolean e;
    public boolean f;
    public float h;
    public long n;
    public boolean r;

    public tu8(ProfileActivity profileActivity, qu8 qu8Var) {
        super(profileActivity.getParentActivity());
        this.d = new PointF();
        this.h = 1.0f;
        this.r = false;
        this.a = profileActivity;
        this.b = qu8Var;
    }

    public final boolean a() {
        qu8 qu8Var = this.b;
        if (!qu8Var.b || this.h < 1.0f) {
            return false;
        }
        if (qu8Var.c.y() != null) {
            this.b.c.y().I(0, false, false);
            this.b.c.y().C(true);
        }
        this.r = true;
        this.h = 0.0f;
        invalidate();
        return true;
    }

    public final void b(qu8 qu8Var) {
        if (this.b != qu8Var && qu8Var != null) {
            ArrayList arrayList = qu8Var.e;
            if (this.r) {
                this.c = qu8Var;
                return;
            }
            if (this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((su8) this.b.e.get(i)).p0(null);
                }
                this.f = false;
            }
            qu8 qu8Var2 = this.b;
            ArrayList arrayList2 = qu8Var2.j;
            arrayList2.remove(this);
            if (arrayList2.isEmpty() && qu8Var2.i) {
                qu8Var2.b(true);
                qu8Var2.i = false;
            }
            this.b = qu8Var;
            if (!this.f) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((su8) arrayList.get(i2)).p0(this);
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
                ((su8) this.b.e.get(i)).p0(null);
            }
            this.f = false;
        }
        qu8 qu8Var = this.b;
        ArrayList arrayList = qu8Var.j;
        arrayList.remove(this);
        if (arrayList.isEmpty() && qu8Var.i) {
            qu8Var.b(true);
            qu8Var.i = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b.b) {
            boolean z = true;
            if (!this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((su8) this.b.e.get(i)).p0(this);
                }
                this.f = true;
                if (!this.e) {
                    this.e = true;
                    post(new om8(this, (byte) 12));
                }
            }
            if (!this.r) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            this.h = Utilities.i(this.h + (((float) Utilities.k(currentTimeMillis - this.n, 20L, 0L)) / 4200.0f), 1.0f, 0.0f);
            this.n = currentTimeMillis;
            ProfileActivity profileActivity = this.a;
            es8 es8Var = profileActivity.a;
            int i2 = profileActivity.V2;
            PointF pointF = this.d;
            float f = 2.0f;
            if (i2 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= es8Var.getChildCount()) {
                        break;
                    }
                    View childAt = es8Var.getChildAt(i3);
                    if (i2 == RecyclerView.S(childAt) && (childAt instanceof rnb)) {
                        fsa fsaVar = ((rnb) childAt).a;
                        pointF.set(fsaVar.getX() + childAt.getX() + es8Var.getX() + gl.M(12.0f), (fsaVar.getMeasuredHeight() / 2.0f) + fsaVar.getY() + childAt.getY() + es8Var.getY());
                        break;
                    }
                    i3++;
                }
            }
            float f2 = cw3.f();
            this.b.c.i0((getWidth() - gl.M(f2)) / 2.0f, Math.max(0.0f, pointF.y - (gl.M(f2) * 0.5f)), gl.M(f2), gl.M(f2));
            canvas.save();
            canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, 0.0f);
            qu8 qu8Var = null;
            this.b.c.h(canvas, null);
            this.b.c.setAlpha(1.0f - ((this.h - 0.9f) / 0.1f));
            canvas.restore();
            int M = gl.M(110.0f);
            int size = this.b.d.size() - 1;
            while (size >= 0) {
                su8 su8Var = (su8) this.b.d.get(size);
                float f3 = size;
                float s2 = gl.s(this.h, f3, this.b.d.size(), 1.8f);
                float f4 = M;
                boolean z2 = z;
                float f5 = f4 * 0.88f;
                float c = b00.c(f5, this.b.d.size() - 1, getWidth(), f);
                float f6 = pointF.x;
                float f7 = f;
                float f8 = pointF.y;
                float f9 = ((c - f6) * s2) + (f5 * f3) + f6;
                double d = this.h;
                PointF pointF2 = pointF;
                float interpolation = t43.h.getInterpolation(Utilities.i(s2 / 0.4f, 1.0f, 0.0f));
                float f10 = (f4 / f7) * interpolation;
                float f11 = f4 * interpolation;
                su8Var.i0(f9 - f10, (f8 - ((f8 + f4) * ((float) Math.pow(d, 2.0d)))) - f10, f11, f11);
                su8Var.h(canvas, null);
                size--;
                qu8Var = null;
                pointF = pointF2;
                z = z2;
                f = f7;
            }
            qu8 qu8Var2 = qu8Var;
            if (this.h >= 1.0f) {
                this.r = false;
                b(this.c);
                this.c = qu8Var2;
                return;
            }
            invalidate();
        }
    }
}
