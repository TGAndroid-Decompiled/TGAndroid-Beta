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
public final class l71 extends FrameLayout {
    public final p5b a;
    public final e9b b;
    public final p5b c;
    public final h8c d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public l71(Context context, h8c h8cVar) {
        super(context);
        int i;
        int i2;
        this.d = h8cVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232215);
        imageView.setPadding(cn.M(9.0f), cn.M(9.0f), cn.M(9.0f), cn.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cn.M(36.0f);
        int i3 = l8c.xi;
        ShapeDrawable I = l8c.I(M, l8c.v0(null, i3, false));
        j9c M2 = n9c.M(i3);
        imageView.setBackground(I);
        n9c.j(imageView, I, M2, null, null);
        imageView.setOnClickListener(new j1(this, (byte) 28));
        addView(imageView, mgf.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        p5b p5bVar = new p5b(context);
        this.a = p5bVar;
        p5bVar.setTextSize(15);
        n9c.W(p5bVar, l8c.A6, null);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        p5bVar.setGravity(i);
        addView(p5bVar, mgf.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        p5b p5bVar2 = new p5b(context);
        this.c = p5bVar2;
        p5bVar2.setTextSize(14);
        int i4 = l8c.t6;
        n9c.W(p5bVar2, i4, null);
        if (xo6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        p5bVar2.setGravity(i2);
        addView(p5bVar2, mgf.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        e9b e9bVar = new e9b(context);
        this.b = e9bVar;
        e9bVar.setTextSize(1, 13.0f);
        e9bVar.setMaxLines(1);
        e9bVar.setEllipsize(TextUtils.TruncateAt.END);
        n9c.X(e9bVar, i4, h8cVar);
        e9bVar.setGravity(xo6.a0 ? 5 : 3);
        e9bVar.r = false;
        e9bVar.setUseAlphaForEmoji(false);
        j38.i(e9bVar);
        addView(e9bVar, mgf.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = l8c.V0(this.d);
            if (V0 == null) {
                V0 = l8c.h0;
            }
            Paint paint = V0;
            float f2 = 64.0f;
            if (xo6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = cn.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!xo6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - cn.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = xo6.a0;
        p5b p5bVar = this.c;
        p5b p5bVar2 = this.a;
        if (z2) {
            p5bVar2.setPadding(p5bVar.getTextWidth(), 0, 0, 0);
        } else {
            p5bVar2.setPadding(0, 0, p5bVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
