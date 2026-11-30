package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class l14 extends sr3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final n14 S;

    public l14(n14 n14Var) {
        this.S = n14Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        boolean z2;
        int i3;
        n14 n14Var = this.S;
        a34 a34Var = n14Var.o3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z3 = true;
        if (arrayList.size() > 4 && qia.o() != 0 && oa6.e(16388)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (a34Var.v2 > 0 && SystemClock.elapsedRealtime() - a34Var.v2 < n14Var.C1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                j24 j24Var = (j24) this.P.get(i4);
                if (j24Var.h != 0.0f || j24Var.n != null || ((i3 = j24Var.a) > a34Var.t2 && i3 < a34Var.u2 && z2)) {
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
                j24 j24Var = (j24) arrayList.get(i);
                wl wlVar = j24Var.b;
                if (wlVar != null) {
                    op5 op5Var = j24Var.f[this.L];
                    nl nlVar = wlVar.k;
                    if (nlVar != null) {
                        nlVar.setAlpha(wlVar.l);
                        wlVar.k.h(canvas, op5Var);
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
        wl wlVar;
        float f3;
        int i2;
        n14 n14Var = this.S;
        a34 a34Var = n14Var.o3;
        if (this.P != null) {
            canvas.save();
            float f4 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f5 = f;
            while (i3 < this.P.size()) {
                j24 j24Var = (j24) this.P.get(i3);
                if (j24Var.getSpan() == null || (wlVar = (wl) a34Var.e2.get(j24Var.d.getDocumentId())) == null) {
                    i = i3;
                    f2 = f4;
                } else {
                    int height = (int) (j24Var.getHeight() * 0.03f);
                    Rect rect = hl.Q;
                    rect.set(j24Var.getPaddingLeft() + j24Var.getLeft(), height, j24Var.getRight() - j24Var.getPaddingRight(), ((j24Var.getMeasuredHeight() + height) - j24Var.getPaddingBottom()) - j24Var.getPaddingTop());
                    float f6 = j24Var.h;
                    if (f6 != f4) {
                        f3 = (((1.0f - f6) * 0.2f) + 0.8f) * 1.0f;
                    } else {
                        f3 = 1.0f;
                    }
                    if (a34Var.v2 > 0) {
                        i = i3;
                        if (SystemClock.elapsedRealtime() - a34Var.v2 < n14Var.C1() && a34Var.t2 >= 0 && a34Var.u2 >= 0 && a34Var.v2 > 0) {
                            int S = RecyclerView.S(j24Var);
                            int i4 = a34Var.t2;
                            int i5 = S - i4;
                            int i6 = a34Var.u2 - i4;
                            if (i5 >= 0 && i5 < i6) {
                                SystemClock.elapsedRealtime();
                                v43 v43Var = v43.g;
                                float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - a34Var.v2)) / ((float) Math.max(600L, Math.min(55, i2 - i4) * 40));
                                f2 = 0.0f;
                                float interpolation = v43Var.getInterpolation(xxe.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i6;
                                float f8 = f7 / 4.0f;
                                float s = hl.s(interpolation, i5, f7, f8);
                                int i7 = i6 / 4;
                                f3 *= (this.R.getInterpolation(hl.s(interpolation, i5 + i7, i6 + i7, f8)) * 0.5f) + 0.5f;
                                f5 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i3;
                        f2 = f4;
                    }
                    wlVar.setAlpha((int) (255.0f * f5));
                    wlVar.setBounds(rect);
                    wlVar.setColorFilter(a34Var.f2);
                    if (f3 != 1.0f) {
                        canvas.save();
                        canvas.scale(f3, f3, rect.centerX(), rect.centerY());
                        wlVar.draw(canvas);
                        canvas.restore();
                    } else {
                        wlVar.draw(canvas);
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
                op5[] op5VarArr = ((j24) arrayList.get(i)).f;
                if (op5VarArr != null) {
                    op5VarArr[this.L].c();
                }
                i++;
            } else {
                this.S.o3.Q.invalidate();
                return;
            }
        }
    }

    @Override
    public final void i(long j) {
        wl wlVar;
        PorterDuffColorFilter porterDuffColorFilter;
        a34 a34Var = this.S.o3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            j24 j24Var = (j24) this.P.get(i);
            hm span = j24Var.getSpan();
            op5[] op5VarArr = j24Var.f;
            if (span != null && (wlVar = (wl) a34Var.e2.get(j24Var.d.getDocumentId())) != null && wlVar.k != null) {
                wlVar.s(j);
                nl nlVar = wlVar.k;
                int i2 = this.L;
                op5 Q = nlVar.Q(op5VarArr[i2], i2);
                op5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                wlVar.setAlpha(255);
                int height = (int) (j24Var.getHeight() * 0.03f);
                Rect rect = hl.Q;
                rect.set((j24Var.getPaddingLeft() + j24Var.getLeft()) - this.O, height, (j24Var.getRight() - j24Var.getPaddingRight()) - this.O, ((j24Var.getMeasuredHeight() + height) - j24Var.getPaddingTop()) - j24Var.getPaddingBottom());
                op5VarArr[i2].d(rect);
                j24Var.b = wlVar;
                op5 op5Var = op5VarArr[i2];
                if (wlVar.c()) {
                    porterDuffColorFilter = a34Var.f2;
                } else {
                    porterDuffColorFilter = null;
                }
                op5Var.z = porterDuffColorFilter;
                arrayList.add(j24Var);
            }
        }
    }
}
