package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class fsa extends zf9 {
    public final Context r;
    public final rsa s;

    public fsa(rsa rsaVar, Context context) {
        this.s = rsaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(eg9 eg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        gsa[] gsaVarArr = this.s.w1;
        int i2 = 1;
        if ((gsaVarArr[3].c.size() == 0 && !gsaVarArr[3].g) || i >= gsaVarArr[3].c.size()) {
            return 1;
        }
        gsa gsaVar = gsaVarArr[3];
        int size = ((ArrayList) gsaVar.d.get(gsaVar.c.get(i))).size();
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
        gsa[] gsaVarArr = this.s.w1;
        if (gsaVarArr[3].c.size() == 0 && !gsaVarArr[3].g) {
            return 5;
        }
        if (i < gsaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fsa.R():int");
    }

    @Override
    public final View T(int i, View view) {
        rsa rsaVar = this.s;
        gsa[] gsaVarArr = rsaVar.w1;
        if (view == null) {
            view = new vb5(28, rsaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < gsaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((vb5) view).setText(ii6.e0(((bb7) ((ArrayList) gsaVarArr[3].d.get((String) gsaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, fh9 fh9Var) {
        gsa[] gsaVarArr = this.s.w1;
        if (gsaVarArr[3].c.size() != 0 || gsaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, fh9 fh9Var) {
        boolean z;
        char c;
        rsa rsaVar = this.s;
        gsa[] gsaVarArr = rsaVar.w1;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) gsaVarArr[3].d.get((String) gsaVarArr[3].c.get(i));
            int i4 = fh9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof moa) && i2 >= 0 && i2 < arrayList.size()) {
                        moa moaVar = (moa) view;
                        bb7 bb7Var = (bb7) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != gsaVarArr[3].c.size() - 1 || !gsaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        moaVar.E = z;
                        moaVar.e();
                        moaVar.c0 = bb7Var;
                        moaVar.requestLayout();
                        if (rsaVar.F1) {
                            SparseArray[] sparseArrayArr = rsaVar.c1;
                            if (bb7.B0(bb7Var.k) == rsaVar.m1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0) {
                                z2 = true;
                            }
                            moaVar.f(z2, !rsaVar.e1);
                            return;
                        }
                        moaVar.f(false, !rsaVar.e1);
                        return;
                    }
                    return;
                }
                return;
            }
            bb7 bb7Var2 = (bb7) arrayList.get(0);
            if (view instanceof vb5) {
                ((vb5) view).setText(ii6.e0(bb7Var2.k.date, false));
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        vb5 vb5Var;
        rsa rsaVar = this.s;
        ayb aybVar = rsaVar.I1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    ro4 ro4Var = new ro4(context, aybVar);
                    ro4Var.setIsSingleCell(true);
                    ro4Var.x = false;
                    ro4Var.setViewType(5);
                    vb5Var = ro4Var;
                } else {
                    wi H = rsa.H(3, rsaVar.m1, aybVar, context);
                    H.setLayoutParams(new rg9(-1, -1));
                    return new fh9(H);
                }
            } else {
                moa moaVar = new moa(0, aybVar, context);
                moaVar.setDelegate(rsaVar.Y1);
                vb5Var = moaVar;
            }
        } else {
            vb5Var = new vb5(28, aybVar, context);
        }
        return e37.h(vb5Var, vb5Var, -1, -2);
    }
}
