package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class pfb {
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
    public dtb n;
    public dtb o;
    public boolean p;
    public boolean q;
    public View r;
    public Runnable s;
    public int x;
    public boolean f = true;
    public final gn h = new gn(0, 350, t63.h);
    public final e61 i = new e61((View) null);
    public final pg0 j = nwb.Y(553648127, 0, 0);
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
            wo2 wo2Var = new wo2(2131231194, 0);
            wo2Var.c(bm.M(16.0f));
            wo2Var.H = 1.0f;
            wo2Var.r = -bm.M(1.0f);
            wo2Var.s = bm.M(1.0f);
            ((SpannableStringBuilder) y[0]).setSpan(wo2Var, 0, 1, 33);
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
                o = bm.o();
                f2 = 14.0f;
            }
            this.n = new dtb(spannableStringBuilder, f2, o);
        }
        if (this.o == null || this.m) {
            String str2 = this.l;
            if (str2 != null) {
                str = str2;
            }
            this.o = new dtb(str, 14.0f, null);
        }
        float d = this.h.d(this.f);
        Paint paint = this.t;
        paint.setColor(1073741824);
        int min = (int) Math.min(f, Math.max(this.n.c, this.o.c) + bm.X1(d, bm.M(20.0f), bm.M(18.0f)));
        this.x = min;
        int X1 = bm.X1(d, bm.M(42.0f), bm.M(22.0f));
        float f3 = min;
        RectF rectF = this.w;
        rectF.set(0.0f, 0.0f, f3, X1);
        canvas.save();
        float a = this.i.a(0.02f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float X12 = bm.X1(d, bm.M(5.0f), bm.M(11.0f));
        canvas.drawRoundRect(rectF, X12, X12, paint);
        canvas.save();
        this.v.rewind();
        this.v.addRoundRect(rectF, X12, X12, Path.Direction.CW);
        canvas.clipPath(this.v);
        pg0 pg0Var = this.j;
        pg0Var.setBounds(0, 0, min, X1);
        pg0Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(0, 0, bm.M(3.0f), bm.M(42.0f));
        RectF rectF2 = bm.P;
        rectF2.set(0.0f, 0.0f, bm.M(10.0f), bm.M(42.0f));
        Paint paint2 = this.u;
        paint2.setColor(-1);
        float f4 = 1.0f - d;
        paint2.setAlpha((int) (255.0f * f4));
        canvas.drawRoundRect(rectF2, bm.M(5.0f), bm.M(5.0f), paint2);
        canvas.restore();
        int M = min - bm.M(20.0f);
        if (f3 < f) {
            M = (int) Math.min(bm.M(12.0f) + M, f - bm.M(20.0f));
        }
        dtb dtbVar = this.n;
        float f5 = M;
        dtbVar.p = f5;
        dtbVar.c(bm.X1(d, bm.M(10.0f), bm.M(7.0f)), bm.X1(d, bm.M(12.0f), bm.M(11.0f)), 1.0f, -1, canvas);
        dtb dtbVar2 = this.o;
        dtbVar2.p = f5;
        dtbVar2.c(bm.M(10.0f), bm.M(30.0f), f4, -1, canvas);
        canvas.restore();
    }

    public final int b() {
        float f;
        if (this.f) {
            f = 22.0f;
        } else {
            f = 42.0f;
        }
        return bm.M(f);
    }

    public final void c() {
        if (!this.p && !this.q && this.b != null && this.c != null && this.r != null) {
            this.q = true;
            xi7.s1(this.a).O1().f0(this.c.intValue(), this.b.longValue(), new xx9(this, (byte) 14));
        }
    }

    public final void e(float f, float f2, boolean z) {
        this.i.c(z);
        int[] iArr = z ? new int[]{16842919, 16842910} : new int[0];
        pg0 pg0Var = this.j;
        pg0Var.setState(iArr);
        if (z) {
            pg0Var.setHotspot(f, f2);
        }
    }
}
