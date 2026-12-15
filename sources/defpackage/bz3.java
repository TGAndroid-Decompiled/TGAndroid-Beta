package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class bz3 extends cu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = we6.e(8200);
    public final dz3 S;

    public bz3(dz3 dz3Var) {
        this.S = dz3Var;
    }

    public static void m(Canvas canvas, qm qmVar, cz3 cz3Var, float f) {
        if (qmVar != null) {
            qmVar.setAlpha((int) (f * 255.0f));
            qmVar.draw(canvas);
        } else if (cz3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = cz3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), cz3Var.f.x());
            cz3Var.f.setAlpha(f);
            cz3Var.f.h(canvas, null);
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
                if (((cz3) this.P.get(i3)).getScale() != 1.0f) {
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
                cz3 cz3Var = (cz3) arrayList.get(i);
                cz3Var.getClass();
                qm qmVar = cz3Var.d;
                if (qmVar != null) {
                    qmVar.setColorFilter(this.S.q3);
                }
                cz3Var.r.h(canvas, cz3Var.n[this.L]);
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
                cz3 cz3Var = (cz3) this.P.get(i);
                cz3Var.getClass();
                float scale = cz3Var.getScale();
                float alpha = cz3Var.getAlpha() * f;
                Rect rect = bm.Q;
                rect.set(cz3Var.getPaddingLeft() + ((int) cz3Var.getX()), cz3Var.getPaddingTop(), (cz3Var.getWidth() + ((int) cz3Var.getX())) - cz3Var.getPaddingRight(), cz3Var.getHeight() - cz3Var.getPaddingBottom());
                qm qmVar2 = cz3Var.d;
                if (qmVar2 != null) {
                    qmVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = cz3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.q3;
                if (porterDuffColorFilter != null && (qmVar = cz3Var.d) != null) {
                    qmVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, qmVar2, cz3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, qmVar2, cz3Var, alpha);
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
                st5 st5Var = ((cz3) arrayList.get(i)).n[this.L];
                if (st5Var != null) {
                    st5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz3.i(long):void");
    }
}
