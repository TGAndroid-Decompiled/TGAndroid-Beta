package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class ny3 extends ot3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = ae6.e(8200);
    public final py3 S;

    public ny3(py3 py3Var) {
        this.S = py3Var;
    }

    public static void m(Canvas canvas, pm pmVar, oy3 oy3Var, float f) {
        if (pmVar != null) {
            pmVar.setAlpha((int) (f * 255.0f));
            pmVar.draw(canvas);
        } else if (oy3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = oy3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), oy3Var.f.x());
            oy3Var.f.setAlpha(f);
            oy3Var.f.h(canvas, null);
            canvas.restore();
        }
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        if (this.P == null) {
            return;
        }
        boolean z2 = true;
        if (!this.S.d0() && this.P.size() > 4 && this.R) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                if (((oy3) this.P.get(i3)).getScale() != 1.0f) {
                    break;
                }
            }
        }
        z2 = z;
        if (z2) {
            i(System.currentTimeMillis());
            d(canvas, f);
            k();
            return;
        }
        super.a(canvas, j, i, i2, f);
    }

    @Override
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i < arrayList.size()) {
                oy3 oy3Var = (oy3) arrayList.get(i);
                oy3Var.getClass();
                pm pmVar = oy3Var.d;
                if (pmVar != null) {
                    pmVar.setColorFilter(this.S.q3);
                }
                oy3Var.r.h(canvas, oy3Var.n[this.L]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        pm pmVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                oy3 oy3Var = (oy3) this.P.get(i);
                oy3Var.getClass();
                float scale = oy3Var.getScale();
                float alpha = oy3Var.getAlpha() * f;
                Rect rect = am.Q;
                rect.set(oy3Var.getPaddingLeft() + ((int) oy3Var.getX()), oy3Var.getPaddingTop(), (oy3Var.getWidth() + ((int) oy3Var.getX())) - oy3Var.getPaddingRight(), oy3Var.getHeight() - oy3Var.getPaddingBottom());
                pm pmVar2 = oy3Var.d;
                if (pmVar2 != null) {
                    pmVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = oy3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.q3;
                if (porterDuffColorFilter != null && (pmVar = oy3Var.d) != null) {
                    pmVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, pmVar2, oy3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, pmVar2, oy3Var, alpha);
                }
            }
            canvas.restore();
        }
    }

    @Override
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i < arrayList.size()) {
                xs5 xs5Var = ((oy3) arrayList.get(i)).n[this.L];
                if (xs5Var != null) {
                    xs5Var.c();
                }
                i++;
            } else {
                this.S.invalidate();
                return;
            }
        }
    }

    @Override
    public final void i(long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny3.i(long):void");
    }
}
