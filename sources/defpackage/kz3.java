package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.regex.Pattern;
public final class kz3 extends ms3 {
    public int N;
    public ArrayList O;
    public final ArrayList P = new ArrayList();
    public final lz3 Q;

    public kz3(lz3 lz3Var) {
        this.Q = lz3Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return;
        }
        boolean z2 = true;
        if (arrayList.size() > 3 && sja.o() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            for (int i3 = 0; i3 < this.O.size(); i3++) {
                mz3 mz3Var = (mz3) this.O.get(i3);
                if (mz3Var.e != 0.0f || mz3Var.d != null || mz3Var.getTranslationX() != 0.0f || mz3Var.getTranslationY() != 0.0f || mz3Var.getAlpha() != 1.0f) {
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
                mz3 mz3Var = (mz3) arrayList.get(i);
                mz3Var.b.h(canvas, mz3Var.a[this.L]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        vl vlVar;
        if (this.O != null) {
            for (int i = 0; i < this.O.size(); i++) {
                mz3 mz3Var = (mz3) this.O.get(i);
                gm gmVar = mz3Var.c;
                if (gmVar != null && (vlVar = (vl) this.Q.E.h1.get(gmVar.getDocumentId())) != null && vlVar.k != null && mz3Var.b != null) {
                    vlVar.setAlpha((int) (mz3Var.getAlpha() * 255.0f * f));
                    float width = ((mz3Var.getWidth() - mz3Var.getPaddingLeft()) - mz3Var.getPaddingRight()) / 2.0f;
                    float height = ((mz3Var.getHeight() - mz3Var.getPaddingTop()) - mz3Var.getPaddingBottom()) / 2.0f;
                    float right = (mz3Var.getRight() + mz3Var.getLeft()) / 2.0f;
                    float paddingTop = mz3Var.getPaddingTop() + height;
                    float f2 = mz3Var.e;
                    float f3 = 1.0f;
                    if (f2 != 0.0f) {
                        f3 = 1.0f * (((1.0f - f2) * 0.2f) + 0.8f);
                    }
                    vlVar.setBounds((int) (right - ((mz3Var.getScaleX() * width) * f3)), (int) (paddingTop - ((mz3Var.getScaleY() * height) * f3)), (int) ((mz3Var.getScaleX() * width * f3) + right), (int) ((mz3Var.getScaleY() * height * f3) + paddingTop));
                    vlVar.draw(canvas);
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
                ((mz3) arrayList.get(i)).a[this.L].c();
                i++;
            } else {
                tz3 tz3Var = this.Q.E;
                Pattern pattern = tz3.L1;
                tz3Var.b.invalidate();
                return;
            }
        }
    }

    @Override
    public final void i(long j) {
        vl vlVar;
        PorterDuffColorFilter porterDuffColorFilter;
        tz3 tz3Var = this.Q.E;
        ArrayList arrayList = this.P;
        arrayList.clear();
        for (int i = 0; i < this.O.size(); i++) {
            mz3 mz3Var = (mz3) this.O.get(i);
            gm gmVar = mz3Var.c;
            kq5[] kq5VarArr = mz3Var.a;
            if (gmVar != null && (vlVar = (vl) tz3Var.h1.get(gmVar.getDocumentId())) != null && vlVar.k != null) {
                vlVar.s(j);
                ml mlVar = vlVar.k;
                int i2 = this.L;
                kq5 Q = mlVar.Q(kq5VarArr[i2], i2);
                kq5VarArr[i2] = Q;
                Q.c = j;
                vlVar.setAlpha(255);
                Rect rect = gl.Q;
                rect.set(mz3Var.getPaddingLeft() + mz3Var.getLeft(), mz3Var.getPaddingTop(), mz3Var.getRight() - mz3Var.getPaddingRight(), mz3Var.getMeasuredHeight() - mz3Var.getPaddingBottom());
                kq5VarArr[i2].d(rect);
                int v0 = zsb.v0(zsb.G6, tz3Var.H0);
                if (v0 != tz3Var.K1 || (porterDuffColorFilter = tz3Var.J1) == null) {
                    tz3Var.K1 = v0;
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
                    tz3Var.J1 = porterDuffColorFilter;
                }
                vlVar.setColorFilter(porterDuffColorFilter);
                mz3Var.b = vlVar.k;
                arrayList.add(mz3Var);
            }
        }
    }
}
