package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class vja extends kr0 {
    public final yma H;

    public vja(yma ymaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = ymaVar;
    }

    @Override
    public final boolean c(a77 a77Var) {
        char c;
        yma ymaVar = this.H;
        SparseArray[] sparseArrayArr = ymaVar.c1;
        if (a77.B0(a77Var.k) == ymaVar.m1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(a77 a77Var) {
        char c;
        int i;
        int i2;
        yma ymaVar = this.H;
        ArrayList arrayList = ymaVar.Q0;
        SparseArray[] sparseArrayArr = ymaVar.c1;
        if (a77Var != null) {
            if (a77.B0(a77Var.k) == ymaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(a77Var.e1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(a77Var.e1(), a77Var);
                    if (!a77Var.s(null, false)) {
                        ymaVar.d1++;
                    }
                    if (!ymaVar.F1) {
                        hl.u1(ymaVar.y1.getParentActivity().getCurrentFocus());
                        r7 r7Var = ymaVar.o0;
                        int i3 = 8;
                        if (ymaVar.d1 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        r7Var.setVisibility(i);
                        r7 r7Var2 = ymaVar.x0;
                        if (r7Var2 != null) {
                            if (ymaVar.getClosestTab() != 8 && ymaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            r7Var2.setVisibility(i2);
                        }
                        r7 r7Var3 = ymaVar.y0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = ymaVar.z0;
                        if (r7Var4 != null) {
                            r7Var4.setVisibility(8);
                        }
                        r7 r7Var5 = ymaVar.w0;
                        if (r7Var5 != null) {
                            if (ymaVar.getClosestTab() != 8 && ymaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            r7Var5.setVisibility(i3);
                        }
                        ymaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
                        AnimatorSet animatorSet = new AnimatorSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            View view = (View) arrayList.get(i4);
                            hl.y(view);
                            arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.1f, 1.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        animatorSet.setDuration(250L);
                        animatorSet.start();
                        ymaVar.e1 = false;
                        ymaVar.l1(true);
                    } else {
                        ymaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(a77 a77Var) {
        char c;
        int i;
        int i2;
        yma ymaVar = this.H;
        ArrayList arrayList = ymaVar.Q0;
        SparseArray[] sparseArrayArr = ymaVar.c1;
        if (a77Var != null) {
            if (a77.B0(a77Var.k) == ymaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0) {
                sparseArrayArr[c].remove(a77Var.e1());
                if (!a77Var.s(null, false)) {
                    ymaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    hl.u1(ymaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    r7 r7Var = ymaVar.o0;
                    int i3 = 8;
                    if (ymaVar.d1 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    r7Var.setVisibility(i);
                    r7 r7Var2 = ymaVar.x0;
                    if (r7Var2 != null) {
                        if (ymaVar.getClosestTab() != 8 && ymaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        r7Var2.setVisibility(i2);
                    }
                    r7 r7Var3 = ymaVar.y0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = ymaVar.z0;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(8);
                    }
                    r7 r7Var5 = ymaVar.w0;
                    if (r7Var5 != null) {
                        if (ymaVar.getClosestTab() != 8 && ymaVar.getClosestTab() != 13) {
                            i3 = 0;
                        }
                        r7Var5.setVisibility(i3);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        View view = (View) arrayList.get(i4);
                        hl.y(view);
                        arrayList2.add(ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.1f));
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    ymaVar.e1 = false;
                    hl.e3(new q0a(this, (byte) 22), 20L);
                } else {
                    ymaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
