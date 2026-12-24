package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class sk4 extends wh9 {
    public final Context r;
    public final rk4 s = new rk4(this);
    public final vk4 w;

    public sk4(vk4 vk4Var, Context context) {
        this.w = vk4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        vk4 vk4Var = this.w;
        ArrayList arrayList = vk4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) vk4Var.r.get(arrayList.get(i))).size();
        if (i == 0) {
            i2 = 0;
        }
        return size + i2;
    }

    @Override
    public final Object O(int i, int i2) {
        return null;
    }

    @Override
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            if (i != 0 && i2 == 0) {
                return 0;
            }
            return 1;
        }
        return 2;
    }

    @Override
    public final int R() {
        vk4 vk4Var = this.w;
        ArrayList arrayList = vk4Var.n;
        int i = 0;
        if (vk4Var.f.isEmpty() || (arrayList.isEmpty() && vk4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !vk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        vk4 vk4Var = this.w;
        ArrayList arrayList = vk4Var.n;
        if (view == null) {
            view = new ec5(this.r, null);
            view.setBackgroundColor(p0c.v0(null, p0c.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((ec5) view).setText(wi6.e0(((fc7) ((ArrayList) vk4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, cj9 cj9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, cj9 cj9Var) {
        boolean z;
        vk4 vk4Var = this.w;
        ArrayList arrayList = vk4Var.n;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) vk4Var.r.get((String) arrayList.get(i));
            int i4 = cj9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    mqa mqaVar = (mqa) view;
                    fc7 fc7Var = (fc7) arrayList2.get(i2);
                    if (mqaVar.getMessage() != null && mqaVar.getMessage().i1() == fc7Var.i1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && vk4Var.N)) {
                        z2 = true;
                    }
                    mqaVar.E = z2;
                    mqaVar.e();
                    mqaVar.c0 = fc7Var;
                    mqaVar.requestLayout();
                    mqaVar.getViewTreeObserver().addOnPreDrawListener(new z42(this, mqaVar, fc7Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((ec5) view).setText(wi6.e0(((fc7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        ec5 ec5Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                po4 po4Var = new po4(context, null);
                po4Var.setViewType(5);
                po4Var.setIsSingleCell(true);
                ec5Var = po4Var;
            } else {
                mqa mqaVar = new mqa(1, null, context);
                mqaVar.setDelegate(this.s);
                ec5Var = mqaVar;
            }
        } else {
            ec5Var = new ec5(context, null);
        }
        return j47.h(ec5Var, ec5Var, -1, -2);
    }
}
