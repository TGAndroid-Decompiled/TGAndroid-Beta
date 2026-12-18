package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class lxa extends ht0 {
    public final m0b L;

    public lxa(m0b m0bVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.L = m0bVar;
    }

    @Override
    public final boolean c(ug7 ug7Var) {
        char c;
        m0b m0bVar = this.L;
        SparseArray[] sparseArrayArr = m0bVar.Q0;
        if (ug7.B0(ug7Var.k) == m0bVar.a1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(ug7 ug7Var) {
        char c;
        int i;
        int i2;
        m0b m0bVar = this.L;
        ArrayList arrayList = m0bVar.E0;
        SparseArray[] sparseArrayArr = m0bVar.Q0;
        if (ug7Var != null) {
            if (ug7.B0(ug7Var.k) == m0bVar.a1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(ug7Var.f1(), ug7Var);
                    if (!ug7Var.s(null, false)) {
                        m0bVar.R0++;
                    }
                    if (!m0bVar.p1) {
                        cm.w1(m0bVar.i1.getParentActivity().getCurrentFocus());
                        t7 t7Var = m0bVar.c0;
                        int i3 = 8;
                        if (m0bVar.R0 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        t7Var.setVisibility(i);
                        t7 t7Var2 = m0bVar.l0;
                        if (t7Var2 != null) {
                            if (m0bVar.getClosestTab() != 8 && m0bVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            t7Var2.setVisibility(i2);
                        }
                        t7 t7Var3 = m0bVar.m0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = m0bVar.n0;
                        if (t7Var4 != null) {
                            t7Var4.setVisibility(8);
                        }
                        t7 t7Var5 = m0bVar.k0;
                        if (t7Var5 != null) {
                            if (m0bVar.getClosestTab() != 8 && m0bVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            t7Var5.setVisibility(i3);
                        }
                        m0bVar.o1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            View view = (View) arrayList.get(i4);
                            cm.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        m0bVar.S0 = false;
                        m0bVar.q1(true);
                    } else {
                        m0bVar.o1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(ug7 ug7Var) {
        char c;
        int i;
        int i2;
        m0b m0bVar = this.L;
        ArrayList arrayList = m0bVar.E0;
        SparseArray[] sparseArrayArr = m0bVar.Q0;
        if (ug7Var != null) {
            if (ug7.B0(ug7Var.k) == m0bVar.a1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0) {
                sparseArrayArr[c].remove(ug7Var.f1());
                if (!ug7Var.s(null, false)) {
                    m0bVar.R0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    cm.w1(m0bVar.i1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    t7 t7Var = m0bVar.c0;
                    int i3 = 8;
                    if (m0bVar.R0 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    t7Var.setVisibility(i);
                    t7 t7Var2 = m0bVar.l0;
                    if (t7Var2 != null) {
                        if (m0bVar.getClosestTab() != 8 && m0bVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        t7Var2.setVisibility(i2);
                    }
                    t7 t7Var3 = m0bVar.m0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = m0bVar.n0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = m0bVar.k0;
                    if (t7Var5 != null) {
                        if (m0bVar.getClosestTab() != 8 && m0bVar.getClosestTab() != 13) {
                            i3 = 0;
                        }
                        t7Var5.setVisibility(i3);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        View view = (View) arrayList.get(i4);
                        cm.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    m0bVar.S0 = false;
                    cm.g3(new cla(this, (byte) 12), 20L);
                } else {
                    m0bVar.o1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override
    public final int getStartedTrackingX() {
        return this.L.m1;
    }
}
