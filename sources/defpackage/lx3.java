package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class lx3 extends ms3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = mb6.e(8200);
    public final nx3 S;

    public lx3(nx3 nx3Var) {
        this.S = nx3Var;
    }

    public static void m(Canvas canvas, vl vlVar, mx3 mx3Var, float f) {
        if (vlVar != null) {
            vlVar.setAlpha((int) (f * 255.0f));
            vlVar.draw(canvas);
        } else if (mx3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = mx3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), mx3Var.f.x());
            mx3Var.f.setAlpha(f);
            mx3Var.f.h(canvas, null);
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
                if (((mx3) this.P.get(i3)).getScale() != 1.0f) {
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
                mx3 mx3Var = (mx3) arrayList.get(i);
                mx3Var.getClass();
                vl vlVar = mx3Var.d;
                if (vlVar != null) {
                    vlVar.setColorFilter(this.S.p3);
                }
                mx3Var.r.h(canvas, mx3Var.n[this.L]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        vl vlVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                mx3 mx3Var = (mx3) this.P.get(i);
                mx3Var.getClass();
                float scale = mx3Var.getScale();
                float alpha = mx3Var.getAlpha() * f;
                Rect rect = gl.Q;
                rect.set(mx3Var.getPaddingLeft() + ((int) mx3Var.getX()), mx3Var.getPaddingTop(), (mx3Var.getWidth() + ((int) mx3Var.getX())) - mx3Var.getPaddingRight(), mx3Var.getHeight() - mx3Var.getPaddingBottom());
                vl vlVar2 = mx3Var.d;
                if (vlVar2 != null) {
                    vlVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = mx3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.p3;
                if (porterDuffColorFilter != null && (vlVar = mx3Var.d) != null) {
                    vlVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, vlVar2, mx3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, vlVar2, mx3Var, alpha);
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
                kq5 kq5Var = ((mx3) arrayList.get(i)).n[this.L];
                if (kq5Var != null) {
                    kq5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx3.i(long):void");
    }
}
