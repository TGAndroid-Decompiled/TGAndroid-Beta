package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
public final class t73 extends ViewGroup {
    public final r73 a;
    public EditText b;
    public final View[] c;
    public View d;
    public boolean e;
    public boolean f;
    public final q73 h;
    public boolean n;
    public final q73 r;
    public int s;
    public int w;

    public t73(Context context) {
        super(context);
        String str;
        int i;
        this.c = new View[12];
        int i2 = 0;
        this.h = new q73(this, (byte) 0);
        this.r = new q73(this, (byte) 1);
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
                this.c[i3] = new s73(context, valueOf, str);
                this.c[i3].setOnClickListener(new cd1(this, valueOf, (byte) 28));
                addView(this.c[i3]);
            }
        }
        r73 r73Var = new r73(this, context, new wr3(context, new x32(this, ViewConfiguration.get(context).getScaledTouchSlop(), (byte) 1)));
        this.a = r73Var;
        r73Var.setImageResource(2131232103);
        lxb.s(r73Var, nwb.G6, null, PorterDuff.Mode.SRC_ATOP);
        int M = bm.M(11.0f);
        r73Var.setPadding(M, M, M, M);
        r73Var.setOnClickListener(new g20((byte) 1));
        this.c[11] = r73Var;
        addView(r73Var);
        while (true) {
            View[] viewArr = this.c;
            if (i2 < viewArr.length) {
                View view = viewArr[i2];
                if (view != null) {
                    w7f.b(view, 0.02f, 1.2f);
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
        int i3 = nwb.i6;
        int x0 = nwb.x0(null, i3, false);
        int o = vo2.o(nwb.x0(null, i3, false), 30);
        float f4 = 12.0f;
        if (z2 && z) {
            f = 24.0f;
        } else {
            f = 12.0f;
        }
        int M = bm.M(f);
        if (z3 && z) {
            f2 = 24.0f;
        } else {
            f2 = 12.0f;
        }
        int M2 = bm.M(f2);
        if (z3 && z4) {
            f3 = 24.0f;
        } else {
            f3 = 12.0f;
        }
        int M3 = bm.M(f3);
        if (z2 && z4) {
            f4 = 24.0f;
        }
        pg0 i0 = nwb.i0(M, M2, M3, bm.M(f4), x0, o, o);
        hxb M4 = lxb.M(i3);
        hxb g = lxb.g(i3, 30);
        view.setBackground(i0);
        lxb.j(view, i0, M4, g, null);
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int E = js8.E(32.0f, getWidth(), 3);
        int E2 = js8.E(42.0f, getHeight(), 4);
        int i5 = 0;
        while (true) {
            View[] viewArr = this.c;
            if (i5 < viewArr.length) {
                int M = bm.M(6.0f) + E;
                int M2 = bm.M(10.0f) + (M * (i5 % 3));
                int M3 = bm.M(6.0f) + E2;
                int M4 = bm.M(10.0f) + (M3 * (i5 / 3));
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
        int E = js8.E(32.0f, getWidth(), 3);
        int E2 = js8.E(42.0f, getHeight(), 4);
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
