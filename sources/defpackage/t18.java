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
public final class t18 extends FrameLayout implements tqb {
    public boolean a;
    public int b;
    public final int c;
    public final wqb d;
    public final FrameLayout e;
    public final df0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public t18(int i, wqb wqbVar, Context context) {
        super(context);
        this.c = i;
        this.d = wqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, dve.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        df0 df0Var = new df0(context);
        this.f = df0Var;
        df0Var.setImageResource(2131232038);
        a();
        frameLayout.addView(df0Var, dve.e(36, 36, 17));
        TextView b = k3f.b(context, 15.0f, brb.G6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, dve.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = brb.y6;
        TextView b2 = k3f.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, dve.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231248);
        asb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i3, wqbVar), 1, -1);
        wrb M = asb.M(i3);
        imageView.setBackground(f0);
        asb.j(imageView, f0, null, M, wqbVar);
        addView(imageView, dve.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = brb.p1(0.3f, brb.v0(brb.G6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.s) {
            Paint U0 = brb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = brb.j0;
            }
            Paint paint = U0;
            float f2 = 72.0f;
            if (nd6.a0) {
                f = 0.0f;
            } else {
                f = 72.0f;
            }
            float L = hm.L(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!nd6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(L, measuredHeight, width - hm.L(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        df0 df0Var;
        int p1;
        try {
            if (this.a && (df0Var = this.f) != null && (p1 = brb.p1(0.3f, brb.v0(brb.G6, this.d))) != this.b) {
                this.b = p1;
                df0Var.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
