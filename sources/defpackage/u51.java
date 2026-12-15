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
import org.telegram.tgnet.tl.TL_account;
public final class u51 extends FrameLayout {
    public final sva a;
    public final hza b;
    public final sva c;
    public final rxb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public u51(Context context, rxb rxbVar) {
        super(context);
        int i;
        int i2;
        this.d = rxbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232210);
        imageView.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(36.0f);
        int i3 = vxb.xi;
        ShapeDrawable H = vxb.H(M, vxb.v0(null, i3, false));
        tyb M2 = xyb.M(i3);
        imageView.setBackground(H);
        xyb.j(imageView, H, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 27));
        addView(imageView, x2f.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        sva svaVar = new sva(context);
        this.a = svaVar;
        svaVar.setTextSize(15);
        xyb.W(svaVar, vxb.A6, null);
        if (fi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        svaVar.setGravity(i);
        addView(svaVar, x2f.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        sva svaVar2 = new sva(context);
        this.c = svaVar2;
        svaVar2.setTextSize(14);
        int i4 = vxb.t6;
        xyb.W(svaVar2, i4, null);
        if (fi6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        svaVar2.setGravity(i2);
        addView(svaVar2, x2f.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        hza hzaVar = new hza(context);
        this.b = hzaVar;
        hzaVar.setTextSize(1, 13.0f);
        hzaVar.setMaxLines(1);
        hzaVar.setEllipsize(TextUtils.TruncateAt.END);
        xyb.X(hzaVar, i4, rxbVar);
        hzaVar.setGravity(fi6.a0 ? 5 : 3);
        hzaVar.r = false;
        hzaVar.setUseAlphaForEmoji(false);
        ov7.i(hzaVar);
        addView(hzaVar, x2f.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint T0 = vxb.T0(this.d);
            if (T0 == null) {
                T0 = vxb.h0;
            }
            Paint paint = T0;
            float f2 = 64.0f;
            if (fi6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = bm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!fi6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - bm.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = fi6.a0;
        sva svaVar = this.c;
        sva svaVar2 = this.a;
        if (z2) {
            svaVar2.setPadding(svaVar.getTextWidth(), 0, 0, 0);
        } else {
            svaVar2.setPadding(0, 0, svaVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
