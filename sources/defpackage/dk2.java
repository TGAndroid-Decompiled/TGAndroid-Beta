package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class dk2 extends di6 {
    public final byte I;
    public final Object J;

    public dk2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(em2 em2Var, sp9 sp9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(em2Var, sp9Var, v4Var);
                if (!((pq4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(em2Var, sp9Var, v4Var);
                if (((y5d) obj).c0) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(em2Var, sp9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(sp9 sp9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((yuc) obj).l3) {
                    return cn.q.y;
                }
                return super.V0(sp9Var);
            case 8:
                if (((wlc) obj).l3) {
                    return cn.q.y;
                }
                return super.V0(sp9Var);
            default:
                return super.V0(sp9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                lf7 lf7Var = ((mf7) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                lf7Var.setTranslationY(cn.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, em2 em2Var, sp9 sp9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((bp4) obj).N.h()) {
                    i = 0;
                }
                return super.l0(i, em2Var, sp9Var);
            case 4:
                bm9 bm9Var = (bm9) obj;
                ew ewVar = bm9Var.b;
                if (i < 0 && bm9Var.F0 != 0.0f) {
                    float pullingLeftProgress = bm9Var.getPullingLeftProgress();
                    bm9Var.F0 += i;
                    float pullingLeftProgress2 = bm9Var.getPullingLeftProgress();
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
                    float f2 = bm9Var.F0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        bm9Var.F0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    wga wgaVar = bm9Var.W;
                    if (wgaVar != null) {
                        wgaVar.invalidate();
                    }
                    ewVar.invalidate();
                }
                int l0 = super.l0(i, em2Var, sp9Var);
                if (i > 0 && l0 == 0 && ewVar.getScrollState() == 1 && bm9Var.n()) {
                    ValueAnimator valueAnimator = bm9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        bm9Var.C0.cancel();
                    }
                    int i2 = (bm9Var.getPullingLeftProgress() > 1.0f ? 1 : (bm9Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    bm9Var.F0 = (i * f) + bm9Var.F0;
                    float pullingLeftProgress3 = bm9Var.getPullingLeftProgress();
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
                    wga wgaVar2 = bm9Var.W;
                    if (wgaVar2 != null) {
                        wgaVar2.invalidate();
                    }
                    ewVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, em2Var, sp9Var);
        }
    }

    @Override
    public final int n0(int i, em2 em2Var, sp9 sp9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                qk2 qk2Var = (qk2) obj;
                if (!qk2Var.U && qk2Var.R == 0 && qk2Var.I.size() == 0) {
                    return 0;
                }
                return super.n0(i, em2Var, sp9Var);
            case 5:
                s3b s3bVar = (s3b) obj;
                if (i > 0 && s3bVar.R != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((s3bVar.getHeight() - s3bVar.b0) * 0.5f)));
                        float p = s3bVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - s3bVar.b0)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, em2Var, sp9Var);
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
                return super.n0(i, em2Var, sp9Var);
            default:
                return super.n0(i, em2Var, sp9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        switch (this.I) {
            case 1:
                uo4 uo4Var = new uo4(this, recyclerView.getContext());
                uo4Var.a = i;
                v0(uo4Var);
                return;
            case 9:
                t5d t5dVar = new t5d(this, recyclerView.getContext());
                t5dVar.a = i;
                v0(t5dVar);
                return;
            default:
                super.u0(recyclerView, sp9Var, i);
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
    public final void y0(sp9 sp9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(sp9Var, iArr);
                return;
        }
    }

    public dk2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public dk2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public dk2(yuc yucVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = yucVar;
    }
}
