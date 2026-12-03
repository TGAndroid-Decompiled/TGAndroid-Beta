package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class c34 extends gt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final e34 S;

    public c34(e34 e34Var) {
        this.S = e34Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        boolean z2;
        int i3;
        e34 e34Var = this.S;
        r44 r44Var = e34Var.o3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z3 = true;
        if (arrayList.size() > 4 && lka.o() != 0 && fc6.e(16388)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (r44Var.v2 > 0 && SystemClock.elapsedRealtime() - r44Var.v2 < e34Var.G1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                a44 a44Var = (a44) this.P.get(i4);
                if (a44Var.h != 0.0f || a44Var.n != null || ((i3 = a44Var.a) > r44Var.t2 && i3 < r44Var.u2 && z2)) {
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
                a44 a44Var = (a44) arrayList.get(i);
                dm dmVar = a44Var.b;
                if (dmVar != null) {
                    er5 er5Var = a44Var.f[this.L];
                    ul ulVar = dmVar.k;
                    if (ulVar != null) {
                        ulVar.setAlpha(dmVar.l);
                        dmVar.k.h(canvas, er5Var);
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
        dm dmVar;
        float f3;
        int i2;
        e34 e34Var = this.S;
        r44 r44Var = e34Var.o3;
        if (this.P != null) {
            canvas.save();
            float f4 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f5 = f;
            while (i3 < this.P.size()) {
                a44 a44Var = (a44) this.P.get(i3);
                if (a44Var.getSpan() == null || (dmVar = (dm) r44Var.e2.get(a44Var.d.getDocumentId())) == null) {
                    i = i3;
                    f2 = f4;
                } else {
                    int height = (int) (a44Var.getHeight() * 0.03f);
                    Rect rect = ol.Q;
                    rect.set(a44Var.getPaddingLeft() + a44Var.getLeft(), height, a44Var.getRight() - a44Var.getPaddingRight(), ((a44Var.getMeasuredHeight() + height) - a44Var.getPaddingBottom()) - a44Var.getPaddingTop());
                    float f6 = a44Var.h;
                    if (f6 != f4) {
                        f3 = (((1.0f - f6) * 0.2f) + 0.8f) * 1.0f;
                    } else {
                        f3 = 1.0f;
                    }
                    if (r44Var.v2 > 0) {
                        i = i3;
                        if (SystemClock.elapsedRealtime() - r44Var.v2 < e34Var.G1() && r44Var.t2 >= 0 && r44Var.u2 >= 0 && r44Var.v2 > 0) {
                            int S = RecyclerView.S(a44Var);
                            int i4 = r44Var.t2;
                            int i5 = S - i4;
                            int i6 = r44Var.u2 - i4;
                            if (i5 >= 0 && i5 < i6) {
                                SystemClock.elapsedRealtime();
                                j63 j63Var = j63.g;
                                float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - r44Var.v2)) / ((float) Math.max(600L, Math.min(55, i2 - i4) * 40));
                                f2 = 0.0f;
                                float interpolation = j63Var.getInterpolation(yze.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i6;
                                float f8 = f7 / 4.0f;
                                float s = ol.s(interpolation, i5, f7, f8);
                                int i7 = i6 / 4;
                                f3 *= (this.R.getInterpolation(ol.s(interpolation, i5 + i7, i6 + i7, f8)) * 0.5f) + 0.5f;
                                f5 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i3;
                        f2 = f4;
                    }
                    dmVar.setAlpha((int) (255.0f * f5));
                    dmVar.setBounds(rect);
                    dmVar.setColorFilter(r44Var.f2);
                    if (f3 != 1.0f) {
                        canvas.save();
                        canvas.scale(f3, f3, rect.centerX(), rect.centerY());
                        dmVar.draw(canvas);
                        canvas.restore();
                    } else {
                        dmVar.draw(canvas);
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
                er5[] er5VarArr = ((a44) arrayList.get(i)).f;
                if (er5VarArr != null) {
                    er5VarArr[this.L].c();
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
        dm dmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        r44 r44Var = this.S.o3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            a44 a44Var = (a44) this.P.get(i);
            om span = a44Var.getSpan();
            er5[] er5VarArr = a44Var.f;
            if (span != null && (dmVar = (dm) r44Var.e2.get(a44Var.d.getDocumentId())) != null && dmVar.k != null) {
                dmVar.s(j);
                ul ulVar = dmVar.k;
                int i2 = this.L;
                er5 Q = ulVar.Q(er5VarArr[i2], i2);
                er5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                dmVar.setAlpha(255);
                int height = (int) (a44Var.getHeight() * 0.03f);
                Rect rect = ol.Q;
                rect.set((a44Var.getPaddingLeft() + a44Var.getLeft()) - this.O, height, (a44Var.getRight() - a44Var.getPaddingRight()) - this.O, ((a44Var.getMeasuredHeight() + height) - a44Var.getPaddingTop()) - a44Var.getPaddingBottom());
                er5VarArr[i2].d(rect);
                a44Var.b = dmVar;
                er5 er5Var = er5VarArr[i2];
                if (dmVar.c()) {
                    porterDuffColorFilter = r44Var.f2;
                } else {
                    porterDuffColorFilter = null;
                }
                er5Var.z = porterDuffColorFilter;
                arrayList.add(a44Var);
            }
        }
    }
}
