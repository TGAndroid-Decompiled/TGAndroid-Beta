package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class lpa extends ts0 {
    public final rsa H;

    public lpa(rsa rsaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = rsaVar;
    }

    @Override
    public final boolean c(bb7 bb7Var) {
        char c;
        rsa rsaVar = this.H;
        SparseArray[] sparseArrayArr = rsaVar.c1;
        if (bb7.B0(bb7Var.k) == rsaVar.m1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(bb7 bb7Var) {
        char c;
        int i;
        int i2;
        rsa rsaVar = this.H;
        ArrayList arrayList = rsaVar.Q0;
        SparseArray[] sparseArrayArr = rsaVar.c1;
        if (bb7Var != null) {
            if (bb7.B0(bb7Var.k) == rsaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(bb7Var.f1(), bb7Var);
                    if (!bb7Var.s(null, false)) {
                        rsaVar.d1++;
                    }
                    if (!rsaVar.F1) {
                        bm.w1(rsaVar.y1.getParentActivity().getCurrentFocus());
                        t7 t7Var = rsaVar.o0;
                        int i3 = 8;
                        if (rsaVar.d1 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        t7Var.setVisibility(i);
                        t7 t7Var2 = rsaVar.x0;
                        if (t7Var2 != null) {
                            if (rsaVar.getClosestTab() != 8 && rsaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            t7Var2.setVisibility(i2);
                        }
                        t7 t7Var3 = rsaVar.y0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = rsaVar.z0;
                        if (t7Var4 != null) {
                            t7Var4.setVisibility(8);
                        }
                        t7 t7Var5 = rsaVar.w0;
                        if (t7Var5 != null) {
                            if (rsaVar.getClosestTab() != 8 && rsaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            t7Var5.setVisibility(i3);
                        }
                        rsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        rsaVar.e1 = false;
                        rsaVar.p1(true);
                    } else {
                        rsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(bb7 bb7Var) {
        char c;
        int i;
        int i2;
        rsa rsaVar = this.H;
        ArrayList arrayList = rsaVar.Q0;
        SparseArray[] sparseArrayArr = rsaVar.c1;
        if (bb7Var != null) {
            if (bb7.B0(bb7Var.k) == rsaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0) {
                sparseArrayArr[c].remove(bb7Var.f1());
                if (!bb7Var.s(null, false)) {
                    rsaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    bm.w1(rsaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    t7 t7Var = rsaVar.o0;
                    int i3 = 8;
                    if (rsaVar.d1 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    t7Var.setVisibility(i);
                    t7 t7Var2 = rsaVar.x0;
                    if (t7Var2 != null) {
                        if (rsaVar.getClosestTab() != 8 && rsaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        t7Var2.setVisibility(i2);
                    }
                    t7 t7Var3 = rsaVar.y0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = rsaVar.z0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = rsaVar.w0;
                    if (t7Var5 != null) {
                        if (rsaVar.getClosestTab() != 8 && rsaVar.getClosestTab() != 13) {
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
                    rsaVar.e1 = false;
                    bm.g3(new afa(this, (byte) 7), 20L);
                } else {
                    rsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
