package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class tya extends cu0 {
    public final s1b L;

    public tya(s1b s1bVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.L = s1bVar;
    }

    @Override
    public final boolean c(vh7 vh7Var) {
        char c;
        s1b s1bVar = this.L;
        SparseArray[] sparseArrayArr = s1bVar.S0;
        if (vh7.E0(vh7Var.k) == s1bVar.c1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(vh7 vh7Var) {
        char c;
        int i;
        int i2;
        s1b s1bVar = this.L;
        ArrayList arrayList = s1bVar.E0;
        SparseArray[] sparseArrayArr = s1bVar.S0;
        if (vh7Var != null) {
            if (vh7.E0(vh7Var.k) == s1bVar.c1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(vh7Var.i1(), vh7Var);
                    if (!vh7Var.s(null, false)) {
                        s1bVar.T0++;
                    }
                    if (!s1bVar.r1) {
                        an.x1(s1bVar.k1.getParentActivity().getCurrentFocus());
                        t7 t7Var = s1bVar.c0;
                        int i3 = 8;
                        if (s1bVar.T0 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        t7Var.setVisibility(i);
                        t7 t7Var2 = s1bVar.l0;
                        if (t7Var2 != null) {
                            if (s1bVar.getClosestTab() != 8 && s1bVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            t7Var2.setVisibility(i2);
                        }
                        t7 t7Var3 = s1bVar.m0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = s1bVar.n0;
                        if (t7Var4 != null) {
                            t7Var4.setVisibility(8);
                        }
                        t7 t7Var5 = s1bVar.k0;
                        if (t7Var5 != null) {
                            if (s1bVar.getClosestTab() != 8 && s1bVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            t7Var5.setVisibility(i3);
                        }
                        s1bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            View view = (View) arrayList.get(i4);
                            an.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        s1bVar.U0 = false;
                        s1bVar.r1(true);
                    } else {
                        s1bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(vh7 vh7Var) {
        char c;
        int i;
        int i2;
        s1b s1bVar = this.L;
        ArrayList arrayList = s1bVar.E0;
        SparseArray[] sparseArrayArr = s1bVar.S0;
        if (vh7Var != null) {
            if (vh7.E0(vh7Var.k) == s1bVar.c1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0) {
                sparseArrayArr[c].remove(vh7Var.i1());
                if (!vh7Var.s(null, false)) {
                    s1bVar.T0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    an.x1(s1bVar.k1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    t7 t7Var = s1bVar.c0;
                    int i3 = 8;
                    if (s1bVar.T0 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    t7Var.setVisibility(i);
                    t7 t7Var2 = s1bVar.l0;
                    if (t7Var2 != null) {
                        if (s1bVar.getClosestTab() != 8 && s1bVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        t7Var2.setVisibility(i2);
                    }
                    t7 t7Var3 = s1bVar.m0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = s1bVar.n0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = s1bVar.k0;
                    if (t7Var5 != null) {
                        if (s1bVar.getClosestTab() != 8 && s1bVar.getClosestTab() != 13) {
                            i3 = 0;
                        }
                        t7Var5.setVisibility(i3);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        View view = (View) arrayList.get(i4);
                        an.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    s1bVar.U0 = false;
                    an.i3(new yja(this, (byte) 16), 20L);
                } else {
                    s1bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
