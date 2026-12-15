package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class ez3 extends fu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = ze6.e(8200);
    public final gz3 S;

    public ez3(gz3 gz3Var) {
        this.S = gz3Var;
    }

    public static void m(Canvas canvas, qm qmVar, fz3 fz3Var, float f) {
        if (qmVar != null) {
            qmVar.setAlpha((int) (f * 255.0f));
            qmVar.draw(canvas);
        } else if (fz3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = fz3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), fz3Var.f.x());
            fz3Var.f.setAlpha(f);
            fz3Var.f.h(canvas, null);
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
        if (!this.S.e0() && this.P.size() > 4 && this.R) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                if (((fz3) this.P.get(i3)).getScale() != 1.0f) {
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
                fz3 fz3Var = (fz3) arrayList.get(i);
                fz3Var.getClass();
                qm qmVar = fz3Var.d;
                if (qmVar != null) {
                    qmVar.setColorFilter(this.S.q3);
                }
                fz3Var.r.h(canvas, fz3Var.n[this.L]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        qm qmVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                fz3 fz3Var = (fz3) this.P.get(i);
                fz3Var.getClass();
                float scale = fz3Var.getScale();
                float alpha = fz3Var.getAlpha() * f;
                Rect rect = bm.Q;
                rect.set(fz3Var.getPaddingLeft() + ((int) fz3Var.getX()), fz3Var.getPaddingTop(), (fz3Var.getWidth() + ((int) fz3Var.getX())) - fz3Var.getPaddingRight(), fz3Var.getHeight() - fz3Var.getPaddingBottom());
                qm qmVar2 = fz3Var.d;
                if (qmVar2 != null) {
                    qmVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = fz3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.q3;
                if (porterDuffColorFilter != null && (qmVar = fz3Var.d) != null) {
                    qmVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, qmVar2, fz3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, qmVar2, fz3Var, alpha);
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
                vt5 vt5Var = ((fz3) arrayList.get(i)).n[this.L];
                if (vt5Var != null) {
                    vt5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez3.i(long):void");
    }
}
