package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class f9c extends FrameLayout implements xsb {
    public final atb a;
    public boolean b;
    public final c9c c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final d9c f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final lm s;

    public f9c(Context context, atb atbVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new lm(this, 0L, 320L, q53.h);
        this.a = atbVar;
        setClipToPadding(false);
        setPadding(gl.M(20.0f), 0, gl.M(20.0f), gl.M(16.0f));
        c9c c9cVar = new c9c(this, context);
        this.c = c9cVar;
        or7.i(c9cVar);
        c9cVar.setTextSize(1, 16.0f);
        c9cVar.setMaxLines(1);
        c9cVar.setSingleLine();
        c9cVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(c9cVar, vxe.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        nf4.v(14.0f, 2131751418, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float B = et2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(B) * 2.0f);
        int M = gl.M(8.0f);
        if (B < 0.0f) {
            i = round;
        } else {
            i = 0;
        }
        textView.setPadding(M, i, gl.M(8.0f), B <= 0.0f ? 0 : round);
        g4f.a(textView);
        Paint.FontMetrics fontMetrics2 = c9cVar.getPaint().getFontMetrics();
        c9cVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (c9cVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, vxe.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - gl.M(9.0f)) / gl.p), 0.0f, 0.0f));
        ?? suaVar = new sua(context);
        this.f = suaVar;
        or7.i(suaVar);
        suaVar.setTextSize(1, 16.0f);
        suaVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = vxe.c(-2.0f, -1);
        this.e = c;
        addView((View) suaVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232111);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ue6.M0(2131751724, null));
        g4f.a(imageView);
        addView(imageView, vxe.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.lg));
        hashSet.add(Integer.valueOf(etb.mg));
        hashSet.add(Integer.valueOf(etb.Fi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), this.s.e(false, this.r));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        View view;
        super.onDraw(canvas);
        if (this.b) {
            if (this.h) {
                view = this.c;
            } else {
                view = this.f;
            }
            Paint U0 = etb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = etb.j0;
            }
            Paint paint = U0;
            if (ue6.a0) {
                canvas.drawRect(0.0f, getMeasuredHeight() - 1, view.getRight(), getMeasuredHeight(), paint);
            } else {
                canvas.drawRect(view.getLeft(), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), paint);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.r = getMeasuredHeight();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.bottomMargin = 0;
        super.onMeasure(makeMeasureSpec, i2);
        if (this.n.getVisibility() == 0) {
            Layout layout = this.f.getLayout();
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - gl.M(42.0f)) {
                layoutParams.bottomMargin = gl.M(26.0f);
                super.onMeasure(makeMeasureSpec, i2);
            }
        }
        if (getMeasuredHeight() > this.r && !this.h) {
            this.r = getMeasuredHeight();
            invalidate();
            return;
        }
        int measuredHeight = getMeasuredHeight();
        this.r = measuredHeight;
        this.s.e(true, measuredHeight);
    }

    public void setHandlesColor(int i) {
        d9c d9cVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !d9f.b()) {
            try {
                Drawable textSelectHandleLeft = d9cVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                d9cVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = d9cVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                d9cVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = d9cVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                d9cVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = etb.G6;
        atb atbVar = this.a;
        this.c.setTextColor(etb.v0(i, atbVar));
        int i2 = etb.L6;
        int v0 = etb.v0(i2, atbVar);
        TextView textView = this.d;
        textView.setTextColor(v0);
        textView.setBackground(etb.b0(gl.M(9.0f), etb.p1(0.1f, etb.v0(i2, atbVar))));
        int v02 = etb.v0(i, atbVar);
        d9c d9cVar = this.f;
        d9cVar.setTextColor(v02);
        d9cVar.setLinkTextColor(etb.v0(i2, atbVar));
        d9cVar.setHighlightColor(etb.v0(etb.lg, atbVar));
        setHandlesColor(etb.v0(etb.mg, atbVar));
        int i3 = etb.Fi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(etb.v0(i3, atbVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(etb.f0(etb.p1(0.1f, etb.v0(i3, atbVar)), 1, -1));
    }
}
