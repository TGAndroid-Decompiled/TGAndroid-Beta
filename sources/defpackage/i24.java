package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class i24 extends ns3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final k24 S;

    public i24(k24 k24Var) {
        this.S = k24Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        boolean z2;
        int i3;
        k24 k24Var = this.S;
        x34 x34Var = k24Var.o3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z3 = true;
        if (arrayList.size() > 4 && vja.o() != 0 && mb6.e(16388)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (x34Var.v2 > 0 && SystemClock.elapsedRealtime() - x34Var.v2 < k24Var.F1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                g34 g34Var = (g34) this.P.get(i4);
                if (g34Var.h != 0.0f || g34Var.n != null || ((i3 = g34Var.a) > x34Var.t2 && i3 < x34Var.u2 && z2)) {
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
                g34 g34Var = (g34) arrayList.get(i);
                vl vlVar = g34Var.b;
                if (vlVar != null) {
                    lq5 lq5Var = g34Var.f[this.L];
                    ml mlVar = vlVar.k;
                    if (mlVar != null) {
                        mlVar.setAlpha(vlVar.l);
                        vlVar.k.h(canvas, lq5Var);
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
        vl vlVar;
        float f3;
        int i2;
        k24 k24Var = this.S;
        x34 x34Var = k24Var.o3;
        if (this.P != null) {
            canvas.save();
            float f4 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f5 = f;
            while (i3 < this.P.size()) {
                g34 g34Var = (g34) this.P.get(i3);
                if (g34Var.getSpan() == null || (vlVar = (vl) x34Var.e2.get(g34Var.d.getDocumentId())) == null) {
                    i = i3;
                    f2 = f4;
                } else {
                    int height = (int) (g34Var.getHeight() * 0.03f);
                    Rect rect = gl.Q;
                    rect.set(g34Var.getPaddingLeft() + g34Var.getLeft(), height, g34Var.getRight() - g34Var.getPaddingRight(), ((g34Var.getMeasuredHeight() + height) - g34Var.getPaddingBottom()) - g34Var.getPaddingTop());
                    float f6 = g34Var.h;
                    if (f6 != f4) {
                        f3 = (((1.0f - f6) * 0.2f) + 0.8f) * 1.0f;
                    } else {
                        f3 = 1.0f;
                    }
                    if (x34Var.v2 > 0) {
                        i = i3;
                        if (SystemClock.elapsedRealtime() - x34Var.v2 < k24Var.F1() && x34Var.t2 >= 0 && x34Var.u2 >= 0 && x34Var.v2 > 0) {
                            int S = RecyclerView.S(g34Var);
                            int i4 = x34Var.t2;
                            int i5 = S - i4;
                            int i6 = x34Var.u2 - i4;
                            if (i5 >= 0 && i5 < i6) {
                                SystemClock.elapsedRealtime();
                                q53 q53Var = q53.g;
                                float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - x34Var.v2)) / ((float) Math.max(600L, Math.min(55, i2 - i4) * 40));
                                f2 = 0.0f;
                                float interpolation = q53Var.getInterpolation(aze.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i6;
                                float f8 = f7 / 4.0f;
                                float s = gl.s(interpolation, i5, f7, f8);
                                int i7 = i6 / 4;
                                f3 *= (this.R.getInterpolation(gl.s(interpolation, i5 + i7, i6 + i7, f8)) * 0.5f) + 0.5f;
                                f5 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i3;
                        f2 = f4;
                    }
                    vlVar.setAlpha((int) (255.0f * f5));
                    vlVar.setBounds(rect);
                    vlVar.setColorFilter(x34Var.f2);
                    if (f3 != 1.0f) {
                        canvas.save();
                        canvas.scale(f3, f3, rect.centerX(), rect.centerY());
                        vlVar.draw(canvas);
                        canvas.restore();
                    } else {
                        vlVar.draw(canvas);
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
                lq5[] lq5VarArr = ((g34) arrayList.get(i)).f;
                if (lq5VarArr != null) {
                    lq5VarArr[this.L].c();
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
        vl vlVar;
        PorterDuffColorFilter porterDuffColorFilter;
        x34 x34Var = this.S.o3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            g34 g34Var = (g34) this.P.get(i);
            gm span = g34Var.getSpan();
            lq5[] lq5VarArr = g34Var.f;
            if (span != null && (vlVar = (vl) x34Var.e2.get(g34Var.d.getDocumentId())) != null && vlVar.k != null) {
                vlVar.s(j);
                ml mlVar = vlVar.k;
                int i2 = this.L;
                lq5 Q = mlVar.Q(lq5VarArr[i2], i2);
                lq5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                vlVar.setAlpha(255);
                int height = (int) (g34Var.getHeight() * 0.03f);
                Rect rect = gl.Q;
                rect.set((g34Var.getPaddingLeft() + g34Var.getLeft()) - this.O, height, (g34Var.getRight() - g34Var.getPaddingRight()) - this.O, ((g34Var.getMeasuredHeight() + height) - g34Var.getPaddingTop()) - g34Var.getPaddingBottom());
                lq5VarArr[i2].d(rect);
                g34Var.b = vlVar;
                lq5 lq5Var = lq5VarArr[i2];
                if (vlVar.c()) {
                    porterDuffColorFilter = x34Var.f2;
                } else {
                    porterDuffColorFilter = null;
                }
                lq5Var.z = porterDuffColorFilter;
                arrayList.add(g34Var);
            }
        }
    }
}
