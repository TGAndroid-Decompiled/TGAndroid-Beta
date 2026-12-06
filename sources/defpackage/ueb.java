package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ueb {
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
    public hsb n;
    public hsb o;
    public boolean p;
    public boolean q;
    public View r;
    public Runnable s;
    public int x;
    public boolean f = true;
    public final zm h = new zm(0, 350, n63.h);
    public final z51 i = new z51((View) null);
    public final kg0 j = svb.Y(553648127, 0, 0);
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
            ro2 ro2Var = new ro2(2131231194, 0);
            ro2Var.c(ul.M(16.0f));
            ro2Var.H = 1.0f;
            ro2Var.r = -ul.M(1.0f);
            ro2Var.s = ul.M(1.0f);
            ((SpannableStringBuilder) y[0]).setSpan(ro2Var, 0, 1, 33);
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
                o = ul.o();
                f2 = 14.0f;
            }
            this.n = new hsb(spannableStringBuilder, f2, o);
        }
        if (this.o == null || this.m) {
            String str2 = this.l;
            if (str2 != null) {
                str = str2;
            }
            this.o = new hsb(str, 14.0f, null);
        }
        float d = this.h.d(this.f);
        Paint paint = this.t;
        paint.setColor(1073741824);
        int min = (int) Math.min(f, Math.max(this.n.c, this.o.c) + ul.W1(d, ul.M(20.0f), ul.M(18.0f)));
        this.x = min;
        int W1 = ul.W1(d, ul.M(42.0f), ul.M(22.0f));
        float f3 = min;
        RectF rectF = this.w;
        rectF.set(0.0f, 0.0f, f3, W1);
        canvas.save();
        float a = this.i.a(0.02f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float W12 = ul.W1(d, ul.M(5.0f), ul.M(11.0f));
        canvas.drawRoundRect(rectF, W12, W12, paint);
        canvas.save();
        this.v.rewind();
        this.v.addRoundRect(rectF, W12, W12, Path.Direction.CW);
        canvas.clipPath(this.v);
        kg0 kg0Var = this.j;
        kg0Var.setBounds(0, 0, min, W1);
        kg0Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(0, 0, ul.M(3.0f), ul.M(42.0f));
        RectF rectF2 = ul.P;
        rectF2.set(0.0f, 0.0f, ul.M(10.0f), ul.M(42.0f));
        Paint paint2 = this.u;
        paint2.setColor(-1);
        float f4 = 1.0f - d;
        paint2.setAlpha((int) (255.0f * f4));
        canvas.drawRoundRect(rectF2, ul.M(5.0f), ul.M(5.0f), paint2);
        canvas.restore();
        int M = min - ul.M(20.0f);
        if (f3 < f) {
            M = (int) Math.min(ul.M(12.0f) + M, f - ul.M(20.0f));
        }
        hsb hsbVar = this.n;
        float f5 = M;
        hsbVar.p = f5;
        hsbVar.c(ul.W1(d, ul.M(10.0f), ul.M(7.0f)), ul.W1(d, ul.M(12.0f), ul.M(11.0f)), 1.0f, -1, canvas);
        hsb hsbVar2 = this.o;
        hsbVar2.p = f5;
        hsbVar2.c(ul.M(10.0f), ul.M(30.0f), f4, -1, canvas);
        canvas.restore();
    }

    public final int b() {
        float f;
        if (this.f) {
            f = 22.0f;
        } else {
            f = 42.0f;
        }
        return ul.M(f);
    }

    public final void c() {
        if (!this.p && !this.q && this.b != null && this.c != null && this.r != null) {
            this.q = true;
            qh7.s1(this.a).O1().f0(this.c.intValue(), this.b.longValue(), new ax9(this, (byte) 13));
        }
    }

    public final void e(float f, float f2, boolean z) {
        this.i.c(z);
        int[] iArr = z ? new int[]{16842919, 16842910} : new int[0];
        kg0 kg0Var = this.j;
        kg0Var.setState(iArr);
        if (z) {
            kg0Var.setHotspot(f, f2);
        }
    }
}
