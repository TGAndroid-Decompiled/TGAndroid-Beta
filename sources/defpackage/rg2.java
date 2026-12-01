package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class rg2 extends a86 {
    public final byte I;
    public final Object J;

    public rg2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(qi2 qi2Var, sc9 sc9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(qi2Var, sc9Var, v4Var);
                if (!((sj4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(qi2Var, sc9Var, v4Var);
                if (((tnc) obj).W) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(qi2Var, sc9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(sc9 sc9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((qec) obj).i3) {
                    return gl.q.y;
                }
                return super.V0(sc9Var);
            case 8:
                if (((z5c) obj).i3) {
                    return gl.q.y;
                }
                return super.V0(sc9Var);
            default:
                return super.V0(sc9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                e57 e57Var = ((f57) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                e57Var.setTranslationY(gl.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, qi2 qi2Var, sc9 sc9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((fi4) obj).K.o()) {
                    i = 0;
                }
                return super.l0(i, qi2Var, sc9Var);
            case 4:
                w89 w89Var = (w89) obj;
                eu euVar = w89Var.b;
                if (i < 0 && w89Var.C0 != 0.0f) {
                    float pullingLeftProgress = w89Var.getPullingLeftProgress();
                    w89Var.C0 += i;
                    float pullingLeftProgress2 = w89Var.getPullingLeftProgress();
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
                            euVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f2 = w89Var.C0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        w89Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    rt rtVar = w89Var.T;
                    if (rtVar != null) {
                        rtVar.invalidate();
                    }
                    euVar.invalidate();
                }
                int l0 = super.l0(i, qi2Var, sc9Var);
                if (i > 0 && l0 == 0 && euVar.getScrollState() == 1 && w89Var.n()) {
                    ValueAnimator valueAnimator = w89Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        w89Var.z0.cancel();
                    }
                    int i2 = (w89Var.getPullingLeftProgress() > 1.0f ? 1 : (w89Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    w89Var.C0 = (i * f) + w89Var.C0;
                    float pullingLeftProgress3 = w89Var.getPullingLeftProgress();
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
                            euVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    rt rtVar2 = w89Var.T;
                    if (rtVar2 != null) {
                        rtVar2.invalidate();
                    }
                    euVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, qi2Var, sc9Var);
        }
    }

    @Override
    public final int n0(int i, qi2 qi2Var, sc9 sc9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                eh2 eh2Var = (eh2) obj;
                if (!eh2Var.R && eh2Var.O == 0 && eh2Var.F.size() == 0) {
                    return 0;
                }
                return super.n0(i, qi2Var, sc9Var);
            case 5:
                tpa tpaVar = (tpa) obj;
                if (i > 0 && tpaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((tpaVar.getHeight() - tpaVar.V) * 0.5f)));
                        float p = tpaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - tpaVar.V)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, qi2Var, sc9Var);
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
                return super.n0(i, qi2Var, sc9Var);
            default:
                return super.n0(i, qi2Var, sc9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, sc9 sc9Var, int i) {
        switch (this.I) {
            case 1:
                yh4 yh4Var = new yh4(this, recyclerView.getContext());
                yh4Var.a = i;
                v0(yh4Var);
                return;
            case 9:
                onc oncVar = new onc(this, recyclerView.getContext());
                oncVar.a = i;
                v0(oncVar);
                return;
            default:
                super.u0(recyclerView, sc9Var, i);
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
    public final void y0(sc9 sc9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(sc9Var, iArr);
                return;
        }
    }

    public rg2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public rg2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public rg2(qec qecVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = qecVar;
    }
}
