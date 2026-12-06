package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class ly3 extends mt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = wc6.e(8200);
    public final ny3 S;

    public ly3(ny3 ny3Var) {
        this.S = ny3Var;
    }

    public static void m(Canvas canvas, jm jmVar, my3 my3Var, float f) {
        if (jmVar != null) {
            jmVar.setAlpha((int) (f * 255.0f));
            jmVar.draw(canvas);
        } else if (my3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = my3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), my3Var.f.x());
            my3Var.f.setAlpha(f);
            my3Var.f.h(canvas, null);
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
                if (((my3) this.P.get(i3)).getScale() != 1.0f) {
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
                my3 my3Var = (my3) arrayList.get(i);
                my3Var.getClass();
                jm jmVar = my3Var.d;
                if (jmVar != null) {
                    jmVar.setColorFilter(this.S.q3);
                }
                my3Var.r.h(canvas, my3Var.n[this.L]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        jm jmVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                my3 my3Var = (my3) this.P.get(i);
                my3Var.getClass();
                float scale = my3Var.getScale();
                float alpha = my3Var.getAlpha() * f;
                Rect rect = ul.Q;
                rect.set(my3Var.getPaddingLeft() + ((int) my3Var.getX()), my3Var.getPaddingTop(), (my3Var.getWidth() + ((int) my3Var.getX())) - my3Var.getPaddingRight(), my3Var.getHeight() - my3Var.getPaddingBottom());
                jm jmVar2 = my3Var.d;
                if (jmVar2 != null) {
                    jmVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = my3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.q3;
                if (porterDuffColorFilter != null && (jmVar = my3Var.d) != null) {
                    jmVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, jmVar2, my3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, jmVar2, my3Var, alpha);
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
                ur5 ur5Var = ((my3) arrayList.get(i)).n[this.L];
                if (ur5Var != null) {
                    ur5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly3.i(long):void");
    }
}
