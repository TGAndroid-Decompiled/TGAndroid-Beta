package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class jh2 extends xb6 {
    public final byte I;
    public final Object J;

    public jh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(jj2 jj2Var, zh9 zh9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(jj2Var, zh9Var, v4Var);
                if (!((nm4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(jj2Var, zh9Var, v4Var);
                if (((pjf) obj).c0) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(jj2Var, zh9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(zh9 zh9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((l8f) obj).l3) {
                    return nm.q.y;
                }
                return super.V0(zh9Var);
            case 8:
                if (((fze) obj).l3) {
                    return nm.q.y;
                }
                return super.V0(zh9Var);
            default:
                return super.V0(zh9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                k97 k97Var = ((l97) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                k97Var.setTranslationY(nm.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, jj2 jj2Var, zh9 zh9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((cl4) obj).N.h()) {
                    i = 0;
                }
                return super.l0(i, jj2Var, zh9Var);
            case 4:
                ne9 ne9Var = (ne9) obj;
                le8 le8Var = ne9Var.b;
                if (i < 0 && ne9Var.F0 != 0.0f) {
                    float pullingLeftProgress = ne9Var.getPullingLeftProgress();
                    ne9Var.F0 += i;
                    float pullingLeftProgress2 = ne9Var.getPullingLeftProgress();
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
                            le8Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f2 = ne9Var.F0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        ne9Var.F0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    p8a p8aVar = ne9Var.W;
                    if (p8aVar != null) {
                        p8aVar.invalidate();
                    }
                    le8Var.invalidate();
                }
                int l0 = super.l0(i, jj2Var, zh9Var);
                if (i > 0 && l0 == 0 && le8Var.getScrollState() == 1 && ne9Var.n()) {
                    ValueAnimator valueAnimator = ne9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ne9Var.C0.cancel();
                    }
                    int i2 = (ne9Var.getPullingLeftProgress() > 1.0f ? 1 : (ne9Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    ne9Var.F0 = (i * f) + ne9Var.F0;
                    float pullingLeftProgress3 = ne9Var.getPullingLeftProgress();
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
                            le8Var.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    p8a p8aVar2 = ne9Var.W;
                    if (p8aVar2 != null) {
                        p8aVar2.invalidate();
                    }
                    le8Var.invalidate();
                }
                return l0;
            default:
                return super.l0(i, jj2Var, zh9Var);
        }
    }

    @Override
    public final int n0(int i, jj2 jj2Var, zh9 zh9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                vh2 vh2Var = (vh2) obj;
                if (!vh2Var.U && vh2Var.R == 0 && vh2Var.I.size() == 0) {
                    return 0;
                }
                return super.n0(i, jj2Var, zh9Var);
            case 5:
                fua fuaVar = (fua) obj;
                if (i > 0 && fuaVar.R != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((fuaVar.getHeight() - fuaVar.b0) * 0.5f)));
                        float p = fuaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - fuaVar.b0)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, jj2Var, zh9Var);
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
                return super.n0(i, jj2Var, zh9Var);
            default:
                return super.n0(i, jj2Var, zh9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, zh9 zh9Var, int i) {
        switch (this.I) {
            case 1:
                uk4 uk4Var = new uk4(this, recyclerView.getContext());
                uk4Var.a = i;
                v0(uk4Var);
                return;
            case 9:
                kjf kjfVar = new kjf(this, recyclerView.getContext());
                kjfVar.a = i;
                v0(kjfVar);
                return;
            default:
                super.u0(recyclerView, zh9Var, i);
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
    public final void y0(zh9 zh9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(zh9Var, iArr);
                return;
        }
    }

    public jh2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public jh2(Object obj, byte b, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public jh2(l8f l8fVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = l8fVar;
    }
}
