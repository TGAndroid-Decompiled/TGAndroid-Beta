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
    public final kua a;
    public final xxa b;
    public final kua c;
    public final ewb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public u51(Context context, ewb ewbVar) {
        super(context);
        int i;
        int i2;
        this.d = ewbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232210);
        imageView.setPadding(am.M(9.0f), am.M(9.0f), am.M(9.0f), am.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = am.M(36.0f);
        int i3 = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.x0(null, i3, false));
        dxb M2 = hxb.M(i3);
        imageView.setBackground(K);
        hxb.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 27));
        addView(imageView, b1f.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        kua kuaVar = new kua(context);
        this.a = kuaVar;
        kuaVar.setTextSize(15);
        hxb.W(kuaVar, jwb.G6, null);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kuaVar.setGravity(i);
        addView(kuaVar, b1f.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        kua kuaVar2 = new kua(context);
        this.c = kuaVar2;
        kuaVar2.setTextSize(14);
        int i4 = jwb.z6;
        hxb.W(kuaVar2, i4, null);
        if (jh6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        kuaVar2.setGravity(i2);
        addView(kuaVar2, b1f.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        this.b = xxaVar;
        xxaVar.setTextSize(1, 13.0f);
        xxaVar.setMaxLines(1);
        xxaVar.setEllipsize(TextUtils.TruncateAt.END);
        hxb.X(xxaVar, i4, ewbVar);
        xxaVar.setGravity(jh6.a0 ? 5 : 3);
        xxaVar.r = false;
        xxaVar.setUseAlphaForEmoji(false);
        ru7.i(xxaVar);
        addView(xxaVar, b1f.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = jwb.V0("paintDivider", this.d);
            if (V0 == null) {
                V0 = jwb.j0;
            }
            Paint paint = V0;
            float f2 = 64.0f;
            if (jh6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = am.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!jh6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - am.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = jh6.a0;
        kua kuaVar = this.c;
        kua kuaVar2 = this.a;
        if (z2) {
            kuaVar2.setPadding(kuaVar.getTextWidth(), 0, 0, 0);
        } else {
            kuaVar2.setPadding(0, 0, kuaVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
