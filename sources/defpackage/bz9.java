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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class bz9 extends uu9 implements c6c, j4c, ev9 {
    public static final int Q = 0;
    public final ImageReceiver H;
    public final Drawable I;
    public final View J;
    public zy9 K;
    public int L;
    public String M;
    public Drawable N;
    public int O;
    public final dv9 P;
    public final int n;
    public final f6c r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final TextPaint y;

    public bz9(int i, f6c f6cVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.y = textPaint;
        this.n = i;
        this.r = f6cVar;
        setWillNotDraw(false);
        textPaint.setTextSize(cm.M(15.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        this.H = new ImageReceiver(this);
        this.I = getContext().getResources().getDrawable(2131232227).mutate();
        f(cm.M(16.0f), cm.M(6.0f), cm.M(16.0f), cm.M(4.0f));
        View view = new View(context);
        this.J = view;
        view.setOnClickListener(new b19(this, (byte) 14));
        addView(view, zdf.e(-1, -2, 51));
        dv9 dv9Var = new dv9(context, f6cVar, new it8(this, (byte) 10));
        this.P = dv9Var;
        addView(dv9Var.a, zdf.e(-2, -2, 51));
        updateColors();
    }

    private TL_iv.pageBlockMap getMap() {
        mm0 mm0Var = this.a;
        if (mm0Var != null) {
            TL_iv.PageBlock pageBlock = mm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockMap) {
                return (TL_iv.pageBlockMap) pageBlock;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.P.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.af));
        hashSet.add(Integer.valueOf(j6c.re));
        hashSet.add(Integer.valueOf(j6c.fg));
        hashSet.add(Integer.valueOf(j6c.A6));
    }

    @Override
    public final void b() {
        this.P.i();
    }

    @Override
    public final int d() {
        return 0;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.P.c(canvas);
    }

    public final void g(mm0 mm0Var, zy9 zy9Var) {
        this.a = mm0Var;
        this.K = zy9Var;
        c(mm0Var);
        this.M = null;
        this.P.b();
        h();
        requestLayout();
        invalidate();
    }

    @Override
    public yv9 getCaptionEditText() {
        return this.P.a;
    }

    @Override
    public mm0 getRow() {
        return this.a;
    }

    public final void h() {
        TL_iv.pageBlockMap map = getMap();
        ImageReceiver imageReceiver = this.H;
        if (map != null && (map.geo instanceof TLRPC.TL_geoPoint)) {
            int measuredWidth = getMeasuredWidth();
            int i = this.O;
            if (measuredWidth > 0 && i > 0) {
                float f = cm.p;
                int i2 = (int) (measuredWidth / f);
                int i3 = (int) (i / f);
                String str = map.geo.lat + "_" + map.geo._long + "_" + i2 + "x" + i3;
                if (!str.equals(this.M)) {
                    this.M = str;
                    int i4 = ep7.s1(this.n).k3;
                    this.L = i4;
                    if (i4 == 2) {
                        imageReceiver.c0(qy5.p(vid.b(map.geo, i2, i3, 15, Math.min(2, (int) Math.ceil(cm.p)))), null, null, null, null, 0);
                        return;
                    }
                    TLRPC.GeoPoint geoPoint = map.geo;
                    imageReceiver.d0(cm.f0(this.n, geoPoint.lat, geoPoint._long, i2, i3, true, 15, -1), null, null, null, 0L);
                    return;
                }
                return;
            }
            return;
        }
        imageReceiver.f0(null);
        this.M = null;
    }

    @Override
    public final void j(ArrayList arrayList) {
        this.P.e(arrayList);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H.H();
        this.M = null;
        h();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        k4c textSelectionHelper;
        if (getMap() != null) {
            ImageReceiver imageReceiver = this.H;
            canvas2 = canvas;
            canvas2.drawRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w(), this.s);
            int q = (int) imageReceiver.q();
            int r = (int) imageReceiver.r();
            Drawable drawable = this.I;
            if (drawable != null) {
                int z = fr1.z(2, q, drawable);
                int y = fr1.y(2, r, drawable);
                drawable.setBounds(z, y, drawable.getIntrinsicWidth() + z, drawable.getIntrinsicHeight() + y);
                drawable.draw(canvas2);
            }
            TL_iv.pageBlockMap map = getMap();
            if (map != null && (map.geo instanceof TLRPC.TL_geoPoint)) {
                imageReceiver.g(canvas2);
                if (this.L == 2 && imageReceiver.D()) {
                    Drawable drawable2 = this.N;
                    if (drawable2 == null) {
                        drawable2 = getContext().getResources().getDrawable(2131231655).mutate();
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
        zy9 zy9Var = this.K;
        if (zy9Var != null && (textSelectionHelper = ((gy9) zy9Var).a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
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
        this.H.h0(paddingLeft, getPaddingTop(), max, this.O);
        int paddingTop = getPaddingTop() + this.O;
        this.J.layout(paddingLeft, getPaddingTop(), max + paddingLeft, paddingTop);
        this.P.g(paddingLeft, paddingRight, i5, getPaddingTop() + this.O);
        h();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int max = Math.max(0, (size - paddingLeft) - paddingRight);
        TL_iv.pageBlockMap map = getMap();
        if (map != null && map.w > 0 && map.h > 0) {
            this.O = Math.max(Math.min((int) (((max - cm.M(32.0f)) * map.h) / map.w), cm.M(420.0f)), cm.M(120.0f));
        } else {
            this.O = (cm.M(200.0f) - getPaddingTop()) - getPaddingBottom();
        }
        int h = this.P.h(paddingLeft, paddingRight, size);
        this.J.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), View.MeasureSpec.makeMeasureSpec(this.O, 1073741824));
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + this.O + h);
    }

    @Override
    public final void updateColors() {
        int i = j6c.af;
        f6c f6cVar = this.r;
        this.s.setColor(j6c.u0(i, f6cVar));
        this.w.setColor(j6c.u0(j6c.re, f6cVar));
        this.x.setColor(j6c.u0(j6c.fg, f6cVar));
        int i2 = j6c.A6;
        this.y.setColor(j6c.p1(0.5f, j6c.u0(i2, f6cVar)));
        this.I.setColorFilter(new PorterDuffColorFilter(j6c.p1(0.5f, j6c.u0(i2, f6cVar)), PorterDuff.Mode.SRC_IN));
        dv9 dv9Var = this.P;
        if (dv9Var != null) {
            dv9Var.a();
        }
    }
}
