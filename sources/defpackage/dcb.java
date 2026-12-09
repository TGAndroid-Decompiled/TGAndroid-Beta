package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class dcb extends Drawable {
    public final int a;
    public final int b;
    public final qm[] c;
    public final boolean e;
    public int d = 255;
    public final RectF f = new RectF();
    public boolean g = false;

    public dcb(int i, ArrayList arrayList, boolean z) {
        int i2;
        this.e = z;
        int max = (int) Math.max(1.0d, Math.sqrt(arrayList.size()));
        this.a = max;
        int min = Math.min(max * max, arrayList.size());
        this.b = min;
        this.c = new qm[min];
        if (!arrayList.isEmpty()) {
            pa7.I2((TLRPC.Document) arrayList.get(0));
        }
        if (max < 2) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        for (int i3 = 0; i3 < this.b; i3++) {
            this.c[i3] = qm.l(i, i2, (TLRPC.Document) arrayList.get(i3));
        }
    }

    public final void a(vd2 vd2Var) {
        for (int i = 0; i < this.b; i++) {
            this.c[i].o(vd2Var);
        }
    }

    public final boolean b(ArrayList arrayList) {
        long j;
        qm[] qmVarArr = this.c;
        if (qmVarArr.length == arrayList.size()) {
            for (int i = 0; i < qmVarArr.length; i++) {
                TLRPC.Document document = qmVarArr[i].e;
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
        qm qmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        if (this.d <= 0) {
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.f;
        rectF.set(bounds);
        float centerX = rectF.centerX() - (bm.M(48.0f) / 2.0f);
        float centerY = rectF.centerY() - (bm.M(48.0f) / 2.0f);
        int M = bm.M(48.0f);
        int i = this.a;
        float f = M / i;
        float M2 = bm.M(48.0f) / i;
        canvas.save();
        canvas.clipRect(centerX, centerY, bm.M(48.0f) + centerX, bm.M(48.0f) + centerY);
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = (i2 * i) + i3;
                if (i4 >= 0) {
                    qm[] qmVarArr = this.c;
                    if (i4 < qmVarArr.length && (qmVar = qmVarArr[i4]) != null) {
                        qmVar.setBounds((int) ((i3 * f) + centerX), (int) ((i2 * M2) + centerY), (int) (((i3 + 1) * f) + centerX), (int) (((i2 + 1) * M2) + centerY));
                        qmVarArr[i4].setAlpha(this.d);
                        qm qmVar2 = qmVarArr[i4];
                        if (this.e) {
                            porterDuffColorFilter = nwb.w3;
                        } else {
                            porterDuffColorFilter = nwb.v3;
                        }
                        qmVar2.setColorFilter(porterDuffColorFilter);
                        qmVarArr[i4].draw(canvas);
                    }
                }
            }
        }
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return bm.M(48.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return bm.M(48.0f);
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
