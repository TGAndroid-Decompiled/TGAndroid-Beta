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
public final class gcc extends FrameLayout implements bwb {
    public final ewb a;
    public boolean b;
    public final dcc c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final ecc f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final fn s;

    public gcc(Context context, ewb ewbVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new fn(this, 0L, 320L, r63.h);
        this.a = ewbVar;
        setClipToPadding(false);
        setPadding(am.M(20.0f), 0, am.M(20.0f), am.M(16.0f));
        dcc dccVar = new dcc(this, context);
        this.c = dccVar;
        ru7.i(dccVar);
        dccVar.setTextSize(1, 16.0f);
        dccVar.setMaxLines(1);
        dccVar.setSingleLine();
        dccVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(dccVar, b1f.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        ah4.u(14.0f, 2131751420, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float A = ku2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(A) * 2.0f);
        int M = am.M(8.0f);
        if (A < 0.0f) {
            i = round;
        } else {
            i = 0;
        }
        textView.setPadding(M, i, am.M(8.0f), A <= 0.0f ? 0 : round);
        n7f.a(textView);
        Paint.FontMetrics fontMetrics2 = dccVar.getPaint().getFontMetrics();
        dccVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (dccVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, b1f.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - am.M(9.0f)) / am.p), 0.0f, 0.0f));
        ?? xxaVar = new xxa(context);
        this.f = xxaVar;
        ru7.i(xxaVar);
        xxaVar.setTextSize(1, 16.0f);
        xxaVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = b1f.c(-2.0f, -1);
        this.e = c;
        addView((View) xxaVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232113);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(jh6.M0(2131751726, null));
        n7f.a(imageView);
        addView(imageView, b1f.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.lg));
        hashSet.add(Integer.valueOf(jwb.mg));
        hashSet.add(Integer.valueOf(jwb.Di));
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
            Paint V0 = jwb.V0("paintDivider", this.a);
            if (V0 == null) {
                V0 = jwb.j0;
            }
            Paint paint = V0;
            if (jh6.a0) {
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
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - am.M(42.0f)) {
                layoutParams.bottomMargin = am.M(26.0f);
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
        ecc eccVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !ncf.b()) {
            try {
                Drawable textSelectHandleLeft = eccVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                eccVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = eccVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                eccVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = eccVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                eccVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = jwb.G6;
        ewb ewbVar = this.a;
        this.c.setTextColor(jwb.w0(i, ewbVar));
        int i2 = jwb.L6;
        int w0 = jwb.w0(i2, ewbVar);
        TextView textView = this.d;
        textView.setTextColor(w0);
        textView.setBackground(jwb.b0(am.M(9.0f), jwb.r1(0.1f, jwb.w0(i2, ewbVar))));
        int w02 = jwb.w0(i, ewbVar);
        ecc eccVar = this.f;
        eccVar.setTextColor(w02);
        eccVar.setLinkTextColor(jwb.w0(i2, ewbVar));
        eccVar.setHighlightColor(jwb.w0(jwb.lg, ewbVar));
        setHandlesColor(jwb.w0(jwb.mg, ewbVar));
        int i3 = jwb.Di;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(jwb.w0(i3, ewbVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(jwb.f0(jwb.r1(0.1f, jwb.w0(i3, ewbVar)), 1, -1));
    }
}
