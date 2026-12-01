package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class h24 extends ms3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final j24 S;

    public h24(j24 j24Var) {
        this.S = j24Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        boolean z2;
        int i3;
        j24 j24Var = this.S;
        w34 w34Var = j24Var.o3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z3 = true;
        if (arrayList.size() > 4 && sja.o() != 0 && mb6.e(16388)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (w34Var.v2 > 0 && SystemClock.elapsedRealtime() - w34Var.v2 < j24Var.F1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                f34 f34Var = (f34) this.P.get(i4);
                if (f34Var.h != 0.0f || f34Var.n != null || ((i3 = f34Var.a) > w34Var.t2 && i3 < w34Var.u2 && z2)) {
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
                f34 f34Var = (f34) arrayList.get(i);
                vl vlVar = f34Var.b;
                if (vlVar != null) {
                    kq5 kq5Var = f34Var.f[this.L];
                    ml mlVar = vlVar.k;
                    if (mlVar != null) {
                        mlVar.setAlpha(vlVar.l);
                        vlVar.k.h(canvas, kq5Var);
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
        j24 j24Var = this.S;
        w34 w34Var = j24Var.o3;
        if (this.P != null) {
            canvas.save();
            float f4 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f5 = f;
            while (i3 < this.P.size()) {
                f34 f34Var = (f34) this.P.get(i3);
                if (f34Var.getSpan() == null || (vlVar = (vl) w34Var.e2.get(f34Var.d.getDocumentId())) == null) {
                    i = i3;
                    f2 = f4;
                } else {
                    int height = (int) (f34Var.getHeight() * 0.03f);
                    Rect rect = gl.Q;
                    rect.set(f34Var.getPaddingLeft() + f34Var.getLeft(), height, f34Var.getRight() - f34Var.getPaddingRight(), ((f34Var.getMeasuredHeight() + height) - f34Var.getPaddingBottom()) - f34Var.getPaddingTop());
                    float f6 = f34Var.h;
                    if (f6 != f4) {
                        f3 = (((1.0f - f6) * 0.2f) + 0.8f) * 1.0f;
                    } else {
                        f3 = 1.0f;
                    }
                    if (w34Var.v2 > 0) {
                        i = i3;
                        if (SystemClock.elapsedRealtime() - w34Var.v2 < j24Var.F1() && w34Var.t2 >= 0 && w34Var.u2 >= 0 && w34Var.v2 > 0) {
                            int S = RecyclerView.S(f34Var);
                            int i4 = w34Var.t2;
                            int i5 = S - i4;
                            int i6 = w34Var.u2 - i4;
                            if (i5 >= 0 && i5 < i6) {
                                SystemClock.elapsedRealtime();
                                q53 q53Var = q53.g;
                                float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - w34Var.v2)) / ((float) Math.max(600L, Math.min(55, i2 - i4) * 40));
                                f2 = 0.0f;
                                float interpolation = q53Var.getInterpolation(xye.a(elapsedRealtime, 0.0f, 1.0f));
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
                    vlVar.setColorFilter(w34Var.f2);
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
                kq5[] kq5VarArr = ((f34) arrayList.get(i)).f;
                if (kq5VarArr != null) {
                    kq5VarArr[this.L].c();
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
        w34 w34Var = this.S.o3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            f34 f34Var = (f34) this.P.get(i);
            gm span = f34Var.getSpan();
            kq5[] kq5VarArr = f34Var.f;
            if (span != null && (vlVar = (vl) w34Var.e2.get(f34Var.d.getDocumentId())) != null && vlVar.k != null) {
                vlVar.s(j);
                ml mlVar = vlVar.k;
                int i2 = this.L;
                kq5 Q = mlVar.Q(kq5VarArr[i2], i2);
                kq5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                vlVar.setAlpha(255);
                int height = (int) (f34Var.getHeight() * 0.03f);
                Rect rect = gl.Q;
                rect.set((f34Var.getPaddingLeft() + f34Var.getLeft()) - this.O, height, (f34Var.getRight() - f34Var.getPaddingRight()) - this.O, ((f34Var.getMeasuredHeight() + height) - f34Var.getPaddingTop()) - f34Var.getPaddingBottom());
                kq5VarArr[i2].d(rect);
                f34Var.b = vlVar;
                kq5 kq5Var = kq5VarArr[i2];
                if (vlVar.c()) {
                    porterDuffColorFilter = w34Var.f2;
                } else {
                    porterDuffColorFilter = null;
                }
                kq5Var.z = porterDuffColorFilter;
                arrayList.add(f34Var);
            }
        }
    }
}
