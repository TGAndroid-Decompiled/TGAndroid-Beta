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
public final class r6c extends FrameLayout implements hqb {
    public final kqb a;
    public boolean b;
    public final o6c c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final p6c f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final lm s;

    public r6c(Context context, kqb kqbVar) {
        super(context);
        int i;
        float f;
        this.r = -1;
        this.s = new lm(this, 0L, 320L, t43.h);
        this.a = kqbVar;
        setClipToPadding(false);
        setPadding(gl.M(20.0f), 0, gl.M(20.0f), gl.M(16.0f));
        o6c o6cVar = new o6c(this, context);
        this.c = o6cVar;
        ep7.i(o6cVar);
        o6cVar.setTextSize(1, 16.0f);
        o6cVar.setMaxLines(1);
        o6cVar.setSingleLine();
        o6cVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(o6cVar, que.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        me4.u(14.0f, 2131751418, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float f2 = (rect.top / 2.0f) - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f);
        int round = Math.round(Math.abs(f2) * 2.0f);
        int M = gl.M(8.0f);
        if (f2 < 0.0f) {
            i = round;
        } else {
            i = 0;
        }
        textView.setPadding(M, i, gl.M(8.0f), f2 <= 0.0f ? 0 : round);
        g1f.a(textView);
        Paint.FontMetrics fontMetrics2 = o6cVar.getPaint().getFontMetrics();
        o6cVar.getPaint().getTextBounds("x", 0, 1, rect);
        if (o6cVar.getIncludeFontPadding()) {
            f = fontMetrics2.top;
        } else {
            f = fontMetrics2.ascent;
        }
        addView(textView, que.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-f)) - gl.M(9.0f)) / gl.p), 0.0f, 0.0f));
        ?? fsaVar = new fsa(context);
        this.f = fsaVar;
        ep7.i(fsaVar);
        fsaVar.setTextSize(1, 16.0f);
        fsaVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = que.c(-2.0f, -1);
        this.e = c;
        addView((View) fsaVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232111);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(sc6.M0(2131751724, null));
        g1f.a(imageView);
        addView(imageView, que.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.lg));
        hashSet.add(Integer.valueOf(pqb.mg));
        hashSet.add(Integer.valueOf(pqb.Fi));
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
            Paint U0 = pqb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = pqb.j0;
            }
            Paint paint = U0;
            if (sc6.a0) {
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
        p6c p6cVar = this.f;
        if (Build.VERSION.SDK_INT >= 29 && !e6f.b()) {
            try {
                Drawable textSelectHandleLeft = p6cVar.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(i, mode);
                p6cVar.setTextSelectHandleLeft(textSelectHandleLeft);
                Drawable textSelectHandle = p6cVar.getTextSelectHandle();
                textSelectHandle.setColorFilter(i, mode);
                p6cVar.setTextSelectHandle(textSelectHandle);
                Drawable textSelectHandleRight = p6cVar.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(i, mode);
                p6cVar.setTextSelectHandleRight(textSelectHandleRight);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = pqb.G6;
        kqb kqbVar = this.a;
        this.c.setTextColor(pqb.v0(i, kqbVar));
        int i2 = pqb.L6;
        int v0 = pqb.v0(i2, kqbVar);
        TextView textView = this.d;
        textView.setTextColor(v0);
        textView.setBackground(pqb.b0(gl.M(9.0f), pqb.p1(0.1f, pqb.v0(i2, kqbVar))));
        int v02 = pqb.v0(i, kqbVar);
        p6c p6cVar = this.f;
        p6cVar.setTextColor(v02);
        p6cVar.setLinkTextColor(pqb.v0(i2, kqbVar));
        p6cVar.setHighlightColor(pqb.v0(pqb.lg, kqbVar));
        setHandlesColor(pqb.v0(pqb.mg, kqbVar));
        int i3 = pqb.Fi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(pqb.v0(i3, kqbVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(pqb.f0(pqb.p1(0.1f, pqb.v0(i3, kqbVar)), 1, -1));
    }
}
