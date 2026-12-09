package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class l34 extends qt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final n34 S;

    public l34(n34 n34Var) {
        this.S = n34Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        boolean z2;
        int i3;
        n34 n34Var = this.S;
        a54 a54Var = n34Var.p3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z3 = true;
        if (arrayList.size() > 4 && bna.o() != 0 && be6.e(16388)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (a54Var.v2 > 0 && SystemClock.elapsedRealtime() - a54Var.v2 < n34Var.G1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                j44 j44Var = (j44) this.P.get(i4);
                if (j44Var.h != 0.0f || j44Var.n != null || ((i3 = j44Var.a) > a54Var.t2 && i3 < a54Var.u2 && z2)) {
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
                j44 j44Var = (j44) arrayList.get(i);
                qm qmVar = j44Var.b;
                if (qmVar != null) {
                    ys5 ys5Var = j44Var.f[this.L];
                    hm hmVar = qmVar.k;
                    if (hmVar != null) {
                        hmVar.setAlpha(qmVar.l);
                        qmVar.k.h(canvas, ys5Var);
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
        n34 n34Var = this.S;
        a54 a54Var = n34Var.p3;
        if (this.P != null) {
            canvas.save();
            float f4 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f5 = f;
            while (i3 < this.P.size()) {
                j44 j44Var = (j44) this.P.get(i3);
                if (j44Var.getSpan() == null || (qmVar = (qm) a54Var.e2.get(j44Var.d.getDocumentId())) == null) {
                    i = i3;
                    f2 = f4;
                } else {
                    int height = (int) (j44Var.getHeight() * 0.03f);
                    Rect rect = bm.Q;
                    rect.set(j44Var.getPaddingLeft() + j44Var.getLeft(), height, j44Var.getRight() - j44Var.getPaddingRight(), ((j44Var.getMeasuredHeight() + height) - j44Var.getPaddingBottom()) - j44Var.getPaddingTop());
                    float f6 = j44Var.h;
                    if (f6 != f4) {
                        f3 = (((1.0f - f6) * 0.2f) + 0.8f) * 1.0f;
                    } else {
                        f3 = 1.0f;
                    }
                    if (a54Var.v2 > 0) {
                        i = i3;
                        if (SystemClock.elapsedRealtime() - a54Var.v2 < n34Var.G1() && a54Var.t2 >= 0 && a54Var.u2 >= 0 && a54Var.v2 > 0) {
                            int S = RecyclerView.S(j44Var);
                            int i4 = a54Var.t2;
                            int i5 = S - i4;
                            int i6 = a54Var.u2 - i4;
                            if (i5 >= 0 && i5 < i6) {
                                SystemClock.elapsedRealtime();
                                t63 t63Var = t63.g;
                                float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - a54Var.v2)) / ((float) Math.max(600L, Math.min(55, i2 - i4) * 40));
                                f2 = 0.0f;
                                float interpolation = t63Var.getInterpolation(r2f.a(elapsedRealtime, 0.0f, 1.0f));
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
                    qmVar.setColorFilter(a54Var.f2);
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
                ys5[] ys5VarArr = ((j44) arrayList.get(i)).f;
                if (ys5VarArr != null) {
                    ys5VarArr[this.L].c();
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
        a54 a54Var = this.S.p3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            j44 j44Var = (j44) this.P.get(i);
            bn span = j44Var.getSpan();
            ys5[] ys5VarArr = j44Var.f;
            if (span != null && (qmVar = (qm) a54Var.e2.get(j44Var.d.getDocumentId())) != null && qmVar.k != null) {
                qmVar.s(j);
                hm hmVar = qmVar.k;
                int i2 = this.L;
                ys5 Q = hmVar.Q(ys5VarArr[i2], i2);
                ys5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                qmVar.setAlpha(255);
                int height = (int) (j44Var.getHeight() * 0.03f);
                Rect rect = bm.Q;
                rect.set((j44Var.getPaddingLeft() + j44Var.getLeft()) - this.O, height, (j44Var.getRight() - j44Var.getPaddingRight()) - this.O, ((j44Var.getMeasuredHeight() + height) - j44Var.getPaddingTop()) - j44Var.getPaddingBottom());
                ys5VarArr[i2].d(rect);
                j44Var.b = qmVar;
                ys5 ys5Var = ys5VarArr[i2];
                if (qmVar.c()) {
                    porterDuffColorFilter = a54Var.f2;
                } else {
                    porterDuffColorFilter = null;
                }
                ys5Var.z = porterDuffColorFilter;
                arrayList.add(j44Var);
            }
        }
    }
}
