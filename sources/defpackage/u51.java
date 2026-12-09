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
    public final qua a;
    public final dya b;
    public final qua c;
    public final iwb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public u51(Context context, iwb iwbVar) {
        super(context);
        int i;
        int i2;
        this.d = iwbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232210);
        imageView.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(36.0f);
        int i3 = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.x0(null, i3, false));
        hxb M2 = lxb.M(i3);
        imageView.setBackground(K);
        lxb.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 27));
        addView(imageView, k1f.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        qua quaVar = new qua(context);
        this.a = quaVar;
        quaVar.setTextSize(15);
        lxb.W(quaVar, nwb.G6, null);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        quaVar.setGravity(i);
        addView(quaVar, k1f.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        qua quaVar2 = new qua(context);
        this.c = quaVar2;
        quaVar2.setTextSize(14);
        int i4 = nwb.z6;
        lxb.W(quaVar2, i4, null);
        if (kh6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        quaVar2.setGravity(i2);
        addView(quaVar2, k1f.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        dya dyaVar = new dya(context);
        this.b = dyaVar;
        dyaVar.setTextSize(1, 13.0f);
        dyaVar.setMaxLines(1);
        dyaVar.setEllipsize(TextUtils.TruncateAt.END);
        lxb.X(dyaVar, i4, iwbVar);
        dyaVar.setGravity(kh6.a0 ? 5 : 3);
        dyaVar.r = false;
        dyaVar.setUseAlphaForEmoji(false);
        dv7.i(dyaVar);
        addView(dyaVar, k1f.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = nwb.V0("paintDivider", this.d);
            if (V0 == null) {
                V0 = nwb.j0;
            }
            Paint paint = V0;
            float f2 = 64.0f;
            if (kh6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = bm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!kh6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - bm.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = kh6.a0;
        qua quaVar = this.c;
        qua quaVar2 = this.a;
        if (z2) {
            quaVar2.setPadding(quaVar.getTextWidth(), 0, 0, 0);
        } else {
            quaVar2.setPadding(0, 0, quaVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
