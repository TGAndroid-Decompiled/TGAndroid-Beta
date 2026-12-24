package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class inb extends Drawable {
    public final int a;
    public final int b;
    public final rn[] c;
    public final boolean e;
    public int d = 255;
    public final RectF f = new RectF();
    public boolean g = false;

    public inb(int i, ArrayList arrayList, boolean z) {
        int i2;
        this.e = z;
        int max = (int) Math.max(1.0d, Math.sqrt(arrayList.size()));
        this.a = max;
        int min = Math.min(max * max, arrayList.size());
        this.b = min;
        this.c = new rn[min];
        if (!arrayList.isEmpty()) {
            fi7.R2((TLRPC.Document) arrayList.get(0));
        }
        if (max < 2) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        for (int i3 = 0; i3 < this.b; i3++) {
            this.c[i3] = rn.l(i, i2, (TLRPC.Document) arrayList.get(i3));
        }
    }

    public final void a(eg2 eg2Var) {
        for (int i = 0; i < this.b; i++) {
            this.c[i].o(eg2Var);
        }
    }

    public final boolean b(ArrayList arrayList) {
        long j;
        rn[] rnVarArr = this.c;
        if (rnVarArr.length == arrayList.size()) {
            for (int i = 0; i < rnVarArr.length; i++) {
                TLRPC.Document document = rnVarArr[i].e;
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
        rn rnVar;
        PorterDuffColorFilter porterDuffColorFilter;
        if (this.d <= 0) {
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.f;
        rectF.set(bounds);
        float centerX = rectF.centerX() - (cn.M(48.0f) / 2.0f);
        float centerY = rectF.centerY() - (cn.M(48.0f) / 2.0f);
        int M = cn.M(48.0f);
        int i = this.a;
        float f = M / i;
        float M2 = cn.M(48.0f) / i;
        canvas.save();
        canvas.clipRect(centerX, centerY, cn.M(48.0f) + centerX, cn.M(48.0f) + centerY);
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = (i2 * i) + i3;
                if (i4 >= 0) {
                    rn[] rnVarArr = this.c;
                    if (i4 < rnVarArr.length && (rnVar = rnVarArr[i4]) != null) {
                        rnVar.setBounds((int) ((i3 * f) + centerX), (int) ((i2 * M2) + centerY), (int) (((i3 + 1) * f) + centerX), (int) (((i2 + 1) * M2) + centerY));
                        rnVarArr[i4].setAlpha(this.d);
                        rn rnVar2 = rnVarArr[i4];
                        if (this.e) {
                            porterDuffColorFilter = l8c.q3;
                        } else {
                            porterDuffColorFilter = l8c.p3;
                        }
                        rnVar2.setColorFilter(porterDuffColorFilter);
                        rnVarArr[i4].draw(canvas);
                    }
                }
            }
        }
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return cn.M(48.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return cn.M(48.0f);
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
