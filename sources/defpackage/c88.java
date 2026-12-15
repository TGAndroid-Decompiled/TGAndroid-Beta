package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class c88 extends FrameLayout implements zxb {
    public boolean a;
    public int b;
    public final int c;
    public final cyb d;
    public final FrameLayout e;
    public final mf0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public c88(int i, cyb cybVar, Context context) {
        super(context);
        this.c = i;
        this.d = cybVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, l3f.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.f = mf0Var;
        mf0Var.setImageResource(2131232042);
        a();
        frameLayout.addView(mf0Var, l3f.e(36, 36, 17));
        TextView b = obf.b(context, 15.0f, gyb.A6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, l3f.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = gyb.s6;
        TextView b2 = obf.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, l3f.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231250);
        izb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.u0(i3, cybVar), 1, -1);
        ezb M = izb.M(i3);
        imageView.setBackground(c0);
        izb.j(imageView, c0, null, M, cybVar);
        addView(imageView, l3f.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = gyb.p1(0.3f, gyb.u0(gyb.A6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.s) {
            Paint T0 = gyb.T0(this.d);
            if (T0 == null) {
                T0 = gyb.h0;
            }
            Paint paint = T0;
            float f2 = 72.0f;
            if (ki6.a0) {
                f = 0.0f;
            } else {
                f = 72.0f;
            }
            float M = bm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!ki6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - bm.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        mf0 mf0Var;
        int p1;
        try {
            if (this.a && (mf0Var = this.f) != null && (p1 = gyb.p1(0.3f, gyb.u0(gyb.A6, this.d))) != this.b) {
                this.b = p1;
                mf0Var.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
