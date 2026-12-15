package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.regex.Pattern;
public final class a14 extends cu3 {
    public int N;
    public ArrayList O;
    public final ArrayList P = new ArrayList();
    public final b14 Q;

    public a14(b14 b14Var) {
        this.Q = b14Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return;
        }
        boolean z2 = true;
        if (arrayList.size() > 3 && doa.o() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            for (int i3 = 0; i3 < this.O.size(); i3++) {
                c14 c14Var = (c14) this.O.get(i3);
                if (c14Var.e != 0.0f || c14Var.d != null || c14Var.getTranslationX() != 0.0f || c14Var.getTranslationY() != 0.0f || c14Var.getAlpha() != 1.0f) {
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
                c14 c14Var = (c14) arrayList.get(i);
                c14Var.b.h(canvas, c14Var.a[this.L]);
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
                c14 c14Var = (c14) this.O.get(i);
                bn bnVar = c14Var.c;
                if (bnVar != null && (qmVar = (qm) this.Q.E.h1.get(bnVar.getDocumentId())) != null && qmVar.k != null && c14Var.b != null) {
                    qmVar.setAlpha((int) (c14Var.getAlpha() * 255.0f * f));
                    float width = ((c14Var.getWidth() - c14Var.getPaddingLeft()) - c14Var.getPaddingRight()) / 2.0f;
                    float height = ((c14Var.getHeight() - c14Var.getPaddingTop()) - c14Var.getPaddingBottom()) / 2.0f;
                    float right = (c14Var.getRight() + c14Var.getLeft()) / 2.0f;
                    float paddingTop = c14Var.getPaddingTop() + height;
                    float f2 = c14Var.e;
                    float f3 = 1.0f;
                    if (f2 != 0.0f) {
                        f3 = 1.0f * (((1.0f - f2) * 0.2f) + 0.8f);
                    }
                    qmVar.setBounds((int) (right - ((c14Var.getScaleX() * width) * f3)), (int) (paddingTop - ((c14Var.getScaleY() * height) * f3)), (int) ((c14Var.getScaleX() * width * f3) + right), (int) ((c14Var.getScaleY() * height * f3) + paddingTop));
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
                ((c14) arrayList.get(i)).a[this.L].c();
                i++;
            } else {
                j14 j14Var = this.Q.E;
                Pattern pattern = j14.L1;
                j14Var.b.invalidate();
                return;
            }
        }
    }

    @Override
    public final void i(long j) {
        qm qmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        j14 j14Var = this.Q.E;
        ArrayList arrayList = this.P;
        arrayList.clear();
        for (int i = 0; i < this.O.size(); i++) {
            c14 c14Var = (c14) this.O.get(i);
            bn bnVar = c14Var.c;
            st5[] st5VarArr = c14Var.a;
            if (bnVar != null && (qmVar = (qm) j14Var.h1.get(bnVar.getDocumentId())) != null && qmVar.k != null) {
                qmVar.s(j);
                hm hmVar = qmVar.k;
                int i2 = this.L;
                st5 Q = hmVar.Q(st5VarArr[i2], i2);
                st5VarArr[i2] = Q;
                Q.c = j;
                qmVar.setAlpha(255);
                Rect rect = bm.Q;
                rect.set(c14Var.getPaddingLeft() + c14Var.getLeft(), c14Var.getPaddingTop(), c14Var.getRight() - c14Var.getPaddingRight(), c14Var.getMeasuredHeight() - c14Var.getPaddingBottom());
                st5VarArr[i2].d(rect);
                int u0 = vxb.u0(vxb.A6, j14Var.H0);
                if (u0 != j14Var.K1 || (porterDuffColorFilter = j14Var.J1) == null) {
                    j14Var.K1 = u0;
                    porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
                    j14Var.J1 = porterDuffColorFilter;
                }
                qmVar.setColorFilter(porterDuffColorFilter);
                c14Var.b = qmVar.k;
                arrayList.add(c14Var);
            }
        }
    }
}
