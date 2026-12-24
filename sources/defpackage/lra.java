package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class lra extends ps0 {
    public final kua I;

    public lra(kua kuaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.I = kuaVar;
    }

    @Override
    public final boolean c(fc7 fc7Var) {
        char c;
        kua kuaVar = this.I;
        SparseArray[] sparseArrayArr = kuaVar.P0;
        if (fc7.E0(fc7Var.k) == kuaVar.Z0) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(fc7 fc7Var) {
        char c;
        int i;
        int i2;
        kua kuaVar = this.I;
        ArrayList arrayList = kuaVar.B0;
        SparseArray[] sparseArrayArr = kuaVar.P0;
        if (fc7Var != null) {
            if (fc7.E0(fc7Var.k) == kuaVar.Z0) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(fc7Var.i1(), fc7Var);
                    if (!fc7Var.s(null, false)) {
                        kuaVar.Q0++;
                    }
                    if (!kuaVar.o1) {
                        bm.x1(kuaVar.h1.getParentActivity().getCurrentFocus());
                        t7 t7Var = kuaVar.W;
                        int i3 = 8;
                        if (kuaVar.Q0 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        t7Var.setVisibility(i);
                        t7 t7Var2 = kuaVar.i0;
                        if (t7Var2 != null) {
                            if (kuaVar.getClosestTab() != 8 && kuaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            t7Var2.setVisibility(i2);
                        }
                        t7 t7Var3 = kuaVar.j0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = kuaVar.k0;
                        if (t7Var4 != null) {
                            t7Var4.setVisibility(8);
                        }
                        t7 t7Var5 = kuaVar.h0;
                        if (t7Var5 != null) {
                            if (kuaVar.getClosestTab() != 8 && kuaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            t7Var5.setVisibility(i3);
                        }
                        kuaVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        kuaVar.R0 = false;
                        kuaVar.r1(true);
                    } else {
                        kuaVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(fc7 fc7Var) {
        char c;
        int i;
        int i2;
        kua kuaVar = this.I;
        ArrayList arrayList = kuaVar.B0;
        SparseArray[] sparseArrayArr = kuaVar.P0;
        if (fc7Var != null) {
            if (fc7.E0(fc7Var.k) == kuaVar.Z0) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0) {
                sparseArrayArr[c].remove(fc7Var.i1());
                if (!fc7Var.s(null, false)) {
                    kuaVar.Q0--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    bm.x1(kuaVar.h1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    t7 t7Var = kuaVar.W;
                    int i3 = 8;
                    if (kuaVar.Q0 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    t7Var.setVisibility(i);
                    t7 t7Var2 = kuaVar.i0;
                    if (t7Var2 != null) {
                        if (kuaVar.getClosestTab() != 8 && kuaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        t7Var2.setVisibility(i2);
                    }
                    t7 t7Var3 = kuaVar.j0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = kuaVar.k0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = kuaVar.h0;
                    if (t7Var5 != null) {
                        if (kuaVar.getClosestTab() != 8 && kuaVar.getClosestTab() != 13) {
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
                    kuaVar.R0 = false;
                    bm.h3(new jha(this, (byte) 6), 20L);
                } else {
                    kuaVar.p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                }
                j();
                return true;
            }
        }
        return false;
    }

    @Override
    public final int getStartedTrackingX() {
        return this.I.l1;
    }
}
