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
public final class a9c extends FrameLayout implements ssb {
    public final vsb a;
    public boolean b;
    public final x8c c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final y8c f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final lm s;

    public a9c(Context context, vsb vsbVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new lm(this, 0L, 320L, q53.h);
        this.a = vsbVar;
        setClipToPadding(false);
        setPadding(gl.M(20.0f), 0, gl.M(20.0f), gl.M(16.0f));
        x8c x8cVar = new x8c(this, context);
        this.c = x8cVar;
        kr7.i(x8cVar);
        x8cVar.setTextSize(1, 16.0f);
        x8cVar.setMaxLines(1);
        x8cVar.setSingleLine();
        x8cVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(x8cVar, rxe.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        nf4.v(14.0f, 2131751418, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float B = et2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(B) * 2.0f);
        int M = gl.M(8.0f);
        if (B < 0.0f) {
            i = round;
        } else {
            i = 0;
        }
        textView.setPadding(M, i, gl.M(8.0f), B <= 0.0f ? 0 : round);
        c4f.a(textView);
        Paint.FontMetrics fontMetrics2 = x8cVar.getPaint().getFontMetrics();
        x8cVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (x8cVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, rxe.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - gl.M(9.0f)) / gl.p), 0.0f, 0.0f));
        ?? ouaVar = new oua(context);
        this.f = ouaVar;
        kr7.i(ouaVar);
        ouaVar.setTextSize(1, 16.0f);
        ouaVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = rxe.c(-2.0f, -1);
        this.e = c;
        addView((View) ouaVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232111);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ue6.M0(2131751724, null));
        c4f.a(imageView);
        addView(imageView, rxe.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.L6));
        hashSet.add(Integer.valueOf(zsb.lg));
        hashSet.add(Integer.valueOf(zsb.mg));
        hashSet.add(Integer.valueOf(zsb.Fi));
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
            Paint U0 = zsb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = zsb.j0;
            }
            Paint paint = U0;
            if (ue6.a0) {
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
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - gl.M(42.0f)) {
                layoutParams.bottomMargin = gl.M(26.0f);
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
        y8c y8cVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !z8f.b()) {
            try {
                Drawable textSelectHandleLeft = y8cVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                y8cVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = y8cVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                y8cVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = y8cVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                y8cVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = zsb.G6;
        vsb vsbVar = this.a;
        this.c.setTextColor(zsb.v0(i, vsbVar));
        int i2 = zsb.L6;
        int v0 = zsb.v0(i2, vsbVar);
        TextView textView = this.d;
        textView.setTextColor(v0);
        textView.setBackground(zsb.b0(gl.M(9.0f), zsb.p1(0.1f, zsb.v0(i2, vsbVar))));
        int v02 = zsb.v0(i, vsbVar);
        y8c y8cVar = this.f;
        y8cVar.setTextColor(v02);
        y8cVar.setLinkTextColor(zsb.v0(i2, vsbVar));
        y8cVar.setHighlightColor(zsb.v0(zsb.lg, vsbVar));
        setHandlesColor(zsb.v0(zsb.mg, vsbVar));
        int i3 = zsb.Fi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(zsb.v0(i3, vsbVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(zsb.f0(zsb.p1(0.1f, zsb.v0(i3, vsbVar)), 1, -1));
    }
}
