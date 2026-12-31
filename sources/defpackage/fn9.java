package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
public final class fn9 extends gj9 implements tue, zse, qj9 {
    public static final int Q = 0;
    public final ImageReceiver H;
    public final Drawable I;
    public final View J;
    public dn9 K;
    public int L;
    public String M;
    public Drawable N;
    public int O;
    public final gk4 P;
    public final int n;
    public final wue r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final TextPaint y;

    public fn9(int i, wue wueVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.y = textPaint;
        this.n = i;
        this.r = wueVar;
        setWillNotDraw(false);
        textPaint.setTextSize(pm.M(15.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        this.H = new ImageReceiver(this);
        this.I = getContext().getResources().getDrawable(2131232228).mutate();
        g(pm.M(16.0f), pm.M(6.0f), pm.M(16.0f), pm.M(4.0f));
        View view = new View(context);
        this.J = view;
        view.setOnClickListener(new bo8(this, (byte) 16));
        addView(view, g2i.e(-1, -2, 51));
        gk4 gk4Var = new gk4(context, wueVar, new m59(this, (byte) 6));
        this.P = gk4Var;
        addView((gk9) gk4Var.c, g2i.e(-2, -2, 51));
        updateColors();
    }

    private elc getMap() {
        hm0 hm0Var = this.a;
        if (hm0Var != null) {
            wjc wjcVar = hm0Var.b;
            if (wjcVar instanceof elc) {
                return (elc) wjcVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.P.E(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.af));
        hashSet.add(Integer.valueOf(ave.re));
        hashSet.add(Integer.valueOf(ave.fg));
        hashSet.add(Integer.valueOf(ave.A6));
    }

    @Override
    public final void b() {
        this.P.L();
    }

    @Override
    public final int d() {
        return 0;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.P.n(canvas);
    }

    @Override
    public final void f(ArrayList arrayList) {
        this.P.s(arrayList);
    }

    @Override
    public gk9 getCaptionEditText() {
        return (gk9) this.P.c;
    }

    @Override
    public hm0 getRow() {
        return this.a;
    }

    public final void h(hm0 hm0Var, dn9 dn9Var) {
        this.a = hm0Var;
        this.K = dn9Var;
        c(hm0Var);
        this.M = null;
        this.P.f();
        j();
        requestLayout();
        invalidate();
    }

    public final void j() {
        elc map = getMap();
        ImageReceiver imageReceiver = this.H;
        if (map != null && (map.geo instanceof nyb)) {
            int measuredWidth = getMeasuredWidth();
            int i = this.O;
            if (measuredWidth > 0 && i > 0) {
                float f = pm.p;
                int i2 = (int) (measuredWidth / f);
                int i3 = (int) (i / f);
                String str = map.geo.lat + "_" + map.geo._long + "_" + i2 + "x" + i3;
                if (!str.equals(this.M)) {
                    this.M = str;
                    int i4 = gg7.w1(this.n).k3;
                    this.L = i4;
                    if (i4 == 2) {
                        imageReceiver.b0(tq5.p(o6g.b(map.geo, i2, i3, 15, Math.min(2, (int) Math.ceil(pm.p)))), null, null, null, null, 0);
                        return;
                    }
                    lyb lybVar = map.geo;
                    imageReceiver.c0(pm.f0(this.n, lybVar.lat, lybVar._long, i2, i3, true, 15, -1), null, null, null, 0L);
                    return;
                }
                return;
            }
            return;
        }
        imageReceiver.e0(null);
        this.M = null;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H.H();
        this.M = null;
        j();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        ate textSelectionHelper;
        if (getMap() != null) {
            ImageReceiver imageReceiver = this.H;
            canvas2 = canvas;
            canvas2.drawRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w(), this.s);
            int q = (int) imageReceiver.q();
            int r = (int) imageReceiver.r();
            Drawable drawable = this.I;
            if (drawable != null) {
                int z = vp1.z(2, q, drawable);
                int y = vp1.y(2, r, drawable);
                drawable.setBounds(z, y, drawable.getIntrinsicWidth() + z, drawable.getIntrinsicHeight() + y);
                drawable.draw(canvas2);
            }
            elc map = getMap();
            if (map != null && (map.geo instanceof nyb)) {
                imageReceiver.g(canvas2);
                if (this.L == 2 && imageReceiver.D()) {
                    Drawable drawable2 = this.N;
                    if (drawable2 == null) {
                        drawable2 = getContext().getResources().getDrawable(2131231656).mutate();
                        this.N = drawable2;
                    }
                    int intrinsicWidth = (int) (drawable2.getIntrinsicWidth() * 0.8f);
                    int intrinsicHeight = (int) (this.N.getIntrinsicHeight() * 0.8f);
                    int q2 = (int) (imageReceiver.q() - (intrinsicWidth / 2.0f));
                    int r2 = (int) (imageReceiver.r() - intrinsicHeight);
                    this.N.setAlpha((int) (imageReceiver.l1 * 255.0f));
                    this.N.setBounds(q2, r2, intrinsicWidth + q2, intrinsicHeight + r2);
                    this.N.draw(canvas2);
                }
            }
        } else {
            canvas2 = canvas;
        }
        dn9 dn9Var = this.K;
        if (dn9Var != null && (textSelectionHelper = ((km9) dn9Var).a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas2.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getPaddingTop() + this.O, this.x);
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i5 = i3 - i;
        int max = Math.max(0, (i5 - paddingLeft) - paddingRight);
        this.H.g0(paddingLeft, getPaddingTop(), max, this.O);
        int paddingTop = getPaddingTop() + this.O;
        this.J.layout(paddingLeft, getPaddingTop(), max + paddingLeft, paddingTop);
        this.P.F(paddingLeft, paddingRight, i5, getPaddingTop() + this.O);
        j();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int max = Math.max(0, (size - paddingLeft) - paddingRight);
        elc map = getMap();
        if (map != null && map.w > 0 && map.h > 0) {
            this.O = Math.max(Math.min((int) (((max - pm.M(32.0f)) * map.h) / map.w), pm.M(420.0f)), pm.M(120.0f));
        } else {
            this.O = (pm.M(200.0f) - getPaddingTop()) - getPaddingBottom();
        }
        int G = this.P.G(paddingLeft, paddingRight, size);
        this.J.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), View.MeasureSpec.makeMeasureSpec(this.O, 1073741824));
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + this.O + G);
    }

    @Override
    public final void updateColors() {
        int i = ave.af;
        wue wueVar = this.r;
        this.s.setColor(ave.u0(i, wueVar));
        this.w.setColor(ave.u0(ave.re, wueVar));
        this.x.setColor(ave.u0(ave.fg, wueVar));
        int i2 = ave.A6;
        this.y.setColor(ave.q1(0.5f, ave.u0(i2, wueVar)));
        this.I.setColorFilter(new PorterDuffColorFilter(ave.q1(0.5f, ave.u0(i2, wueVar)), PorterDuff.Mode.SRC_IN));
        gk4 gk4Var = this.P;
        if (gk4Var != null) {
            gk4Var.d();
        }
    }
}
