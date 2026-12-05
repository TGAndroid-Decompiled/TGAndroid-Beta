package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class li1 extends FrameLayout implements evb {
    public gta a;
    public asb b;
    public cm c;
    public hvb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        bh7 bh7Var;
        ah7 ah7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = lvb.v0(lvb.r8[i2], this.d);
        } else {
            kh7 s1 = kh7.s1(i);
            if (z) {
                bh7Var = s1.H3;
            } else {
                bh7Var = s1.I3;
            }
            if (bh7Var != null) {
                ah7Var = bh7Var.d(i2);
            }
            b(ah7Var);
        }
        invalidate();
    }

    public final void b(ah7 ah7Var) {
        hvb hvbVar = this.d;
        if (ah7Var == null) {
            int i = lvb.s8;
            if (pl.B(lvb.v0(i, hvbVar)) > 0.8f) {
                this.f = lvb.v0(lvb.n6, hvbVar);
                return;
            } else if (pl.B(lvb.v0(i, hvbVar)) < 0.2f) {
                this.f = lvb.p1(0.5f, lvb.v0(lvb.A8, hvbVar));
                return;
            } else {
                this.f = lvb.v(lvb.v0(lvb.d6, hvbVar), lvb.p1(0.7f, pa8.z0(lvb.v0(i, hvbVar))));
                return;
            }
        }
        this.f = ah7Var.e(0, hvbVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        cm cmVar = this.c;
        if (i == 0) {
            cmVar.g(null, z2);
            if (this.b == null) {
                this.b = new asb(ag6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            cmVar.j(j, z2);
            this.b = null;
        }
        cmVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        cm cmVar = this.c;
        if (document == null) {
            cmVar.g(null, false);
            if (this.b == null) {
                this.b = new asb(ag6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            cmVar.i(document, false);
            this.b = null;
        }
        cmVar.m(false, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        float M;
        int i;
        hvb hvbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        cm cmVar = this.c;
        cmVar.k(Integer.valueOf(this.f));
        asb asbVar = this.b;
        if (asbVar != null) {
            canvas2 = canvas;
            asbVar.c((getMeasuredWidth() - this.b.j()) - pl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, lvb.v0(lvb.q6, hvbVar), canvas2);
        } else {
            canvas2 = canvas;
            cmVar.draw(canvas2);
        }
        if (this.e) {
            if (hvbVar != null) {
                paint = hvbVar.e("paintDivider");
            } else {
                paint = lvb.j0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (ag6.a0) {
                    M = 0.0f;
                } else {
                    M = pl.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (ag6.a0) {
                    i = pl.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        gta gtaVar = this.a;
        if (i <= 0) {
            gtaVar.i(null);
            return;
        }
        gtaVar.i(new pc(i, this.d, getContext(), false));
        gtaVar.setDrawablePadding(pl.M(6.0f));
    }

    public final void f() {
        cm cmVar = this.c;
        cmVar.setBounds((getWidth() - cmVar.s) - pl.M(21.0f), (getHeight() - cmVar.s) / 2, getWidth() - pl.M(21.0f), (getHeight() + cmVar.s) / 2);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        gta gtaVar = this.a;
        if (gtaVar != null) {
            gtaVar.setTextColor(lvb.v0(lvb.G6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
