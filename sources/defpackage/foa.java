package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class foa extends ss0 {
    public final kra H;

    public foa(kra kraVar, Context context, e eVar, long j) {
        super(context, eVar, j);
        this.H = kraVar;
    }

    @Override
    public final boolean c(pa7 pa7Var) {
        char c;
        kra kraVar = this.H;
        SparseArray[] sparseArrayArr = kraVar.c1;
        if (pa7.B0(pa7Var.k) == kraVar.m1) {
            c = 0;
        } else {
            c = 1;
        }
        if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e(pa7 pa7Var) {
        char c;
        int i;
        int i2;
        kra kraVar = this.H;
        ArrayList arrayList = kraVar.Q0;
        SparseArray[] sparseArrayArr = kraVar.c1;
        if (pa7Var != null) {
            if (pa7.B0(pa7Var.k) == kraVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) < 0) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                    sparseArrayArr[c].put(pa7Var.f1(), pa7Var);
                    if (!pa7Var.s(null, false)) {
                        kraVar.d1++;
                    }
                    if (!kraVar.F1) {
                        bm.w1(kraVar.y1.getParentActivity().getCurrentFocus());
                        t7 t7Var = kraVar.o0;
                        int i3 = 8;
                        if (kraVar.d1 == 0) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        t7Var.setVisibility(i);
                        t7 t7Var2 = kraVar.x0;
                        if (t7Var2 != null) {
                            if (kraVar.getClosestTab() != 8 && kraVar.getClosestTab() != 13) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            t7Var2.setVisibility(i2);
                        }
                        t7 t7Var3 = kraVar.y0;
                        if (t7Var3 != null) {
                            t7Var3.setVisibility(8);
                        }
                        t7 t7Var4 = kraVar.z0;
                        if (t7Var4 != null) {
                            t7Var4.setVisibility(8);
                        }
                        t7 t7Var5 = kraVar.w0;
                        if (t7Var5 != null) {
                            if (kraVar.getClosestTab() != 8 && kraVar.getClosestTab() != 13) {
                                i3 = 0;
                            }
                            t7Var5.setVisibility(i3);
                        }
                        kraVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), false);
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
                        kraVar.e1 = false;
                        kraVar.p1(true);
                    } else {
                        kraVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    }
                    j();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean g(pa7 pa7Var) {
        char c;
        int i;
        int i2;
        kra kraVar = this.H;
        ArrayList arrayList = kraVar.Q0;
        SparseArray[] sparseArrayArr = kraVar.c1;
        if (pa7Var != null) {
            if (pa7.B0(pa7Var.k) == kraVar.m1) {
                c = 0;
            } else {
                c = 1;
            }
            if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0) {
                sparseArrayArr[c].remove(pa7Var.f1());
                if (!pa7Var.s(null, false)) {
                    kraVar.d1--;
                }
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    bm.w1(kraVar.y1.getParentActivity().getCurrentFocus());
                    sparseArrayArr[0].clear();
                    sparseArrayArr[1].clear();
                    t7 t7Var = kraVar.o0;
                    int i3 = 8;
                    if (kraVar.d1 == 0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    t7Var.setVisibility(i);
                    t7 t7Var2 = kraVar.x0;
                    if (t7Var2 != null) {
                        if (kraVar.getClosestTab() != 8 && kraVar.getClosestTab() != 13) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        t7Var2.setVisibility(i2);
                    }
                    t7 t7Var3 = kraVar.y0;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                    }
                    t7 t7Var4 = kraVar.z0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = kraVar.w0;
                    if (t7Var5 != null) {
                        if (kraVar.getClosestTab() != 8 && kraVar.getClosestTab() != 13) {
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
                    kraVar.e1 = false;
                    bm.g3(new jea(this, (byte) 6), 20L);
                } else {
                    kraVar.n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
