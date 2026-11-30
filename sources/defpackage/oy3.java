package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.regex.Pattern;
public final class oy3 extends sr3 {
    public int N;
    public ArrayList O;
    public final ArrayList P = new ArrayList();
    public final py3 Q;

    public oy3(py3 py3Var) {
        this.Q = py3Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return;
        }
        boolean z2 = true;
        if (arrayList.size() > 3 && qia.o() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            for (int i3 = 0; i3 < this.O.size(); i3++) {
                qy3 qy3Var = (qy3) this.O.get(i3);
                if (qy3Var.e != 0.0f || qy3Var.d != null || qy3Var.getTranslationX() != 0.0f || qy3Var.getTranslationY() != 0.0f || qy3Var.getAlpha() != 1.0f) {
                    break;
                }
            }
        }
        z2 = z;
        if (z2) {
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
            ArrayList arrayList = this.P;
            if (i < arrayList.size()) {
                qy3 qy3Var = (qy3) arrayList.get(i);
                qy3Var.b.h(canvas, qy3Var.a[this.L]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        wl wlVar;
        if (this.O != null) {
            for (int i = 0; i < this.O.size(); i++) {
                qy3 qy3Var = (qy3) this.O.get(i);
                hm hmVar = qy3Var.c;
                if (hmVar != null && (wlVar = (wl) this.Q.E.l1.get(hmVar.getDocumentId())) != null && wlVar.k != null && qy3Var.b != null) {
                    wlVar.setAlpha((int) (qy3Var.getAlpha() * 255.0f * f));
                    float width = ((qy3Var.getWidth() - qy3Var.getPaddingLeft()) - qy3Var.getPaddingRight()) / 2.0f;
                    float height = ((qy3Var.getHeight() - qy3Var.getPaddingTop()) - qy3Var.getPaddingBottom()) / 2.0f;
                    float right = (qy3Var.getRight() + qy3Var.getLeft()) / 2.0f;
                    float paddingTop = qy3Var.getPaddingTop() + height;
                    float f2 = qy3Var.e;
                    float f3 = 1.0f;
                    if (f2 != 0.0f) {
                        f3 = 1.0f * (((1.0f - f2) * 0.2f) + 0.8f);
                    }
                    wlVar.setBounds((int) (right - ((qy3Var.getScaleX() * width) * f3)), (int) (paddingTop - ((qy3Var.getScaleY() * height) * f3)), (int) ((qy3Var.getScaleX() * width * f3) + right), (int) ((qy3Var.getScaleY() * height * f3) + paddingTop));
                    wlVar.draw(canvas);
                }
            }
        }
    }

    @Override
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.P;
            if (i < arrayList.size()) {
                ((qy3) arrayList.get(i)).a[this.L].c();
                i++;
            } else {
                xy3 xy3Var = this.Q.E;
                Pattern pattern = xy3.P1;
                xy3Var.b.invalidate();
                return;
            }
        }
    }

    @Override
    public final void i(long j) {
        wl wlVar;
        PorterDuffColorFilter porterDuffColorFilter;
        xy3 xy3Var = this.Q.E;
        ArrayList arrayList = this.P;
        arrayList.clear();
        for (int i = 0; i < this.O.size(); i++) {
            qy3 qy3Var = (qy3) this.O.get(i);
            hm hmVar = qy3Var.c;
            op5[] op5VarArr = qy3Var.a;
            if (hmVar != null && (wlVar = (wl) xy3Var.l1.get(hmVar.getDocumentId())) != null && wlVar.k != null) {
                wlVar.s(j);
                nl nlVar = wlVar.k;
                int i2 = this.L;
                op5 Q = nlVar.Q(op5VarArr[i2], i2);
                op5VarArr[i2] = Q;
                Q.c = j;
                wlVar.setAlpha(255);
                Rect rect = hl.Q;
                rect.set(qy3Var.getPaddingLeft() + qy3Var.getLeft(), qy3Var.getPaddingTop(), qy3Var.getRight() - qy3Var.getPaddingRight(), qy3Var.getMeasuredHeight() - qy3Var.getPaddingBottom());
                op5VarArr[i2].d(rect);
                int v0 = xrb.v0(xrb.G6, xy3Var.J0);
                if (v0 != xy3Var.O1 || (porterDuffColorFilter = xy3Var.N1) == null) {
                    xy3Var.O1 = v0;
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
                    xy3Var.N1 = porterDuffColorFilter;
                }
                wlVar.setColorFilter(porterDuffColorFilter);
                qy3Var.b = wlVar.k;
                arrayList.add(qy3Var);
            }
        }
    }
}
