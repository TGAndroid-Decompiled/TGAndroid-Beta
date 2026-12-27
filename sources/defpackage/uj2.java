package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;
public final class uj2 extends xh6 {
    public final byte I;
    public final Object J;

    public uj2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override
    public final void R(vl2 vl2Var, mp9 mp9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(vl2Var, mp9Var, v4Var);
                if (!((gq4) obj).isEnabled()) {
                    v4Var.p(false);
                    return;
                }
                return;
            case 9:
                super.R(vl2Var, mp9Var, v4Var);
                if (((epe) obj).c0) {
                    v4Var.p(false);
                    return;
                }
                return;
            default:
                super.R(vl2Var, mp9Var, v4Var);
                return;
        }
    }

    @Override
    public final int V0(mp9 mp9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (((cee) obj).l3) {
                    return an.q.y;
                }
                return super.V0(mp9Var);
            case 8:
                if (((a5e) obj).l3) {
                    return an.q.y;
                }
                return super.V0(mp9Var);
            default:
                return super.V0(mp9Var);
        }
    }

    @Override
    public final void j1(boolean z) {
        int i;
        switch (this.I) {
            case 3:
                super.j1(z);
                cf7 cf7Var = ((df7) this.J).b;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                cf7Var.setTranslationY(an.M(6.0f) * i);
                return;
            default:
                super.j1(z);
                return;
        }
    }

    @Override
    public final int l0(int i, vl2 vl2Var, mp9 mp9Var) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.I;
        Object obj = this.J;
        boolean z4 = false;
        switch (b) {
            case 1:
                if (((so4) obj).N.l()) {
                    i = 0;
                }
                return super.l0(i, vl2Var, mp9Var);
            case 4:
                vl9 vl9Var = (vl9) obj;
                cw cwVar = vl9Var.b;
                if (i < 0 && vl9Var.F0 != 0.0f) {
                    float pullingLeftProgress = vl9Var.getPullingLeftProgress();
                    vl9Var.F0 += i;
                    float pullingLeftProgress2 = vl9Var.getPullingLeftProgress();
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
                            cwVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f2 = vl9Var.F0;
                    if (f2 < 0.0f) {
                        i = (int) f2;
                        vl9Var.F0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    pga pgaVar = vl9Var.W;
                    if (pgaVar != null) {
                        pgaVar.invalidate();
                    }
                    cwVar.invalidate();
                }
                int l0 = super.l0(i, vl2Var, mp9Var);
                if (i > 0 && l0 == 0 && cwVar.getScrollState() == 1 && vl9Var.n()) {
                    ValueAnimator valueAnimator = vl9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        vl9Var.C0.cancel();
                    }
                    int i2 = (vl9Var.getPullingLeftProgress() > 1.0f ? 1 : (vl9Var.getPullingLeftProgress() == 1.0f ? 0 : -1));
                    if (i2 > 0) {
                        f = 0.05f;
                    } else {
                        f = 0.6f;
                    }
                    vl9Var.F0 = (i * f) + vl9Var.F0;
                    float pullingLeftProgress3 = vl9Var.getPullingLeftProgress();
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
                            cwVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    pga pgaVar2 = vl9Var.W;
                    if (pgaVar2 != null) {
                        pgaVar2.invalidate();
                    }
                    cwVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, vl2Var, mp9Var);
        }
    }

    @Override
    public final int n0(int i, vl2 vl2Var, mp9 mp9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                hk2 hk2Var = (hk2) obj;
                if (!hk2Var.U && hk2Var.R == 0 && hk2Var.I.size() == 0) {
                    return 0;
                }
                return super.n0(i, vl2Var, mp9Var);
            case 5:
                k3b k3bVar = (k3b) obj;
                if (i > 0 && k3bVar.R != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((k3bVar.getHeight() - k3bVar.b0) * 0.5f)));
                        float p = k3bVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - k3bVar.b0)));
                        }
                        if (min != 0) {
                            int n0 = super.n0(min, vl2Var, mp9Var);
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
                return super.n0(i, vl2Var, mp9Var);
            default:
                return super.n0(i, vl2Var, mp9Var);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        switch (this.I) {
            case 1:
                lo4 lo4Var = new lo4(this, recyclerView.getContext());
                lo4Var.a = i;
                v0(lo4Var);
                return;
            case 9:
                zoe zoeVar = new zoe(this, recyclerView.getContext());
                zoeVar.a = i;
                v0(zoeVar);
                return;
            default:
                super.u0(recyclerView, mp9Var, i);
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
    public final void y0(mp9 mp9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                return;
            default:
                super.y0(mp9Var, iArr);
                return;
        }
    }

    public uj2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    public uj2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public uj2(cee ceeVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = ceeVar;
    }
}
