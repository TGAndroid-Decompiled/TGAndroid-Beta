package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.regex.Pattern;
public final class g04 extends it3 {
    public int N;
    public ArrayList O;
    public final ArrayList P = new ArrayList();
    public final h04 Q;

    public g04(h04 h04Var) {
        this.Q = h04Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return;
        }
        boolean z2 = true;
        if (arrayList.size() > 3 && tla.o() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            for (int i3 = 0; i3 < this.O.size(); i3++) {
                i04 i04Var = (i04) this.O.get(i3);
                if (i04Var.e != 0.0f || i04Var.d != null || i04Var.getTranslationX() != 0.0f || i04Var.getTranslationY() != 0.0f || i04Var.getAlpha() != 1.0f) {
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
                i04 i04Var = (i04) arrayList.get(i);
                i04Var.b.h(canvas, i04Var.a[this.L]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        em emVar;
        if (this.O != null) {
            for (int i = 0; i < this.O.size(); i++) {
                i04 i04Var = (i04) this.O.get(i);
                pm pmVar = i04Var.c;
                if (pmVar != null && (emVar = (em) this.Q.E.h1.get(pmVar.getDocumentId())) != null && emVar.k != null && i04Var.b != null) {
                    emVar.setAlpha((int) (i04Var.getAlpha() * 255.0f * f));
                    float width = ((i04Var.getWidth() - i04Var.getPaddingLeft()) - i04Var.getPaddingRight()) / 2.0f;
                    float height = ((i04Var.getHeight() - i04Var.getPaddingTop()) - i04Var.getPaddingBottom()) / 2.0f;
                    float right = (i04Var.getRight() + i04Var.getLeft()) / 2.0f;
                    float paddingTop = i04Var.getPaddingTop() + height;
                    float f2 = i04Var.e;
                    float f3 = 1.0f;
                    if (f2 != 0.0f) {
                        f3 = 1.0f * (((1.0f - f2) * 0.2f) + 0.8f);
                    }
                    emVar.setBounds((int) (right - ((i04Var.getScaleX() * width) * f3)), (int) (paddingTop - ((i04Var.getScaleY() * height) * f3)), (int) ((i04Var.getScaleX() * width * f3) + right), (int) ((i04Var.getScaleY() * height * f3) + paddingTop));
                    emVar.draw(canvas);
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
                ((i04) arrayList.get(i)).a[this.L].c();
                i++;
            } else {
                p04 p04Var = this.Q.E;
                Pattern pattern = p04.L1;
                p04Var.b.invalidate();
                return;
            }
        }
    }

    @Override
    public final void i(long j) {
        em emVar;
        PorterDuffColorFilter porterDuffColorFilter;
        p04 p04Var = this.Q.E;
        ArrayList arrayList = this.P;
        arrayList.clear();
        for (int i = 0; i < this.O.size(); i++) {
            i04 i04Var = (i04) this.O.get(i);
            pm pmVar = i04Var.c;
            nr5[] nr5VarArr = i04Var.a;
            if (pmVar != null && (emVar = (em) p04Var.h1.get(pmVar.getDocumentId())) != null && emVar.k != null) {
                emVar.s(j);
                vl vlVar = emVar.k;
                int i2 = this.L;
                nr5 Q = vlVar.Q(nr5VarArr[i2], i2);
                nr5VarArr[i2] = Q;
                Q.c = j;
                emVar.setAlpha(255);
                Rect rect = pl.Q;
                rect.set(i04Var.getPaddingLeft() + i04Var.getLeft(), i04Var.getPaddingTop(), i04Var.getRight() - i04Var.getPaddingRight(), i04Var.getMeasuredHeight() - i04Var.getPaddingBottom());
                nr5VarArr[i2].d(rect);
                int v0 = lvb.v0(lvb.G6, p04Var.H0);
                if (v0 != p04Var.K1 || (porterDuffColorFilter = p04Var.J1) == null) {
                    p04Var.K1 = v0;
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
                    p04Var.J1 = porterDuffColorFilter;
                }
                emVar.setColorFilter(porterDuffColorFilter);
                i04Var.b = emVar.k;
                arrayList.add(i04Var);
            }
        }
    }
}
