package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class gy3 extends ht3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = hc6.e(8200);
    public final iy3 S;

    public gy3(iy3 iy3Var) {
        this.S = iy3Var;
    }

    public static void m(Canvas canvas, em emVar, hy3 hy3Var, float f) {
        if (emVar != null) {
            emVar.setAlpha((int) (f * 255.0f));
            emVar.draw(canvas);
        } else if (hy3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = hy3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), hy3Var.f.x());
            hy3Var.f.setAlpha(f);
            hy3Var.f.h(canvas, null);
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
                if (((hy3) this.P.get(i3)).getScale() != 1.0f) {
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
                hy3 hy3Var = (hy3) arrayList.get(i);
                hy3Var.getClass();
                em emVar = hy3Var.d;
                if (emVar != null) {
                    emVar.setColorFilter(this.S.p3);
                }
                hy3Var.r.h(canvas, hy3Var.n[this.L]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        em emVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                hy3 hy3Var = (hy3) this.P.get(i);
                hy3Var.getClass();
                float scale = hy3Var.getScale();
                float alpha = hy3Var.getAlpha() * f;
                Rect rect = pl.Q;
                rect.set(hy3Var.getPaddingLeft() + ((int) hy3Var.getX()), hy3Var.getPaddingTop(), (hy3Var.getWidth() + ((int) hy3Var.getX())) - hy3Var.getPaddingRight(), hy3Var.getHeight() - hy3Var.getPaddingBottom());
                em emVar2 = hy3Var.d;
                if (emVar2 != null) {
                    emVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = hy3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.p3;
                if (porterDuffColorFilter != null && (emVar = hy3Var.d) != null) {
                    emVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, emVar2, hy3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, emVar2, hy3Var, alpha);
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
                gr5 gr5Var = ((hy3) arrayList.get(i)).n[this.L];
                if (gr5Var != null) {
                    gr5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gy3.i(long):void");
    }
}
