package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class i14 extends pr3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final k14 S;

    public i14(k14 k14Var) {
        this.S = k14Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        boolean z2;
        int i3;
        k14 k14Var = this.S;
        x24 x24Var = k14Var.o3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z3 = true;
        if (arrayList.size() > 4 && kha.o() != 0 && l96.e(16388)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (x24Var.v2 > 0 && SystemClock.elapsedRealtime() - x24Var.v2 < k14Var.C1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                g24 g24Var = (g24) this.P.get(i4);
                if (g24Var.h != 0.0f || g24Var.n != null || ((i3 = g24Var.a) > x24Var.t2 && i3 < x24Var.u2 && z2)) {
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
                g24 g24Var = (g24) arrayList.get(i);
                vl vlVar = g24Var.b;
                if (vlVar != null) {
                    ko5 ko5Var = g24Var.f[this.L];
                    ml mlVar = vlVar.k;
                    if (mlVar != null) {
                        mlVar.setAlpha(vlVar.l);
                        vlVar.k.h(canvas, ko5Var);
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
        k14 k14Var = this.S;
        x24 x24Var = k14Var.o3;
        if (this.P != null) {
            canvas.save();
            float f4 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f5 = f;
            while (i3 < this.P.size()) {
                g24 g24Var = (g24) this.P.get(i3);
                if (g24Var.getSpan() == null || (vlVar = (vl) x24Var.e2.get(g24Var.d.getDocumentId())) == null) {
                    i = i3;
                    f2 = f4;
                } else {
                    int height = (int) (g24Var.getHeight() * 0.03f);
                    Rect rect = gl.Q;
                    rect.set(g24Var.getPaddingLeft() + g24Var.getLeft(), height, g24Var.getRight() - g24Var.getPaddingRight(), ((g24Var.getMeasuredHeight() + height) - g24Var.getPaddingBottom()) - g24Var.getPaddingTop());
                    float f6 = g24Var.h;
                    if (f6 != f4) {
                        f3 = (((1.0f - f6) * 0.2f) + 0.8f) * 1.0f;
                    } else {
                        f3 = 1.0f;
                    }
                    if (x24Var.v2 > 0) {
                        i = i3;
                        if (SystemClock.elapsedRealtime() - x24Var.v2 < k14Var.C1() && x24Var.t2 >= 0 && x24Var.u2 >= 0 && x24Var.v2 > 0) {
                            int S = RecyclerView.S(g24Var);
                            int i4 = x24Var.t2;
                            int i5 = S - i4;
                            int i6 = x24Var.u2 - i4;
                            if (i5 >= 0 && i5 < i6) {
                                SystemClock.elapsedRealtime();
                                t43 t43Var = t43.g;
                                float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - x24Var.v2)) / ((float) Math.max(600L, Math.min(55, i2 - i4) * 40));
                                f2 = 0.0f;
                                float interpolation = t43Var.getInterpolation(bwe.a(elapsedRealtime, 0.0f, 1.0f));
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
                    vlVar.setColorFilter(x24Var.f2);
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
                ko5[] ko5VarArr = ((g24) arrayList.get(i)).f;
                if (ko5VarArr != null) {
                    ko5VarArr[this.L].c();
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
        x24 x24Var = this.S.o3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            g24 g24Var = (g24) this.P.get(i);
            gm span = g24Var.getSpan();
            ko5[] ko5VarArr = g24Var.f;
            if (span != null && (vlVar = (vl) x24Var.e2.get(g24Var.d.getDocumentId())) != null && vlVar.k != null) {
                vlVar.s(j);
                ml mlVar = vlVar.k;
                int i2 = this.L;
                ko5 Q = mlVar.Q(ko5VarArr[i2], i2);
                ko5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                vlVar.setAlpha(255);
                int height = (int) (g24Var.getHeight() * 0.03f);
                Rect rect = gl.Q;
                rect.set((g24Var.getPaddingLeft() + g24Var.getLeft()) - this.O, height, (g24Var.getRight() - g24Var.getPaddingRight()) - this.O, ((g24Var.getMeasuredHeight() + height) - g24Var.getPaddingTop()) - g24Var.getPaddingBottom());
                ko5VarArr[i2].d(rect);
                g24Var.b = vlVar;
                ko5 ko5Var = ko5VarArr[i2];
                if (vlVar.c()) {
                    porterDuffColorFilter = x24Var.f2;
                } else {
                    porterDuffColorFilter = null;
                }
                ko5Var.z = porterDuffColorFilter;
                arrayList.add(g24Var);
            }
        }
    }
}
