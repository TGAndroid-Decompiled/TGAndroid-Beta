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
public final class k8e extends FrameLayout implements hrd {
    public final krd a;
    public boolean b;
    public final h8e c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final i8e f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final go s;

    public k8e(Context context, krd krdVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new go(this, 0L, 320L, d93.h);
        this.a = krdVar;
        setClipToPadding(false);
        setPadding(an.M(20.0f), 0, an.M(20.0f), an.M(16.0f));
        h8e h8eVar = new h8e(this, context);
        this.c = h8eVar;
        e38.i(h8eVar);
        h8eVar.setTextSize(1, 16.0f);
        h8eVar.setMaxLines(1);
        h8eVar.setSingleLine();
        h8eVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(h8eVar, tzg.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        kl4.u(14.0f, 2131751384, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float B = sw2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(B) * 2.0f);
        int M = an.M(8.0f);
        if (B < 0.0f) {
            i = round;
        } else {
            i = 0;
        }
        textView.setPadding(M, i, an.M(8.0f), B <= 0.0f ? 0 : round);
        m6h.a(textView);
        Paint.FontMetrics fontMetrics2 = h8eVar.getPaint().getFontMetrics();
        h8eVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (h8eVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, tzg.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - an.M(9.0f)) / an.p), 0.0f, 0.0f));
        ?? x8bVar = new x8b(context);
        this.f = x8bVar;
        e38.i(x8bVar);
        x8bVar.setTextSize(1, 16.0f);
        x8bVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = tzg.c(-2.0f, -1);
        this.e = c;
        addView((View) x8bVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232118);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(qo6.M0(2131751690, null));
        m6h.a(imageView);
        addView(imageView, tzg.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.fg));
        hashSet.add(Integer.valueOf(ord.gg));
        hashSet.add(Integer.valueOf(ord.xi));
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
            Paint V0 = ord.V0(this.a);
            if (V0 == null) {
                V0 = ord.h0;
            }
            Paint paint = V0;
            if (qo6.a0) {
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
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - an.M(42.0f)) {
                layoutParams.bottomMargin = an.M(26.0f);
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
        i8e i8eVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !ach.b()) {
            try {
                Drawable textSelectHandleLeft = i8eVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                i8eVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = i8eVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                i8eVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = i8eVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                i8eVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = ord.A6;
        krd krdVar = this.a;
        this.c.setTextColor(ord.u0(i, krdVar));
        int i2 = ord.F6;
        int u0 = ord.u0(i2, krdVar);
        TextView textView = this.d;
        textView.setTextColor(u0);
        textView.setBackground(ord.Z(an.M(9.0f), ord.q1(0.1f, ord.u0(i2, krdVar))));
        int u02 = ord.u0(i, krdVar);
        i8e i8eVar = this.f;
        i8eVar.setTextColor(u02);
        i8eVar.setLinkTextColor(ord.u0(i2, krdVar));
        i8eVar.setHighlightColor(ord.u0(ord.fg, krdVar));
        setHandlesColor(ord.u0(ord.gg, krdVar));
        int i3 = ord.xi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(ord.u0(i3, krdVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(ord.d0(ord.q1(0.1f, ord.u0(i3, krdVar)), 1, -1));
    }
}
