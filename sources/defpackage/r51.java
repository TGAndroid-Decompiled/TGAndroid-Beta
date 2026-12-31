package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class r51 extends FrameLayout {
    public final kpa a;
    public final ysa b;
    public final kpa c;
    public final wue d;
    public boolean e;
    public lnb f;

    public r51(Context context, wue wueVar) {
        super(context);
        int i;
        int i2;
        this.d = wueVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232215);
        imageView.setPadding(pm.M(9.0f), pm.M(9.0f), pm.M(9.0f), pm.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pm.M(36.0f);
        int i3 = ave.xi;
        ShapeDrawable I = ave.I(M, ave.v0(null, i3, false));
        xve M2 = bwe.M(i3);
        imageView.setBackground(I);
        bwe.j(imageView, I, M2, null, null);
        imageView.setOnClickListener(new j1(this, (byte) 28));
        addView(imageView, g2i.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        kpaVar.setTextSize(15);
        bwe.W(kpaVar, ave.A6, null);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kpaVar.setGravity(i);
        addView(kpaVar, g2i.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        kpa kpaVar2 = new kpa(context);
        this.c = kpaVar2;
        kpaVar2.setTextSize(14);
        int i4 = ave.t6;
        bwe.W(kpaVar2, i4, null);
        if (rf6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        kpaVar2.setGravity(i2);
        addView(kpaVar2, g2i.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        ysa ysaVar = new ysa(context);
        this.b = ysaVar;
        ysaVar.setTextSize(1, 13.0f);
        ysaVar.setMaxLines(1);
        ysaVar.setEllipsize(TextUtils.TruncateAt.END);
        bwe.X(ysaVar, i4, wueVar);
        ysaVar.setGravity(rf6.a0 ? 5 : 3);
        ysaVar.r = false;
        ysaVar.setUseAlphaForEmoji(false);
        ws7.i(ysaVar);
        addView(ysaVar, g2i.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = ave.V0(this.d);
            if (V0 == null) {
                V0 = ave.h0;
            }
            Paint paint = V0;
            float f2 = 64.0f;
            if (rf6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = pm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!rf6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - pm.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = rf6.a0;
        kpa kpaVar = this.c;
        kpa kpaVar2 = this.a;
        if (z2) {
            kpaVar2.setPadding(kpaVar.getTextWidth(), 0, 0, 0);
        } else {
            kpaVar2.setPadding(0, 0, kpaVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
