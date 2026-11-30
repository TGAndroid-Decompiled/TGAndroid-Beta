package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class oia extends kr0 {
    public final sla H;

    public oia(sla slaVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = slaVar;
    }

    @Override
    public final boolean c(y57 y57Var) {
        char c;
        sla slaVar = this.H;
        SparseArray[] sparseArrayArr = slaVar.c1;
        if (y57.B0(y57Var.k) == slaVar.m1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(y57 y57Var) {
        char c;
        int i;
        int i2;
        sla slaVar = this.H;
        ArrayList arrayList = slaVar.Q0;
        SparseArray[] sparseArrayArr = slaVar.c1;
        if (y57Var != null) {
            if (y57.B0(y57Var.k) == slaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(y57Var.e1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(y57Var.e1(), y57Var);
                    if (!y57Var.s(null, false)) {
                        slaVar.d1++;
                    }
                    if (!slaVar.F1) {
                        gl.u1(slaVar.y1.getParentActivity().getCurrentFocus());
                        r7 r7Var = slaVar.o0;
                        int i3 = 8;
                        if (slaVar.d1 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        r7Var.setVisibility(i);
                        r7 r7Var2 = slaVar.x0;
                        if (r7Var2 != null) {
                            if (slaVar.getClosestTab() != 8 && slaVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            r7Var2.setVisibility(i2);
                        }
                        r7 r7Var3 = slaVar.y0;
                        if (r7Var3 != null) {
                            r7Var3.setVisibility(8);
                        }
                        r7 r7Var4 = slaVar.z0;
                        if (r7Var4 != null) {
                            r7Var4.setVisibility(8);
                        }
                        r7 r7Var5 = slaVar.w0;
                        if (r7Var5 != null) {
                            if (slaVar.getClosestTab() != 8 && slaVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            r7Var5.setVisibility(i3);
                        }
                        slaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        slaVar.e1 = false;
                        slaVar.l1(true);
                    } else {
                        slaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(y57 y57Var) {
        char c;
        int i;
        int i2;
        sla slaVar = this.H;
        ArrayList arrayList = slaVar.Q0;
        SparseArray[] sparseArrayArr = slaVar.c1;
        if (y57Var != null) {
            if (y57.B0(y57Var.k) == slaVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0) {
                sparseArrayArr[c].remove(y57Var.e1());
                if (!y57Var.s(null, false)) {
                    slaVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    gl.u1(slaVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    r7 r7Var = slaVar.o0;
                    int i3 = 8;
                    if (slaVar.d1 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    r7Var.setVisibility(i);
                    r7 r7Var2 = slaVar.x0;
                    if (r7Var2 != null) {
                        if (slaVar.getClosestTab() != 8 && slaVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        r7Var2.setVisibility(i2);
                    }
                    r7 r7Var3 = slaVar.y0;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                    }
                    r7 r7Var4 = slaVar.z0;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(8);
                    }
                    r7 r7Var5 = slaVar.w0;
                    if (r7Var5 != null) {
                        if (slaVar.getClosestTab() != 8 && slaVar.getClosestTab() != 13) {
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
                    slaVar.e1 = false;
                    gl.e3(new jz9(this, (byte) 22), 20L);
                } else {
                    slaVar.j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
