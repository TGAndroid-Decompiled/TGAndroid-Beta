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
public final class p51 extends FrameLayout {
    public final tta a;
    public final hxa b;
    public final tta c;
    public final nvb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public p51(Context context, nvb nvbVar) {
        super(context);
        int i;
        int i2;
        this.d = nvbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232208);
        imageView.setPadding(ul.M(9.0f), ul.M(9.0f), ul.M(9.0f), ul.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ul.M(36.0f);
        int i3 = svb.Di;
        ShapeDrawable K = svb.K(M, svb.x0(null, i3, false));
        mwb M2 = qwb.M(i3);
        imageView.setBackground(K);
        qwb.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 26));
        addView(imageView, n0f.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        tta ttaVar = new tta(context);
        this.a = ttaVar;
        ttaVar.setTextSize(15);
        qwb.W(ttaVar, svb.G6, null);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ttaVar.setGravity(i);
        addView(ttaVar, n0f.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        tta ttaVar2 = new tta(context);
        this.c = ttaVar2;
        ttaVar2.setTextSize(14);
        int i4 = svb.z6;
        qwb.W(ttaVar2, i4, null);
        if (fg6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        ttaVar2.setGravity(i2);
        addView(ttaVar2, n0f.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        hxa hxaVar = new hxa(context);
        this.b = hxaVar;
        hxaVar.setTextSize(1, 13.0f);
        hxaVar.setMaxLines(1);
        hxaVar.setEllipsize(TextUtils.TruncateAt.END);
        qwb.X(hxaVar, i4, nvbVar);
        hxaVar.setGravity(fg6.a0 ? 5 : 3);
        hxaVar.r = false;
        hxaVar.setUseAlphaForEmoji(false);
        yt7.i(hxaVar);
        addView(hxaVar, n0f.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = svb.V0("paintDivider", this.d);
            if (V0 == null) {
                V0 = svb.j0;
            }
            Paint paint = V0;
            float f2 = 64.0f;
            if (fg6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = ul.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!fg6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - ul.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = fg6.a0;
        tta ttaVar = this.c;
        tta ttaVar2 = this.a;
        if (z2) {
            ttaVar2.setPadding(ttaVar.getTextWidth(), 0, 0, 0);
        } else {
            ttaVar2.setPadding(0, 0, ttaVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
