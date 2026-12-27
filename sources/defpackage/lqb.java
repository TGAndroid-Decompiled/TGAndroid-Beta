package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class lqb {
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
    public eod n;
    public eod o;
    public boolean p;
    public boolean q;
    public View r;
    public Runnable s;
    public int x;
    public boolean f = true;
    public final go h = new go(0, 350, d93.h);
    public final p71 i = new p71((View) null);
    public final e4a j = ord.W(553648127, 0, 0);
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
            hr2 hr2Var = new hr2(2131231197, 0);
            hr2Var.c(an.M(16.0f));
            hr2Var.K = 1.0f;
            hr2Var.r = -an.M(1.0f);
            hr2Var.s = an.M(1.0f);
            ((SpannableStringBuilder) y[0]).setSpan(hr2Var, 0, 1, 33);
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
                o = an.o();
                f2 = 14.0f;
            }
            this.n = new eod(spannableStringBuilder, f2, o);
        }
        if (this.o == null || this.m) {
            String str2 = this.l;
            if (str2 != null) {
                str = str2;
            }
            this.o = new eod(str, 14.0f, null);
        }
        float e = this.h.e(this.f);
        Paint paint = this.t;
        paint.setColor(1073741824);
        int min = (int) Math.min(f, Math.max(this.n.c, this.o.c) + an.Y1(e, an.M(20.0f), an.M(18.0f)));
        this.x = min;
        int Y1 = an.Y1(e, an.M(42.0f), an.M(22.0f));
        float f3 = min;
        RectF rectF = this.w;
        rectF.set(0.0f, 0.0f, f3, Y1);
        canvas.save();
        float a = this.i.a(0.02f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float Y12 = an.Y1(e, an.M(5.0f), an.M(11.0f));
        canvas.drawRoundRect(rectF, Y12, Y12, paint);
        canvas.save();
        this.v.rewind();
        this.v.addRoundRect(rectF, Y12, Y12, Path.Direction.CW);
        canvas.clipPath(this.v);
        e4a e4aVar = this.j;
        e4aVar.setBounds(0, 0, min, Y1);
        e4aVar.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(0, 0, an.M(3.0f), an.M(42.0f));
        RectF rectF2 = an.P;
        rectF2.set(0.0f, 0.0f, an.M(10.0f), an.M(42.0f));
        Paint paint2 = this.u;
        paint2.setColor(-1);
        float f4 = 1.0f - e;
        paint2.setAlpha((int) (255.0f * f4));
        canvas.drawRoundRect(rectF2, an.M(5.0f), an.M(5.0f), paint2);
        canvas.restore();
        int M = min - an.M(20.0f);
        if (f3 < f) {
            M = (int) Math.min(an.M(12.0f) + M, f - an.M(20.0f));
        }
        eod eodVar = this.n;
        float f5 = M;
        eodVar.p = f5;
        eodVar.c(an.Y1(e, an.M(10.0f), an.M(7.0f)), an.Y1(e, an.M(12.0f), an.M(11.0f)), 1.0f, -1, canvas);
        eod eodVar2 = this.o;
        eodVar2.p = f5;
        eodVar2.c(an.M(10.0f), an.M(30.0f), f4, -1, canvas);
        canvas.restore();
    }

    public final int b() {
        float f;
        if (this.f) {
            f = 22.0f;
        } else {
            f = 42.0f;
        }
        return an.M(f);
    }

    public final void c() {
        if (!this.p && !this.q && this.b != null && this.c != null && this.r != null) {
            this.q = true;
            kq7.w1(this.a).S1().f0(this.c.intValue(), this.b.longValue(), new rx9(this, (byte) 18));
        }
    }

    public final void e(float f, float f2, boolean z) {
        this.i.c(z);
        int[] iArr = z ? new int[]{16842919, 16842910} : new int[0];
        e4a e4aVar = this.j;
        e4aVar.setState(iArr);
        if (z) {
            e4aVar.setHotspot(f, f2);
        }
    }
}
