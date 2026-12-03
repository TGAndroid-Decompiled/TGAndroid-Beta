package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
public final class k73 extends ViewGroup {
    public final i73 a;
    public EditText b;
    public final View[] c;
    public View d;
    public boolean e;
    public boolean f;
    public final h73 h;
    public boolean n;
    public final h73 r;
    public int s;
    public int w;

    public k73(Context context) {
        super(context);
        String str;
        int i;
        this.c = new View[12];
        int i2 = 0;
        this.h = new h73(this, (byte) 0);
        this.r = new h73(this, (byte) 1);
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
                this.c[i3] = new j73(context, valueOf, str);
                this.c[i3].setOnClickListener(new sc1(this, valueOf, (byte) 28));
                addView(this.c[i3]);
            }
        }
        i73 i73Var = new i73(this, context, new oz3(context, new p32(this, ViewConfiguration.get(context).getScaledTouchSlop(), (byte) 1)));
        this.a = i73Var;
        i73Var.setImageResource(2131232101);
        uub.s(i73Var, wtb.G6, null, PorterDuff.Mode.SRC_ATOP);
        int M = pl.M(11.0f);
        i73Var.setPadding(M, M, M, M);
        i73Var.setOnClickListener(new w10((byte) 1));
        this.c[11] = i73Var;
        addView(i73Var);
        while (true) {
            View[] viewArr = this.c;
            if (i2 < viewArr.length) {
                View view = viewArr[i2];
                if (view != null) {
                    d5f.b(view, 0.02f, 1.2f);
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
        int i3 = wtb.i6;
        int w0 = wtb.w0(null, i3, false);
        int o = mo2.o(wtb.w0(null, i3, false), 30);
        float f4 = 12.0f;
        if (z2 && z) {
            f = 24.0f;
        } else {
            f = 12.0f;
        }
        int M = pl.M(f);
        if (z3 && z) {
            f2 = 24.0f;
        } else {
            f2 = 12.0f;
        }
        int M2 = pl.M(f2);
        if (z3 && z4) {
            f3 = 24.0f;
        } else {
            f3 = 12.0f;
        }
        int M3 = pl.M(f3);
        if (z2 && z4) {
            f4 = 24.0f;
        }
        fg0 i0 = wtb.i0(M, M2, M3, pl.M(f4), w0, o, o);
        qub M4 = uub.M(i3);
        qub g = uub.g(i3, 30);
        view.setBackground(i0);
        uub.j(view, i0, M4, g, null);
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int D = op8.D(32.0f, getWidth(), 3);
        int D2 = op8.D(42.0f, getHeight(), 4);
        int i5 = 0;
        while (true) {
            View[] viewArr = this.c;
            if (i5 < viewArr.length) {
                int M = pl.M(6.0f) + D;
                int M2 = pl.M(10.0f) + (M * (i5 % 3));
                int M3 = pl.M(6.0f) + D2;
                int M4 = pl.M(10.0f) + (M3 * (i5 / 3));
                View view = viewArr[i5];
                if (view != null) {
                    view.layout(M2, M4, M2 + D, M4 + D2);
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
        int D = op8.D(32.0f, getWidth(), 3);
        int D2 = op8.D(42.0f, getHeight(), 4);
        for (View view : this.c) {
            if (view != null) {
                view.measure(View.MeasureSpec.makeMeasureSpec(D, 1073741824), View.MeasureSpec.makeMeasureSpec(D2, 1073741824));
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
