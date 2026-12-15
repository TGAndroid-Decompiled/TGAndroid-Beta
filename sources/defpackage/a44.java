package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class a44 extends fu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final c44 S;

    public a44(c44 c44Var) {
        this.S = c44Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        boolean z2;
        int i3;
        c44 c44Var = this.S;
        p54 p54Var = c44Var.p3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z3 = true;
        if (arrayList.size() > 4 && hoa.o() != 0 && ze6.e(16388)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (p54Var.v2 > 0 && SystemClock.elapsedRealtime() - p54Var.v2 < c44Var.G1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                y44 y44Var = (y44) this.P.get(i4);
                if (y44Var.h != 0.0f || y44Var.n != null || ((i3 = y44Var.a) > p54Var.t2 && i3 < p54Var.u2 && z2)) {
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
                y44 y44Var = (y44) arrayList.get(i);
                qm qmVar = y44Var.b;
                if (qmVar != null) {
                    vt5 vt5Var = y44Var.f[this.L];
                    hm hmVar = qmVar.k;
                    if (hmVar != null) {
                        hmVar.setAlpha(qmVar.l);
                        qmVar.k.h(canvas, vt5Var);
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
        qm qmVar;
        float f3;
        int i2;
        c44 c44Var = this.S;
        p54 p54Var = c44Var.p3;
        if (this.P != null) {
            canvas.save();
            float f4 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f5 = f;
            while (i3 < this.P.size()) {
                y44 y44Var = (y44) this.P.get(i3);
                if (y44Var.getSpan() == null || (qmVar = (qm) p54Var.e2.get(y44Var.d.getDocumentId())) == null) {
                    i = i3;
                    f2 = f4;
                } else {
                    int height = (int) (y44Var.getHeight() * 0.03f);
                    Rect rect = bm.Q;
                    rect.set(y44Var.getPaddingLeft() + y44Var.getLeft(), height, y44Var.getRight() - y44Var.getPaddingRight(), ((y44Var.getMeasuredHeight() + height) - y44Var.getPaddingBottom()) - y44Var.getPaddingTop());
                    float f6 = y44Var.h;
                    if (f6 != f4) {
                        f3 = (((1.0f - f6) * 0.2f) + 0.8f) * 1.0f;
                    } else {
                        f3 = 1.0f;
                    }
                    if (p54Var.v2 > 0) {
                        i = i3;
                        if (SystemClock.elapsedRealtime() - p54Var.v2 < c44Var.G1() && p54Var.t2 >= 0 && p54Var.u2 >= 0 && p54Var.v2 > 0) {
                            int T = RecyclerView.T(y44Var);
                            int i4 = p54Var.t2;
                            int i5 = T - i4;
                            int i6 = p54Var.u2 - i4;
                            if (i5 >= 0 && i5 < i6) {
                                SystemClock.elapsedRealtime();
                                f73 f73Var = f73.g;
                                float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - p54Var.v2)) / ((float) Math.max(600L, Math.min(55, i2 - i4) * 40));
                                f2 = 0.0f;
                                float interpolation = f73Var.getInterpolation(o4f.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i6;
                                float f8 = f7 / 4.0f;
                                float s = bm.s(interpolation, i5, f7, f8);
                                int i7 = i6 / 4;
                                f3 *= (this.R.getInterpolation(bm.s(interpolation, i5 + i7, i6 + i7, f8)) * 0.5f) + 0.5f;
                                f5 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i3;
                        f2 = f4;
                    }
                    qmVar.setAlpha((int) (255.0f * f5));
                    qmVar.setBounds(rect);
                    qmVar.setColorFilter(p54Var.f2);
                    if (f3 != 1.0f) {
                        canvas.save();
                        canvas.scale(f3, f3, rect.centerX(), rect.centerY());
                        qmVar.draw(canvas);
                        canvas.restore();
                    } else {
                        qmVar.draw(canvas);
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
                vt5[] vt5VarArr = ((y44) arrayList.get(i)).f;
                if (vt5VarArr != null) {
                    vt5VarArr[this.L].c();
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
        qm qmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        p54 p54Var = this.S.p3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            y44 y44Var = (y44) this.P.get(i);
            bn span = y44Var.getSpan();
            vt5[] vt5VarArr = y44Var.f;
            if (span != null && (qmVar = (qm) p54Var.e2.get(y44Var.d.getDocumentId())) != null && qmVar.k != null) {
                qmVar.s(j);
                hm hmVar = qmVar.k;
                int i2 = this.L;
                vt5 Q = hmVar.Q(vt5VarArr[i2], i2);
                vt5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                qmVar.setAlpha(255);
                int height = (int) (y44Var.getHeight() * 0.03f);
                Rect rect = bm.Q;
                rect.set((y44Var.getPaddingLeft() + y44Var.getLeft()) - this.O, height, (y44Var.getRight() - y44Var.getPaddingRight()) - this.O, ((y44Var.getMeasuredHeight() + height) - y44Var.getPaddingTop()) - y44Var.getPaddingBottom());
                vt5VarArr[i2].d(rect);
                y44Var.b = qmVar;
                vt5 vt5Var = vt5VarArr[i2];
                if (qmVar.c()) {
                    porterDuffColorFilter = p54Var.f2;
                } else {
                    porterDuffColorFilter = null;
                }
                vt5Var.z = porterDuffColorFilter;
                arrayList.add(y44Var);
            }
        }
    }
}
