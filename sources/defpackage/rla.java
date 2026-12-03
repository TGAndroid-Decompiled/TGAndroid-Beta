package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class rla extends is0 {
    public final uoa H;

    public rla(uoa uoaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = uoaVar;
    }

    @Override
    public final boolean c(u87 u87Var) {
        char c;
        uoa uoaVar = this.H;
        SparseArray[] sparseArrayArr = uoaVar.c1;
        if (u87.B0(u87Var.k) == uoaVar.m1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(u87 u87Var) {
        char c;
        int i;
        int i2;
        uoa uoaVar = this.H;
        ArrayList arrayList = uoaVar.Q0;
        SparseArray[] sparseArrayArr = uoaVar.c1;
        if (u87Var != null) {
            if (u87.B0(u87Var.k) == uoaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(u87Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(u87Var.f1(), u87Var);
                    if (!u87Var.s(null, false)) {
                        uoaVar.d1++;
                    }
                    if (!uoaVar.F1) {
                        pl.v1(uoaVar.y1.getParentActivity().getCurrentFocus());
                        r7 r7Var = uoaVar.o0;
                        int i3 = 8;
                        if (uoaVar.d1 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        r7Var.setVisibility(i);
                        r7 r7Var2 = uoaVar.x0;
                        if (r7Var2 != null) {
                            if (uoaVar.getClosestTab() != 8 && uoaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            r7Var2.setVisibility(i2);
                        }
                        r7 r7Var3 = uoaVar.y0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = uoaVar.z0;
                        if (r7Var4 != null) {
                            r7Var4.setVisibility(8);
                        }
                        r7 r7Var5 = uoaVar.w0;
                        if (r7Var5 != null) {
                            if (uoaVar.getClosestTab() != 8 && uoaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            r7Var5.setVisibility(i3);
                        }
                        uoaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            View view = (View) arrayList.get(i4);
                            pl.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        uoaVar.e1 = false;
                        uoaVar.p1(true);
                    } else {
                        uoaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(u87 u87Var) {
        char c;
        int i;
        int i2;
        uoa uoaVar = this.H;
        ArrayList arrayList = uoaVar.Q0;
        SparseArray[] sparseArrayArr = uoaVar.c1;
        if (u87Var != null) {
            if (u87.B0(u87Var.k) == uoaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0) {
                sparseArrayArr[c].remove(u87Var.f1());
                if (!u87Var.s(null, false)) {
                    uoaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    pl.v1(uoaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    r7 r7Var = uoaVar.o0;
                    int i3 = 8;
                    if (uoaVar.d1 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    r7Var.setVisibility(i);
                    r7 r7Var2 = uoaVar.x0;
                    if (r7Var2 != null) {
                        if (uoaVar.getClosestTab() != 8 && uoaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        r7Var2.setVisibility(i2);
                    }
                    r7 r7Var3 = uoaVar.y0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = uoaVar.z0;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(8);
                    }
                    r7 r7Var5 = uoaVar.w0;
                    if (r7Var5 != null) {
                        if (uoaVar.getClosestTab() != 8 && uoaVar.getClosestTab() != 13) {
                            i3 = 0;
                        }
                        r7Var5.setVisibility(i3);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        View view = (View) arrayList.get(i4);
                        pl.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    uoaVar.e1 = false;
                    pl.f3(new d1a(this, (byte) 26), 20L);
                } else {
                    uoaVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
