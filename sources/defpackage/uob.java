package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class uob {
    public static CharSequence[] y;
    public int a;
    public Long b;
    public Integer c;
    public Integer d;
    public boolean e;
    public TLRPC.Document g;
    public SpannableStringBuilder k;
    public String l;
    public boolean m;
    public y2c n;
    public y2c o;
    public boolean p;
    public boolean q;
    public View r;
    public Runnable s;
    public int x;
    public boolean f = true;
    public final hn h = new hn(0, 350, i83.h);
    public final v61 i = new v61((View) null);
    public final w2a j = j6c.V(553648127, 0, 0);
    public final Paint t = new Paint(1);
    public final Paint u = new Paint(1);
    private final Path v = new Path();
    public final RectF w = new RectF();

    public static CharSequence d() {
        CharSequence[] charSequenceArr = y;
        if (charSequenceArr == null) {
            charSequenceArr = new CharSequence[2];
            y = charSequenceArr;
        }
        if (charSequenceArr[0] == null) {
            charSequenceArr[0] = new SpannableStringBuilder("u");
            mq2 mq2Var = new mq2(2131231196, 0);
            mq2Var.c(cm.M(16.0f));
            mq2Var.K = 1.0f;
            mq2Var.r = -cm.M(1.0f);
            mq2Var.s = cm.M(1.0f);
            ((SpannableStringBuilder) y[0]).setSpan(mq2Var, 0, 1, 33);
        }
        return y[0];
    }

    public final void a(Canvas canvas, float f) {
        Typeface o;
        float f2;
        String str = "";
        if (this.n == null) {
            SpannableStringBuilder spannableStringBuilder = this.k;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = "";
            }
            if (this.g != null) {
                o = null;
                f2 = 12.0f;
            } else {
                o = cm.o();
                f2 = 14.0f;
            }
            this.n = new y2c(spannableStringBuilder, f2, o);
        }
        if (this.o == null || this.m) {
            String str2 = this.l;
            if (str2 != null) {
                str = str2;
            }
            this.o = new y2c(str, 14.0f, null);
        }
        float d = this.h.d(this.f);
        Paint paint = this.t;
        paint.setColor(1073741824);
        int min = (int) Math.min(f, Math.max(this.n.c, this.o.c) + cm.X1(d, cm.M(20.0f), cm.M(18.0f)));
        this.x = min;
        int X1 = cm.X1(d, cm.M(42.0f), cm.M(22.0f));
        float f3 = min;
        RectF rectF = this.w;
        rectF.set(0.0f, 0.0f, f3, X1);
        canvas.save();
        float a = this.i.a(0.02f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float X12 = cm.X1(d, cm.M(5.0f), cm.M(11.0f));
        canvas.drawRoundRect(rectF, X12, X12, paint);
        canvas.save();
        this.v.rewind();
        this.v.addRoundRect(rectF, X12, X12, Path.Direction.CW);
        canvas.clipPath(this.v);
        w2a w2aVar = this.j;
        w2aVar.setBounds(0, 0, min, X1);
        w2aVar.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(0, 0, cm.M(3.0f), cm.M(42.0f));
        RectF rectF2 = cm.P;
        rectF2.set(0.0f, 0.0f, cm.M(10.0f), cm.M(42.0f));
        Paint paint2 = this.u;
        paint2.setColor(-1);
        float f4 = 1.0f - d;
        paint2.setAlpha((int) (255.0f * f4));
        canvas.drawRoundRect(rectF2, cm.M(5.0f), cm.M(5.0f), paint2);
        canvas.restore();
        int M = min - cm.M(20.0f);
        if (f3 < f) {
            M = (int) Math.min(cm.M(12.0f) + M, f - cm.M(20.0f));
        }
        y2c y2cVar = this.n;
        float f5 = M;
        y2cVar.p = f5;
        y2cVar.c(cm.X1(d, cm.M(10.0f), cm.M(7.0f)), cm.X1(d, cm.M(12.0f), cm.M(11.0f)), 1.0f, -1, canvas);
        y2c y2cVar2 = this.o;
        y2cVar2.p = f5;
        y2cVar2.c(cm.M(10.0f), cm.M(30.0f), f4, -1, canvas);
        canvas.restore();
    }

    public final int b() {
        float f;
        if (this.f) {
            f = 22.0f;
        } else {
            f = 42.0f;
        }
        return cm.M(f);
    }

    public final void c() {
        if (!this.p && !this.q && this.b != null && this.c != null && this.r != null) {
            this.q = true;
            ep7.s1(this.a).O1().f0(this.c.intValue(), this.b.longValue(), new nx9(this, (byte) 15));
        }
    }

    public final void e(float f, float f2, boolean z) {
        this.i.c(z);
        int[] iArr = z ? new int[]{16842919, 16842910} : new int[0];
        w2a w2aVar = this.j;
        w2aVar.setState(iArr);
        if (z) {
            w2aVar.setHotspot(f, f2);
        }
    }
}
