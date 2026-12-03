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
public final class j51 extends FrameLayout {
    public final tra a;
    public final kva b;
    public final tra c;
    public final rtb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public j51(Context context, rtb rtbVar) {
        super(context);
        int i;
        int i2;
        this.d = rtbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232208);
        imageView.setPadding(ol.M(9.0f), ol.M(9.0f), ol.M(9.0f), ol.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ol.M(36.0f);
        int i3 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.w0(null, i3, false));
        qub M2 = uub.M(i3);
        imageView.setBackground(K);
        uub.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 26));
        addView(imageView, sye.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        tra traVar = new tra(context);
        this.a = traVar;
        traVar.setTextSize(15);
        uub.W(traVar, wtb.G6, null);
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        traVar.setGravity(i);
        addView(traVar, sye.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        tra traVar2 = new tra(context);
        this.c = traVar2;
        traVar2.setTextSize(14);
        int i4 = wtb.z6;
        uub.W(traVar2, i4, null);
        if (of6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        traVar2.setGravity(i2);
        addView(traVar2, sye.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        kva kvaVar = new kva(context);
        this.b = kvaVar;
        kvaVar.setTextSize(1, 13.0f);
        kvaVar.setMaxLines(1);
        kvaVar.setEllipsize(TextUtils.TruncateAt.END);
        uub.X(kvaVar, i4, rtbVar);
        kvaVar.setGravity(of6.a0 ? 5 : 3);
        kvaVar.r = false;
        kvaVar.setUseAlphaForEmoji(false);
        ds7.i(kvaVar);
        addView(kvaVar, sye.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = wtb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = wtb.j0;
            }
            Paint paint = U0;
            float f2 = 64.0f;
            if (of6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = ol.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!of6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - ol.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = of6.a0;
        tra traVar = this.c;
        tra traVar2 = this.a;
        if (z2) {
            traVar2.setPadding(traVar.getTextWidth(), 0, 0, 0);
        } else {
            traVar2.setPadding(0, 0, traVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
