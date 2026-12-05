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
public final class up9 extends ql9 implements evb, ltb, am9 {
    public static final int N = 0;
    public final ImageReceiver E;
    public final Drawable F;
    public final View G;
    public sp9 H;
    public int I;
    public String J;
    public Drawable K;
    public int L;
    public final zl9 M;
    public final int n;
    public final hvb r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final TextPaint y;

    public up9(int i, hvb hvbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.y = textPaint;
        this.n = i;
        this.r = hvbVar;
        setWillNotDraw(false);
        textPaint.setTextSize(pl.M(15.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        this.E = new ImageReceiver(this);
        this.F = getContext().getResources().getDrawable(2131232221).mutate();
        f(pl.M(16.0f), pl.M(6.0f), pl.M(16.0f), pl.M(4.0f));
        View view = new View(context);
        this.G = view;
        view.setOnClickListener(new au8(this, (byte) 11));
        addView(view, j0f.e(-1, -2, 51));
        zl9 zl9Var = new zl9(context, hvbVar, new vp8(this, (byte) 10));
        this.M = zl9Var;
        addView(zl9Var.a, j0f.e(-2, -2, 51));
        updateColors();
    }

    private TL_iv.pageBlockMap getMap() {
        kl0 kl0Var = this.a;
        if (kl0Var != null) {
            TL_iv.PageBlock pageBlock = kl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockMap) {
                return (TL_iv.pageBlockMap) pageBlock;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.M.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.gf));
        hashSet.add(Integer.valueOf(lvb.xe));
        hashSet.add(Integer.valueOf(lvb.lg));
        hashSet.add(Integer.valueOf(lvb.G6));
    }

    @Override
    public final void b() {
        this.M.i();
    }

    @Override
    public final int d() {
        return 0;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.M.c(canvas);
    }

    public final void g(kl0 kl0Var, sp9 sp9Var) {
        this.a = kl0Var;
        this.H = sp9Var;
        c(kl0Var);
        this.J = null;
        this.M.b();
        h();
        requestLayout();
        invalidate();
    }

    @Override
    public tm9 getCaptionEditText() {
        return this.M.a;
    }

    @Override
    public kl0 getRow() {
        return this.a;
    }

    public final void h() {
        TL_iv.pageBlockMap map = getMap();
        ImageReceiver imageReceiver = this.E;
        if (map != null && (map.geo instanceof TLRPC.TL_geoPoint)) {
            int measuredWidth = getMeasuredWidth();
            int i = this.L;
            if (measuredWidth > 0 && i > 0) {
                float f = pl.p;
                int i2 = (int) (measuredWidth / f);
                int i3 = (int) (i / f);
                String str = map.geo.lat + "_" + map.geo._long + "_" + i2 + "x" + i3;
                if (!str.equals(this.J)) {
                    this.J = str;
                    int i4 = kh7.s1(this.n).h3;
                    this.I = i4;
                    if (i4 == 2) {
                        imageReceiver.d0(lr5.p(q5d.b(map.geo, i2, i3, 15, Math.min(2, (int) Math.ceil(pl.p)))), null, null, null, null, 0);
                        return;
                    }
                    TLRPC.GeoPoint geoPoint = map.geo;
                    imageReceiver.e0(pl.f0(this.n, geoPoint.lat, geoPoint._long, i2, i3, true, 15, -1), null, null, null, 0L);
                    return;
                }
                return;
            }
            return;
        }
        imageReceiver.g0(null);
        this.J = null;
    }

    @Override
    public final void k(ArrayList arrayList) {
        this.M.e(arrayList);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E.I();
        this.J = null;
        h();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        mtb textSelectionHelper;
        if (getMap() != null) {
            ImageReceiver imageReceiver = this.E;
            canvas2 = canvas;
            canvas2.drawRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x(), this.s);
            int r = (int) imageReceiver.r();
            int s = (int) imageReceiver.s();
            Drawable drawable = this.F;
            if (drawable != null) {
                int A = cq1.A(2, r, drawable);
                int z = cq1.z(2, s, drawable);
                drawable.setBounds(A, z, drawable.getIntrinsicWidth() + A, drawable.getIntrinsicHeight() + z);
                drawable.draw(canvas2);
            }
            TL_iv.pageBlockMap map = getMap();
            if (map != null && (map.geo instanceof TLRPC.TL_geoPoint)) {
                imageReceiver.h(canvas2, null);
                if (this.I == 2 && imageReceiver.E()) {
                    Drawable drawable2 = this.K;
                    if (drawable2 == null) {
                        drawable2 = getContext().getResources().getDrawable(2131231653).mutate();
                        this.K = drawable2;
                    }
                    int intrinsicWidth = (int) (drawable2.getIntrinsicWidth() * 0.8f);
                    int intrinsicHeight = (int) (this.K.getIntrinsicHeight() * 0.8f);
                    int r2 = (int) (imageReceiver.r() - (intrinsicWidth / 2.0f));
                    int s2 = (int) (imageReceiver.s() - intrinsicHeight);
                    this.K.setAlpha((int) (imageReceiver.i1 * 255.0f));
                    this.K.setBounds(r2, s2, intrinsicWidth + r2, intrinsicHeight + s2);
                    this.K.draw(canvas2);
                }
            }
        } else {
            canvas2 = canvas;
        }
        sp9 sp9Var = this.H;
        if (sp9Var != null && (textSelectionHelper = ((zo9) sp9Var).a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S > textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                canvas2.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getPaddingTop() + this.L, this.x);
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i5 = i3 - i;
        int max = Math.max(0, (i5 - paddingLeft) - paddingRight);
        this.E.i0(paddingLeft, getPaddingTop(), max, this.L);
        int paddingTop = getPaddingTop() + this.L;
        this.G.layout(paddingLeft, getPaddingTop(), max + paddingLeft, paddingTop);
        this.M.g(paddingLeft, paddingRight, i5, getPaddingTop() + this.L);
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
            this.L = Math.max(Math.min((int) (((max - pl.M(32.0f)) * map.h) / map.w), pl.M(420.0f)), pl.M(120.0f));
        } else {
            this.L = (pl.M(200.0f) - getPaddingTop()) - getPaddingBottom();
        }
        int h = this.M.h(paddingLeft, paddingRight, size);
        this.G.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), View.MeasureSpec.makeMeasureSpec(this.L, 1073741824));
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + this.L + h);
    }

    @Override
    public final void updateColors() {
        int i = lvb.gf;
        hvb hvbVar = this.r;
        this.s.setColor(lvb.v0(i, hvbVar));
        this.w.setColor(lvb.v0(lvb.xe, hvbVar));
        this.x.setColor(lvb.v0(lvb.lg, hvbVar));
        int i2 = lvb.G6;
        this.y.setColor(lvb.p1(0.5f, lvb.v0(i2, hvbVar)));
        this.F.setColorFilter(new PorterDuffColorFilter(lvb.p1(0.5f, lvb.v0(i2, hvbVar)), PorterDuff.Mode.SRC_IN));
        zl9 zl9Var = this.M;
        if (zl9Var != null) {
            zl9Var.a();
        }
    }
}
