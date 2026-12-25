package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class fs5 {
    public boolean a;
    public float b;
    public float c;
    public int d;
    public StaticLayout e;
    public Bitmap f;
    public int g;
    public int h;
    public int i;
    public long j;
    public float k;
    public float l;
    public final gs5 m;

    public fs5(gs5 gs5Var) {
        this.m = gs5Var;
    }

    public final void a(int i, boolean z) {
        float f;
        ArrayList arrayList;
        gs5 gs5Var = this.m;
        ArrayList arrayList2 = gs5Var.g;
        HashMap hashMap = gs5Var.c;
        RectF rectF = gs5Var.d;
        jqd jqdVar = Utilities.c;
        this.j = Math.abs(jqdVar.nextLong() % 2250) + 2250;
        this.k = (Math.abs(jqdVar.nextFloat()) * 0.45f) + 0.6f;
        String str = p1e.a[Math.abs(((int) jqdVar.nextLong()) % 49)];
        if (str.length() > 7) {
            this.k *= 0.6f;
        } else if (str.length() > 5) {
            this.k *= 0.75f;
        }
        StaticLayout staticLayout = new StaticLayout(str, gs5Var.a, cn.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.e = staticLayout;
        if (staticLayout.getLineCount() <= 0) {
            this.i = 0;
            this.h = 0;
            this.g = 0;
        } else {
            this.g = (int) this.e.getLineLeft(0);
            this.h = (int) this.e.getLineWidth(0);
            this.i = this.e.getHeight();
        }
        Bitmap bitmap = (Bitmap) hashMap.get(str);
        this.f = bitmap;
        if (bitmap == null) {
            this.f = Bitmap.createBitmap(Math.max(1, this.h - Math.max(0, this.g)), Math.max(1, this.i), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.f);
            canvas.translate(-this.g, 0.0f);
            this.e.draw(canvas);
            hashMap.put(str, this.f);
        }
        float f2 = this.h / 4.0f;
        float f3 = rectF.left + f2;
        float f4 = rectF.right - f2;
        if (i % 2 == 0) {
            f4 = rectF.centerX() - (this.h / 2.0f);
        } else {
            f3 = rectF.centerX() + (this.h / 2.0f);
        }
        float f5 = f4 - f3;
        float abs = Math.abs(((int) jqdVar.nextLong()) % f5) + f3;
        float abs2 = Math.abs(((int) jqdVar.nextLong()) % rectF.height()) + rectF.top;
        int i2 = 0;
        float f6 = 0.0f;
        while (i2 < 10) {
            jqd jqdVar2 = Utilities.c;
            float abs3 = Math.abs(((int) jqdVar2.nextLong()) % f5) + f3;
            float abs4 = Math.abs(((int) jqdVar2.nextLong()) % rectF.height()) + rectF.top;
            float f7 = 2.1474836E9f;
            int i3 = 0;
            while (i3 < arrayList2.size()) {
                fs5 fs5Var = (fs5) arrayList2.get(i3);
                if (!fs5Var.a) {
                    arrayList = arrayList2;
                } else {
                    arrayList = arrayList2;
                    float min = Math.min(Math.abs(((((this.k / gs5Var.b) * fs5Var.h) * 1.1f) + fs5Var.b) - abs3), Math.abs(fs5Var.b - abs3));
                    float f8 = fs5Var.c - abs4;
                    float f9 = (f8 * f8) + (min * min);
                    if (f9 < f7) {
                        f7 = f9;
                    }
                }
                i3++;
                arrayList2 = arrayList;
            }
            ArrayList arrayList3 = arrayList2;
            if (f7 > f6) {
                abs2 = abs4;
                f6 = f7;
                abs = abs3;
            }
            i2++;
            arrayList2 = arrayList3;
        }
        this.b = abs;
        this.c = abs2;
        rectF.centerX();
        rectF.centerY();
        jqd jqdVar3 = Utilities.c;
        this.d = (int) (((jqdVar3.nextInt(50) + 50) / 100.0f) * 255.0f);
        if (z) {
            f = Math.abs((jqdVar3.nextFloat() % 1.0f) * 0.9f);
        } else {
            f = 0.0f;
        }
        this.l = f;
        this.a = true;
    }
}
