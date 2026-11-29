package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class h5b extends t99 {
    public int c;
    public final p5b d;

    public h5b(p5b p5bVar) {
        this.d = p5bVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        p5b p5bVar = this.d;
        m5b[] m5bVarArr = p5bVar.g3;
        if (m5bVarArr == null) {
            length = 0;
        } else {
            length = m5bVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            fi9 fi9Var = p5bVar.t3;
            if (fi9Var != null) {
                fi9Var.requestLayout();
            }
            this.c = i;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        p5b p5bVar;
        m5b[] m5bVarArr;
        boolean z = true;
        if (xa9Var.f == 1 && (m5bVarArr = (p5bVar = this.d).g3) != null) {
            int i2 = i - 1;
            m5b m5bVar = m5bVarArr[i2];
            final l5b l5bVar = (l5b) xa9Var.a;
            if (p5bVar.u3 != i2) {
                z = false;
            }
            l5bVar.getClass();
            if (!TextUtils.isEmpty(m5bVar.d)) {
                l5bVar.setContentDescription(m5bVar.d);
            } else if (!TextUtils.isEmpty(m5bVar.a)) {
                l5bVar.setContentDescription(m5bVar.a);
            } else {
                l5bVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = l5bVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                l5bVar.H = null;
            }
            l5bVar.setImageResource(0);
            l5bVar.a();
            final boolean D1 = l5bVar.I.D1();
            l5bVar.x = false;
            l5bVar.E = 1.0f;
            wm.g(aec.t0).b(m5bVar.c, new tm() {
                @Override
                public final void a(TLRPC.Document document) {
                    l5b l5bVar2 = l5b.this;
                    l5bVar2.setOnlyLastFrame(!D1);
                    l5bVar2.g(24, 24, document);
                    l5bVar2.d();
                }
            });
            hm.d3(new mma(l5bVar, (byte) 21), 60L);
            l5bVar.l(z, false);
            l5bVar.setAlpha(p5bVar.w3);
            l5bVar.setScaleX(p5bVar.w3);
            l5bVar.setScaleY(p5bVar.w3);
            l5bVar.j();
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        l5b l5bVar;
        p5b p5bVar = this.d;
        if (i == 0) {
            fi9 fi9Var = new fi9((byte) 10, p5bVar.getContext(), this);
            p5bVar.t3 = fi9Var;
            l5bVar = fi9Var;
        } else {
            l5bVar = new l5b(p5bVar, p5bVar.getContext());
        }
        return new xa9(l5bVar);
    }

    @Override
    public final void y(xa9 xa9Var) {
        boolean z = true;
        if (xa9Var.f == 1) {
            l5b l5bVar = (l5b) xa9Var.a;
            if (this.d.u3 != xa9Var.b() - 1) {
                z = false;
            }
            l5bVar.l(z, false);
            l5bVar.j();
        }
    }
}
