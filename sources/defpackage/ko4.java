package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ko4 extends wm9 {
    public final Context r;
    public final byte s;
    public final po4 w;

    public ko4(po4 po4Var, Context context, int i) {
        this.w = po4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(bn9 bn9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        po4 po4Var = this.w;
        ArrayList arrayList = po4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) po4Var.r.get(arrayList.get(i))).size();
        if (i == 0) {
            i2 = 0;
        }
        return size + i2;
    }

    @Override
    public final int P(int i, int i2) {
        if (i >= this.w.n.size()) {
            return 2;
        }
        if (i != 0 && i2 == 0) {
            return 0;
        }
        byte b = this.s;
        if (b != 2 && b != 4) {
            return 1;
        }
        return 3;
    }

    @Override
    public final int R() {
        po4 po4Var = this.w;
        ArrayList arrayList = po4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !po4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        po4 po4Var = this.w;
        ArrayList arrayList = po4Var.n;
        if (view == null) {
            view = new og5(this.r, null);
            view.setBackgroundColor(j6c.v0(null, j6c.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            og5 og5Var = (og5) view;
            og5Var.setText(on6.e0(((ug7) ((ArrayList) po4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, co9 co9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, co9 co9Var) {
        boolean z;
        boolean z2;
        po4 po4Var = this.w;
        ArrayList arrayList = po4Var.n;
        int i3 = co9Var.f;
        View view = co9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) po4Var.r.get((String) arrayList.get(i));
            int i4 = co9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        fwa fwaVar = (fwa) view;
                        ug7 ug7Var = (ug7) arrayList2.get(i2);
                        if (fwaVar.getMessage() != null && fwaVar.getMessage().f1() == ug7Var.f1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && po4Var.Q)) {
                            z3 = true;
                        }
                        fwaVar.f(ug7Var, z3);
                        fwaVar.getViewTreeObserver().addOnPreDrawListener(new h62(this, fwaVar, ug7Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                jwa jwaVar = (jwa) view;
                ug7 ug7Var2 = (ug7) arrayList2.get(i2);
                if (jwaVar.getMessage() != null && jwaVar.getMessage().f1() == ug7Var2.f1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && po4Var.Q)) {
                    z = true;
                }
                jwaVar.c(ug7Var2, z);
                jwaVar.getViewTreeObserver().addOnPreDrawListener(new h62(this, jwaVar, ug7Var2, z3, (byte) 2));
                return;
            }
            ((og5) view).setText(on6.e0(((ug7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout og5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new jo4(this, context);
                } else {
                    js4 js4Var = new js4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        js4Var.setViewType(3);
                    } else {
                        js4Var.setViewType(4);
                    }
                    js4Var.setIsSingleCell(true);
                    frameLayout = js4Var;
                }
                return ny6.g(frameLayout, frameLayout, -1, -2);
            }
            og5Var = new jwa(2, null, context);
        } else {
            og5Var = new og5(context, null);
        }
        frameLayout = og5Var;
        return ny6.g(frameLayout, frameLayout, -1, -2);
    }
}
