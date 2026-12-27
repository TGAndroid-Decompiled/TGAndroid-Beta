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
public final class l0a extends fw9 implements hrd, ppd, pw9 {
    public static final int Q = 0;
    public final ImageReceiver H;
    public final Drawable I;
    public final View J;
    public j0a K;
    public int L;
    public String M;
    public Drawable N;
    public int O;
    public final ow9 P;
    public final int n;
    public final krd r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final TextPaint y;

    public l0a(int i, krd krdVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.y = textPaint;
        this.n = i;
        this.r = krdVar;
        setWillNotDraw(false);
        textPaint.setTextSize(an.M(15.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        this.H = new ImageReceiver(this);
        this.I = getContext().getResources().getDrawable(2131232228).mutate();
        f(an.M(16.0f), an.M(6.0f), an.M(16.0f), an.M(4.0f));
        View view = new View(context);
        this.J = view;
        view.setOnClickListener(new pz8(this, (byte) 16));
        addView(view, tzg.e(-1, -2, 51));
        ow9 ow9Var = new ow9(context, krdVar, new c89(this, (byte) 8));
        this.P = ow9Var;
        addView(ow9Var.a, tzg.e(-2, -2, 51));
        updateColors();
    }

    private TL_iv.pageBlockMap getMap() {
        jn0 jn0Var = this.a;
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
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
        hashSet.add(Integer.valueOf(ord.af));
        hashSet.add(Integer.valueOf(ord.re));
        hashSet.add(Integer.valueOf(ord.fg));
        hashSet.add(Integer.valueOf(ord.A6));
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

    @Override
    public final void g(ArrayList arrayList) {
        this.P.e(arrayList);
    }

    @Override
    public ix9 getCaptionEditText() {
        return this.P.a;
    }

    @Override
    public jn0 getRow() {
        return this.a;
    }

    public final void h(jn0 jn0Var, j0a j0aVar) {
        this.a = jn0Var;
        this.K = j0aVar;
        c(jn0Var);
        this.M = null;
        this.P.b();
        j();
        requestLayout();
        invalidate();
    }

    public final void j() {
        TL_iv.pageBlockMap map = getMap();
        ImageReceiver imageReceiver = this.H;
        if (map != null && (map.geo instanceof TLRPC.TL_geoPoint)) {
            int measuredWidth = getMeasuredWidth();
            int i = this.O;
            if (measuredWidth > 0 && i > 0) {
                float f = an.p;
                int i2 = (int) (measuredWidth / f);
                int i3 = (int) (i / f);
                String str = map.geo.lat + "_" + map.geo._long + "_" + i2 + "x" + i3;
                if (!str.equals(this.M)) {
                    this.M = str;
                    int i4 = kq7.w1(this.n).k3;
                    this.L = i4;
                    if (i4 == 2) {
                        imageReceiver.c0(oz5.p(r4f.b(map.geo, i2, i3, 15, Math.min(2, (int) Math.ceil(an.p)))), null, null, null, null, 0);
                        return;
                    }
                    TLRPC.GeoPoint geoPoint = map.geo;
                    imageReceiver.d0(an.f0(this.n, geoPoint.lat, geoPoint._long, i2, i3, true, 15, -1), null, null, null, 0L);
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
        qpd textSelectionHelper;
        if (getMap() != null) {
            ImageReceiver imageReceiver = this.H;
            canvas2 = canvas;
            canvas2.drawRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w(), this.s);
            int q = (int) imageReceiver.q();
            int r = (int) imageReceiver.r();
            Drawable drawable = this.I;
            if (drawable != null) {
                int z = xr1.z(2, q, drawable);
                int y = xr1.y(2, r, drawable);
                drawable.setBounds(z, y, drawable.getIntrinsicWidth() + z, drawable.getIntrinsicHeight() + y);
                drawable.draw(canvas2);
            }
            TL_iv.pageBlockMap map = getMap();
            if (map != null && (map.geo instanceof TLRPC.TL_geoPoint)) {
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
        j0a j0aVar = this.K;
        if (j0aVar != null && (textSelectionHelper = ((qz9) j0aVar).a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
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
        j();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int max = Math.max(0, (size - paddingLeft) - paddingRight);
        TL_iv.pageBlockMap map = getMap();
        if (map != null && map.w > 0 && map.h > 0) {
            this.O = Math.max(Math.min((int) (((max - an.M(32.0f)) * map.h) / map.w), an.M(420.0f)), an.M(120.0f));
        } else {
            this.O = (an.M(200.0f) - getPaddingTop()) - getPaddingBottom();
        }
        int h = this.P.h(paddingLeft, paddingRight, size);
        this.J.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), View.MeasureSpec.makeMeasureSpec(this.O, 1073741824));
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + this.O + h);
    }

    @Override
    public final void updateColors() {
        int i = ord.af;
        krd krdVar = this.r;
        this.s.setColor(ord.u0(i, krdVar));
        this.w.setColor(ord.u0(ord.re, krdVar));
        this.x.setColor(ord.u0(ord.fg, krdVar));
        int i2 = ord.A6;
        this.y.setColor(ord.q1(0.5f, ord.u0(i2, krdVar)));
        this.I.setColorFilter(new PorterDuffColorFilter(ord.q1(0.5f, ord.u0(i2, krdVar)), PorterDuff.Mode.SRC_IN));
        ow9 ow9Var = this.P;
        if (ow9Var != null) {
            ow9Var.a();
        }
    }
}
