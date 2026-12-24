package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class cza extends hu0 {
    public final a2b L;

    public cza(a2b a2bVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.L = a2bVar;
    }

    @Override
    public final boolean c(fi7 fi7Var) {
        char c;
        a2b a2bVar = this.L;
        SparseArray[] sparseArrayArr = a2bVar.S0;
        if (fi7.E0(fi7Var.k) == a2bVar.c1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(fi7 fi7Var) {
        char c;
        int i;
        int i2;
        a2b a2bVar = this.L;
        ArrayList arrayList = a2bVar.E0;
        SparseArray[] sparseArrayArr = a2bVar.S0;
        if (fi7Var != null) {
            if (fi7.E0(fi7Var.k) == a2bVar.c1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(fi7Var.i1(), fi7Var);
                    if (!fi7Var.s(null, false)) {
                        a2bVar.T0++;
                    }
                    if (!a2bVar.r1) {
                        cn.x1(a2bVar.k1.getParentActivity().getCurrentFocus());
                        t7 t7Var = a2bVar.c0;
                        int i3 = 8;
                        if (a2bVar.T0 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        t7Var.setVisibility(i);
                        t7 t7Var2 = a2bVar.l0;
                        if (t7Var2 != null) {
                            if (a2bVar.getClosestTab() != 8 && a2bVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            t7Var2.setVisibility(i2);
                        }
                        t7 t7Var3 = a2bVar.m0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = a2bVar.n0;
                        if (t7Var4 != null) {
                            t7Var4.setVisibility(8);
                        }
                        t7 t7Var5 = a2bVar.k0;
                        if (t7Var5 != null) {
                            if (a2bVar.getClosestTab() != 8 && a2bVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            t7Var5.setVisibility(i3);
                        }
                        a2bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            View view = (View) arrayList.get(i4);
                            cn.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        a2bVar.U0 = false;
                        a2bVar.r1(true);
                    } else {
                        a2bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(fi7 fi7Var) {
        char c;
        int i;
        int i2;
        a2b a2bVar = this.L;
        ArrayList arrayList = a2bVar.E0;
        SparseArray[] sparseArrayArr = a2bVar.S0;
        if (fi7Var != null) {
            if (fi7.E0(fi7Var.k) == a2bVar.c1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0) {
                sparseArrayArr[c].remove(fi7Var.i1());
                if (!fi7Var.s(null, false)) {
                    a2bVar.T0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    cn.x1(a2bVar.k1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    t7 t7Var = a2bVar.c0;
                    int i3 = 8;
                    if (a2bVar.T0 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    t7Var.setVisibility(i);
                    t7 t7Var2 = a2bVar.l0;
                    if (t7Var2 != null) {
                        if (a2bVar.getClosestTab() != 8 && a2bVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        t7Var2.setVisibility(i2);
                    }
                    t7 t7Var3 = a2bVar.m0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = a2bVar.n0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = a2bVar.k0;
                    if (t7Var5 != null) {
                        if (a2bVar.getClosestTab() != 8 && a2bVar.getClosestTab() != 13) {
                            i3 = 0;
                        }
                        t7Var5.setVisibility(i3);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        View view = (View) arrayList.get(i4);
                        cn.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    a2bVar.U0 = false;
                    cn.h3(new fka(this, (byte) 16), 20L);
                } else {
                    a2bVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
