package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class lna extends ns0 {
    public final oqa H;

    public lna(oqa oqaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = oqaVar;
    }

    @Override
    public final boolean c(k97 k97Var) {
        char c;
        oqa oqaVar = this.H;
        SparseArray[] sparseArrayArr = oqaVar.c1;
        if (k97.B0(k97Var.k) == oqaVar.m1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(k97 k97Var) {
        char c;
        int i;
        int i2;
        oqa oqaVar = this.H;
        ArrayList arrayList = oqaVar.Q0;
        SparseArray[] sparseArrayArr = oqaVar.c1;
        if (k97Var != null) {
            if (k97.B0(k97Var.k) == oqaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(k97Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(k97Var.f1(), k97Var);
                    if (!k97Var.s(null, false)) {
                        oqaVar.d1++;
                    }
                    if (!oqaVar.F1) {
                        ul.v1(oqaVar.y1.getParentActivity().getCurrentFocus());
                        t7 t7Var = oqaVar.o0;
                        int i3 = 8;
                        if (oqaVar.d1 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        t7Var.setVisibility(i);
                        t7 t7Var2 = oqaVar.x0;
                        if (t7Var2 != null) {
                            if (oqaVar.getClosestTab() != 8 && oqaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            t7Var2.setVisibility(i2);
                        }
                        t7 t7Var3 = oqaVar.y0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = oqaVar.z0;
                        if (t7Var4 != null) {
                            t7Var4.setVisibility(8);
                        }
                        t7 t7Var5 = oqaVar.w0;
                        if (t7Var5 != null) {
                            if (oqaVar.getClosestTab() != 8 && oqaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            t7Var5.setVisibility(i3);
                        }
                        oqaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            View view = (View) arrayList.get(i4);
                            ul.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        oqaVar.e1 = false;
                        oqaVar.p1(true);
                    } else {
                        oqaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(k97 k97Var) {
        char c;
        int i;
        int i2;
        oqa oqaVar = this.H;
        ArrayList arrayList = oqaVar.Q0;
        SparseArray[] sparseArrayArr = oqaVar.c1;
        if (k97Var != null) {
            if (k97.B0(k97Var.k) == oqaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0) {
                sparseArrayArr[c].remove(k97Var.f1());
                if (!k97Var.s(null, false)) {
                    oqaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    ul.v1(oqaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    t7 t7Var = oqaVar.o0;
                    int i3 = 8;
                    if (oqaVar.d1 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    t7Var.setVisibility(i);
                    t7 t7Var2 = oqaVar.x0;
                    if (t7Var2 != null) {
                        if (oqaVar.getClosestTab() != 8 && oqaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        t7Var2.setVisibility(i2);
                    }
                    t7 t7Var3 = oqaVar.y0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = oqaVar.z0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = oqaVar.w0;
                    if (t7Var5 != null) {
                        if (oqaVar.getClosestTab() != 8 && oqaVar.getClosestTab() != 13) {
                            i3 = 0;
                        }
                        t7Var5.setVisibility(i3);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        View view = (View) arrayList.get(i4);
                        ul.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    oqaVar.e1 = false;
                    ul.f3(new kna(this, (byte) 0), 20L);
                } else {
                    oqaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override
    public final int getStartedTrackingX() {
        return this.H.C1;
    }
}
