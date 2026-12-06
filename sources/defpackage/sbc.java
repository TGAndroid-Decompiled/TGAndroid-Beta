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
public final class sbc extends FrameLayout implements kvb {
    public final nvb a;
    public boolean b;
    public final pbc c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final qbc f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final zm s;

    public sbc(Context context, nvb nvbVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new zm(this, 0L, 320L, n63.h);
        this.a = nvbVar;
        setClipToPadding(false);
        setPadding(ul.M(20.0f), 0, ul.M(20.0f), ul.M(16.0f));
        pbc pbcVar = new pbc(this, context);
        this.c = pbcVar;
        yt7.i(pbcVar);
        pbcVar.setTextSize(1, 16.0f);
        pbcVar.setMaxLines(1);
        pbcVar.setSingleLine();
        pbcVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(pbcVar, n0f.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        xg4.u(14.0f, 2131751419, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float A = gu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(A) * 2.0f);
        int M = ul.M(8.0f);
        if (A < 0.0f) {
            i = round;
        } else {
            i = 0;
        }
        textView.setPadding(M, i, ul.M(8.0f), A <= 0.0f ? 0 : round);
        b7f.a(textView);
        Paint.FontMetrics fontMetrics2 = pbcVar.getPaint().getFontMetrics();
        pbcVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (pbcVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, n0f.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - ul.M(9.0f)) / ul.p), 0.0f, 0.0f));
        ?? hxaVar = new hxa(context);
        this.f = hxaVar;
        yt7.i(hxaVar);
        hxaVar.setTextSize(1, 16.0f);
        hxaVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = n0f.c(-2.0f, -1);
        this.e = c;
        addView((View) hxaVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232111);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(fg6.M0(2131751725, null));
        b7f.a(imageView);
        addView(imageView, n0f.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.lg));
        hashSet.add(Integer.valueOf(svb.mg));
        hashSet.add(Integer.valueOf(svb.Di));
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
            Paint V0 = svb.V0("paintDivider", this.a);
            if (V0 == null) {
                V0 = svb.j0;
            }
            Paint paint = V0;
            if (fg6.a0) {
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
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - ul.M(42.0f)) {
                layoutParams.bottomMargin = ul.M(26.0f);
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
        qbc qbcVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !bcf.b()) {
            try {
                Drawable textSelectHandleLeft = qbcVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                qbcVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = qbcVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                qbcVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = qbcVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                qbcVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = svb.G6;
        nvb nvbVar = this.a;
        this.c.setTextColor(svb.w0(i, nvbVar));
        int i2 = svb.L6;
        int w0 = svb.w0(i2, nvbVar);
        TextView textView = this.d;
        textView.setTextColor(w0);
        textView.setBackground(svb.b0(ul.M(9.0f), svb.r1(0.1f, svb.w0(i2, nvbVar))));
        int w02 = svb.w0(i, nvbVar);
        qbc qbcVar = this.f;
        qbcVar.setTextColor(w02);
        qbcVar.setLinkTextColor(svb.w0(i2, nvbVar));
        qbcVar.setHighlightColor(svb.w0(svb.lg, nvbVar));
        setHandlesColor(svb.w0(svb.mg, nvbVar));
        int i3 = svb.Di;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(svb.w0(i3, nvbVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(svb.f0(svb.r1(0.1f, svb.w0(i3, nvbVar)), 1, -1));
    }
}
