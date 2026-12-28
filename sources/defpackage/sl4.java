package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class sl4 extends jf9 {
    public final Context c;
    public final ul4 d;

    public sl4(ul4 ul4Var, Context context) {
        this.d = ul4Var;
        this.c = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    @Override
    public final int b() {
        ul4 ul4Var = this.d;
        ArrayList arrayList = ul4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / ul4Var.s)) + (!ul4Var.R ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        ul4 ul4Var = this.d;
        if (i < ((int) Math.ceil(ul4Var.f.size() / ul4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        boolean z2;
        ul4 ul4Var = this.d;
        nl4 nl4Var = ul4Var.W;
        ArrayList arrayList = ul4Var.f;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            yqa yqaVar = (yqa) view;
            yqaVar.setItemsCount(ul4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            yqaVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = ul4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        xa7 xa7Var = (xa7) arrayList.get(i4);
                        yqaVar.c(i3, arrayList.indexOf(xa7Var), xa7Var);
                        if (ul4Var.s0.q()) {
                            int j1 = xa7Var.j1();
                            nl4Var.a = xa7.E0(xa7Var.k);
                            nl4Var.b = j1;
                            yqaVar.b(i3, ul4Var.s0.b(nl4Var), true);
                        } else {
                            yqaVar.b(i3, false, true);
                        }
                    } else {
                        yqaVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    yqaVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            xi3 xi3Var = (xi3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            xi3Var.w2 = z;
            xa7 xa7Var2 = (xa7) arrayList.get(i);
            if (xi3Var.getMessage() == null || xi3Var.getMessage().j1() != xa7Var2.j1()) {
                z3 = false;
            }
            xi3Var.R = ul4Var.t0;
            xi3Var.d0(xa7.E0(xa7Var2.k), xa7Var2, xa7Var2.k.date, false, false);
            if (ul4Var.s0.q()) {
                int j12 = xa7Var2.j1();
                nl4Var.a = xa7.E0(xa7Var2.k);
                nl4Var.b = j12;
                xi3Var.c0(ul4Var.s0.b(nl4Var), z3);
                return;
            }
            xi3Var.c0(false, z3);
        } else if (i2 == 1) {
            byte b2 = ul4Var.s;
            ((kp4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / ul4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        il4 il4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                il4Var = new il4((byte) 1, context, this);
                il4Var.setIsSingleCell(true);
                il4Var.setViewType(2);
            } else {
                ?? id5Var = new id5(context, null);
                id5Var.setBackgroundColor(aje.v0(null, aje.Y6, false) & (-218103809));
                il4Var = id5Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = b6f.w0;
            frameLayout.r = true;
            paint.setColor(aje.v0(null, aje.ui, false));
            frameLayout.b = new xa7[6];
            frameLayout.a = new vqa[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new vqa(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new dja(frameLayout, (byte) 4));
                frameLayout.a[i2].setOnLongClickListener(new ku(frameLayout, (byte) 18));
            }
            frameLayout.setDelegate(new mk4(this));
            il4Var = frameLayout;
        }
        return ss6.i(il4Var, il4Var, -1, -2);
    }
}
