package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class kw3 extends pr3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = l96.e(8200);
    public final mw3 S;

    public kw3(mw3 mw3Var) {
        this.S = mw3Var;
    }

    public static void m(Canvas canvas, vl vlVar, lw3 lw3Var, float f) {
        if (vlVar != null) {
            vlVar.setAlpha((int) (f * 255.0f));
            vlVar.draw(canvas);
        } else if (lw3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = lw3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), lw3Var.f.x());
            lw3Var.f.setAlpha(f);
            lw3Var.f.h(canvas, null);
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
                if (((lw3) this.P.get(i3)).getScale() != 1.0f) {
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
                lw3 lw3Var = (lw3) arrayList.get(i);
                lw3Var.getClass();
                vl vlVar = lw3Var.d;
                if (vlVar != null) {
                    vlVar.setColorFilter(this.S.p3);
                }
                lw3Var.r.h(canvas, lw3Var.n[this.L]);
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
                lw3 lw3Var = (lw3) this.P.get(i);
                lw3Var.getClass();
                float scale = lw3Var.getScale();
                float alpha = lw3Var.getAlpha() * f;
                Rect rect = gl.Q;
                rect.set(lw3Var.getPaddingLeft() + ((int) lw3Var.getX()), lw3Var.getPaddingTop(), (lw3Var.getWidth() + ((int) lw3Var.getX())) - lw3Var.getPaddingRight(), lw3Var.getHeight() - lw3Var.getPaddingBottom());
                vl vlVar2 = lw3Var.d;
                if (vlVar2 != null) {
                    vlVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = lw3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.p3;
                if (porterDuffColorFilter != null && (vlVar = lw3Var.d) != null) {
                    vlVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, vlVar2, lw3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, vlVar2, lw3Var, alpha);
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
                ko5 ko5Var = ((lw3) arrayList.get(i)).n[this.L];
                if (ko5Var != null) {
                    ko5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw3.i(long):void");
    }
}
