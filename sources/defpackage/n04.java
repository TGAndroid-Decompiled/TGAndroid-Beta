package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.regex.Pattern;
public final class n04 extends ot3 {
    public int N;
    public ArrayList O;
    public final ArrayList P = new ArrayList();
    public final o04 Q;

    public n04(o04 o04Var) {
        this.Q = o04Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return;
        }
        boolean z2 = true;
        if (arrayList.size() > 3 && uma.o() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            for (int i3 = 0; i3 < this.O.size(); i3++) {
                p04 p04Var = (p04) this.O.get(i3);
                if (p04Var.e != 0.0f || p04Var.d != null || p04Var.getTranslationX() != 0.0f || p04Var.getTranslationY() != 0.0f || p04Var.getAlpha() != 1.0f) {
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
                p04 p04Var = (p04) arrayList.get(i);
                p04Var.b.h(canvas, p04Var.a[this.L]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        pm pmVar;
        if (this.O != null) {
            for (int i = 0; i < this.O.size(); i++) {
                p04 p04Var = (p04) this.O.get(i);
                an anVar = p04Var.c;
                if (anVar != null && (pmVar = (pm) this.Q.E.h1.get(anVar.getDocumentId())) != null && pmVar.k != null && p04Var.b != null) {
                    pmVar.setAlpha((int) (p04Var.getAlpha() * 255.0f * f));
                    float width = ((p04Var.getWidth() - p04Var.getPaddingLeft()) - p04Var.getPaddingRight()) / 2.0f;
                    float height = ((p04Var.getHeight() - p04Var.getPaddingTop()) - p04Var.getPaddingBottom()) / 2.0f;
                    float right = (p04Var.getRight() + p04Var.getLeft()) / 2.0f;
                    float paddingTop = p04Var.getPaddingTop() + height;
                    float f2 = p04Var.e;
                    float f3 = 1.0f;
                    if (f2 != 0.0f) {
                        f3 = 1.0f * (((1.0f - f2) * 0.2f) + 0.8f);
                    }
                    pmVar.setBounds((int) (right - ((p04Var.getScaleX() * width) * f3)), (int) (paddingTop - ((p04Var.getScaleY() * height) * f3)), (int) ((p04Var.getScaleX() * width * f3) + right), (int) ((p04Var.getScaleY() * height * f3) + paddingTop));
                    pmVar.draw(canvas);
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
                ((p04) arrayList.get(i)).a[this.L].c();
                i++;
            } else {
                w04 w04Var = this.Q.E;
                Pattern pattern = w04.L1;
                w04Var.b.invalidate();
                return;
            }
        }
    }

    @Override
    public final void i(long j) {
        pm pmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        w04 w04Var = this.Q.E;
        ArrayList arrayList = this.P;
        arrayList.clear();
        for (int i = 0; i < this.O.size(); i++) {
            p04 p04Var = (p04) this.O.get(i);
            an anVar = p04Var.c;
            xs5[] xs5VarArr = p04Var.a;
            if (anVar != null && (pmVar = (pm) w04Var.h1.get(anVar.getDocumentId())) != null && pmVar.k != null) {
                pmVar.s(j);
                gm gmVar = pmVar.k;
                int i2 = this.L;
                xs5 Q = gmVar.Q(xs5VarArr[i2], i2);
                xs5VarArr[i2] = Q;
                Q.c = j;
                pmVar.setAlpha(255);
                Rect rect = am.Q;
                rect.set(p04Var.getPaddingLeft() + p04Var.getLeft(), p04Var.getPaddingTop(), p04Var.getRight() - p04Var.getPaddingRight(), p04Var.getMeasuredHeight() - p04Var.getPaddingBottom());
                xs5VarArr[i2].d(rect);
                int w0 = jwb.w0(jwb.G6, w04Var.H0);
                if (w0 != w04Var.K1 || (porterDuffColorFilter = w04Var.J1) == null) {
                    w04Var.K1 = w0;
                    porterDuffColorFilter = new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN);
                    w04Var.J1 = porterDuffColorFilter;
                }
                pmVar.setColorFilter(porterDuffColorFilter);
                p04Var.b = pmVar.k;
                arrayList.add(p04Var);
            }
        }
    }
}
