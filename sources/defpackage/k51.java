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
public final class k51 extends FrameLayout {
    public final gta a;
    public final ywa b;
    public final gta c;
    public final hvb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public k51(Context context, hvb hvbVar) {
        super(context);
        int i;
        int i2;
        this.d = hvbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232208);
        imageView.setPadding(pl.M(9.0f), pl.M(9.0f), pl.M(9.0f), pl.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pl.M(36.0f);
        int i3 = lvb.Fi;
        ShapeDrawable K = lvb.K(M, lvb.w0(null, i3, false));
        fwb M2 = jwb.M(i3);
        imageView.setBackground(K);
        jwb.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 26));
        addView(imageView, j0f.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        gta gtaVar = new gta(context);
        this.a = gtaVar;
        gtaVar.setTextSize(15);
        jwb.W(gtaVar, lvb.G6, null);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        gtaVar.setGravity(i);
        addView(gtaVar, j0f.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        gta gtaVar2 = new gta(context);
        this.c = gtaVar2;
        gtaVar2.setTextSize(14);
        int i4 = lvb.z6;
        jwb.W(gtaVar2, i4, null);
        if (ag6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        gtaVar2.setGravity(i2);
        addView(gtaVar2, j0f.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        ywa ywaVar = new ywa(context);
        this.b = ywaVar;
        ywaVar.setTextSize(1, 13.0f);
        ywaVar.setMaxLines(1);
        ywaVar.setEllipsize(TextUtils.TruncateAt.END);
        jwb.X(ywaVar, i4, hvbVar);
        ywaVar.setGravity(ag6.a0 ? 5 : 3);
        ywaVar.r = false;
        ywaVar.setUseAlphaForEmoji(false);
        rt7.i(ywaVar);
        addView(ywaVar, j0f.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = lvb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = lvb.j0;
            }
            Paint paint = U0;
            float f2 = 64.0f;
            if (ag6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = pl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!ag6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - pl.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = ag6.a0;
        gta gtaVar = this.c;
        gta gtaVar2 = this.a;
        if (z2) {
            gtaVar2.setPadding(gtaVar.getTextWidth(), 0, 0, 0);
        } else {
            gtaVar2.setPadding(0, 0, gtaVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
