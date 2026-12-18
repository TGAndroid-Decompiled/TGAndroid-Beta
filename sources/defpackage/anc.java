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
public final class anc extends FrameLayout implements c6c {
    public final f6c a;
    public boolean b;
    public final xmc c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final ymc f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final hn s;

    public anc(Context context, f6c f6cVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new hn(this, 0L, 320L, i83.h);
        this.a = f6cVar;
        setClipToPadding(false);
        setPadding(cm.M(20.0f), 0, cm.M(20.0f), cm.M(16.0f));
        xmc xmcVar = new xmc(this, context);
        this.c = xmcVar;
        v18.i(xmcVar);
        xmcVar.setTextSize(1, 16.0f);
        xmcVar.setMaxLines(1);
        xmcVar.setSingleLine();
        xmcVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(xmcVar, zdf.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        nk4.u(14.0f, 2131751420, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float B = xv2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(B) * 2.0f);
        int M = cm.M(8.0f);
        if (B < 0.0f) {
            i = round;
        } else {
            i = 0;
        }
        textView.setPadding(M, i, cm.M(8.0f), B <= 0.0f ? 0 : round);
        nkf.a(textView);
        Paint.FontMetrics fontMetrics2 = xmcVar.getPaint().getFontMetrics();
        xmcVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (xmcVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, zdf.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - cm.M(9.0f)) / cm.p), 0.0f, 0.0f));
        ?? h7bVar = new h7b(context);
        this.f = h7bVar;
        v18.i(h7bVar);
        h7bVar.setTextSize(1, 16.0f);
        h7bVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = zdf.c(-2.0f, -1);
        this.e = c;
        addView((View) h7bVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232117);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(on6.M0(2131751726, null));
        nkf.a(imageView);
        addView(imageView, zdf.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.fg));
        hashSet.add(Integer.valueOf(j6c.gg));
        hashSet.add(Integer.valueOf(j6c.xi));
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
            Paint T0 = j6c.T0(this.a);
            if (T0 == null) {
                T0 = j6c.h0;
            }
            Paint paint = T0;
            if (on6.a0) {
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
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - cm.M(42.0f)) {
                layoutParams.bottomMargin = cm.M(26.0f);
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
        ymc ymcVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !rpf.b()) {
            try {
                Drawable textSelectHandleLeft = ymcVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                ymcVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = ymcVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                ymcVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = ymcVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                ymcVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = j6c.A6;
        f6c f6cVar = this.a;
        this.c.setTextColor(j6c.u0(i, f6cVar));
        int i2 = j6c.F6;
        int u0 = j6c.u0(i2, f6cVar);
        TextView textView = this.d;
        textView.setTextColor(u0);
        textView.setBackground(j6c.Y(cm.M(9.0f), j6c.p1(0.1f, j6c.u0(i2, f6cVar))));
        int u02 = j6c.u0(i, f6cVar);
        ymc ymcVar = this.f;
        ymcVar.setTextColor(u02);
        ymcVar.setLinkTextColor(j6c.u0(i2, f6cVar));
        ymcVar.setHighlightColor(j6c.u0(j6c.fg, f6cVar));
        setHandlesColor(j6c.u0(j6c.gg, f6cVar));
        int i3 = j6c.xi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(j6c.u0(i3, f6cVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(j6c.c0(j6c.p1(0.1f, j6c.u0(i3, f6cVar)), 1, -1));
    }
}
