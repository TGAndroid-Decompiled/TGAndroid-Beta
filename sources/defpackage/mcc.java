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
public final class mcc extends FrameLayout implements fwb {
    public final iwb a;
    public boolean b;
    public final jcc c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final kcc f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final gn s;

    public mcc(Context context, iwb iwbVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new gn(this, 0L, 320L, t63.h);
        this.a = iwbVar;
        setClipToPadding(false);
        setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        jcc jccVar = new jcc(this, context);
        this.c = jccVar;
        dv7.i(jccVar);
        jccVar.setTextSize(1, 16.0f);
        jccVar.setMaxLines(1);
        jccVar.setSingleLine();
        jccVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(jccVar, k1f.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        bh4.u(14.0f, 2131751419, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float A = lu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(A) * 2.0f);
        int M = bm.M(8.0f);
        if (A < 0.0f) {
            i = round;
        } else {
            i = 0;
        }
        textView.setPadding(M, i, bm.M(8.0f), A <= 0.0f ? 0 : round);
        w7f.a(textView);
        Paint.FontMetrics fontMetrics2 = jccVar.getPaint().getFontMetrics();
        jccVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (jccVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, k1f.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - bm.M(9.0f)) / bm.p), 0.0f, 0.0f));
        ?? dyaVar = new dya(context);
        this.f = dyaVar;
        dv7.i(dyaVar);
        dyaVar.setTextSize(1, 16.0f);
        dyaVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = k1f.c(-2.0f, -1);
        this.e = c;
        addView((View) dyaVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232113);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(kh6.M0(2131751725, null));
        w7f.a(imageView);
        addView(imageView, k1f.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.lg));
        hashSet.add(Integer.valueOf(nwb.mg));
        hashSet.add(Integer.valueOf(nwb.Di));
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
            Paint V0 = nwb.V0("paintDivider", this.a);
            if (V0 == null) {
                V0 = nwb.j0;
            }
            Paint paint = V0;
            if (kh6.a0) {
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
        kcc kccVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !vcf.b()) {
            try {
                Drawable textSelectHandleLeft = kccVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                kccVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = kccVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                kccVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = kccVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                kccVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = nwb.G6;
        iwb iwbVar = this.a;
        this.c.setTextColor(nwb.w0(i, iwbVar));
        int i2 = nwb.L6;
        int w0 = nwb.w0(i2, iwbVar);
        TextView textView = this.d;
        textView.setTextColor(w0);
        textView.setBackground(nwb.b0(bm.M(9.0f), nwb.r1(0.1f, nwb.w0(i2, iwbVar))));
        int w02 = nwb.w0(i, iwbVar);
        kcc kccVar = this.f;
        kccVar.setTextColor(w02);
        kccVar.setLinkTextColor(nwb.w0(i2, iwbVar));
        kccVar.setHighlightColor(nwb.w0(nwb.lg, iwbVar));
        setHandlesColor(nwb.w0(nwb.mg, iwbVar));
        int i3 = nwb.Di;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(nwb.w0(i3, iwbVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(nwb.f0(nwb.r1(0.1f, nwb.w0(i3, iwbVar)), 1, -1));
    }
}
