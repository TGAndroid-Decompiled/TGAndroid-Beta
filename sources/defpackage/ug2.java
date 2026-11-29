package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class ug2 extends v66 {
    public final byte I;
    public final Object J;

    public ug2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(vi2 vi2Var, ua9 ua9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(vi2Var, ua9Var, v4Var);
                if (!((xi4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(vi2Var, ua9Var, v4Var);
                if (((wlc) obj).W) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(vi2Var, ua9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(ua9 ua9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((scc) obj).i3) {
                    return hm.q.y;
                }
                return super.V0(ua9Var);
            case 8:
                if (((a4c) obj).i3) {
                    return hm.q.y;
                }
                return super.V0(ua9Var);
            default:
                return super.V0(ua9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                y37 y37Var = ((z37) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                y37Var.setTranslationY(hm.L(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, vi2 vi2Var, ua9 ua9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((kh4) obj).K.i()) {
                    i = 0;
                }
                return super.l0(i, vi2Var, ua9Var);
            case 4:
                x69 x69Var = (x69) obj;
                fv fvVar = x69Var.b;
                if (i < 0 && x69Var.C0 != 0.0f) {
                    float pullingLeftProgress = x69Var.getPullingLeftProgress();
                    x69Var.C0 += i;
                    float pullingLeftProgress2 = x69Var.getPullingLeftProgress();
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
                            fvVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f2 = x69Var.C0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        x69Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    su suVar = x69Var.T;
                    if (suVar != null) {
                        suVar.invalidate();
                    }
                    fvVar.invalidate();
                }
                int l0 = super.l0(i, vi2Var, ua9Var);
                if (i > 0 && l0 == 0 && fvVar.getScrollState() == 1 && x69Var.n()) {
                    ValueAnimator valueAnimator = x69Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        x69Var.z0.cancel();
                    }
                    int i2 = (x69Var.getPullingLeftProgress() > 1.0f ? 1 : (x69Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    x69Var.C0 = (i * f) + x69Var.C0;
                    float pullingLeftProgress3 = x69Var.getPullingLeftProgress();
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
                            fvVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    su suVar2 = x69Var.T;
                    if (suVar2 != null) {
                        suVar2.invalidate();
                    }
                    fvVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, vi2Var, ua9Var);
        }
    }

    @Override
    public final int n0(int i, vi2 vi2Var, ua9 ua9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                hh2 hh2Var = (hh2) obj;
                if (!hh2Var.R && hh2Var.O == 0 && hh2Var.F.size() == 0) {
                    return 0;
                }
                return super.n0(i, vi2Var, ua9Var);
            case 5:
                rna rnaVar = (rna) obj;
                if (i > 0 && rnaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((rnaVar.getHeight() - rnaVar.V) * 0.5f)));
                        float p = rnaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - rnaVar.V)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, vi2Var, ua9Var);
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
                return super.n0(i, vi2Var, ua9Var);
            default:
                return super.n0(i, vi2Var, ua9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        switch (this.I) {
            case 1:
                dh4 dh4Var = new dh4(this, recyclerView.getContext());
                dh4Var.a = i;
                v0(dh4Var);
                return;
            case 9:
                rlc rlcVar = new rlc(this, recyclerView.getContext());
                rlcVar.a = i;
                v0(rlcVar);
                return;
            default:
                super.u0(recyclerView, ua9Var, i);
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
    public final void y0(ua9 ua9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(ua9Var, iArr);
                return;
        }
    }

    public ug2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public ug2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public ug2(scc sccVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = sccVar;
    }
}
