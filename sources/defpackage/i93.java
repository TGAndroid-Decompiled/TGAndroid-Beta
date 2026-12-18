package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
public final class i93 extends ViewGroup {
    public final g93 a;
    public EditText b;
    public final View[] c;
    public View d;
    public boolean e;
    public boolean f;
    public final f93 h;
    public boolean n;
    public final f93 r;
    public int s;
    public int w;

    public i93(Context context) {
        super(context);
        String str;
        int i;
        this.c = new View[12];
        int i2 = 0;
        this.h = new f93(this, (byte) 0);
        this.r = new f93(this, (byte) 1);
        for (int i3 = 0; i3 < 11; i3++) {
            if (i3 != 9) {
                switch (i3) {
                    case 1:
                        str = "ABC";
                        break;
                    case 2:
                        str = "DEF";
                        break;
                    case 3:
                        str = "GHI";
                        break;
                    case 4:
                        str = "JKL";
                        break;
                    case 5:
                        str = "MNO";
                        break;
                    case 6:
                        str = "PQRS";
                        break;
                    case 7:
                        str = "TUV";
                        break;
                    case 8:
                        str = "WXYZ";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "+";
                        break;
                }
                if (i3 != 10) {
                    i = i3 + 1;
                } else {
                    i = 0;
                }
                String valueOf = String.valueOf(i);
                this.c[i3] = new h93(context, valueOf, str);
                this.c[i3].setOnClickListener(new wd1(this, valueOf, (byte) 28));
                addView(this.c[i3]);
            }
        }
        g93 g93Var = new g93(this, context, new hn4(context, new u42(this, ViewConfiguration.get(context).getScaledTouchSlop(), (byte) 1)), (byte) 0);
        this.a = g93Var;
        g93Var.setImageResource(2131232107);
        m7c.s(g93Var, j6c.A6, null, PorterDuff.Mode.SRC_ATOP);
        int M = cm.M(11.0f);
        g93Var.setPadding(M, M, M, M);
        g93Var.setOnClickListener(new p20((byte) 1));
        this.c[11] = g93Var;
        addView(g93Var);
        while (true) {
            View[] viewArr = this.c;
            if (i2 < viewArr.length) {
                View view = viewArr[i2];
                if (view != null) {
                    nkf.b(view, 0.02f, 1.2f);
                    a(i2, view);
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public static void a(int i, View view) {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        float f2;
        float f3;
        boolean z4 = true;
        if (i < 3) {
            z = true;
        } else {
            z = false;
        }
        int i2 = i % 3;
        if (i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i2 == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i <= 8) {
            z4 = false;
        }
        int i3 = j6c.c6;
        int v0 = j6c.v0(null, i3, false);
        int o = lq2.o(j6c.v0(null, i3, false), 30);
        float f4 = 12.0f;
        if (z2 && z) {
            f = 24.0f;
        } else {
            f = 12.0f;
        }
        int M = cm.M(f);
        if (z3 && z) {
            f2 = 24.0f;
        } else {
            f2 = 12.0f;
        }
        int M2 = cm.M(f2);
        if (z3 && z4) {
            f3 = 24.0f;
        } else {
            f3 = 12.0f;
        }
        int M3 = cm.M(f3);
        if (z2 && z4) {
            f4 = 24.0f;
        }
        w2a g0 = j6c.g0(M, M2, M3, cm.M(f4), v0, o, o);
        i7c M4 = m7c.M(i3);
        i7c g = m7c.g(i3, 30);
        view.setBackground(g0);
        m7c.j(view, g0, M4, g, null);
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int E = wz8.E(32.0f, getWidth(), 3);
        int E2 = wz8.E(42.0f, getHeight(), 4);
        int i5 = 0;
        while (true) {
            View[] viewArr = this.c;
            if (i5 < viewArr.length) {
                int M = cm.M(6.0f) + E;
                int M2 = cm.M(10.0f) + (M * (i5 % 3));
                int M3 = cm.M(6.0f) + E2;
                int M4 = cm.M(10.0f) + (M3 * (i5 / 3));
                View view = viewArr[i5];
                if (view != null) {
                    view.layout(M2, M4, M2 + E, M4 + E2);
                }
                i5++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View[] viewArr;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int E = wz8.E(32.0f, getWidth(), 3);
        int E2 = wz8.E(42.0f, getHeight(), 4);
        for (View view : this.c) {
            if (view != null) {
                view.measure(View.MeasureSpec.makeMeasureSpec(E, 1073741824), View.MeasureSpec.makeMeasureSpec(E2, 1073741824));
            }
        }
    }

    public void setDispatchBackWhenEmpty(boolean z) {
        this.e = z;
    }

    public void setEditText(EditText editText) {
        this.b = editText;
        this.e = false;
    }

    public void setViewToFindFocus(View view) {
        this.d = view;
    }
}
