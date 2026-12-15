package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.regex.Pattern;
public final class c14 extends eu3 {
    public int N;
    public ArrayList O;
    public final ArrayList P = new ArrayList();
    public final d14 Q;

    public c14(d14 d14Var) {
        this.Q = d14Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return;
        }
        boolean z2 = true;
        if (arrayList.size() > 3 && goa.o() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            for (int i3 = 0; i3 < this.O.size(); i3++) {
                e14 e14Var = (e14) this.O.get(i3);
                if (e14Var.e != 0.0f || e14Var.d != null || e14Var.getTranslationX() != 0.0f || e14Var.getTranslationY() != 0.0f || e14Var.getAlpha() != 1.0f) {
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
                e14 e14Var = (e14) arrayList.get(i);
                e14Var.b.h(canvas, e14Var.a[this.L]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        qm qmVar;
        if (this.O != null) {
            for (int i = 0; i < this.O.size(); i++) {
                e14 e14Var = (e14) this.O.get(i);
                bn bnVar = e14Var.c;
                if (bnVar != null && (qmVar = (qm) this.Q.E.h1.get(bnVar.getDocumentId())) != null && qmVar.k != null && e14Var.b != null) {
                    qmVar.setAlpha((int) (e14Var.getAlpha() * 255.0f * f));
                    float width = ((e14Var.getWidth() - e14Var.getPaddingLeft()) - e14Var.getPaddingRight()) / 2.0f;
                    float height = ((e14Var.getHeight() - e14Var.getPaddingTop()) - e14Var.getPaddingBottom()) / 2.0f;
                    float right = (e14Var.getRight() + e14Var.getLeft()) / 2.0f;
                    float paddingTop = e14Var.getPaddingTop() + height;
                    float f2 = e14Var.e;
                    float f3 = 1.0f;
                    if (f2 != 0.0f) {
                        f3 = 1.0f * (((1.0f - f2) * 0.2f) + 0.8f);
                    }
                    qmVar.setBounds((int) (right - ((e14Var.getScaleX() * width) * f3)), (int) (paddingTop - ((e14Var.getScaleY() * height) * f3)), (int) ((e14Var.getScaleX() * width * f3) + right), (int) ((e14Var.getScaleY() * height * f3) + paddingTop));
                    qmVar.draw(canvas);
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
                ((e14) arrayList.get(i)).a[this.L].c();
                i++;
            } else {
                l14 l14Var = this.Q.E;
                Pattern pattern = l14.L1;
                l14Var.b.invalidate();
                return;
            }
        }
    }

    @Override
    public final void i(long j) {
        qm qmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        l14 l14Var = this.Q.E;
        ArrayList arrayList = this.P;
        arrayList.clear();
        for (int i = 0; i < this.O.size(); i++) {
            e14 e14Var = (e14) this.O.get(i);
            bn bnVar = e14Var.c;
            ut5[] ut5VarArr = e14Var.a;
            if (bnVar != null && (qmVar = (qm) l14Var.h1.get(bnVar.getDocumentId())) != null && qmVar.k != null) {
                qmVar.s(j);
                hm hmVar = qmVar.k;
                int i2 = this.L;
                ut5 Q = hmVar.Q(ut5VarArr[i2], i2);
                ut5VarArr[i2] = Q;
                Q.c = j;
                qmVar.setAlpha(255);
                Rect rect = bm.Q;
                rect.set(e14Var.getPaddingLeft() + e14Var.getLeft(), e14Var.getPaddingTop(), e14Var.getRight() - e14Var.getPaddingRight(), e14Var.getMeasuredHeight() - e14Var.getPaddingBottom());
                ut5VarArr[i2].d(rect);
                int u0 = cyb.u0(cyb.A6, l14Var.H0);
                if (u0 != l14Var.K1 || (porterDuffColorFilter = l14Var.J1) == null) {
                    l14Var.K1 = u0;
                    porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
                    l14Var.J1 = porterDuffColorFilter;
                }
                qmVar.setColorFilter(porterDuffColorFilter);
                e14Var.b = qmVar.k;
                arrayList.add(e14Var);
            }
        }
    }
}
