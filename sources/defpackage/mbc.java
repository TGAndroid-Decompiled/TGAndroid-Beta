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
public final class mbc extends FrameLayout implements evb {
    public final hvb a;
    public boolean b;
    public final jbc c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final kbc f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final um s;

    public mbc(Context context, hvb hvbVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new um(this, 0L, 320L, j63.h);
        this.a = hvbVar;
        setClipToPadding(false);
        setPadding(pl.M(20.0f), 0, pl.M(20.0f), pl.M(16.0f));
        jbc jbcVar = new jbc(this, context);
        this.c = jbcVar;
        rt7.i(jbcVar);
        jbcVar.setTextSize(1, 16.0f);
        jbcVar.setMaxLines(1);
        jbcVar.setSingleLine();
        jbcVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(jbcVar, j0f.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        tg4.v(14.0f, 2131751418, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float A = zt2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(A) * 2.0f);
        int M = pl.M(8.0f);
        if (A < 0.0f) {
            i = round;
        } else {
            i = 0;
        }
        textView.setPadding(M, i, pl.M(8.0f), A <= 0.0f ? 0 : round);
        x6f.a(textView);
        Paint.FontMetrics fontMetrics2 = jbcVar.getPaint().getFontMetrics();
        jbcVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (jbcVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, j0f.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - pl.M(9.0f)) / pl.p), 0.0f, 0.0f));
        ?? ywaVar = new ywa(context);
        this.f = ywaVar;
        rt7.i(ywaVar);
        ywaVar.setTextSize(1, 16.0f);
        ywaVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = j0f.c(-2.0f, -1);
        this.e = c;
        addView((View) ywaVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232111);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ag6.M0(2131751724, null));
        x6f.a(imageView);
        addView(imageView, j0f.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.lg));
        hashSet.add(Integer.valueOf(lvb.mg));
        hashSet.add(Integer.valueOf(lvb.Fi));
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
            Paint U0 = lvb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = lvb.j0;
            }
            Paint paint = U0;
            if (ag6.a0) {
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
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - pl.M(42.0f)) {
                layoutParams.bottomMargin = pl.M(26.0f);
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
        kbc kbcVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !vbf.b()) {
            try {
                Drawable textSelectHandleLeft = kbcVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                kbcVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = kbcVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                kbcVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = kbcVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                kbcVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = lvb.G6;
        hvb hvbVar = this.a;
        this.c.setTextColor(lvb.v0(i, hvbVar));
        int i2 = lvb.L6;
        int v0 = lvb.v0(i2, hvbVar);
        TextView textView = this.d;
        textView.setTextColor(v0);
        textView.setBackground(lvb.b0(pl.M(9.0f), lvb.p1(0.1f, lvb.v0(i2, hvbVar))));
        int v02 = lvb.v0(i, hvbVar);
        kbc kbcVar = this.f;
        kbcVar.setTextColor(v02);
        kbcVar.setLinkTextColor(lvb.v0(i2, hvbVar));
        kbcVar.setHighlightColor(lvb.v0(lvb.lg, hvbVar));
        setHandlesColor(lvb.v0(lvb.mg, hvbVar));
        int i3 = lvb.Fi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(lvb.v0(i3, hvbVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(lvb.f0(lvb.p1(0.1f, lvb.v0(i3, hvbVar)), 1, -1));
    }
}
