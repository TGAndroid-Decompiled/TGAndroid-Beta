package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.regex.Pattern;
public final class f04 extends gt3 {
    public int N;
    public ArrayList O;
    public final ArrayList P = new ArrayList();
    public final g04 Q;

    public f04(g04 g04Var) {
        this.Q = g04Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return;
        }
        boolean z2 = true;
        if (arrayList.size() > 3 && lka.o() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            for (int i3 = 0; i3 < this.O.size(); i3++) {
                h04 h04Var = (h04) this.O.get(i3);
                if (h04Var.e != 0.0f || h04Var.d != null || h04Var.getTranslationX() != 0.0f || h04Var.getTranslationY() != 0.0f || h04Var.getAlpha() != 1.0f) {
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
                h04 h04Var = (h04) arrayList.get(i);
                h04Var.b.h(canvas, h04Var.a[this.L]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        dm dmVar;
        if (this.O != null) {
            for (int i = 0; i < this.O.size(); i++) {
                h04 h04Var = (h04) this.O.get(i);
                om omVar = h04Var.c;
                if (omVar != null && (dmVar = (dm) this.Q.E.h1.get(omVar.getDocumentId())) != null && dmVar.k != null && h04Var.b != null) {
                    dmVar.setAlpha((int) (h04Var.getAlpha() * 255.0f * f));
                    float width = ((h04Var.getWidth() - h04Var.getPaddingLeft()) - h04Var.getPaddingRight()) / 2.0f;
                    float height = ((h04Var.getHeight() - h04Var.getPaddingTop()) - h04Var.getPaddingBottom()) / 2.0f;
                    float right = (h04Var.getRight() + h04Var.getLeft()) / 2.0f;
                    float paddingTop = h04Var.getPaddingTop() + height;
                    float f2 = h04Var.e;
                    float f3 = 1.0f;
                    if (f2 != 0.0f) {
                        f3 = 1.0f * (((1.0f - f2) * 0.2f) + 0.8f);
                    }
                    dmVar.setBounds((int) (right - ((h04Var.getScaleX() * width) * f3)), (int) (paddingTop - ((h04Var.getScaleY() * height) * f3)), (int) ((h04Var.getScaleX() * width * f3) + right), (int) ((h04Var.getScaleY() * height * f3) + paddingTop));
                    dmVar.draw(canvas);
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
                ((h04) arrayList.get(i)).a[this.L].c();
                i++;
            } else {
                o04 o04Var = this.Q.E;
                Pattern pattern = o04.L1;
                o04Var.b.invalidate();
                return;
            }
        }
    }

    @Override
    public final void i(long j) {
        dm dmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        o04 o04Var = this.Q.E;
        ArrayList arrayList = this.P;
        arrayList.clear();
        for (int i = 0; i < this.O.size(); i++) {
            h04 h04Var = (h04) this.O.get(i);
            om omVar = h04Var.c;
            er5[] er5VarArr = h04Var.a;
            if (omVar != null && (dmVar = (dm) o04Var.h1.get(omVar.getDocumentId())) != null && dmVar.k != null) {
                dmVar.s(j);
                ul ulVar = dmVar.k;
                int i2 = this.L;
                er5 Q = ulVar.Q(er5VarArr[i2], i2);
                er5VarArr[i2] = Q;
                Q.c = j;
                dmVar.setAlpha(255);
                Rect rect = ol.Q;
                rect.set(h04Var.getPaddingLeft() + h04Var.getLeft(), h04Var.getPaddingTop(), h04Var.getRight() - h04Var.getPaddingRight(), h04Var.getMeasuredHeight() - h04Var.getPaddingBottom());
                er5VarArr[i2].d(rect);
                int v0 = wtb.v0(wtb.G6, o04Var.H0);
                if (v0 != o04Var.K1 || (porterDuffColorFilter = o04Var.J1) == null) {
                    o04Var.K1 = v0;
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
                    o04Var.J1 = porterDuffColorFilter;
                }
                dmVar.setColorFilter(porterDuffColorFilter);
                h04Var.b = dmVar.k;
                arrayList.add(h04Var);
            }
        }
    }
}
