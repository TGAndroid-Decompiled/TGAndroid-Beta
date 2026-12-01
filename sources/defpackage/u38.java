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
public final class u38 extends FrameLayout implements xsb {
    public boolean a;
    public int b;
    public final int c;
    public final atb d;
    public final FrameLayout e;
    public final ne0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public u38(int i, atb atbVar, Context context) {
        super(context);
        this.c = i;
        this.d = atbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, vxe.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        ne0 ne0Var = new ne0(context);
        this.f = ne0Var;
        ne0Var.setImageResource(2131232040);
        a();
        frameLayout.addView(ne0Var, vxe.e(36, 36, 17));
        TextView b = v5f.b(context, 15.0f, etb.G6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, vxe.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = etb.y6;
        TextView b2 = v5f.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, vxe.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231250);
        cub.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = etb.i6;
        rf0 f0 = etb.f0(etb.v0(i3, atbVar), 1, -1);
        ytb M = cub.M(i3);
        imageView.setBackground(f0);
        cub.j(imageView, f0, null, M, atbVar);
        addView(imageView, vxe.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = etb.p1(0.3f, etb.v0(etb.G6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.s) {
            Paint U0 = etb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = etb.j0;
            }
            Paint paint = U0;
            float f2 = 72.0f;
            if (ue6.a0) {
                f = 0.0f;
            } else {
                f = 72.0f;
            }
            float M = gl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!ue6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - gl.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        ne0 ne0Var;
        int p1;
        try {
            if (this.a && (ne0Var = this.f) != null && (p1 = etb.p1(0.3f, etb.v0(etb.G6, this.d))) != this.b) {
                this.b = p1;
                ne0Var.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
