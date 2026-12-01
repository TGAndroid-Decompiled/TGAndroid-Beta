package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ala extends vr0 {
    public final eoa H;

    public ala(eoa eoaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = eoaVar;
    }

    @Override
    public final boolean c(a87 a87Var) {
        char c;
        eoa eoaVar = this.H;
        SparseArray[] sparseArrayArr = eoaVar.c1;
        if (a87.B0(a87Var.k) == eoaVar.m1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(a87 a87Var) {
        char c;
        int i;
        int i2;
        eoa eoaVar = this.H;
        ArrayList arrayList = eoaVar.Q0;
        SparseArray[] sparseArrayArr = eoaVar.c1;
        if (a87Var != null) {
            if (a87.B0(a87Var.k) == eoaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(a87Var.e1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(a87Var.e1(), a87Var);
                    if (!a87Var.s(null, false)) {
                        eoaVar.d1++;
                    }
                    if (!eoaVar.F1) {
                        gl.u1(eoaVar.y1.getParentActivity().getCurrentFocus());
                        r7 r7Var = eoaVar.o0;
                        int i3 = 8;
                        if (eoaVar.d1 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        r7Var.setVisibility(i);
                        r7 r7Var2 = eoaVar.x0;
                        if (r7Var2 != null) {
                            if (eoaVar.getClosestTab() != 8 && eoaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            r7Var2.setVisibility(i2);
                        }
                        r7 r7Var3 = eoaVar.y0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = eoaVar.z0;
                        if (r7Var4 != null) {
                            r7Var4.setVisibility(8);
                        }
                        r7 r7Var5 = eoaVar.w0;
                        if (r7Var5 != null) {
                            if (eoaVar.getClosestTab() != 8 && eoaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            r7Var5.setVisibility(i3);
                        }
                        eoaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            View view = (View) arrayList.get(i4);
                            gl.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        eoaVar.e1 = false;
                        eoaVar.l1(true);
                    } else {
                        eoaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(a87 a87Var) {
        char c;
        int i;
        int i2;
        eoa eoaVar = this.H;
        ArrayList arrayList = eoaVar.Q0;
        SparseArray[] sparseArrayArr = eoaVar.c1;
        if (a87Var != null) {
            if (a87.B0(a87Var.k) == eoaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0) {
                sparseArrayArr[c].remove(a87Var.e1());
                if (!a87Var.s(null, false)) {
                    eoaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    gl.u1(eoaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    r7 r7Var = eoaVar.o0;
                    int i3 = 8;
                    if (eoaVar.d1 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    r7Var.setVisibility(i);
                    r7 r7Var2 = eoaVar.x0;
                    if (r7Var2 != null) {
                        if (eoaVar.getClosestTab() != 8 && eoaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        r7Var2.setVisibility(i2);
                    }
                    r7 r7Var3 = eoaVar.y0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = eoaVar.z0;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(8);
                    }
                    r7 r7Var5 = eoaVar.w0;
                    if (r7Var5 != null) {
                        if (eoaVar.getClosestTab() != 8 && eoaVar.getClosestTab() != 13) {
                            i3 = 0;
                        }
                        r7Var5.setVisibility(i3);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        View view = (View) arrayList.get(i4);
                        gl.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    eoaVar.e1 = false;
                    gl.e3(new w0a(this, (byte) 24), 20L);
                } else {
                    eoaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
