package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ugb {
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
    public mie n;
    public mie o;
    public boolean p;
    public boolean q;
    public View r;
    public Runnable s;
    public int x;
    public boolean f = true;
    public final sn h = new sn(0, 350, i63.h);
    public final m61 i = new m61((View) null);
    public final qw9 j = yle.W(553648127, 0, 0);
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
            to2 to2Var = new to2(2131231197, 0);
            to2Var.c(nm.M(16.0f));
            to2Var.K = 1.0f;
            to2Var.r = -nm.M(1.0f);
            to2Var.s = nm.M(1.0f);
            ((SpannableStringBuilder) y[0]).setSpan(to2Var, 0, 1, 33);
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
                o = nm.o();
                f2 = 14.0f;
            }
            this.n = new mie(spannableStringBuilder, f2, o);
        }
        if (this.o == null || this.m) {
            String str2 = this.l;
            if (str2 != null) {
                str = str2;
            }
            this.o = new mie(str, 14.0f, null);
        }
        float e = this.h.e(this.f);
        Paint paint = this.t;
        paint.setColor(1073741824);
        int min = (int) Math.min(f, Math.max(this.n.c, this.o.c) + nm.Y1(e, nm.M(20.0f), nm.M(18.0f)));
        this.x = min;
        int Y1 = nm.Y1(e, nm.M(42.0f), nm.M(22.0f));
        float f3 = min;
        RectF rectF = this.w;
        rectF.set(0.0f, 0.0f, f3, Y1);
        canvas.save();
        float a = this.i.a(0.02f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float Y12 = nm.Y1(e, nm.M(5.0f), nm.M(11.0f));
        canvas.drawRoundRect(rectF, Y12, Y12, paint);
        canvas.save();
        this.v.rewind();
        this.v.addRoundRect(rectF, Y12, Y12, Path.Direction.CW);
        canvas.clipPath(this.v);
        qw9 qw9Var = this.j;
        qw9Var.setBounds(0, 0, min, Y1);
        qw9Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(0, 0, nm.M(3.0f), nm.M(42.0f));
        RectF rectF2 = nm.P;
        rectF2.set(0.0f, 0.0f, nm.M(10.0f), nm.M(42.0f));
        Paint paint2 = this.u;
        paint2.setColor(-1);
        float f4 = 1.0f - e;
        paint2.setAlpha((int) (255.0f * f4));
        canvas.drawRoundRect(rectF2, nm.M(5.0f), nm.M(5.0f), paint2);
        canvas.restore();
        int M = min - nm.M(20.0f);
        if (f3 < f) {
            M = (int) Math.min(nm.M(12.0f) + M, f - nm.M(20.0f));
        }
        mie mieVar = this.n;
        float f5 = M;
        mieVar.p = f5;
        mieVar.c(nm.Y1(e, nm.M(10.0f), nm.M(7.0f)), nm.Y1(e, nm.M(12.0f), nm.M(11.0f)), 1.0f, -1, canvas);
        mie mieVar2 = this.o;
        mieVar2.p = f5;
        mieVar2.c(nm.M(10.0f), nm.M(30.0f), f4, -1, canvas);
        canvas.restore();
    }

    public final int b() {
        float f;
        if (this.f) {
            f = 22.0f;
        } else {
            f = 42.0f;
        }
        return nm.M(f);
    }

    public final void c() {
        if (!this.p && !this.q && this.b != null && this.c != null && this.r != null) {
            this.q = true;
            mk7.w1(this.a).S1().f0(this.c.intValue(), this.b.longValue(), new fq9(this, (byte) 18));
        }
    }

    public final void e(float f, float f2, boolean z) {
        this.i.c(z);
        int[] iArr = z ? new int[]{16842919, 16842910} : new int[0];
        qw9 qw9Var = this.j;
        qw9Var.setState(iArr);
        if (z) {
            qw9Var.setHotspot(f, f2);
        }
    }
}
