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
public final class hze extends FrameLayout implements tie {
    public final wie a;
    public boolean b;
    public final eze c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final fze f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final sn s;

    public hze(Context context, wie wieVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new sn(this, 0L, 320L, h63.h);
        this.a = wieVar;
        setClipToPadding(false);
        setPadding(nm.M(20.0f), 0, nm.M(20.0f), nm.M(16.0f));
        eze ezeVar = new eze(this, context);
        this.c = ezeVar;
        yv7.i(ezeVar);
        ezeVar.setTextSize(1, 16.0f);
        ezeVar.setMaxLines(1);
        ezeVar.setSingleLine();
        ezeVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(ezeVar, nqh.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        rh4.u(14.0f, 2131751384, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float B = du2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(B) * 2.0f);
        int M = nm.M(8.0f);
        if (B < 0.0f) {
            i = round;
        } else {
            i = 0;
        }
        textView.setPadding(M, i, nm.M(8.0f), B <= 0.0f ? 0 : round);
        cxh.a(textView);
        Paint.FontMetrics fontMetrics2 = ezeVar.getPaint().getFontMetrics();
        ezeVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (ezeVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, nqh.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - nm.M(9.0f)) / nm.p), 0.0f, 0.0f));
        ?? vxaVar = new vxa(context);
        this.f = vxaVar;
        yv7.i(vxaVar);
        vxaVar.setTextSize(1, 16.0f);
        vxaVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = nqh.c(-2.0f, -1);
        this.e = c;
        addView((View) vxaVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232118);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ki6.M0(2131751690, null));
        cxh.a(imageView);
        addView(imageView, nqh.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.fg));
        hashSet.add(Integer.valueOf(aje.gg));
        hashSet.add(Integer.valueOf(aje.xi));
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
            Paint V0 = aje.V0(this.a);
            if (V0 == null) {
                V0 = aje.h0;
            }
            Paint paint = V0;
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
        fze fzeVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !v2i.b()) {
            try {
                Drawable textSelectHandleLeft = fzeVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                fzeVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = fzeVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                fzeVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = fzeVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                fzeVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = aje.A6;
        wie wieVar = this.a;
        this.c.setTextColor(aje.u0(i, wieVar));
        int i2 = aje.F6;
        int u0 = aje.u0(i2, wieVar);
        TextView textView = this.d;
        textView.setTextColor(u0);
        textView.setBackground(aje.Z(nm.M(9.0f), aje.q1(0.1f, aje.u0(i2, wieVar))));
        int u02 = aje.u0(i, wieVar);
        fze fzeVar = this.f;
        fzeVar.setTextColor(u02);
        fzeVar.setLinkTextColor(aje.u0(i2, wieVar));
        fzeVar.setHighlightColor(aje.u0(aje.fg, wieVar));
        setHandlesColor(aje.u0(aje.gg, wieVar));
        int i3 = aje.xi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(aje.u0(i3, wieVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(aje.d0(aje.q1(0.1f, aje.u0(i3, wieVar)), 1, -1));
    }
}
