package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class hy3 extends it3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = rc6.e(8200);
    public final jy3 S;

    public hy3(jy3 jy3Var) {
        this.S = jy3Var;
    }

    public static void m(Canvas canvas, em emVar, iy3 iy3Var, float f) {
        if (emVar != null) {
            emVar.setAlpha((int) (f * 255.0f));
            emVar.draw(canvas);
        } else if (iy3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = iy3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), iy3Var.f.x());
            iy3Var.f.setAlpha(f);
            iy3Var.f.h(canvas, null);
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
                if (((iy3) this.P.get(i3)).getScale() != 1.0f) {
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
                iy3 iy3Var = (iy3) arrayList.get(i);
                iy3Var.getClass();
                em emVar = iy3Var.d;
                if (emVar != null) {
                    emVar.setColorFilter(this.S.p3);
                }
                iy3Var.r.h(canvas, iy3Var.n[this.L]);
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
                iy3 iy3Var = (iy3) this.P.get(i);
                iy3Var.getClass();
                float scale = iy3Var.getScale();
                float alpha = iy3Var.getAlpha() * f;
                Rect rect = pl.Q;
                rect.set(iy3Var.getPaddingLeft() + ((int) iy3Var.getX()), iy3Var.getPaddingTop(), (iy3Var.getWidth() + ((int) iy3Var.getX())) - iy3Var.getPaddingRight(), iy3Var.getHeight() - iy3Var.getPaddingBottom());
                em emVar2 = iy3Var.d;
                if (emVar2 != null) {
                    emVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = iy3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.p3;
                if (porterDuffColorFilter != null && (emVar = iy3Var.d) != null) {
                    emVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, emVar2, iy3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, emVar2, iy3Var, alpha);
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
                nr5 nr5Var = ((iy3) arrayList.get(i)).n[this.L];
                if (nr5Var != null) {
                    nr5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy3.i(long):void");
    }
}
