package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class j25 extends FrameLayout implements mm6, y94, xsb {
    public static final RectF c0 = new RectF();
    public i25 E;
    public TLRPC.TL_attachMenuBot F;
    public final TextPaint G;
    public boolean H;
    public float I;
    public boolean J;
    public float K;
    public boolean L;
    public Drawable M;
    public boolean N;
    public boolean O;
    public int P;
    public long Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public int V;
    public float W;
    public final TextView a;
    public TextPaint a0;
    public final w69 b;
    public bc0 b0;
    public ne0 c;
    public atb d;
    public final Paint e;
    public final gn f;
    public final qm0 h;
    public final qm0 n;
    public final qm0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public j25(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new qm0(0, this, tn.a, 320L, false);
        q53 q53Var = q53.h;
        this.n = new qm0(1, this, q53Var, 380L, false);
        this.r = new qm0(2, this, q53Var, 380L, false);
        this.W = 1.0f;
        ?? imageView = new ImageView(context);
        this.b = imageView;
        addView((View) imageView, vxe.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        this.G = new TextPaint(textView.getPaint());
        addView(textView, vxe.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        gn gnVar = new gn(false, false, false);
        this.f = gnVar;
        gnVar.x(gl.o());
        gnVar.setCallback(this);
        gnVar.b = 17;
        gnVar.u(-1);
        gnVar.w(gl.M(10.0f));
    }

    public static j25 c(Context context, atb atbVar, i25 i25Var, int i) {
        j25 j25Var = new j25(context);
        j25Var.d = atbVar;
        j25Var.E = i25Var;
        j25Var.a.setText(ue6.M0(i, null));
        j25Var.b(false);
        j25Var.b.setLayoutParams(vxe.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        j25Var.x = etb.v0(etb.Tl, atbVar);
        j25Var.s = etb.v0(etb.Rl, atbVar);
        j25Var.w = etb.v0(etb.Sl, atbVar);
        j25Var.a();
        return j25Var;
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        qm0 qm0Var = this.h;
        int f = yn2.f(qm0Var.e, i, i2);
        int f2 = yn2.f(qm0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        ne0 ne0Var = this.c;
        if (ne0Var != null && this.N) {
            ne0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.Tl));
        hashSet.add(Integer.valueOf(etb.Rl));
        hashSet.add(Integer.valueOf(etb.Sl));
    }

    public final void b(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j25.b(boolean):void");
    }

    public final float d() {
        float measureText = this.G.measureText(this.a.getText().toString());
        return Math.min(gl.M(84.0f), (int) ((gl.S1(gl.O(16.0f), gl.M(8.0f), bze.a((measureText - gl.M(40.0f)) / gl.M(16.0f), 0.0f, 1.0f)) * 2.0f) + measureText));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width;
        float f;
        boolean z;
        if (this.H) {
            width = this.I;
        } else {
            width = getWidth();
        }
        float f2 = width;
        if (this.J) {
            f = this.K;
        } else {
            f = this.h.e;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        RectF rectF = c0;
        float f3 = 1.0f;
        Paint paint = this.e;
        if (i > 0 && !this.L) {
            paint.setColor(etb.p1(tn.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, f2, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = bze.a(this.W, 0.0f, 1.0f) * gl.S1(0.6f, 1.0f, f);
            canvas.save();
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF, min, min, paint);
            canvas.restore();
        }
        if (!this.y) {
            f3 = this.n.e;
        }
        float f4 = f3 * this.W;
        int i2 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, f2, getHeight(), null);
        }
        super.dispatchDraw(canvas);
        if (i2 > 0) {
            canvas.save();
            float O = gl.O(1.33f);
            float O2 = gl.O(11.0f) + (f2 / 2.0f);
            float O3 = gl.O(10.0f);
            float O4 = gl.O(16.0f);
            gn gnVar = this.f;
            float max = Math.max(O4, gnVar.c() + gl.M(8.0f));
            float O5 = gl.O(9.333f);
            float O6 = gl.O(8.0f);
            float f5 = max / 2.0f;
            float f6 = O4 / 2.0f;
            rectF.set((O2 - f5) - O, (O3 - f6) - O, f5 + O2 + O, f6 + O3 + O);
            canvas.scale(f4, f4, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, etb.Gm);
            rectF.inset(O, O);
            if (this.y) {
                if (this.M == null) {
                    this.M = getContext().getResources().getDrawable(2131232775).mutate();
                }
                sp8.d().f(0.0f, 0.0f, gl.M(96.0f), gl.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, sp8.d().e());
                int O7 = (int) (O2 - gl.O(7.0f));
                int O8 = (int) (O3 - gl.O(7.0f));
                this.M.setBounds(O7, O8, gl.M(14.0f) + O7, gl.M(14.0f) + O8);
                this.M.draw(canvas);
            } else {
                paint.setColor(yn2.f(this.r.e, etb.w0(null, etb.Yl, false), etb.w0(null, etb.r7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                gnVar.p(rectF);
                gnVar.draw(canvas);
            }
            canvas.restore();
        }
        if (z) {
            canvas.restore();
        }
    }

    public final void e(String str, boolean z, boolean z2) {
        this.f.t(str, z2, true);
        this.n.a(!TextUtils.isEmpty(str), z2);
        this.r.a(z, z2);
    }

    public final void f(boolean z, boolean z2) {
        Typeface o;
        this.h.a(z, z2);
        b(z2);
        if (z) {
            o = gl.o1("fonts/rextrabold.ttf");
        } else {
            o = gl.o();
        }
        this.a.setTypeface(o);
    }

    public final void g() {
        this.x = etb.v0(etb.Tl, this.d);
        this.s = etb.v0(etb.Rl, this.d);
        this.w = etb.v0(etb.Sl, this.d);
        a();
        invalidate();
    }

    public ne0 getBackupImageView() {
        return this.c;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.U) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(((int) d()) + this.V, 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.H) {
            float measuredWidth = (this.I - getMeasuredWidth()) / 2.0f;
            this.b.setTranslationX(measuredWidth);
            this.a.setTranslationX(measuredWidth);
        }
    }

    public void setAdditionalWidth(int i) {
        this.V = i;
        this.U = true;
    }

    public void setAttachScale(float f) {
        TextView textView = this.a;
        textView.setScaleX(f);
        textView.setScaleY(f);
        w69 w69Var = this.b;
        w69Var.setScaleX(f);
        w69Var.setScaleY(f);
        ne0 ne0Var = this.c;
        if (ne0Var != null) {
            ne0Var.setScaleX(f);
            this.c.setScaleY(f);
        }
        this.W = f;
        invalidate();
    }

    public void setPremiumBadge(boolean z) {
        this.y = z;
    }

    public void setSkipDrawSelector(boolean z) {
        if (this.L != z) {
            this.L = z;
            invalidate();
        }
    }

    public void setTabAnimation(i25 i25Var) {
        this.E = i25Var;
        this.F = null;
        this.P = 0;
        this.Q = 0L;
        this.S = false;
        this.b.a();
        b(false);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public void setTextSizeDp(float f) {
        float M = gl.M(f);
        TextView textView = this.a;
        if (textView.getTextSize() != M) {
            textView.setTextSize(1, f);
            this.G.setTextSize(M);
        }
    }

    public void setVisualWidth(float f) {
        this.H = true;
        if (this.I != f) {
            this.I = f;
            float measuredWidth = (f - getMeasuredWidth()) / 2.0f;
            this.b.setTranslationX(measuredWidth);
            this.a.setTranslationX(measuredWidth);
            invalidate();
        }
    }

    @Override
    public final void updateColors() {
        if (this.x == etb.v0(etb.Tl, this.d) && this.s == etb.v0(etb.Rl, this.d) && this.w == etb.v0(etb.Sl, this.d)) {
            return;
        }
        g();
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    @Override
    public final void D(float f, int i) {
    }
}
