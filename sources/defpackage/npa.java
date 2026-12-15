package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class npa extends ts0 {
    public final tsa H;

    public npa(tsa tsaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = tsaVar;
    }

    @Override
    public final boolean c(db7 db7Var) {
        char c;
        tsa tsaVar = this.H;
        SparseArray[] sparseArrayArr = tsaVar.c1;
        if (db7.B0(db7Var.k) == tsaVar.m1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(db7 db7Var) {
        char c;
        int i;
        int i2;
        tsa tsaVar = this.H;
        ArrayList arrayList = tsaVar.Q0;
        SparseArray[] sparseArrayArr = tsaVar.c1;
        if (db7Var != null) {
            if (db7.B0(db7Var.k) == tsaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(db7Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(db7Var.f1(), db7Var);
                    if (!db7Var.s(null, false)) {
                        tsaVar.d1++;
                    }
                    if (!tsaVar.F1) {
                        bm.w1(tsaVar.y1.getParentActivity().getCurrentFocus());
                        t7 t7Var = tsaVar.o0;
                        int i3 = 8;
                        if (tsaVar.d1 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        t7Var.setVisibility(i);
                        t7 t7Var2 = tsaVar.x0;
                        if (t7Var2 != null) {
                            if (tsaVar.getClosestTab() != 8 && tsaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            t7Var2.setVisibility(i2);
                        }
                        t7 t7Var3 = tsaVar.y0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = tsaVar.z0;
                        if (t7Var4 != null) {
                            t7Var4.setVisibility(8);
                        }
                        t7 t7Var5 = tsaVar.w0;
                        if (t7Var5 != null) {
                            if (tsaVar.getClosestTab() != 8 && tsaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            t7Var5.setVisibility(i3);
                        }
                        tsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        tsaVar.e1 = false;
                        tsaVar.p1(true);
                    } else {
                        tsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(db7 db7Var) {
        char c;
        int i;
        int i2;
        int i3;
        tsa tsaVar = this.H;
        ArrayList arrayList = tsaVar.Q0;
        SparseArray[] sparseArrayArr = tsaVar.c1;
        if (db7Var != null) {
            if (db7.B0(db7Var.k) == tsaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0) {
                sparseArrayArr[c].remove(db7Var.f1());
                if (!db7Var.s(null, false)) {
                    tsaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    bm.w1(tsaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    t7 t7Var = tsaVar.o0;
                    if (tsaVar.d1 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    t7Var.setVisibility(i);
                    t7 t7Var2 = tsaVar.x0;
                    if (t7Var2 != null) {
                        if (tsaVar.getClosestTab() != 8 && tsaVar.getClosestTab() != 13) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                        t7Var2.setVisibility(i3);
                    }
                    t7 t7Var3 = tsaVar.y0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = tsaVar.z0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = tsaVar.w0;
                    if (t7Var5 != null) {
                        if (tsaVar.getClosestTab() != 8 && tsaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        t7Var5.setVisibility(i2);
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
                    tsaVar.e1 = false;
                    bm.g3(new bfa(this, (byte) 8), 20L);
                } else {
                    tsaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
