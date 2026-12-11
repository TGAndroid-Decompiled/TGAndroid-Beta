package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class mh2 extends pa6 {
    public final byte I;
    public final Object J;

    public mh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(mj2 mj2Var, wf9 wf9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(mj2Var, wf9Var, v4Var);
                if (!((dl4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(mj2Var, wf9Var, v4Var);
                if (((brc) obj).W) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(mj2Var, wf9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(wf9 wf9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((whc) obj).j3) {
                    return am.q.y;
                }
                return super.V0(wf9Var);
            case 8:
                if (((f9c) obj).j3) {
                    return am.q.y;
                }
                return super.V0(wf9Var);
            default:
                return super.V0(wf9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                h77 h77Var = ((i77) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                h77Var.setTranslationY(am.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, mj2 mj2Var, wf9 wf9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((rj4) obj).K.g()) {
                    i = 0;
                }
                return super.l0(i, mj2Var, wf9Var);
            case 4:
                ec9 ec9Var = (ec9) obj;
                bv bvVar = ec9Var.b;
                if (i < 0 && ec9Var.C0 != 0.0f) {
                    float pullingLeftProgress = ec9Var.getPullingLeftProgress();
                    ec9Var.C0 += i;
                    float pullingLeftProgress2 = ec9Var.getPullingLeftProgress();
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
                            bvVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f2 = ec9Var.C0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        ec9Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    f6a f6aVar = ec9Var.T;
                    if (f6aVar != null) {
                        f6aVar.invalidate();
                    }
                    bvVar.invalidate();
                }
                int l0 = super.l0(i, mj2Var, wf9Var);
                if (i > 0 && l0 == 0 && bvVar.getScrollState() == 1 && ec9Var.n()) {
                    ValueAnimator valueAnimator = ec9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ec9Var.z0.cancel();
                    }
                    int i2 = (ec9Var.getPullingLeftProgress() > 1.0f ? 1 : (ec9Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    ec9Var.C0 = (i * f) + ec9Var.C0;
                    float pullingLeftProgress3 = ec9Var.getPullingLeftProgress();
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
                            bvVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    f6a f6aVar2 = ec9Var.T;
                    if (f6aVar2 != null) {
                        f6aVar2.invalidate();
                    }
                    bvVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, mj2Var, wf9Var);
        }
    }

    @Override
    public final int n0(int i, mj2 mj2Var, wf9 wf9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                zh2 zh2Var = (zh2) obj;
                if (!zh2Var.R && zh2Var.O == 0 && zh2Var.F.size() == 0) {
                    return 0;
                }
                return super.n0(i, mj2Var, wf9Var);
            case 5:
                vsa vsaVar = (vsa) obj;
                if (i > 0 && vsaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((vsaVar.getHeight() - vsaVar.V) * 0.5f)));
                        float p = vsaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - vsaVar.V)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, mj2Var, wf9Var);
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
                return super.n0(i, mj2Var, wf9Var);
            default:
                return super.n0(i, mj2Var, wf9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, wf9 wf9Var, int i) {
        switch (this.I) {
            case 1:
                kj4 kj4Var = new kj4(this, recyclerView.getContext());
                kj4Var.a = i;
                v0(kj4Var);
                return;
            case 9:
                wqc wqcVar = new wqc(this, recyclerView.getContext());
                wqcVar.a = i;
                v0(wqcVar);
                return;
            default:
                super.u0(recyclerView, wf9Var, i);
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
    public final void y0(wf9 wf9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(wf9Var, iArr);
                return;
        }
    }

    public mh2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public mh2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public mh2(whc whcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = whcVar;
    }
}
