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
public final class iec extends FrameLayout implements xxb {
    public final ayb a;
    public boolean b;
    public final fec c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final gec f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final gn s;

    public iec(Context context, ayb aybVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new gn(this, 0L, 320L, f73.h);
        this.a = aybVar;
        setClipToPadding(false);
        setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        fec fecVar = new fec(this, context);
        this.c = fecVar;
        sv7.i(fecVar);
        fecVar.setTextSize(1, 16.0f);
        fecVar.setMaxLines(1);
        fecVar.setSingleLine();
        fecVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(fecVar, j3f.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        jo4.u(14.0f, 2131751420, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float A = zu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(A) * 2.0f);
        int M = bm.M(8.0f);
        if (A < 0.0f) {
            i = round;
        } else {
            i = 0;
        }
        textView.setPadding(M, i, bm.M(8.0f), A <= 0.0f ? 0 : round);
        t9f.a(textView);
        Paint.FontMetrics fontMetrics2 = fecVar.getPaint().getFontMetrics();
        fecVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (fecVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, j3f.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - bm.M(9.0f)) / bm.p), 0.0f, 0.0f));
        ?? lzaVar = new lza(context);
        this.f = lzaVar;
        sv7.i(lzaVar);
        lzaVar.setTextSize(1, 16.0f);
        lzaVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = j3f.c(-2.0f, -1);
        this.e = c;
        addView((View) lzaVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232113);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ii6.M0(2131751726, null));
        t9f.a(imageView);
        addView(imageView, j3f.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.fg));
        hashSet.add(Integer.valueOf(eyb.gg));
        hashSet.add(Integer.valueOf(eyb.xi));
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
            Paint T0 = eyb.T0(this.a);
            if (T0 == null) {
                T0 = eyb.h0;
            }
            Paint paint = T0;
            if (ii6.a0) {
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
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - bm.M(42.0f)) {
                layoutParams.bottomMargin = bm.M(26.0f);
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
        gec gecVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !tef.b()) {
            try {
                Drawable textSelectHandleLeft = gecVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                gecVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = gecVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                gecVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = gecVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                gecVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = eyb.A6;
        ayb aybVar = this.a;
        this.c.setTextColor(eyb.u0(i, aybVar));
        int i2 = eyb.F6;
        int u0 = eyb.u0(i2, aybVar);
        TextView textView = this.d;
        textView.setTextColor(u0);
        textView.setBackground(eyb.Y(bm.M(9.0f), eyb.p1(0.1f, eyb.u0(i2, aybVar))));
        int u02 = eyb.u0(i, aybVar);
        gec gecVar = this.f;
        gecVar.setTextColor(u02);
        gecVar.setLinkTextColor(eyb.u0(i2, aybVar));
        gecVar.setHighlightColor(eyb.u0(eyb.fg, aybVar));
        setHandlesColor(eyb.u0(eyb.gg, aybVar));
        int i3 = eyb.xi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(eyb.u0(i3, aybVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(eyb.c0(eyb.p1(0.1f, eyb.u0(i3, aybVar)), 1, -1));
    }
}
