package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.regex.Pattern;
public final class p04 extends qt3 {
    public int N;
    public ArrayList O;
    public final ArrayList P = new ArrayList();
    public final q04 Q;

    public p04(q04 q04Var) {
        this.Q = q04Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return;
        }
        boolean z2 = true;
        if (arrayList.size() > 3 && bna.o() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            for (int i3 = 0; i3 < this.O.size(); i3++) {
                r04 r04Var = (r04) this.O.get(i3);
                if (r04Var.e != 0.0f || r04Var.d != null || r04Var.getTranslationX() != 0.0f || r04Var.getTranslationY() != 0.0f || r04Var.getAlpha() != 1.0f) {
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
                r04 r04Var = (r04) arrayList.get(i);
                r04Var.b.h(canvas, r04Var.a[this.L]);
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
                r04 r04Var = (r04) this.O.get(i);
                bn bnVar = r04Var.c;
                if (bnVar != null && (qmVar = (qm) this.Q.E.h1.get(bnVar.getDocumentId())) != null && qmVar.k != null && r04Var.b != null) {
                    qmVar.setAlpha((int) (r04Var.getAlpha() * 255.0f * f));
                    float width = ((r04Var.getWidth() - r04Var.getPaddingLeft()) - r04Var.getPaddingRight()) / 2.0f;
                    float height = ((r04Var.getHeight() - r04Var.getPaddingTop()) - r04Var.getPaddingBottom()) / 2.0f;
                    float right = (r04Var.getRight() + r04Var.getLeft()) / 2.0f;
                    float paddingTop = r04Var.getPaddingTop() + height;
                    float f2 = r04Var.e;
                    float f3 = 1.0f;
                    if (f2 != 0.0f) {
                        f3 = 1.0f * (((1.0f - f2) * 0.2f) + 0.8f);
                    }
                    qmVar.setBounds((int) (right - ((r04Var.getScaleX() * width) * f3)), (int) (paddingTop - ((r04Var.getScaleY() * height) * f3)), (int) ((r04Var.getScaleX() * width * f3) + right), (int) ((r04Var.getScaleY() * height * f3) + paddingTop));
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
                ((r04) arrayList.get(i)).a[this.L].c();
                i++;
            } else {
                y04 y04Var = this.Q.E;
                Pattern pattern = y04.L1;
                y04Var.b.invalidate();
                return;
            }
        }
    }

    @Override
    public final void i(long j) {
        qm qmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        y04 y04Var = this.Q.E;
        ArrayList arrayList = this.P;
        arrayList.clear();
        for (int i = 0; i < this.O.size(); i++) {
            r04 r04Var = (r04) this.O.get(i);
            bn bnVar = r04Var.c;
            ys5[] ys5VarArr = r04Var.a;
            if (bnVar != null && (qmVar = (qm) y04Var.h1.get(bnVar.getDocumentId())) != null && qmVar.k != null) {
                qmVar.s(j);
                hm hmVar = qmVar.k;
                int i2 = this.L;
                ys5 Q = hmVar.Q(ys5VarArr[i2], i2);
                ys5VarArr[i2] = Q;
                Q.c = j;
                qmVar.setAlpha(255);
                Rect rect = bm.Q;
                rect.set(r04Var.getPaddingLeft() + r04Var.getLeft(), r04Var.getPaddingTop(), r04Var.getRight() - r04Var.getPaddingRight(), r04Var.getMeasuredHeight() - r04Var.getPaddingBottom());
                ys5VarArr[i2].d(rect);
                int w0 = nwb.w0(nwb.G6, y04Var.H0);
                if (w0 != y04Var.K1 || (porterDuffColorFilter = y04Var.J1) == null) {
                    y04Var.K1 = w0;
                    porterDuffColorFilter = new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN);
                    y04Var.J1 = porterDuffColorFilter;
                }
                qmVar.setColorFilter(porterDuffColorFilter);
                r04Var.b = qmVar.k;
                arrayList.add(r04Var);
            }
        }
    }
}
