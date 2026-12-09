package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class fk4 extends cf9 {
    public final Context r;
    public final byte s;
    public final kk4 w;

    public fk4(kk4 kk4Var, Context context, int i) {
        this.w = kk4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) kk4Var.r.get(arrayList.get(i))).size();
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
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !kk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        if (view == null) {
            view = new bb5(this.r, null);
            view.setBackgroundColor(nwb.x0(null, nwb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            bb5 bb5Var = (bb5) view;
            bb5Var.setText(kh6.e0(((pa7) ((ArrayList) kk4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ig9 ig9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, ig9 ig9Var) {
        boolean z;
        boolean z2;
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) kk4Var.r.get((String) arrayList.get(i));
            int i4 = ig9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        yma ymaVar = (yma) view;
                        pa7 pa7Var = (pa7) arrayList2.get(i2);
                        if (ymaVar.getMessage() != null && ymaVar.getMessage().f1() == pa7Var.f1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && kk4Var.N)) {
                            z3 = true;
                        }
                        ymaVar.f(pa7Var, z3);
                        ymaVar.getViewTreeObserver().addOnPreDrawListener(new j52(this, ymaVar, pa7Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                dna dnaVar = (dna) view;
                pa7 pa7Var2 = (pa7) arrayList2.get(i2);
                if (dnaVar.getMessage() != null && dnaVar.getMessage().f1() == pa7Var2.f1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && kk4Var.N)) {
                    z = true;
                }
                dnaVar.c(pa7Var2, z);
                dnaVar.getViewTreeObserver().addOnPreDrawListener(new j52(this, dnaVar, pa7Var2, z3, (byte) 2));
                return;
            }
            ((bb5) view).setText(kh6.e0(((pa7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout bb5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new ek4(this, context);
                } else {
                    bo4 bo4Var = new bo4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        bo4Var.setViewType(3);
                    } else {
                        bo4Var.setViewType(4);
                    }
                    bo4Var.setIsSingleCell(true);
                    frameLayout = bo4Var;
                }
                return j07.h(frameLayout, frameLayout, -1, -2);
            }
            bb5Var = new dna(2, null, context);
        } else {
            bb5Var = new bb5(context, null);
        }
        frameLayout = bb5Var;
        return j07.h(frameLayout, frameLayout, -1, -2);
    }
}
