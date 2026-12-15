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
public final class kec extends FrameLayout implements zxb {
    public final cyb a;
    public boolean b;
    public final hec c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final iec f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final gn s;

    public kec(Context context, cyb cybVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new gn(this, 0L, 320L, f73.h);
        this.a = cybVar;
        setClipToPadding(false);
        setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        hec hecVar = new hec(this, context);
        this.c = hecVar;
        uv7.i(hecVar);
        hecVar.setTextSize(1, 16.0f);
        hecVar.setMaxLines(1);
        hecVar.setSingleLine();
        hecVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(hecVar, l3f.c(-2.0f, -1));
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
        v9f.a(textView);
        Paint.FontMetrics fontMetrics2 = hecVar.getPaint().getFontMetrics();
        hecVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (hecVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, l3f.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - bm.M(9.0f)) / bm.p), 0.0f, 0.0f));
        ?? nzaVar = new nza(context);
        this.f = nzaVar;
        uv7.i(nzaVar);
        nzaVar.setTextSize(1, 16.0f);
        nzaVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = l3f.c(-2.0f, -1);
        this.e = c;
        addView((View) nzaVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232113);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ki6.M0(2131751726, null));
        v9f.a(imageView);
        addView(imageView, l3f.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.F6));
        hashSet.add(Integer.valueOf(gyb.fg));
        hashSet.add(Integer.valueOf(gyb.gg));
        hashSet.add(Integer.valueOf(gyb.xi));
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
            Paint T0 = gyb.T0(this.a);
            if (T0 == null) {
                T0 = gyb.h0;
            }
            Paint paint = T0;
            if (ki6.a0) {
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
        iec iecVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !vef.b()) {
            try {
                Drawable textSelectHandleLeft = iecVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                iecVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = iecVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                iecVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = iecVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                iecVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = gyb.A6;
        cyb cybVar = this.a;
        this.c.setTextColor(gyb.u0(i, cybVar));
        int i2 = gyb.F6;
        int u0 = gyb.u0(i2, cybVar);
        TextView textView = this.d;
        textView.setTextColor(u0);
        textView.setBackground(gyb.Y(bm.M(9.0f), gyb.p1(0.1f, gyb.u0(i2, cybVar))));
        int u02 = gyb.u0(i, cybVar);
        iec iecVar = this.f;
        iecVar.setTextColor(u02);
        iecVar.setLinkTextColor(gyb.u0(i2, cybVar));
        iecVar.setHighlightColor(gyb.u0(gyb.fg, cybVar));
        setHandlesColor(gyb.u0(gyb.gg, cybVar));
        int i3 = gyb.xi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(gyb.u0(i3, cybVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(gyb.c0(gyb.p1(0.1f, gyb.u0(i3, cybVar)), 1, -1));
    }
}
