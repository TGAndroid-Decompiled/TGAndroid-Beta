package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class ih2 extends tb6 {
    public final byte I;
    public final Object J;

    public ih2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(ij2 ij2Var, hg9 hg9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(ij2Var, hg9Var, v4Var);
                if (!((mm4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(ij2Var, hg9Var, v4Var);
                if (((sff) obj).c0) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(ij2Var, hg9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(hg9 hg9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((t4f) obj).l3) {
                    return nm.q.y;
                }
                return super.V0(hg9Var);
            case 8:
                if (((awe) obj).l3) {
                    return nm.q.y;
                }
                return super.V0(hg9Var);
            default:
                return super.V0(hg9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                e87 e87Var = ((f87) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                e87Var.setTranslationY(nm.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, ij2 ij2Var, hg9 hg9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((bl4) obj).N.h()) {
                    i = 0;
                }
                return super.l0(i, ij2Var, hg9Var);
            case 4:
                vc9 vc9Var = (vc9) obj;
                sc8 sc8Var = vc9Var.b;
                if (i < 0 && vc9Var.F0 != 0.0f) {
                    float pullingLeftProgress = vc9Var.getPullingLeftProgress();
                    vc9Var.F0 += i;
                    float pullingLeftProgress2 = vc9Var.getPullingLeftProgress();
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
                            sc8Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f2 = vc9Var.F0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        vc9Var.F0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    u6a u6aVar = vc9Var.W;
                    if (u6aVar != null) {
                        u6aVar.invalidate();
                    }
                    sc8Var.invalidate();
                }
                int l0 = super.l0(i, ij2Var, hg9Var);
                if (i > 0 && l0 == 0 && sc8Var.getScrollState() == 1 && vc9Var.n()) {
                    ValueAnimator valueAnimator = vc9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        vc9Var.C0.cancel();
                    }
                    int i2 = (vc9Var.getPullingLeftProgress() > 1.0f ? 1 : (vc9Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    vc9Var.F0 = (i * f) + vc9Var.F0;
                    float pullingLeftProgress3 = vc9Var.getPullingLeftProgress();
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
                            sc8Var.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    u6a u6aVar2 = vc9Var.W;
                    if (u6aVar2 != null) {
                        u6aVar2.invalidate();
                    }
                    sc8Var.invalidate();
                }
                return l0;
            default:
                return super.l0(i, ij2Var, hg9Var);
        }
    }

    @Override
    public final int n0(int i, ij2 ij2Var, hg9 hg9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                uh2 uh2Var = (uh2) obj;
                if (!uh2Var.U && uh2Var.R == 0 && uh2Var.I.size() == 0) {
                    return 0;
                }
                return super.n0(i, ij2Var, hg9Var);
            case 5:
                msa msaVar = (msa) obj;
                if (i > 0 && msaVar.R != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((msaVar.getHeight() - msaVar.b0) * 0.5f)));
                        float p = msaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - msaVar.b0)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, ij2Var, hg9Var);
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
                return super.n0(i, ij2Var, hg9Var);
            default:
                return super.n0(i, ij2Var, hg9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, hg9 hg9Var, int i) {
        switch (this.I) {
            case 1:
                tk4 tk4Var = new tk4(this, recyclerView.getContext());
                tk4Var.a = i;
                v0(tk4Var);
                return;
            case 9:
                nff nffVar = new nff(this, recyclerView.getContext());
                nffVar.a = i;
                v0(nffVar);
                return;
            default:
                super.u0(recyclerView, hg9Var, i);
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
    public final void y0(hg9 hg9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(hg9Var, iArr);
                return;
        }
    }

    public ih2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public ih2(Object obj, byte b, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public ih2(t4f t4fVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = t4fVar;
    }
}
