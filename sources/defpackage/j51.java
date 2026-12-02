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
    public final ura a;
    public final lva b;
    public final ura c;
    public final stb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public j51(Context context, stb stbVar) {
        super(context);
        int i;
        int i2;
        this.d = stbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232208);
        imageView.setPadding(ol.M(9.0f), ol.M(9.0f), ol.M(9.0f), ol.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ol.M(36.0f);
        int i3 = xtb.Fi;
        ShapeDrawable K = xtb.K(M, xtb.w0(null, i3, false));
        rub M2 = vub.M(i3);
        imageView.setBackground(K);
        vub.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 26));
        addView(imageView, tye.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        ura uraVar = new ura(context);
        this.a = uraVar;
        uraVar.setTextSize(15);
        vub.W(uraVar, xtb.G6, null);
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        uraVar.setGravity(i);
        addView(uraVar, tye.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        ura uraVar2 = new ura(context);
        this.c = uraVar2;
        uraVar2.setTextSize(14);
        int i4 = xtb.z6;
        vub.W(uraVar2, i4, null);
        if (pf6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        uraVar2.setGravity(i2);
        addView(uraVar2, tye.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        lva lvaVar = new lva(context);
        this.b = lvaVar;
        lvaVar.setTextSize(1, 13.0f);
        lvaVar.setMaxLines(1);
        lvaVar.setEllipsize(TextUtils.TruncateAt.END);
        vub.X(lvaVar, i4, stbVar);
        lvaVar.setGravity(pf6.a0 ? 5 : 3);
        lvaVar.r = false;
        lvaVar.setUseAlphaForEmoji(false);
        es7.i(lvaVar);
        addView(lvaVar, tye.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = xtb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = xtb.j0;
            }
            Paint paint = U0;
            float f2 = 64.0f;
            if (pf6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = ol.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!pf6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - ol.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = pf6.a0;
        ura uraVar = this.c;
        ura uraVar2 = this.a;
        if (z2) {
            uraVar2.setPadding(uraVar.getTextWidth(), 0, 0, 0);
        } else {
            uraVar2.setPadding(0, 0, uraVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
