package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class hpa extends ts0 {
    public final nsa H;

    public hpa(nsa nsaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = nsaVar;
    }

    @Override
    public final boolean c(xa7 xa7Var) {
        char c;
        nsa nsaVar = this.H;
        SparseArray[] sparseArrayArr = nsaVar.c1;
        if (xa7.B0(xa7Var.k) == nsaVar.m1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(xa7 xa7Var) {
        char c;
        int i;
        int i2;
        nsa nsaVar = this.H;
        ArrayList arrayList = nsaVar.Q0;
        SparseArray[] sparseArrayArr = nsaVar.c1;
        if (xa7Var != null) {
            if (xa7.B0(xa7Var.k) == nsaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(xa7Var.f1(), xa7Var);
                    if (!xa7Var.s(null, false)) {
                        nsaVar.d1++;
                    }
                    if (!nsaVar.F1) {
                        bm.w1(nsaVar.y1.getParentActivity().getCurrentFocus());
                        t7 t7Var = nsaVar.o0;
                        int i3 = 8;
                        if (nsaVar.d1 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        t7Var.setVisibility(i);
                        t7 t7Var2 = nsaVar.x0;
                        if (t7Var2 != null) {
                            if (nsaVar.getClosestTab() != 8 && nsaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            t7Var2.setVisibility(i2);
                        }
                        t7 t7Var3 = nsaVar.y0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = nsaVar.z0;
                        if (t7Var4 != null) {
                            t7Var4.setVisibility(8);
                        }
                        t7 t7Var5 = nsaVar.w0;
                        if (t7Var5 != null) {
                            if (nsaVar.getClosestTab() != 8 && nsaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            t7Var5.setVisibility(i3);
                        }
                        nsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        nsaVar.e1 = false;
                        nsaVar.p1(true);
                    } else {
                        nsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
        nsa nsaVar = this.H;
        ArrayList arrayList = nsaVar.Q0;
        SparseArray[] sparseArrayArr = nsaVar.c1;
        if (xa7Var != null) {
            if (xa7.B0(xa7Var.k) == nsaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0) {
                sparseArrayArr[c].remove(xa7Var.f1());
                if (!xa7Var.s(null, false)) {
                    nsaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    bm.w1(nsaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    t7 t7Var = nsaVar.o0;
                    int i3 = 8;
                    if (nsaVar.d1 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    t7Var.setVisibility(i);
                    t7 t7Var2 = nsaVar.x0;
                    if (t7Var2 != null) {
                        if (nsaVar.getClosestTab() != 8 && nsaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        t7Var2.setVisibility(i2);
                    }
                    t7 t7Var3 = nsaVar.y0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = nsaVar.z0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = nsaVar.w0;
                    if (t7Var5 != null) {
                        if (nsaVar.getClosestTab() != 8 && nsaVar.getClosestTab() != 13) {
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
                    nsaVar.e1 = false;
                    bm.g3(new wea(this, (byte) 7), 20L);
                } else {
                    nsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
