package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class fh2 extends w86 {
    public final byte I;
    public final Object J;

    public fh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(ej2 ej2Var, md9 md9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(ej2Var, md9Var, v4Var);
                if (!((mk4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(ej2Var, md9Var, v4Var);
                if (((voc) obj).W) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(ej2Var, md9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(md9 md9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((qfc) obj).i3) {
                    return pl.q.y;
                }
                return super.V0(md9Var);
            case 8:
                if (((x6c) obj).i3) {
                    return pl.q.y;
                }
                return super.V0(md9Var);
            default:
                return super.V0(md9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                z57 z57Var = ((a67) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                z57Var.setTranslationY(pl.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, ej2 ej2Var, md9 md9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((aj4) obj).K.o()) {
                    i = 0;
                }
                return super.l0(i, ej2Var, md9Var);
            case 4:
                s99 s99Var = (s99) obj;
                su suVar = s99Var.b;
                if (i < 0 && s99Var.C0 != 0.0f) {
                    float pullingLeftProgress = s99Var.getPullingLeftProgress();
                    s99Var.C0 += i;
                    float pullingLeftProgress2 = s99Var.getPullingLeftProgress();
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
                    float f2 = s99Var.C0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        s99Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    fu fuVar = s99Var.T;
                    if (fuVar != null) {
                        fuVar.invalidate();
                    }
                    suVar.invalidate();
                }
                int l0 = super.l0(i, ej2Var, md9Var);
                if (i > 0 && l0 == 0 && suVar.getScrollState() == 1 && s99Var.n()) {
                    ValueAnimator valueAnimator = s99Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        s99Var.z0.cancel();
                    }
                    int i2 = (s99Var.getPullingLeftProgress() > 1.0f ? 1 : (s99Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    s99Var.C0 = (i * f) + s99Var.C0;
                    float pullingLeftProgress3 = s99Var.getPullingLeftProgress();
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
                    fu fuVar2 = s99Var.T;
                    if (fuVar2 != null) {
                        fuVar2.invalidate();
                    }
                    suVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, ej2Var, md9Var);
        }
    }

    @Override
    public final int n0(int i, ej2 ej2Var, md9 md9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                sh2 sh2Var = (sh2) obj;
                if (!sh2Var.R && sh2Var.O == 0 && sh2Var.F.size() == 0) {
                    return 0;
                }
                return super.n0(i, ej2Var, md9Var);
            case 5:
                nqa nqaVar = (nqa) obj;
                if (i > 0 && nqaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((nqaVar.getHeight() - nqaVar.V) * 0.5f)));
                        float p = nqaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - nqaVar.V)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, ej2Var, md9Var);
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
                return super.n0(i, ej2Var, md9Var);
            default:
                return super.n0(i, ej2Var, md9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        switch (this.I) {
            case 1:
                ti4 ti4Var = new ti4(this, recyclerView.getContext());
                ti4Var.a = i;
                v0(ti4Var);
                return;
            case 9:
                qoc qocVar = new qoc(this, recyclerView.getContext());
                qocVar.a = i;
                v0(qocVar);
                return;
            default:
                super.u0(recyclerView, md9Var, i);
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
    public final void y0(md9 md9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(md9Var, iArr);
                return;
        }
    }

    public fh2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public fh2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public fh2(qfc qfcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = qfcVar;
    }
}
