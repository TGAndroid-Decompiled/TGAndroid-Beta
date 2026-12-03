package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class pla extends hs0 {
    public final toa H;

    public pla(toa toaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = toaVar;
    }

    @Override
    public final boolean c(s87 s87Var) {
        char c;
        toa toaVar = this.H;
        SparseArray[] sparseArrayArr = toaVar.c1;
        if (s87.B0(s87Var.k) == toaVar.m1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(s87Var.e1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(s87 s87Var) {
        char c;
        int i;
        int i2;
        toa toaVar = this.H;
        ArrayList arrayList = toaVar.Q0;
        SparseArray[] sparseArrayArr = toaVar.c1;
        if (s87Var != null) {
            if (s87.B0(s87Var.k) == toaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(s87Var.e1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(s87Var.e1(), s87Var);
                    if (!s87Var.s(null, false)) {
                        toaVar.d1++;
                    }
                    if (!toaVar.F1) {
                        ol.u1(toaVar.y1.getParentActivity().getCurrentFocus());
                        r7 r7Var = toaVar.o0;
                        int i3 = 8;
                        if (toaVar.d1 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        r7Var.setVisibility(i);
                        r7 r7Var2 = toaVar.x0;
                        if (r7Var2 != null) {
                            if (toaVar.getClosestTab() != 8 && toaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            r7Var2.setVisibility(i2);
                        }
                        r7 r7Var3 = toaVar.y0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = toaVar.z0;
                        if (r7Var4 != null) {
                            r7Var4.setVisibility(8);
                        }
                        r7 r7Var5 = toaVar.w0;
                        if (r7Var5 != null) {
                            if (toaVar.getClosestTab() != 8 && toaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            r7Var5.setVisibility(i3);
                        }
                        toaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            View view = (View) arrayList.get(i4);
                            ol.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        toaVar.e1 = false;
                        toaVar.l1(true);
                    } else {
                        toaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(s87 s87Var) {
        char c;
        int i;
        int i2;
        toa toaVar = this.H;
        ArrayList arrayList = toaVar.Q0;
        SparseArray[] sparseArrayArr = toaVar.c1;
        if (s87Var != null) {
            if (s87.B0(s87Var.k) == toaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(s87Var.e1()) >= 0) {
                sparseArrayArr[c].remove(s87Var.e1());
                if (!s87Var.s(null, false)) {
                    toaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    ol.u1(toaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    r7 r7Var = toaVar.o0;
                    int i3 = 8;
                    if (toaVar.d1 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    r7Var.setVisibility(i);
                    r7 r7Var2 = toaVar.x0;
                    if (r7Var2 != null) {
                        if (toaVar.getClosestTab() != 8 && toaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        r7Var2.setVisibility(i2);
                    }
                    r7 r7Var3 = toaVar.y0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = toaVar.z0;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(8);
                    }
                    r7 r7Var5 = toaVar.w0;
                    if (r7Var5 != null) {
                        if (toaVar.getClosestTab() != 8 && toaVar.getClosestTab() != 13) {
                            i3 = 0;
                        }
                        r7Var5.setVisibility(i3);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        View view = (View) arrayList.get(i4);
                        ol.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    toaVar.e1 = false;
                    ol.e3(new e1a(this, (byte) 25), 20L);
                } else {
                    toaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
