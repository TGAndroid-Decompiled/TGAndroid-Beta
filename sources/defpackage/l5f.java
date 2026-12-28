package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.a;
public final class l5f extends Drawable {
    public final Drawable a;
    public final Drawable b;
    public final TextPaint c;
    public final TextPaint d;
    public final TextPaint e;
    public final Paint f;
    public final RectF g;
    public final l61 h;
    public final vk2 i;
    public Runnable j;
    public StaticLayout k;
    public StaticLayout l;
    public StaticLayout m;
    public String n;
    public String o;
    public String p;
    public int q;
    public int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;

    public l5f() {
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.e = textPaint3;
        this.f = new Paint(1);
        this.g = new RectF();
        l61 l61Var = new l61((View) null);
        this.h = l61Var;
        this.i = new vk2(new q19(this, (byte) 23));
        this.s = nm.M(62.33f);
        this.t = nm.M(12.0f);
        this.u = nm.M(30.0f);
        this.v = nm.M(15.0f);
        this.w = nm.M(7.0f);
        this.x = nm.M(12.0f);
        this.y = nm.M(2.0f);
        this.a = a.b.getDrawable(2131232726).mutate();
        this.b = a.b.getDrawable(2131231627).mutate();
        l61Var.f = new dwe(this, (byte) 11);
        textPaint.setTypeface(nm.o());
        textPaint.setTextSize(nm.M(14.0f));
        textPaint2.setTextSize(nm.M(12.0f));
        textPaint3.setTypeface(nm.o());
        textPaint3.setTextSize(nm.M(14.0f));
        b();
    }

    public final int a(int i) {
        this.q = i;
        String str = this.p;
        int length = str.length();
        TextPaint textPaint = this.e;
        float measureText = textPaint.measureText((CharSequence) str, 0, length);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.m = new StaticLayout(this.p, textPaint, (int) Math.ceil(measureText), alignment, 1.0f, 0.0f, false);
        int M = (((i - this.s) - ((int) ((this.t << 1) + measureText))) - this.x) - nm.M(11.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        TextPaint textPaint2 = this.c;
        this.k = new StaticLayout(TextUtils.ellipsize(this.n, textPaint2, M, truncateAt), textPaint2, M, alignment, 1.0f, 0.0f, false);
        this.l = new StaticLayout(this.o, this.d, M, alignment, 1.0f, 0.0f, false);
        int max = Math.max(this.l.getHeight() + this.k.getHeight() + this.y, this.u) + (this.w << 1);
        this.r = max;
        setBounds(0, 0, this.q, max);
        return this.r;
    }

    public final void b() {
        int v0 = aje.v0(null, aje.Tc, false);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.a.setColorFilter(new PorterDuffColorFilter(v0, mode));
        this.b.setColorFilter(new PorterDuffColorFilter(aje.q1(0.11f, -16777216), mode));
        this.c.setColor(v0);
        this.d.setColor(ro2.p(v0, 179));
        this.e.setColor(v0);
        this.f.setColor(aje.q1(0.11f, -16777216));
    }

    @Override
    public final void draw(Canvas canvas) {
        int width;
        int i;
        int i2;
        if (this.k != null && this.l != null && this.m != null) {
            int i3 = getBounds().left;
            int i4 = getBounds().right;
            int centerY = getBounds().centerY();
            int height = this.k.getHeight();
            int i5 = this.y;
            canvas.save();
            canvas.translate(this.s + i3, centerY - ((this.l.getHeight() + (height + i5)) / 2));
            this.k.draw(canvas);
            canvas.translate(0.0f, this.k.getHeight() + i5);
            this.l.draw(canvas);
            canvas.restore();
            int i6 = this.t;
            int M = i4 - nm.M(11.0f);
            float f = centerY - (this.u / 2);
            RectF rectF = this.g;
            rectF.set(M - ((int) (this.m.getWidth() + (i6 << 1))), f, M, i2 + i);
            float a = this.h.a(0.05f);
            canvas.save();
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            aje.q1(0.18f, -1);
            int i7 = this.v;
            canvas.drawRoundRect(rectF, i7, i7, this.f);
            canvas.save();
            canvas.translate(width + i6, ((i - this.m.getHeight()) / 2.0f) + f);
            this.m.draw(canvas);
            canvas.restore();
            canvas.restore();
            float f2 = centerY + 1;
            Drawable drawable = this.b;
            ru3.d(drawable, nm.M(29.66f) + i3, f2, 17);
            drawable.draw(canvas);
            Drawable drawable2 = this.a;
            ru3.d(drawable2, nm.M(29.66f) + i3, f2, 17);
            drawable2.draw(canvas);
        }
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
