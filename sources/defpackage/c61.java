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
public final class c61 extends FrameLayout {
    public final hua a;
    public final vxa b;
    public final hua c;
    public final wie d;
    public boolean e;
    public wrb f;

    public c61(Context context, wie wieVar) {
        super(context);
        int i;
        int i2;
        this.d = wieVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232215);
        imageView.setPadding(nm.M(9.0f), nm.M(9.0f), nm.M(9.0f), nm.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = nm.M(36.0f);
        int i3 = aje.xi;
        ShapeDrawable I = aje.I(M, aje.v0(null, i3, false));
        yje M2 = cke.M(i3);
        imageView.setBackground(I);
        cke.j(imageView, I, M2, null, null);
        imageView.setOnClickListener(new j1(this, (byte) 28));
        addView(imageView, nqh.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        hua huaVar = new hua(context);
        this.a = huaVar;
        huaVar.setTextSize(15);
        cke.W(huaVar, aje.A6, null);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        huaVar.setGravity(i);
        addView(huaVar, nqh.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        hua huaVar2 = new hua(context);
        this.c = huaVar2;
        huaVar2.setTextSize(14);
        int i4 = aje.t6;
        cke.W(huaVar2, i4, null);
        if (ki6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        huaVar2.setGravity(i2);
        addView(huaVar2, nqh.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        vxa vxaVar = new vxa(context);
        this.b = vxaVar;
        vxaVar.setTextSize(1, 13.0f);
        vxaVar.setMaxLines(1);
        vxaVar.setEllipsize(TextUtils.TruncateAt.END);
        cke.X(vxaVar, i4, wieVar);
        vxaVar.setGravity(ki6.a0 ? 5 : 3);
        vxaVar.r = false;
        vxaVar.setUseAlphaForEmoji(false);
        yv7.i(vxaVar);
        addView(vxaVar, nqh.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = aje.V0(this.d);
            if (V0 == null) {
                V0 = aje.h0;
            }
            Paint paint = V0;
            float f2 = 64.0f;
            if (ki6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = nm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!ki6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - nm.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = ki6.a0;
        hua huaVar = this.c;
        hua huaVar2 = this.a;
        if (z2) {
            huaVar2.setPadding(huaVar.getTextWidth(), 0, 0, 0);
        } else {
            huaVar2.setPadding(0, 0, huaVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
