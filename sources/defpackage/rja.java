package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class rja extends us0 {
    public final tla L;

    public rja(tla tlaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.L = tlaVar;
    }

    @Override
    public final boolean c(z77 z77Var) {
        char c;
        tla tlaVar = this.L;
        SparseArray[] sparseArrayArr = tlaVar.S0;
        if (z77.E0(z77Var.k) == tlaVar.c1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(z77 z77Var) {
        char c;
        int i;
        int i2;
        tla tlaVar = this.L;
        ArrayList arrayList = tlaVar.E0;
        SparseArray[] sparseArrayArr = tlaVar.S0;
        if (z77Var != null) {
            if (z77.E0(z77Var.k) == tlaVar.c1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(z77Var.j1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(z77Var.j1(), z77Var);
                    if (!z77Var.s(false, null)) {
                        tlaVar.T0++;
                    }
                    if (!tlaVar.r1) {
                        pm.x1(tlaVar.k1.getParentActivity().getCurrentFocus());
                        t7 t7Var = tlaVar.c0;
                        int i3 = 8;
                        if (tlaVar.T0 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        t7Var.setVisibility(i);
                        t7 t7Var2 = tlaVar.l0;
                        if (t7Var2 != null) {
                            if (tlaVar.getClosestTab() != 8 && tlaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            t7Var2.setVisibility(i2);
                        }
                        t7 t7Var3 = tlaVar.m0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = tlaVar.n0;
                        if (t7Var4 != null) {
                            t7Var4.setVisibility(8);
                        }
                        t7 t7Var5 = tlaVar.k0;
                        if (t7Var5 != null) {
                            if (tlaVar.getClosestTab() != 8 && tlaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            t7Var5.setVisibility(i3);
                        }
                        tlaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            View view = (View) arrayList.get(i4);
                            pm.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        tlaVar.U0 = false;
                        tlaVar.s1(true);
                    } else {
                        tlaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(z77 z77Var) {
        char c;
        int i;
        int i2;
        tla tlaVar = this.L;
        ArrayList arrayList = tlaVar.E0;
        SparseArray[] sparseArrayArr = tlaVar.S0;
        if (z77Var != null) {
            if (z77.E0(z77Var.k) == tlaVar.c1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0) {
                sparseArrayArr[c].remove(z77Var.j1());
                if (!z77Var.s(false, null)) {
                    tlaVar.T0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    pm.x1(tlaVar.k1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    t7 t7Var = tlaVar.c0;
                    int i3 = 8;
                    if (tlaVar.T0 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    t7Var.setVisibility(i);
                    t7 t7Var2 = tlaVar.l0;
                    if (t7Var2 != null) {
                        if (tlaVar.getClosestTab() != 8 && tlaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        t7Var2.setVisibility(i2);
                    }
                    t7 t7Var3 = tlaVar.m0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = tlaVar.n0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = tlaVar.k0;
                    if (t7Var5 != null) {
                        if (tlaVar.getClosestTab() != 8 && tlaVar.getClosestTab() != 13) {
                            i3 = 0;
                        }
                        t7Var5.setVisibility(i3);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        View view = (View) arrayList.get(i4);
                        pm.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    tlaVar.U0 = false;
                    pm.i3(new d5a(this, (byte) 18), 20L);
                } else {
                    tlaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
