package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class gm0 {
    public rr3 a;
    public final boolean b;
    public final View c;
    public final n91 d;
    public Bitmap[] e;
    public Bitmap[] f;
    public Bitmap[] g;
    public Canvas[] h;
    public Canvas[] i;
    public Canvas[] j;
    public boolean k;
    public float m;
    public boolean n;
    public boolean o;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public float u;
    public final Paint x;
    public final rxb y;
    public boolean l = true;
    public boolean p = true;
    public fm0 v = new fm0(this);
    public final Paint w = new Paint(2);

    public gm0(View view, n91 n91Var, rxb rxbVar) {
        Paint paint = new Paint();
        this.x = paint;
        this.b = true;
        this.c = view;
        this.d = n91Var;
        this.y = rxbVar;
        paint.setColor(-16777216);
    }

    public final void a() {
        Bitmap[] bitmapArr = this.g;
        if (bitmapArr == null) {
            bitmapArr = new Bitmap[2];
            this.g = bitmapArr;
            this.h = new Canvas[2];
        }
        if (this.e == null) {
            this.e = new Bitmap[2];
            this.j = new Canvas[2];
        }
        this.v.a = true;
        this.v = new fm0(this);
        for (int i = 0; i < 2; i++) {
            n91 n91Var = this.d;
            int measuredHeight = n91Var.getMeasuredHeight();
            int measuredWidth = n91Var.getMeasuredWidth();
            int M = bm.M(200.0f) + bm.m;
            this.s = M;
            if (i != 0) {
                M = measuredHeight;
            }
            Bitmap bitmap = bitmapArr[i];
            if (bitmap == null || bitmap.getHeight() != M || bitmapArr[i].getWidth() != n91Var.getMeasuredWidth()) {
                rr3 rr3Var = this.a;
                if (rr3Var != null) {
                    rr3Var.cleanupQueue();
                }
                Bitmap[] bitmapArr2 = this.e;
                int i2 = (int) (measuredWidth / 15.0f);
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                bitmapArr2[i] = Bitmap.createBitmap(i2, (int) (M / 15.0f), config);
                rxb rxbVar = this.y;
                if (i == 1) {
                    this.e[i].eraseColor(vxb.u0(vxb.X5, rxbVar));
                }
                this.j[i] = new Canvas(this.e[i]);
                if (i == 0) {
                    measuredHeight = this.s;
                }
                this.g[i] = Bitmap.createBitmap(i2, (int) (measuredHeight / 15.0f), config);
                this.h[i] = new Canvas(this.g[i]);
                this.h[i].scale(this.g[i].getWidth() / this.e[i].getWidth(), this.g[i].getHeight() / this.e[i].getHeight());
                this.j[i].save();
                this.j[i].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                View view = this.c;
                Drawable background = view.getBackground();
                if (background == null) {
                    if (rxbVar instanceof ew1) {
                        background = ((ew1) rxbVar).m();
                    } else {
                        background = vxb.q0();
                    }
                }
                view.setTag(67108867, Integer.valueOf(i));
                if (i == 0) {
                    this.j[i].translate(0.0f, -this.u);
                    view.draw(this.j[i]);
                }
                if (i == 1) {
                    Rect bounds = background.getBounds();
                    background.setBounds(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    background.draw(this.j[i]);
                    background.setBounds(bounds);
                    view.draw(this.j[i]);
                }
                view.setTag(67108867, null);
                this.j[i].restore();
                Utilities.stackBlurBitmap(this.e[i], 15);
                Paint paint = this.w;
                paint.setAlpha(255);
                if (i == 1) {
                    this.g[i].eraseColor(vxb.u0(vxb.X5, rxbVar));
                }
                this.h[i].drawBitmap(this.e[i], 0.0f, 0.0f, paint);
            }
        }
    }
}
