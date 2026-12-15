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
public final class gec extends FrameLayout implements vxb {
    public final yxb a;
    public boolean b;
    public final dec c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final eec f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final gn s;

    public gec(Context context, yxb yxbVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new gn(this, 0L, 320L, f73.h);
        this.a = yxbVar;
        setClipToPadding(false);
        setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        dec decVar = new dec(this, context);
        this.c = decVar;
        rv7.i(decVar);
        decVar.setTextSize(1, 16.0f);
        decVar.setMaxLines(1);
        decVar.setSingleLine();
        decVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(decVar, h3f.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        io4.u(14.0f, 2131751420, 1, textView, null);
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
        r9f.a(textView);
        Paint.FontMetrics fontMetrics2 = decVar.getPaint().getFontMetrics();
        decVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (decVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, h3f.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - bm.M(9.0f)) / bm.p), 0.0f, 0.0f));
        ?? kzaVar = new kza(context);
        this.f = kzaVar;
        rv7.i(kzaVar);
        kzaVar.setTextSize(1, 16.0f);
        kzaVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = h3f.c(-2.0f, -1);
        this.e = c;
        addView((View) kzaVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232113);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(hi6.M0(2131751726, null));
        r9f.a(imageView);
        addView(imageView, h3f.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.fg));
        hashSet.add(Integer.valueOf(cyb.gg));
        hashSet.add(Integer.valueOf(cyb.xi));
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
            Paint T0 = cyb.T0(this.a);
            if (T0 == null) {
                T0 = cyb.h0;
            }
            Paint paint = T0;
            if (hi6.a0) {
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
        eec eecVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !ref.b()) {
            try {
                Drawable textSelectHandleLeft = eecVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                eecVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = eecVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                eecVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = eecVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                eecVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = cyb.A6;
        yxb yxbVar = this.a;
        this.c.setTextColor(cyb.u0(i, yxbVar));
        int i2 = cyb.F6;
        int u0 = cyb.u0(i2, yxbVar);
        TextView textView = this.d;
        textView.setTextColor(u0);
        textView.setBackground(cyb.Y(bm.M(9.0f), cyb.p1(0.1f, cyb.u0(i2, yxbVar))));
        int u02 = cyb.u0(i, yxbVar);
        eec eecVar = this.f;
        eecVar.setTextColor(u02);
        eecVar.setLinkTextColor(cyb.u0(i2, yxbVar));
        eecVar.setHighlightColor(cyb.u0(cyb.fg, yxbVar));
        setHandlesColor(cyb.u0(cyb.gg, yxbVar));
        int i3 = cyb.xi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(cyb.u0(i3, yxbVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(cyb.c0(cyb.p1(0.1f, cyb.u0(i3, yxbVar)), 1, -1));
    }
}
