package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
public abstract class kx5 {
    public static final ng3 c = new ng3((byte) 1);
    public static final ng3 d = new ng3((byte) 2);
    public final byte a;
    public int b;

    public kx5() {
        this.a = (byte) 0;
        this.b = -1;
    }

    public static int c(int i, int i2) {
        int i3 = i & 789516;
        if (i3 == 0) {
            return i;
        }
        int i4 = i & (~i3);
        if (i2 != 0) {
            int i5 = i3 << 1;
            i4 |= (-789517) & i5;
            i3 = i5 & 789516;
        }
        return i4 | (i3 << 2);
    }

    public static String e(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public static int m(int i, int i2) {
        return i2 | i | (i2 << 8) | (i << 16);
    }

    public static void t(StringBuilder sb) {
        sb.delete(0, sb.length());
    }

    public void a(RecyclerView recyclerView, vc9 vc9Var) {
        View view = vc9Var.a;
        Object tag = view.getTag();
        if (tag instanceof Float) {
            float floatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = imc.a;
            amc.h(view, floatValue);
        }
        view.setTag(null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    public int b(int i, int i2) {
        int i3 = i & 3158064;
        if (i3 == 0) {
            return i;
        }
        int i4 = i & (~i3);
        if (i2 != 0) {
            int i5 = i3 >> 1;
            i4 |= (-3158065) & i5;
            i3 = i5 & 3158064;
        }
        return i4 | (i3 >> 2);
    }

    public long d(RecyclerView recyclerView, int i, float f, float f2) {
        dc9 itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator == null) {
            if (i == 8) {
                return 200L;
            }
            return 250L;
        } else if (i == 8) {
            return itemAnimator.j();
        } else {
            return itemAnimator.d;
        }
    }

    public int f(RecyclerView recyclerView, vc9 vc9Var) {
        if (vc9Var.f != 3) {
            return m(0, 0);
        }
        return m(3, 0);
    }

    public float h() {
        return 0.5f;
    }

    public final int j(int i, int i2, long j) {
        int i3 = this.b;
        if (i3 == -1) {
            i3 = gl.M(20.0f);
            this.b = i3;
        }
        float f = 1.0f;
        int interpolation = (int) (d.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)) * ((int) Math.signum(i2)) * i3);
        if (j <= 500) {
            f = ((float) j) / 500.0f;
        }
        int interpolation2 = (int) (c.getInterpolation(f) * interpolation);
        if (interpolation2 == 0) {
            if (i2 <= 0) {
                return -1;
            }
            return 1;
        }
        return interpolation2;
    }

    public boolean k() {
        return true;
    }

    public boolean l() {
        return !(this instanceof zv3);
    }

    public void n(Canvas canvas, RecyclerView recyclerView, vc9 vc9Var, float f, float f2, int i, boolean z) {
        View view = vc9Var.a;
        if (z && view.getTag() == null) {
            WeakHashMap weakHashMap = imc.a;
            Float valueOf = Float.valueOf(amc.e(view));
            int childCount = recyclerView.getChildCount();
            float f3 = 0.0f;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                if (childAt != view) {
                    WeakHashMap weakHashMap2 = imc.a;
                    float e = amc.e(childAt);
                    if (e > f3) {
                        f3 = e;
                    }
                }
            }
            amc.h(view, f3 + 1.0f);
            view.setTag(valueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    public abstract boolean o(RecyclerView recyclerView, vc9 vc9Var, vc9 vc9Var2);

    public void p(RecyclerView recyclerView, vc9 vc9Var, vc9 vc9Var2, int i, int i2, int i3) {
        View view = vc9Var2.a;
        gc9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof a86) {
            ((a86) layoutManager).a1(vc9Var.a, view, i2, i3);
            return;
        }
        if (layoutManager.d()) {
            if (gc9.w(view) <= recyclerView.getPaddingLeft()) {
                recyclerView.z0(i);
            }
            if (gc9.x(view) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                recyclerView.z0(i);
            }
        }
        if (layoutManager.e()) {
            if (gc9.y(view) <= recyclerView.getPaddingTop()) {
                recyclerView.z0(i);
            }
            if (gc9.v(view) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                recyclerView.z0(i);
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return e(this.b);
            default:
                return super.toString();
        }
    }

    public kx5(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    public kx5 s() {
        return this;
    }

    public float g(float f) {
        return f;
    }

    public float i(float f) {
        return f;
    }

    public void r(vc9 vc9Var) {
    }

    public void q(vc9 vc9Var, int i) {
    }
}
