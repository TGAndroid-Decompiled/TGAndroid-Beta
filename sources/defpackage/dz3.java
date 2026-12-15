package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class dz3 extends eu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = ye6.e(8200);
    public final fz3 S;

    public dz3(fz3 fz3Var) {
        this.S = fz3Var;
    }

    public static void m(Canvas canvas, qm qmVar, ez3 ez3Var, float f) {
        if (qmVar != null) {
            qmVar.setAlpha((int) (f * 255.0f));
            qmVar.draw(canvas);
        } else if (ez3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = ez3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), ez3Var.f.x());
            ez3Var.f.setAlpha(f);
            ez3Var.f.h(canvas, null);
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
                if (((ez3) this.P.get(i3)).getScale() != 1.0f) {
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
                ez3 ez3Var = (ez3) arrayList.get(i);
                ez3Var.getClass();
                qm qmVar = ez3Var.d;
                if (qmVar != null) {
                    qmVar.setColorFilter(this.S.q3);
                }
                ez3Var.r.h(canvas, ez3Var.n[this.L]);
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
                ez3 ez3Var = (ez3) this.P.get(i);
                ez3Var.getClass();
                float scale = ez3Var.getScale();
                float alpha = ez3Var.getAlpha() * f;
                Rect rect = bm.Q;
                rect.set(ez3Var.getPaddingLeft() + ((int) ez3Var.getX()), ez3Var.getPaddingTop(), (ez3Var.getWidth() + ((int) ez3Var.getX())) - ez3Var.getPaddingRight(), ez3Var.getHeight() - ez3Var.getPaddingBottom());
                qm qmVar2 = ez3Var.d;
                if (qmVar2 != null) {
                    qmVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = ez3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.q3;
                if (porterDuffColorFilter != null && (qmVar = ez3Var.d) != null) {
                    qmVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, qmVar2, ez3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, qmVar2, ez3Var, alpha);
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
                ut5 ut5Var = ((ez3) arrayList.get(i)).n[this.L];
                if (ut5Var != null) {
                    ut5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz3.i(long):void");
    }
}
