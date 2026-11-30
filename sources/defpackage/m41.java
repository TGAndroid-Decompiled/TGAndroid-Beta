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
public final class m41 extends FrameLayout {
    public final xpa a;
    public final nta b;
    public final xpa c;
    public final trb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public m41(Context context, trb trbVar) {
        super(context);
        int i;
        int i2;
        this.d = trbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232208);
        imageView.setPadding(hl.M(9.0f), hl.M(9.0f), hl.M(9.0f), hl.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = hl.M(36.0f);
        int i3 = xrb.Fi;
        ShapeDrawable K = xrb.K(M, xrb.w0(null, i3, false));
        rsb M2 = vsb.M(i3);
        imageView.setBackground(K);
        vsb.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 26));
        addView(imageView, rwe.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        xpa xpaVar = new xpa(context);
        this.a = xpaVar;
        xpaVar.setTextSize(15);
        vsb.W(xpaVar, xrb.G6, null);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        xpaVar.setGravity(i);
        addView(xpaVar, rwe.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        xpa xpaVar2 = new xpa(context);
        this.c = xpaVar2;
        xpaVar2.setTextSize(14);
        int i4 = xrb.z6;
        vsb.W(xpaVar2, i4, null);
        if (xd6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        xpaVar2.setGravity(i2);
        addView(xpaVar2, rwe.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        nta ntaVar = new nta(context);
        this.b = ntaVar;
        ntaVar.setTextSize(1, 13.0f);
        ntaVar.setMaxLines(1);
        ntaVar.setEllipsize(TextUtils.TruncateAt.END);
        vsb.X(ntaVar, i4, trbVar);
        ntaVar.setGravity(xd6.a0 ? 5 : 3);
        ntaVar.r = false;
        ntaVar.setUseAlphaForEmoji(false);
        lq7.i(ntaVar);
        addView(ntaVar, rwe.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = xrb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = xrb.j0;
            }
            Paint paint = U0;
            float f2 = 64.0f;
            if (xd6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = hl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!xd6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - hl.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = xd6.a0;
        xpa xpaVar = this.c;
        xpa xpaVar2 = this.a;
        if (z2) {
            xpaVar2.setPadding(xpaVar.getTextWidth(), 0, 0, 0);
        } else {
            xpaVar2.setPadding(0, 0, xpaVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
