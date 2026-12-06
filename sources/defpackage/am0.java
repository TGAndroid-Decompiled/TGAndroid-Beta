package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class am0 {
    public br3 a;
    public final boolean b;
    public final View c;
    public final e91 d;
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
    public final nvb y;
    public boolean l = true;
    public boolean p = true;
    public zl0 v = new zl0(this);
    public final Paint w = new Paint(2);

    public am0(View view, e91 e91Var, nvb nvbVar) {
        Paint paint = new Paint();
        this.x = paint;
        this.b = true;
        this.c = view;
        this.d = e91Var;
        this.y = nvbVar;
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
        this.v = new zl0(this);
        for (int i = 0; i < 2; i++) {
            e91 e91Var = this.d;
            int measuredHeight = e91Var.getMeasuredHeight();
            int measuredWidth = e91Var.getMeasuredWidth();
            int M = ul.M(200.0f) + ul.m;
            this.s = M;
            if (i != 0) {
                M = measuredHeight;
            }
            Bitmap bitmap = bitmapArr[i];
            if (bitmap == null || bitmap.getHeight() != M || bitmapArr[i].getWidth() != e91Var.getMeasuredWidth()) {
                br3 br3Var = this.a;
                if (br3Var != null) {
                    br3Var.cleanupQueue();
                }
                Bitmap[] bitmapArr2 = this.e;
                int i2 = (int) (measuredWidth / 15.0f);
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                bitmapArr2[i] = Bitmap.createBitmap(i2, (int) (M / 15.0f), config);
                nvb nvbVar = this.y;
                if (i == 1) {
                    this.e[i].eraseColor(svb.w0(svb.d6, nvbVar));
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
                    if (nvbVar instanceof ew1) {
                        background = ((ew1) nvbVar).m();
                    } else {
                        background = svb.s0();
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
                    this.g[i].eraseColor(svb.w0(svb.d6, nvbVar));
                }
                this.h[i].drawBitmap(this.e[i], 0.0f, 0.0f, paint);
            }
        }
    }
}
