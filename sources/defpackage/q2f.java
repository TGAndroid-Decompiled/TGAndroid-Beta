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
public final class q2f extends FrameLayout implements rle {
    public final ule a;
    public boolean b;
    public final n2f c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final o2f f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final sn s;

    public q2f(Context context, ule uleVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new sn(this, 0L, 320L, i63.h);
        this.a = uleVar;
        setClipToPadding(false);
        setPadding(nm.M(20.0f), 0, nm.M(20.0f), nm.M(16.0f));
        n2f n2fVar = new n2f(this, context);
        this.c = n2fVar;
        ex7.i(n2fVar);
        n2fVar.setTextSize(1, 16.0f);
        n2fVar.setMaxLines(1);
        n2fVar.setSingleLine();
        n2fVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(n2fVar, euh.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        sh4.u(14.0f, 2131751384, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float B = eu2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(B) * 2.0f);
        int M = nm.M(8.0f);
        if (B < 0.0f) {
            i = round;
        } else {
            i = 0;
        }
        textView.setPadding(M, i, nm.M(8.0f), B <= 0.0f ? 0 : round);
        u0i.a(textView);
        Paint.FontMetrics fontMetrics2 = n2fVar.getPaint().getFontMetrics();
        n2fVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (n2fVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, euh.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - nm.M(9.0f)) / nm.p), 0.0f, 0.0f));
        ?? qzaVar = new qza(context);
        this.f = qzaVar;
        ex7.i(qzaVar);
        qzaVar.setTextSize(1, 16.0f);
        qzaVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = euh.c(-2.0f, -1);
        this.e = c;
        addView((View) qzaVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232118);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(fj6.M0(2131751690, null));
        u0i.a(imageView);
        addView(imageView, euh.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.fg));
        hashSet.add(Integer.valueOf(yle.gg));
        hashSet.add(Integer.valueOf(yle.xi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), this.s.f(false, this.r));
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
            Paint V0 = yle.V0(this.a);
            if (V0 == null) {
                V0 = yle.h0;
            }
            Paint paint = V0;
            if (fj6.a0) {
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
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - nm.M(42.0f)) {
                layoutParams.bottomMargin = nm.M(26.0f);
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
        this.s.f(true, measuredHeight);
    }

    public void setHandlesColor(int i) {
        o2f o2fVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !n6i.b()) {
            try {
                Drawable textSelectHandleLeft = o2fVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                o2fVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = o2fVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                o2fVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = o2fVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                o2fVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = yle.A6;
        ule uleVar = this.a;
        this.c.setTextColor(yle.u0(i, uleVar));
        int i2 = yle.F6;
        int u0 = yle.u0(i2, uleVar);
        TextView textView = this.d;
        textView.setTextColor(u0);
        textView.setBackground(yle.Z(nm.M(9.0f), yle.q1(0.1f, yle.u0(i2, uleVar))));
        int u02 = yle.u0(i, uleVar);
        o2f o2fVar = this.f;
        o2fVar.setTextColor(u02);
        o2fVar.setLinkTextColor(yle.u0(i2, uleVar));
        o2fVar.setHighlightColor(yle.u0(yle.fg, uleVar));
        setHandlesColor(yle.u0(yle.gg, uleVar));
        int i3 = yle.xi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(yle.u0(i3, uleVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(yle.d0(yle.q1(0.1f, yle.u0(i3, uleVar)), 1, -1));
    }
}
