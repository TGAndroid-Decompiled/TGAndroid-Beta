package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class kpa extends ts0 {
    public final qsa H;

    public kpa(qsa qsaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = qsaVar;
    }

    @Override
    public final boolean c(ab7 ab7Var) {
        char c;
        qsa qsaVar = this.H;
        SparseArray[] sparseArrayArr = qsaVar.c1;
        if (ab7.B0(ab7Var.k) == qsaVar.m1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(ab7 ab7Var) {
        char c;
        int i;
        int i2;
        qsa qsaVar = this.H;
        ArrayList arrayList = qsaVar.Q0;
        SparseArray[] sparseArrayArr = qsaVar.c1;
        if (ab7Var != null) {
            if (ab7.B0(ab7Var.k) == qsaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(ab7Var.f1(), ab7Var);
                    if (!ab7Var.s(null, false)) {
                        qsaVar.d1++;
                    }
                    if (!qsaVar.F1) {
                        bm.w1(qsaVar.y1.getParentActivity().getCurrentFocus());
                        t7 t7Var = qsaVar.o0;
                        int i3 = 8;
                        if (qsaVar.d1 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        t7Var.setVisibility(i);
                        t7 t7Var2 = qsaVar.x0;
                        if (t7Var2 != null) {
                            if (qsaVar.getClosestTab() != 8 && qsaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            t7Var2.setVisibility(i2);
                        }
                        t7 t7Var3 = qsaVar.y0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = qsaVar.z0;
                        if (t7Var4 != null) {
                            t7Var4.setVisibility(8);
                        }
                        t7 t7Var5 = qsaVar.w0;
                        if (t7Var5 != null) {
                            if (qsaVar.getClosestTab() != 8 && qsaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            t7Var5.setVisibility(i3);
                        }
                        qsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            View view = (View) arrayList.get(i4);
                            bm.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        qsaVar.e1 = false;
                        qsaVar.p1(true);
                    } else {
                        qsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(ab7 ab7Var) {
        char c;
        int i;
        int i2;
        qsa qsaVar = this.H;
        ArrayList arrayList = qsaVar.Q0;
        SparseArray[] sparseArrayArr = qsaVar.c1;
        if (ab7Var != null) {
            if (ab7.B0(ab7Var.k) == qsaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0) {
                sparseArrayArr[c].remove(ab7Var.f1());
                if (!ab7Var.s(null, false)) {
                    qsaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    bm.w1(qsaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    t7 t7Var = qsaVar.o0;
                    int i3 = 8;
                    if (qsaVar.d1 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    t7Var.setVisibility(i);
                    t7 t7Var2 = qsaVar.x0;
                    if (t7Var2 != null) {
                        if (qsaVar.getClosestTab() != 8 && qsaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        t7Var2.setVisibility(i2);
                    }
                    t7 t7Var3 = qsaVar.y0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = qsaVar.z0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = qsaVar.w0;
                    if (t7Var5 != null) {
                        if (qsaVar.getClosestTab() != 8 && qsaVar.getClosestTab() != 13) {
                            i3 = 0;
                        }
                        t7Var5.setVisibility(i3);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        View view = (View) arrayList.get(i4);
                        bm.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    qsaVar.e1 = false;
                    bm.g3(new zea(this, (byte) 7), 20L);
                } else {
                    qsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
