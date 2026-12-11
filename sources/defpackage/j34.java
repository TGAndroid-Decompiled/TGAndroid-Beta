package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class j34 extends ot3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final l34 S;

    public j34(l34 l34Var) {
        this.S = l34Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        boolean z2;
        int i3;
        l34 l34Var = this.S;
        y44 y44Var = l34Var.p3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z3 = true;
        if (arrayList.size() > 4 && uma.o() != 0 && ae6.e(16388)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (y44Var.v2 > 0 && SystemClock.elapsedRealtime() - y44Var.v2 < l34Var.G1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                h44 h44Var = (h44) this.P.get(i4);
                if (h44Var.h != 0.0f || h44Var.n != null || ((i3 = h44Var.a) > y44Var.t2 && i3 < y44Var.u2 && z2)) {
                    break;
                }
            }
        }
        z3 = z;
        if (z3) {
            i(System.currentTimeMillis());
            d(canvas, 1.0f);
            k();
            return;
        }
        super.a(canvas, j, i, i2, 1.0f);
    }

    @Override
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i < arrayList.size()) {
                h44 h44Var = (h44) arrayList.get(i);
                pm pmVar = h44Var.b;
                if (pmVar != null) {
                    xs5 xs5Var = h44Var.f[this.L];
                    gm gmVar = pmVar.k;
                    if (gmVar != null) {
                        gmVar.setAlpha(pmVar.l);
                        pmVar.k.h(canvas, xs5Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        pm pmVar;
        float f3;
        int i2;
        l34 l34Var = this.S;
        y44 y44Var = l34Var.p3;
        if (this.P != null) {
            canvas.save();
            float f4 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f5 = f;
            while (i3 < this.P.size()) {
                h44 h44Var = (h44) this.P.get(i3);
                if (h44Var.getSpan() == null || (pmVar = (pm) y44Var.e2.get(h44Var.d.getDocumentId())) == null) {
                    i = i3;
                    f2 = f4;
                } else {
                    int height = (int) (h44Var.getHeight() * 0.03f);
                    Rect rect = am.Q;
                    rect.set(h44Var.getPaddingLeft() + h44Var.getLeft(), height, h44Var.getRight() - h44Var.getPaddingRight(), ((h44Var.getMeasuredHeight() + height) - h44Var.getPaddingBottom()) - h44Var.getPaddingTop());
                    float f6 = h44Var.h;
                    if (f6 != f4) {
                        f3 = (((1.0f - f6) * 0.2f) + 0.8f) * 1.0f;
                    } else {
                        f3 = 1.0f;
                    }
                    if (y44Var.v2 > 0) {
                        i = i3;
                        if (SystemClock.elapsedRealtime() - y44Var.v2 < l34Var.G1() && y44Var.t2 >= 0 && y44Var.u2 >= 0 && y44Var.v2 > 0) {
                            int S = RecyclerView.S(h44Var);
                            int i4 = y44Var.t2;
                            int i5 = S - i4;
                            int i6 = y44Var.u2 - i4;
                            if (i5 >= 0 && i5 < i6) {
                                SystemClock.elapsedRealtime();
                                r63 r63Var = r63.g;
                                float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - y44Var.v2)) / ((float) Math.max(600L, Math.min(55, i2 - i4) * 40));
                                f2 = 0.0f;
                                float interpolation = r63Var.getInterpolation(i2f.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i6;
                                float f8 = f7 / 4.0f;
                                float s = am.s(interpolation, i5, f7, f8);
                                int i7 = i6 / 4;
                                f3 *= (this.R.getInterpolation(am.s(interpolation, i5 + i7, i6 + i7, f8)) * 0.5f) + 0.5f;
                                f5 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i3;
                        f2 = f4;
                    }
                    pmVar.setAlpha((int) (255.0f * f5));
                    pmVar.setBounds(rect);
                    pmVar.setColorFilter(y44Var.f2);
                    if (f3 != 1.0f) {
                        canvas.save();
                        canvas.scale(f3, f3, rect.centerX(), rect.centerY());
                        pmVar.draw(canvas);
                        canvas.restore();
                    } else {
                        pmVar.draw(canvas);
                    }
                }
                float f9 = f2;
                i3 = i + 1;
                f4 = f9;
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
                xs5[] xs5VarArr = ((h44) arrayList.get(i)).f;
                if (xs5VarArr != null) {
                    xs5VarArr[this.L].c();
                }
                i++;
            } else {
                this.S.p3.Q.invalidate();
                return;
            }
        }
    }

    @Override
    public final void i(long j) {
        pm pmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        y44 y44Var = this.S.p3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            h44 h44Var = (h44) this.P.get(i);
            an span = h44Var.getSpan();
            xs5[] xs5VarArr = h44Var.f;
            if (span != null && (pmVar = (pm) y44Var.e2.get(h44Var.d.getDocumentId())) != null && pmVar.k != null) {
                pmVar.s(j);
                gm gmVar = pmVar.k;
                int i2 = this.L;
                xs5 Q = gmVar.Q(xs5VarArr[i2], i2);
                xs5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                pmVar.setAlpha(255);
                int height = (int) (h44Var.getHeight() * 0.03f);
                Rect rect = am.Q;
                rect.set((h44Var.getPaddingLeft() + h44Var.getLeft()) - this.O, height, (h44Var.getRight() - h44Var.getPaddingRight()) - this.O, ((h44Var.getMeasuredHeight() + height) - h44Var.getPaddingTop()) - h44Var.getPaddingBottom());
                xs5VarArr[i2].d(rect);
                h44Var.b = pmVar;
                xs5 xs5Var = xs5VarArr[i2];
                if (pmVar.c()) {
                    porterDuffColorFilter = y44Var.f2;
                } else {
                    porterDuffColorFilter = null;
                }
                xs5Var.z = porterDuffColorFilter;
                arrayList.add(h44Var);
            }
        }
    }
}
