package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class eh2 extends g96 {
    public final byte I;
    public final Object J;

    public eh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(dj2 dj2Var, re9 re9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(dj2Var, re9Var, v4Var);
                if (!((xk4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(dj2Var, re9Var, v4Var);
                if (((lqc) obj).W) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(dj2Var, re9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(re9 re9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((fhc) obj).i3) {
                    return pl.q.y;
                }
                return super.V0(re9Var);
            case 8:
                if (((l8c) obj).i3) {
                    return pl.q.y;
                }
                return super.V0(re9Var);
            default:
                return super.V0(re9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                j67 j67Var = ((k67) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                j67Var.setTranslationY(pl.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, dj2 dj2Var, re9 re9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((kj4) obj).K.i()) {
                    i = 0;
                }
                return super.l0(i, dj2Var, re9Var);
            case 4:
                za9 za9Var = (za9) obj;
                su suVar = za9Var.b;
                if (i < 0 && za9Var.C0 != 0.0f) {
                    float pullingLeftProgress = za9Var.getPullingLeftProgress();
                    za9Var.C0 += i;
                    float pullingLeftProgress2 = za9Var.getPullingLeftProgress();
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
                            suVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f2 = za9Var.C0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        za9Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    fu fuVar = za9Var.T;
                    if (fuVar != null) {
                        fuVar.invalidate();
                    }
                    suVar.invalidate();
                }
                int l0 = super.l0(i, dj2Var, re9Var);
                if (i > 0 && l0 == 0 && suVar.getScrollState() == 1 && za9Var.n()) {
                    ValueAnimator valueAnimator = za9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        za9Var.z0.cancel();
                    }
                    int i2 = (za9Var.getPullingLeftProgress() > 1.0f ? 1 : (za9Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    za9Var.C0 = (i * f) + za9Var.C0;
                    float pullingLeftProgress3 = za9Var.getPullingLeftProgress();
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
                            suVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    fu fuVar2 = za9Var.T;
                    if (fuVar2 != null) {
                        fuVar2.invalidate();
                    }
                    suVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, dj2Var, re9Var);
        }
    }

    @Override
    public final int n0(int i, dj2 dj2Var, re9 re9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                rh2 rh2Var = (rh2) obj;
                if (!rh2Var.R && rh2Var.O == 0 && rh2Var.F.size() == 0) {
                    return 0;
                }
                return super.n0(i, dj2Var, re9Var);
            case 5:
                tra traVar = (tra) obj;
                if (i > 0 && traVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((traVar.getHeight() - traVar.V) * 0.5f)));
                        float p = traVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - traVar.V)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, dj2Var, re9Var);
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
                return super.n0(i, dj2Var, re9Var);
            default:
                return super.n0(i, dj2Var, re9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, re9 re9Var, int i) {
        switch (this.I) {
            case 1:
                dj4 dj4Var = new dj4(this, recyclerView.getContext());
                dj4Var.a = i;
                v0(dj4Var);
                return;
            case 9:
                gqc gqcVar = new gqc(this, recyclerView.getContext());
                gqcVar.a = i;
                v0(gqcVar);
                return;
            default:
                super.u0(recyclerView, re9Var, i);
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
    public final void y0(re9 re9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(re9Var, iArr);
                return;
        }
    }

    public eh2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public eh2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public eh2(fhc fhcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = fhcVar;
    }
}
