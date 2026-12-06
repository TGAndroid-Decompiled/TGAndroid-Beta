package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ibb extends Drawable {
    public final int a;
    public final int b;
    public final jm[] c;
    public final boolean e;
    public int d = 255;
    public final RectF f = new RectF();
    public boolean g = false;

    public ibb(int i, ArrayList arrayList, boolean z) {
        int i2;
        this.e = z;
        int max = (int) Math.max(1.0d, Math.sqrt(arrayList.size()));
        this.a = max;
        int min = Math.min(max * max, arrayList.size());
        this.b = min;
        this.c = new jm[min];
        if (!arrayList.isEmpty()) {
            k97.I2((TLRPC.Document) arrayList.get(0));
        }
        if (max < 2) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        for (int i3 = 0; i3 < this.b; i3++) {
            this.c[i3] = jm.l(i, i2, (TLRPC.Document) arrayList.get(i3));
        }
    }

    public final void a(qd2 qd2Var) {
        for (int i = 0; i < this.b; i++) {
            this.c[i].o(qd2Var);
        }
    }

    public final boolean b(ArrayList arrayList) {
        long j;
        jm[] jmVarArr = this.c;
        if (jmVarArr.length == arrayList.size()) {
            for (int i = 0; i < jmVarArr.length; i++) {
                TLRPC.Document document = jmVarArr[i].e;
                if (document == null) {
                    j = 0;
                } else {
                    j = document.id;
                }
                if (j == ((TLRPC.Document) arrayList.get(i)).id) {
                }
            }
            return true;
        }
        return false;
    }

    public final void c() {
        this.g = false;
    }

    public final void d() {
        this.g = true;
    }

    @Override
    public final void draw(Canvas canvas) {
        jm jmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        if (this.d <= 0) {
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.f;
        rectF.set(bounds);
        float centerX = rectF.centerX() - (ul.M(48.0f) / 2.0f);
        float centerY = rectF.centerY() - (ul.M(48.0f) / 2.0f);
        int M = ul.M(48.0f);
        int i = this.a;
        float f = M / i;
        float M2 = ul.M(48.0f) / i;
        canvas.save();
        canvas.clipRect(centerX, centerY, ul.M(48.0f) + centerX, ul.M(48.0f) + centerY);
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = (i2 * i) + i3;
                if (i4 >= 0) {
                    jm[] jmVarArr = this.c;
                    if (i4 < jmVarArr.length && (jmVar = jmVarArr[i4]) != null) {
                        jmVar.setBounds((int) ((i3 * f) + centerX), (int) ((i2 * M2) + centerY), (int) (((i3 + 1) * f) + centerX), (int) (((i2 + 1) * M2) + centerY));
                        jmVarArr[i4].setAlpha(this.d);
                        jm jmVar2 = jmVarArr[i4];
                        if (this.e) {
                            porterDuffColorFilter = svb.w3;
                        } else {
                            porterDuffColorFilter = svb.v3;
                        }
                        jmVar2.setColorFilter(porterDuffColorFilter);
                        jmVarArr[i4].draw(canvas);
                    }
                }
            }
        }
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return ul.M(48.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return ul.M(48.0f);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.d = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
