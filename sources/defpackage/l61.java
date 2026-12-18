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
public final class l61 extends FrameLayout {
    public final t3b a;
    public final h7b b;
    public final t3b c;
    public final f6c d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public l61(Context context, f6c f6cVar) {
        super(context);
        int i;
        int i2;
        this.d = f6cVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232214);
        imageView.setPadding(cm.M(9.0f), cm.M(9.0f), cm.M(9.0f), cm.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cm.M(36.0f);
        int i3 = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.v0(null, i3, false));
        i7c M2 = m7c.M(i3);
        imageView.setBackground(H);
        m7c.j(imageView, H, M2, null, null);
        imageView.setOnClickListener(new j1(this, (byte) 27));
        addView(imageView, zdf.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        t3b t3bVar = new t3b(context);
        this.a = t3bVar;
        t3bVar.setTextSize(15);
        m7c.W(t3bVar, j6c.A6, null);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        t3bVar.setGravity(i);
        addView(t3bVar, zdf.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        t3b t3bVar2 = new t3b(context);
        this.c = t3bVar2;
        t3bVar2.setTextSize(14);
        int i4 = j6c.t6;
        m7c.W(t3bVar2, i4, null);
        if (on6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        t3bVar2.setGravity(i2);
        addView(t3bVar2, zdf.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        h7b h7bVar = new h7b(context);
        this.b = h7bVar;
        h7bVar.setTextSize(1, 13.0f);
        h7bVar.setMaxLines(1);
        h7bVar.setEllipsize(TextUtils.TruncateAt.END);
        m7c.X(h7bVar, i4, f6cVar);
        h7bVar.setGravity(on6.a0 ? 5 : 3);
        h7bVar.r = false;
        h7bVar.setUseAlphaForEmoji(false);
        v18.i(h7bVar);
        addView(h7bVar, zdf.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint T0 = j6c.T0(this.d);
            if (T0 == null) {
                T0 = j6c.h0;
            }
            Paint paint = T0;
            float f2 = 64.0f;
            if (on6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = cm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!on6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - cm.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = on6.a0;
        t3b t3bVar = this.c;
        t3b t3bVar2 = this.a;
        if (z2) {
            t3bVar2.setPadding(t3bVar.getTextWidth(), 0, 0, 0);
        } else {
            t3bVar2.setPadding(0, 0, t3bVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
