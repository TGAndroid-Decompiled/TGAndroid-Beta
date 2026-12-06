package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class jh2 extends l96 {
    public final byte I;
    public final Object J;

    public jh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(ij2 ij2Var, bf9 bf9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(ij2Var, bf9Var, v4Var);
                if (!((zk4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(ij2Var, bf9Var, v4Var);
                if (((sqc) obj).W) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(ij2Var, bf9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(bf9 bf9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((mhc) obj).j3) {
                    return ul.q.y;
                }
                return super.V0(bf9Var);
            case 8:
                if (((r8c) obj).j3) {
                    return ul.q.y;
                }
                return super.V0(bf9Var);
            default:
                return super.V0(bf9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                p67 p67Var = ((q67) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                p67Var.setTranslationY(ul.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, ij2 ij2Var, bf9 bf9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((nj4) obj).K.g()) {
                    i = 0;
                }
                return super.l0(i, ij2Var, bf9Var);
            case 4:
                ib9 ib9Var = (ib9) obj;
                xu xuVar = ib9Var.b;
                if (i < 0 && ib9Var.C0 != 0.0f) {
                    float pullingLeftProgress = ib9Var.getPullingLeftProgress();
                    ib9Var.C0 += i;
                    float pullingLeftProgress2 = ib9Var.getPullingLeftProgress();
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
                            xuVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f2 = ib9Var.C0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        ib9Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    ku kuVar = ib9Var.T;
                    if (kuVar != null) {
                        kuVar.invalidate();
                    }
                    xuVar.invalidate();
                }
                int l0 = super.l0(i, ij2Var, bf9Var);
                if (i > 0 && l0 == 0 && xuVar.getScrollState() == 1 && ib9Var.n()) {
                    ValueAnimator valueAnimator = ib9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ib9Var.z0.cancel();
                    }
                    int i2 = (ib9Var.getPullingLeftProgress() > 1.0f ? 1 : (ib9Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    ib9Var.C0 = (i * f) + ib9Var.C0;
                    float pullingLeftProgress3 = ib9Var.getPullingLeftProgress();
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
                            xuVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    ku kuVar2 = ib9Var.T;
                    if (kuVar2 != null) {
                        kuVar2.invalidate();
                    }
                    xuVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, ij2Var, bf9Var);
        }
    }

    @Override
    public final int n0(int i, ij2 ij2Var, bf9 bf9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                wh2 wh2Var = (wh2) obj;
                if (!wh2Var.R && wh2Var.O == 0 && wh2Var.F.size() == 0) {
                    return 0;
                }
                return super.n0(i, ij2Var, bf9Var);
            case 5:
                gsa gsaVar = (gsa) obj;
                if (i > 0 && gsaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((gsaVar.getHeight() - gsaVar.V) * 0.5f)));
                        float p = gsaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - gsaVar.V)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, ij2Var, bf9Var);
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
                return super.n0(i, ij2Var, bf9Var);
            default:
                return super.n0(i, ij2Var, bf9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        switch (this.I) {
            case 1:
                gj4 gj4Var = new gj4(this, recyclerView.getContext());
                gj4Var.a = i;
                v0(gj4Var);
                return;
            case 9:
                nqc nqcVar = new nqc(this, recyclerView.getContext());
                nqcVar.a = i;
                v0(nqcVar);
                return;
            default:
                super.u0(recyclerView, bf9Var, i);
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
    public final void y0(bf9 bf9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(bf9Var, iArr);
                return;
        }
    }

    public jh2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public jh2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public jh2(mhc mhcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = mhcVar;
    }
}
