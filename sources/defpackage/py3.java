package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class py3 extends qt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = be6.e(8200);
    public final ry3 S;

    public py3(ry3 ry3Var) {
        this.S = ry3Var;
    }

    public static void m(Canvas canvas, qm qmVar, qy3 qy3Var, float f) {
        if (qmVar != null) {
            qmVar.setAlpha((int) (f * 255.0f));
            qmVar.draw(canvas);
        } else if (qy3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = qy3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), qy3Var.f.x());
            qy3Var.f.setAlpha(f);
            qy3Var.f.h(canvas, null);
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
                if (((qy3) this.P.get(i3)).getScale() != 1.0f) {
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
                qy3 qy3Var = (qy3) arrayList.get(i);
                qy3Var.getClass();
                qm qmVar = qy3Var.d;
                if (qmVar != null) {
                    qmVar.setColorFilter(this.S.q3);
                }
                qy3Var.r.h(canvas, qy3Var.n[this.L]);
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
                qy3 qy3Var = (qy3) this.P.get(i);
                qy3Var.getClass();
                float scale = qy3Var.getScale();
                float alpha = qy3Var.getAlpha() * f;
                Rect rect = bm.Q;
                rect.set(qy3Var.getPaddingLeft() + ((int) qy3Var.getX()), qy3Var.getPaddingTop(), (qy3Var.getWidth() + ((int) qy3Var.getX())) - qy3Var.getPaddingRight(), qy3Var.getHeight() - qy3Var.getPaddingBottom());
                qm qmVar2 = qy3Var.d;
                if (qmVar2 != null) {
                    qmVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = qy3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.q3;
                if (porterDuffColorFilter != null && (qmVar = qy3Var.d) != null) {
                    qmVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, qmVar2, qy3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, qmVar2, qy3Var, alpha);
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
                ys5 ys5Var = ((qy3) arrayList.get(i)).n[this.L];
                if (ys5Var != null) {
                    ys5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.py3.i(long):void");
    }
}
