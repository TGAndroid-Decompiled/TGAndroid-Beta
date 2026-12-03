package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class d34 extends ht3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final f34 S;

    public d34(f34 f34Var) {
        this.S = f34Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        boolean z2;
        int i3;
        f34 f34Var = this.S;
        s44 s44Var = f34Var.o3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z3 = true;
        if (arrayList.size() > 4 && mka.o() != 0 && hc6.e(16388)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (s44Var.v2 > 0 && SystemClock.elapsedRealtime() - s44Var.v2 < f34Var.G1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                b44 b44Var = (b44) this.P.get(i4);
                if (b44Var.h != 0.0f || b44Var.n != null || ((i3 = b44Var.a) > s44Var.t2 && i3 < s44Var.u2 && z2)) {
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
                b44 b44Var = (b44) arrayList.get(i);
                em emVar = b44Var.b;
                if (emVar != null) {
                    gr5 gr5Var = b44Var.f[this.L];
                    vl vlVar = emVar.k;
                    if (vlVar != null) {
                        vlVar.setAlpha(emVar.l);
                        emVar.k.h(canvas, gr5Var);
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
        em emVar;
        float f3;
        int i2;
        f34 f34Var = this.S;
        s44 s44Var = f34Var.o3;
        if (this.P != null) {
            canvas.save();
            float f4 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f5 = f;
            while (i3 < this.P.size()) {
                b44 b44Var = (b44) this.P.get(i3);
                if (b44Var.getSpan() == null || (emVar = (em) s44Var.e2.get(b44Var.d.getDocumentId())) == null) {
                    i = i3;
                    f2 = f4;
                } else {
                    int height = (int) (b44Var.getHeight() * 0.03f);
                    Rect rect = pl.Q;
                    rect.set(b44Var.getPaddingLeft() + b44Var.getLeft(), height, b44Var.getRight() - b44Var.getPaddingRight(), ((b44Var.getMeasuredHeight() + height) - b44Var.getPaddingBottom()) - b44Var.getPaddingTop());
                    float f6 = b44Var.h;
                    if (f6 != f4) {
                        f3 = (((1.0f - f6) * 0.2f) + 0.8f) * 1.0f;
                    } else {
                        f3 = 1.0f;
                    }
                    if (s44Var.v2 > 0) {
                        i = i3;
                        if (SystemClock.elapsedRealtime() - s44Var.v2 < f34Var.G1() && s44Var.t2 >= 0 && s44Var.u2 >= 0 && s44Var.v2 > 0) {
                            int S = RecyclerView.S(b44Var);
                            int i4 = s44Var.t2;
                            int i5 = S - i4;
                            int i6 = s44Var.u2 - i4;
                            if (i5 >= 0 && i5 < i6) {
                                SystemClock.elapsedRealtime();
                                k63 k63Var = k63.g;
                                float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - s44Var.v2)) / ((float) Math.max(600L, Math.min(55, i2 - i4) * 40));
                                f2 = 0.0f;
                                float interpolation = k63Var.getInterpolation(yze.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i6;
                                float f8 = f7 / 4.0f;
                                float s = pl.s(interpolation, i5, f7, f8);
                                int i7 = i6 / 4;
                                f3 *= (this.R.getInterpolation(pl.s(interpolation, i5 + i7, i6 + i7, f8)) * 0.5f) + 0.5f;
                                f5 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i3;
                        f2 = f4;
                    }
                    emVar.setAlpha((int) (255.0f * f5));
                    emVar.setBounds(rect);
                    emVar.setColorFilter(s44Var.f2);
                    if (f3 != 1.0f) {
                        canvas.save();
                        canvas.scale(f3, f3, rect.centerX(), rect.centerY());
                        emVar.draw(canvas);
                        canvas.restore();
                    } else {
                        emVar.draw(canvas);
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
                gr5[] gr5VarArr = ((b44) arrayList.get(i)).f;
                if (gr5VarArr != null) {
                    gr5VarArr[this.L].c();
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
        em emVar;
        PorterDuffColorFilter porterDuffColorFilter;
        s44 s44Var = this.S.o3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            b44 b44Var = (b44) this.P.get(i);
            pm span = b44Var.getSpan();
            gr5[] gr5VarArr = b44Var.f;
            if (span != null && (emVar = (em) s44Var.e2.get(b44Var.d.getDocumentId())) != null && emVar.k != null) {
                emVar.s(j);
                vl vlVar = emVar.k;
                int i2 = this.L;
                gr5 Q = vlVar.Q(gr5VarArr[i2], i2);
                gr5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                emVar.setAlpha(255);
                int height = (int) (b44Var.getHeight() * 0.03f);
                Rect rect = pl.Q;
                rect.set((b44Var.getPaddingLeft() + b44Var.getLeft()) - this.O, height, (b44Var.getRight() - b44Var.getPaddingRight()) - this.O, ((b44Var.getMeasuredHeight() + height) - b44Var.getPaddingTop()) - b44Var.getPaddingBottom());
                gr5VarArr[i2].d(rect);
                b44Var.b = emVar;
                gr5 gr5Var = gr5VarArr[i2];
                if (emVar.c()) {
                    porterDuffColorFilter = s44Var.f2;
                } else {
                    porterDuffColorFilter = null;
                }
                gr5Var.z = porterDuffColorFilter;
                arrayList.add(b44Var);
            }
        }
    }
}
