package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
public final class s53 extends ViewGroup {
    public final q53 a;
    public EditText b;
    public final View[] c;
    public View d;
    public boolean e;
    public boolean f;
    public final p53 h;
    public boolean n;
    public final p53 r;
    public int s;
    public int w;

    public s53(Context context) {
        super(context);
        String str;
        int i;
        this.c = new View[12];
        int i2 = 0;
        this.h = new p53(this, (byte) 0);
        this.r = new p53(this, (byte) 1);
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
                this.c[i3] = new r53(context, valueOf, str);
                this.c[i3].setOnClickListener(new sc1(this, valueOf, (byte) 27));
                addView(this.c[i3]);
            }
        }
        q53 q53Var = new q53(this, context, new lh3(context, new j22(this, ViewConfiguration.get(context).getScaledTouchSlop(), (byte) 1)), (byte) 0);
        this.a = q53Var;
        q53Var.setImageResource(2131232108);
        bwe.s(q53Var, ave.A6, null, PorterDuff.Mode.SRC_ATOP);
        int M = pm.M(11.0f);
        q53Var.setPadding(M, M, M, M);
        q53Var.setOnClickListener(new u20((byte) 1));
        this.c[11] = q53Var;
        addView(q53Var);
        while (true) {
            View[] viewArr = this.c;
            if (i2 < viewArr.length) {
                View view = viewArr[i2];
                if (view != null) {
                    u8i.b(view, 0.02f, 1.2f);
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
        int i3 = ave.c6;
        int v0 = ave.v0(null, i3, false);
        int p = en2.p(ave.v0(null, i3, false), 30);
        float f4 = 12.0f;
        if (z2 && z) {
            f = 24.0f;
        } else {
            f = 12.0f;
        }
        int M = pm.M(f);
        if (z3 && z) {
            f2 = 24.0f;
        } else {
            f2 = 12.0f;
        }
        int M2 = pm.M(f2);
        if (z3 && z4) {
            f3 = 24.0f;
        } else {
            f3 = 12.0f;
        }
        int M3 = pm.M(f3);
        if (z2 && z4) {
            f4 = 24.0f;
        }
        rq9 h0 = ave.h0(M, M2, M3, pm.M(f4), v0, p, p);
        xve M4 = bwe.M(i3);
        xve g = bwe.g(i3, 30);
        view.setBackground(h0);
        bwe.j(view, h0, M4, g, null);
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int E = qp8.E(32.0f, getWidth(), 3);
        int E2 = qp8.E(42.0f, getHeight(), 4);
        int i5 = 0;
        while (true) {
            View[] viewArr = this.c;
            if (i5 < viewArr.length) {
                int M = pm.M(6.0f) + E;
                int M2 = pm.M(10.0f) + (M * (i5 % 3));
                int M3 = pm.M(6.0f) + E2;
                int M4 = pm.M(10.0f) + (M3 * (i5 / 3));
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
        int E = qp8.E(32.0f, getWidth(), 3);
        int E2 = qp8.E(42.0f, getHeight(), 4);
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
