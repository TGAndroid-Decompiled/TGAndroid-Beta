package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class nh2 extends ra6 {
    public final byte I;
    public final Object J;

    public nh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(mj2 mj2Var, fg9 fg9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(mj2Var, fg9Var, v4Var);
                if (!((dl4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(mj2Var, fg9Var, v4Var);
                if (((lrc) obj).W) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(mj2Var, fg9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(fg9 fg9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((gic) obj).j3) {
                    return bm.q.y;
                }
                return super.V0(fg9Var);
            case 8:
                if (((l9c) obj).j3) {
                    return bm.q.y;
                }
                return super.V0(fg9Var);
            default:
                return super.V0(fg9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                t77 t77Var = ((u77) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                t77Var.setTranslationY(bm.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, mj2 mj2Var, fg9 fg9Var) {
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
                return super.l0(i, mj2Var, fg9Var);
            case 4:
                nc9 nc9Var = (nc9) obj;
                cv cvVar = nc9Var.b;
                if (i < 0 && nc9Var.C0 != 0.0f) {
                    float pullingLeftProgress = nc9Var.getPullingLeftProgress();
                    nc9Var.C0 += i;
                    float pullingLeftProgress2 = nc9Var.getPullingLeftProgress();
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
                            cvVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f2 = nc9Var.C0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        nc9Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    pu puVar = nc9Var.T;
                    if (puVar != null) {
                        puVar.invalidate();
                    }
                    cvVar.invalidate();
                }
                int l0 = super.l0(i, mj2Var, fg9Var);
                if (i > 0 && l0 == 0 && cvVar.getScrollState() == 1 && nc9Var.n()) {
                    ValueAnimator valueAnimator = nc9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        nc9Var.z0.cancel();
                    }
                    int i2 = (nc9Var.getPullingLeftProgress() > 1.0f ? 1 : (nc9Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    nc9Var.C0 = (i * f) + nc9Var.C0;
                    float pullingLeftProgress3 = nc9Var.getPullingLeftProgress();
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
                            cvVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    pu puVar2 = nc9Var.T;
                    if (puVar2 != null) {
                        puVar2.invalidate();
                    }
                    cvVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, mj2Var, fg9Var);
        }
    }

    @Override
    public final int n0(int i, mj2 mj2Var, fg9 fg9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                ai2 ai2Var = (ai2) obj;
                if (!ai2Var.R && ai2Var.O == 0 && ai2Var.F.size() == 0) {
                    return 0;
                }
                return super.n0(i, mj2Var, fg9Var);
            case 5:
                cta ctaVar = (cta) obj;
                if (i > 0 && ctaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((ctaVar.getHeight() - ctaVar.V) * 0.5f)));
                        float p = ctaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - ctaVar.V)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, mj2Var, fg9Var);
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
                return super.n0(i, mj2Var, fg9Var);
            default:
                return super.n0(i, mj2Var, fg9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        switch (this.I) {
            case 1:
                kj4 kj4Var = new kj4(this, recyclerView.getContext());
                kj4Var.a = i;
                v0(kj4Var);
                return;
            case 9:
                grc grcVar = new grc(this, recyclerView.getContext());
                grcVar.a = i;
                v0(grcVar);
                return;
            default:
                super.u0(recyclerView, fg9Var, i);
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
    public final void y0(fg9 fg9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(fg9Var, iArr);
                return;
        }
    }

    public nh2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public nh2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public nh2(gic gicVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = gicVar;
    }
}
