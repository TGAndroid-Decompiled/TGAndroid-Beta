package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class koa extends ft0 {
    public final uqa L;

    public koa(uqa uqaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.L = uqaVar;
    }

    @Override
    public final boolean c(xa7 xa7Var) {
        char c;
        uqa uqaVar = this.L;
        SparseArray[] sparseArrayArr = uqaVar.S0;
        if (xa7.E0(xa7Var.k) == uqaVar.c1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(xa7 xa7Var) {
        char c;
        int i;
        int i2;
        uqa uqaVar = this.L;
        ArrayList arrayList = uqaVar.E0;
        SparseArray[] sparseArrayArr = uqaVar.S0;
        if (xa7Var != null) {
            if (xa7.E0(xa7Var.k) == uqaVar.c1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(xa7Var.j1(), xa7Var);
                    if (!xa7Var.s(null, false)) {
                        uqaVar.T0++;
                    }
                    if (!uqaVar.r1) {
                        nm.x1(uqaVar.k1.getParentActivity().getCurrentFocus());
                        r7 r7Var = uqaVar.c0;
                        int i3 = 8;
                        if (uqaVar.T0 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        r7Var.setVisibility(i);
                        r7 r7Var2 = uqaVar.l0;
                        if (r7Var2 != null) {
                            if (uqaVar.getClosestTab() != 8 && uqaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            r7Var2.setVisibility(i2);
                        }
                        r7 r7Var3 = uqaVar.m0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = uqaVar.n0;
                        if (r7Var4 != null) {
                            r7Var4.setVisibility(8);
                        }
                        r7 r7Var5 = uqaVar.k0;
                        if (r7Var5 != null) {
                            if (uqaVar.getClosestTab() != 8 && uqaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            r7Var5.setVisibility(i3);
                        }
                        uqaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            View view = (View) arrayList.get(i4);
                            nm.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        uqaVar.U0 = false;
                        uqaVar.s1(true);
                    } else {
                        uqaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(xa7 xa7Var) {
        char c;
        int i;
        int i2;
        uqa uqaVar = this.L;
        ArrayList arrayList = uqaVar.E0;
        SparseArray[] sparseArrayArr = uqaVar.S0;
        if (xa7Var != null) {
            if (xa7.E0(xa7Var.k) == uqaVar.c1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0) {
                sparseArrayArr[c].remove(xa7Var.j1());
                if (!xa7Var.s(null, false)) {
                    uqaVar.T0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    nm.x1(uqaVar.k1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    r7 r7Var = uqaVar.c0;
                    int i3 = 8;
                    if (uqaVar.T0 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    r7Var.setVisibility(i);
                    r7 r7Var2 = uqaVar.l0;
                    if (r7Var2 != null) {
                        if (uqaVar.getClosestTab() != 8 && uqaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        r7Var2.setVisibility(i2);
                    }
                    r7 r7Var3 = uqaVar.m0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = uqaVar.n0;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(8);
                    }
                    r7 r7Var5 = uqaVar.k0;
                    if (r7Var5 != null) {
                        if (uqaVar.getClosestTab() != 8 && uqaVar.getClosestTab() != 13) {
                            i3 = 0;
                        }
                        r7Var5.setVisibility(i3);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        View view = (View) arrayList.get(i4);
                        nm.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    uqaVar.U0 = false;
                    nm.i3(new i7a(this, (byte) 19), 20L);
                } else {
                    uqaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override
    public final int getStartedTrackingX() {
        return this.L.o1;
    }
}
