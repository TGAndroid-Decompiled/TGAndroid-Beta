package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class hx3 extends ns3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = ga6.e(8200);
    public final jx3 S;

    public hx3(jx3 jx3Var) {
        this.S = jx3Var;
    }

    public static void m(Canvas canvas, wm wmVar, ix3 ix3Var, float f) {
        if (wmVar != null) {
            wmVar.setAlpha((int) (f * 255.0f));
            wmVar.draw(canvas);
        } else if (ix3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = ix3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), ix3Var.f.x());
            ix3Var.f.setAlpha(f);
            ix3Var.f.h(canvas, null);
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
                if (((ix3) this.P.get(i3)).getScale() != 1.0f) {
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
                ix3 ix3Var = (ix3) arrayList.get(i);
                ix3Var.getClass();
                wm wmVar = ix3Var.d;
                if (wmVar != null) {
                    wmVar.setColorFilter(this.S.p3);
                }
                ix3Var.r.h(canvas, ix3Var.n[this.L]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        wm wmVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                ix3 ix3Var = (ix3) this.P.get(i);
                ix3Var.getClass();
                float scale = ix3Var.getScale();
                float alpha = ix3Var.getAlpha() * f;
                Rect rect = hm.Q;
                rect.set(ix3Var.getPaddingLeft() + ((int) ix3Var.getX()), ix3Var.getPaddingTop(), (ix3Var.getWidth() + ((int) ix3Var.getX())) - ix3Var.getPaddingRight(), ix3Var.getHeight() - ix3Var.getPaddingBottom());
                wm wmVar2 = ix3Var.d;
                if (wmVar2 != null) {
                    wmVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = ix3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.p3;
                if (porterDuffColorFilter != null && (wmVar = ix3Var.d) != null) {
                    wmVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, wmVar2, ix3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, wmVar2, ix3Var, alpha);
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
                gp5 gp5Var = ((ix3) arrayList.get(i)).n[this.L];
                if (gp5Var != null) {
                    gp5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx3.i(long):void");
    }
}
