package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class bk2 extends bi6 {
    public final byte I;
    public final Object J;

    public bk2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(cm2 cm2Var, so9 so9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(cm2Var, so9Var, v4Var);
                if (!((nq4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(cm2Var, so9Var, v4Var);
                if (((n4d) obj).c0) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(cm2Var, so9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(so9 so9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((ptc) obj).l3) {
                    return cn.q.y;
                }
                return super.V0(so9Var);
            case 8:
                if (((mkc) obj).l3) {
                    return cn.q.y;
                }
                return super.V0(so9Var);
            default:
                return super.V0(so9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                we7 we7Var = ((xe7) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                we7Var.setTranslationY(cn.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, cm2 cm2Var, so9 so9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((ap4) obj).N.h()) {
                    i = 0;
                }
                return super.l0(i, cm2Var, so9Var);
            case 4:
                bl9 bl9Var = (bl9) obj;
                ew ewVar = bl9Var.b;
                if (i < 0 && bl9Var.F0 != 0.0f) {
                    float pullingLeftProgress = bl9Var.getPullingLeftProgress();
                    bl9Var.F0 += i;
                    float pullingLeftProgress2 = bl9Var.getPullingLeftProgress();
                    if (pullingLeftProgress > 1.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (pullingLeftProgress2 > 1.0f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z2 != z3) {
                        try {
                            ewVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f2 = bl9Var.F0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        bl9Var.F0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    xfa xfaVar = bl9Var.W;
                    if (xfaVar != null) {
                        xfaVar.invalidate();
                    }
                    ewVar.invalidate();
                }
                int l0 = super.l0(i, cm2Var, so9Var);
                if (i > 0 && l0 == 0 && ewVar.getScrollState() == 1 && bl9Var.n()) {
                    ValueAnimator valueAnimator = bl9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        bl9Var.C0.cancel();
                    }
                    int i2 = (bl9Var.getPullingLeftProgress() > 1.0f ? 1 : (bl9Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    bl9Var.F0 = (i * f) + bl9Var.F0;
                    float pullingLeftProgress3 = bl9Var.getPullingLeftProgress();
                    if (i2 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (pullingLeftProgress3 > 1.0f) {
                        z4 = true;
                    }
                    if (z != z4) {
                        try {
                            ewVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    xfa xfaVar2 = bl9Var.W;
                    if (xfaVar2 != null) {
                        xfaVar2.invalidate();
                    }
                    ewVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, cm2Var, so9Var);
        }
    }

    @Override
    public final int n0(int i, cm2 cm2Var, so9 so9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                ok2 ok2Var = (ok2) obj;
                if (!ok2Var.U && ok2Var.R == 0 && ok2Var.I.size() == 0) {
                    return 0;
                }
                return super.n0(i, cm2Var, so9Var);
            case 5:
                s2b s2bVar = (s2b) obj;
                if (i > 0 && s2bVar.R != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((s2bVar.getHeight() - s2bVar.b0) * 0.5f)));
                        float p = s2bVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - s2bVar.b0)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, cm2Var, so9Var);
                            i2 += n0;
                            if (n0 < min) {
                                return i2;
                            }
                        } else {
                            return i2;
                        }
                    }
                    return i2;
                }
                return super.n0(i, cm2Var, so9Var);
            default:
                return super.n0(i, cm2Var, so9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        switch (this.I) {
            case 1:
                so4 so4Var = new so4(this, recyclerView.getContext());
                so4Var.a = i;
                v0(so4Var);
                return;
            case 9:
                i4d i4dVar = new i4d(this, recyclerView.getContext());
                i4dVar.a = i;
                v0(i4dVar);
                return;
            default:
                super.u0(recyclerView, so9Var, i);
                return;
        }
    }

    @Override
    public final boolean x0() {
        switch (this.I) {
            case 1:
                return true;
            case 2:
            case 3:
            case 6:
                return false;
            case 4:
            case 5:
            default:
                return super.x0();
        }
    }

    @Override
    public final void y0(so9 so9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(so9Var, iArr);
                return;
        }
    }

    public bk2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public bk2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public bk2(ptc ptcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = ptcVar;
    }
}
