package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class h34 extends mt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final j34 S;

    public h34(j34 j34Var) {
        this.S = j34Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        boolean z2;
        int i3;
        j34 j34Var = this.S;
        w44 w44Var = j34Var.p3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z3 = true;
        if (arrayList.size() > 4 && fma.o() != 0 && wc6.e(16388)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (w44Var.v2 > 0 && SystemClock.elapsedRealtime() - w44Var.v2 < j34Var.G1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                f44 f44Var = (f44) this.P.get(i4);
                if (f44Var.h != 0.0f || f44Var.n != null || ((i3 = f44Var.a) > w44Var.t2 && i3 < w44Var.u2 && z2)) {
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
                f44 f44Var = (f44) arrayList.get(i);
                jm jmVar = f44Var.b;
                if (jmVar != null) {
                    ur5 ur5Var = f44Var.f[this.L];
                    am amVar = jmVar.k;
                    if (amVar != null) {
                        amVar.setAlpha(jmVar.l);
                        jmVar.k.h(canvas, ur5Var);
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
        jm jmVar;
        float f3;
        int i2;
        j34 j34Var = this.S;
        w44 w44Var = j34Var.p3;
        if (this.P != null) {
            canvas.save();
            float f4 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f5 = f;
            while (i3 < this.P.size()) {
                f44 f44Var = (f44) this.P.get(i3);
                if (f44Var.getSpan() == null || (jmVar = (jm) w44Var.e2.get(f44Var.d.getDocumentId())) == null) {
                    i = i3;
                    f2 = f4;
                } else {
                    int height = (int) (f44Var.getHeight() * 0.03f);
                    Rect rect = ul.Q;
                    rect.set(f44Var.getPaddingLeft() + f44Var.getLeft(), height, f44Var.getRight() - f44Var.getPaddingRight(), ((f44Var.getMeasuredHeight() + height) - f44Var.getPaddingBottom()) - f44Var.getPaddingTop());
                    float f6 = f44Var.h;
                    if (f6 != f4) {
                        f3 = (((1.0f - f6) * 0.2f) + 0.8f) * 1.0f;
                    } else {
                        f3 = 1.0f;
                    }
                    if (w44Var.v2 > 0) {
                        i = i3;
                        if (SystemClock.elapsedRealtime() - w44Var.v2 < j34Var.G1() && w44Var.t2 >= 0 && w44Var.u2 >= 0 && w44Var.v2 > 0) {
                            int S = RecyclerView.S(f44Var);
                            int i4 = w44Var.t2;
                            int i5 = S - i4;
                            int i6 = w44Var.u2 - i4;
                            if (i5 >= 0 && i5 < i6) {
                                SystemClock.elapsedRealtime();
                                n63 n63Var = n63.g;
                                float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - w44Var.v2)) / ((float) Math.max(600L, Math.min(55, i2 - i4) * 40));
                                f2 = 0.0f;
                                float interpolation = n63Var.getInterpolation(t1f.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i6;
                                float f8 = f7 / 4.0f;
                                float s = ul.s(interpolation, i5, f7, f8);
                                int i7 = i6 / 4;
                                f3 *= (this.R.getInterpolation(ul.s(interpolation, i5 + i7, i6 + i7, f8)) * 0.5f) + 0.5f;
                                f5 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i3;
                        f2 = f4;
                    }
                    jmVar.setAlpha((int) (255.0f * f5));
                    jmVar.setBounds(rect);
                    jmVar.setColorFilter(w44Var.f2);
                    if (f3 != 1.0f) {
                        canvas.save();
                        canvas.scale(f3, f3, rect.centerX(), rect.centerY());
                        jmVar.draw(canvas);
                        canvas.restore();
                    } else {
                        jmVar.draw(canvas);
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
                ur5[] ur5VarArr = ((f44) arrayList.get(i)).f;
                if (ur5VarArr != null) {
                    ur5VarArr[this.L].c();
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
        jm jmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        w44 w44Var = this.S.p3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            f44 f44Var = (f44) this.P.get(i);
            um span = f44Var.getSpan();
            ur5[] ur5VarArr = f44Var.f;
            if (span != null && (jmVar = (jm) w44Var.e2.get(f44Var.d.getDocumentId())) != null && jmVar.k != null) {
                jmVar.s(j);
                am amVar = jmVar.k;
                int i2 = this.L;
                ur5 Q = amVar.Q(ur5VarArr[i2], i2);
                ur5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                jmVar.setAlpha(255);
                int height = (int) (f44Var.getHeight() * 0.03f);
                Rect rect = ul.Q;
                rect.set((f44Var.getPaddingLeft() + f44Var.getLeft()) - this.O, height, (f44Var.getRight() - f44Var.getPaddingRight()) - this.O, ((f44Var.getMeasuredHeight() + height) - f44Var.getPaddingTop()) - f44Var.getPaddingBottom());
                ur5VarArr[i2].d(rect);
                f44Var.b = jmVar;
                ur5 ur5Var = ur5VarArr[i2];
                if (jmVar.c()) {
                    porterDuffColorFilter = w44Var.f2;
                } else {
                    porterDuffColorFilter = null;
                }
                ur5Var.z = porterDuffColorFilter;
                arrayList.add(f44Var);
            }
        }
    }
}
