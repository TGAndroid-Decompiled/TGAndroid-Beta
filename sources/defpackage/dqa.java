package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class dqa extends ft0 {
    public final nsa L;

    public dqa(nsa nsaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.L = nsaVar;
    }

    @Override
    public final boolean c(dc7 dc7Var) {
        char c;
        nsa nsaVar = this.L;
        SparseArray[] sparseArrayArr = nsaVar.S0;
        if (dc7.E0(dc7Var.k) == nsaVar.c1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(dc7 dc7Var) {
        char c;
        int i;
        int i2;
        nsa nsaVar = this.L;
        ArrayList arrayList = nsaVar.E0;
        SparseArray[] sparseArrayArr = nsaVar.S0;
        if (dc7Var != null) {
            if (dc7.E0(dc7Var.k) == nsaVar.c1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(dc7Var.j1(), dc7Var);
                    if (!dc7Var.s(null, false)) {
                        nsaVar.T0++;
                    }
                    if (!nsaVar.r1) {
                        nm.x1(nsaVar.k1.getParentActivity().getCurrentFocus());
                        r7 r7Var = nsaVar.c0;
                        int i3 = 8;
                        if (nsaVar.T0 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        r7Var.setVisibility(i);
                        r7 r7Var2 = nsaVar.l0;
                        if (r7Var2 != null) {
                            if (nsaVar.getClosestTab() != 8 && nsaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            r7Var2.setVisibility(i2);
                        }
                        r7 r7Var3 = nsaVar.m0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = nsaVar.n0;
                        if (r7Var4 != null) {
                            r7Var4.setVisibility(8);
                        }
                        r7 r7Var5 = nsaVar.k0;
                        if (r7Var5 != null) {
                            if (nsaVar.getClosestTab() != 8 && nsaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            r7Var5.setVisibility(i3);
                        }
                        nsaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        nsaVar.U0 = false;
                        nsaVar.s1(true);
                    } else {
                        nsaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(dc7 dc7Var) {
        char c;
        int i;
        int i2;
        nsa nsaVar = this.L;
        ArrayList arrayList = nsaVar.E0;
        SparseArray[] sparseArrayArr = nsaVar.S0;
        if (dc7Var != null) {
            if (dc7.E0(dc7Var.k) == nsaVar.c1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0) {
                sparseArrayArr[c].remove(dc7Var.j1());
                if (!dc7Var.s(null, false)) {
                    nsaVar.T0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    nm.x1(nsaVar.k1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    r7 r7Var = nsaVar.c0;
                    int i3 = 8;
                    if (nsaVar.T0 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    r7Var.setVisibility(i);
                    r7 r7Var2 = nsaVar.l0;
                    if (r7Var2 != null) {
                        if (nsaVar.getClosestTab() != 8 && nsaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        r7Var2.setVisibility(i2);
                    }
                    r7 r7Var3 = nsaVar.m0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = nsaVar.n0;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(8);
                    }
                    r7 r7Var5 = nsaVar.k0;
                    if (r7Var5 != null) {
                        if (nsaVar.getClosestTab() != 8 && nsaVar.getClosestTab() != 13) {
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
                    nsaVar.U0 = false;
                    nm.i3(new l8a(this, (byte) 21), 20L);
                } else {
                    nsaVar.q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
