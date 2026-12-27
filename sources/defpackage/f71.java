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
public final class f71 extends FrameLayout {
    public final i5b a;
    public final x8b b;
    public final i5b c;
    public final krd d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public f71(Context context, krd krdVar) {
        super(context);
        int i;
        int i2;
        this.d = krdVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232215);
        imageView.setPadding(an.M(9.0f), an.M(9.0f), an.M(9.0f), an.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = an.M(36.0f);
        int i3 = ord.xi;
        ShapeDrawable I = ord.I(M, ord.v0(null, i3, false));
        msd M2 = qsd.M(i3);
        imageView.setBackground(I);
        qsd.j(imageView, I, M2, null, null);
        imageView.setOnClickListener(new j1(this, (byte) 28));
        addView(imageView, tzg.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        i5b i5bVar = new i5b(context);
        this.a = i5bVar;
        i5bVar.setTextSize(15);
        qsd.W(i5bVar, ord.A6, null);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        i5bVar.setGravity(i);
        addView(i5bVar, tzg.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        i5b i5bVar2 = new i5b(context);
        this.c = i5bVar2;
        i5bVar2.setTextSize(14);
        int i4 = ord.t6;
        qsd.W(i5bVar2, i4, null);
        if (qo6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        i5bVar2.setGravity(i2);
        addView(i5bVar2, tzg.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        x8b x8bVar = new x8b(context);
        this.b = x8bVar;
        x8bVar.setTextSize(1, 13.0f);
        x8bVar.setMaxLines(1);
        x8bVar.setEllipsize(TextUtils.TruncateAt.END);
        qsd.X(x8bVar, i4, krdVar);
        x8bVar.setGravity(qo6.a0 ? 5 : 3);
        x8bVar.r = false;
        x8bVar.setUseAlphaForEmoji(false);
        e38.i(x8bVar);
        addView(x8bVar, tzg.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = ord.V0(this.d);
            if (V0 == null) {
                V0 = ord.h0;
            }
            Paint paint = V0;
            float f2 = 64.0f;
            if (qo6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = an.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!qo6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - an.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = qo6.a0;
        i5b i5bVar = this.c;
        i5b i5bVar2 = this.a;
        if (z2) {
            i5bVar2.setPadding(i5bVar.getTextWidth(), 0, 0, 0);
        } else {
            i5bVar2.setPadding(0, 0, i5bVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
