package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class e24 extends ns3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final g24 S;

    public e24(g24 g24Var) {
        this.S = g24Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        boolean z2;
        int i3;
        g24 g24Var = this.S;
        t34 t34Var = g24Var.o3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z3 = true;
        if (arrayList.size() > 4 && rha.o() != 0 && ga6.e(16388)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (t34Var.v2 > 0 && SystemClock.elapsedRealtime() - t34Var.v2 < g24Var.B1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                c34 c34Var = (c34) this.P.get(i4);
                if (c34Var.h != 0.0f || c34Var.n != null || ((i3 = c34Var.a) > t34Var.t2 && i3 < t34Var.u2 && z2)) {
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
                c34 c34Var = (c34) arrayList.get(i);
                wm wmVar = c34Var.b;
                if (wmVar != null) {
                    gp5 gp5Var = c34Var.f[this.L];
                    nm nmVar = wmVar.k;
                    if (nmVar != null) {
                        nmVar.setAlpha(wmVar.l);
                        wmVar.k.h(canvas, gp5Var);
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
        wm wmVar;
        float f3;
        int i2;
        g24 g24Var = this.S;
        t34 t34Var = g24Var.o3;
        if (this.P != null) {
            canvas.save();
            float f4 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f5 = f;
            while (i3 < this.P.size()) {
                c34 c34Var = (c34) this.P.get(i3);
                if (c34Var.getSpan() == null || (wmVar = (wm) t34Var.e2.get(c34Var.d.getDocumentId())) == null) {
                    i = i3;
                    f2 = f4;
                } else {
                    int height = (int) (c34Var.getHeight() * 0.03f);
                    Rect rect = hm.Q;
                    rect.set(c34Var.getPaddingLeft() + c34Var.getLeft(), height, c34Var.getRight() - c34Var.getPaddingRight(), ((c34Var.getMeasuredHeight() + height) - c34Var.getPaddingBottom()) - c34Var.getPaddingTop());
                    float f6 = c34Var.h;
                    if (f6 != f4) {
                        f3 = (((1.0f - f6) * 0.2f) + 0.8f) * 1.0f;
                    } else {
                        f3 = 1.0f;
                    }
                    if (t34Var.v2 > 0) {
                        i = i3;
                        if (SystemClock.elapsedRealtime() - t34Var.v2 < g24Var.B1() && t34Var.t2 >= 0 && t34Var.u2 >= 0 && t34Var.v2 > 0) {
                            int S = RecyclerView.S(c34Var);
                            int i4 = t34Var.t2;
                            int i5 = S - i4;
                            int i6 = t34Var.u2 - i4;
                            if (i5 >= 0 && i5 < i6) {
                                SystemClock.elapsedRealtime();
                                r53 r53Var = r53.g;
                                float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - t34Var.v2)) / ((float) Math.max(600L, Math.min(55, i2 - i4) * 40));
                                f2 = 0.0f;
                                float interpolation = r53Var.getInterpolation(owe.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i6;
                                float f8 = f7 / 4.0f;
                                float s = hm.s(interpolation, i5, f7, f8);
                                int i7 = i6 / 4;
                                f3 *= (this.R.getInterpolation(hm.s(interpolation, i5 + i7, i6 + i7, f8)) * 0.5f) + 0.5f;
                                f5 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i3;
                        f2 = f4;
                    }
                    wmVar.setAlpha((int) (255.0f * f5));
                    wmVar.setBounds(rect);
                    wmVar.setColorFilter(t34Var.f2);
                    if (f3 != 1.0f) {
                        canvas.save();
                        canvas.scale(f3, f3, rect.centerX(), rect.centerY());
                        wmVar.draw(canvas);
                        canvas.restore();
                    } else {
                        wmVar.draw(canvas);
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
                gp5[] gp5VarArr = ((c34) arrayList.get(i)).f;
                if (gp5VarArr != null) {
                    gp5VarArr[this.L].c();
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
        wm wmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        t34 t34Var = this.S.o3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            c34 c34Var = (c34) this.P.get(i);
            hn span = c34Var.getSpan();
            gp5[] gp5VarArr = c34Var.f;
            if (span != null && (wmVar = (wm) t34Var.e2.get(c34Var.d.getDocumentId())) != null && wmVar.k != null) {
                wmVar.s(j);
                nm nmVar = wmVar.k;
                int i2 = this.L;
                gp5 Q = nmVar.Q(gp5VarArr[i2], i2);
                gp5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                wmVar.setAlpha(255);
                int height = (int) (c34Var.getHeight() * 0.03f);
                Rect rect = hm.Q;
                rect.set((c34Var.getPaddingLeft() + c34Var.getLeft()) - this.O, height, (c34Var.getRight() - c34Var.getPaddingRight()) - this.O, ((c34Var.getMeasuredHeight() + height) - c34Var.getPaddingTop()) - c34Var.getPaddingBottom());
                gp5VarArr[i2].d(rect);
                c34Var.b = wmVar;
                gp5 gp5Var = gp5VarArr[i2];
                if (wmVar.c()) {
                    porterDuffColorFilter = t34Var.f2;
                } else {
                    porterDuffColorFilter = null;
                }
                gp5Var.z = porterDuffColorFilter;
                arrayList.add(c34Var);
            }
        }
    }
}
