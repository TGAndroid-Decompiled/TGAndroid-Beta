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
public final class j71 extends FrameLayout {
    public final q4b a;
    public final f8b b;
    public final q4b c;
    public final z6c d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public j71(Context context, z6c z6cVar) {
        super(context);
        int i;
        int i2;
        this.d = z6cVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232215);
        imageView.setPadding(cn.M(9.0f), cn.M(9.0f), cn.M(9.0f), cn.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cn.M(36.0f);
        int i3 = d7c.xi;
        ShapeDrawable I = d7c.I(M, d7c.v0(null, i3, false));
        b8c M2 = f8c.M(i3);
        imageView.setBackground(I);
        f8c.j(imageView, I, M2, null, null);
        imageView.setOnClickListener(new j1(this, (byte) 28));
        addView(imageView, eff.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        this.a = q4bVar;
        q4bVar.setTextSize(15);
        f8c.W(q4bVar, d7c.A6, null);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        q4bVar.setGravity(i);
        addView(q4bVar, eff.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        q4b q4bVar2 = new q4b(context);
        this.c = q4bVar2;
        q4bVar2.setTextSize(14);
        int i4 = d7c.t6;
        f8c.W(q4bVar2, i4, null);
        if (uo6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        q4bVar2.setGravity(i2);
        addView(q4bVar2, eff.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        f8b f8bVar = new f8b(context);
        this.b = f8bVar;
        f8bVar.setTextSize(1, 13.0f);
        f8bVar.setMaxLines(1);
        f8bVar.setEllipsize(TextUtils.TruncateAt.END);
        f8c.X(f8bVar, i4, z6cVar);
        f8bVar.setGravity(uo6.a0 ? 5 : 3);
        f8bVar.r = false;
        f8bVar.setUseAlphaForEmoji(false);
        v28.i(f8bVar);
        addView(f8bVar, eff.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = d7c.V0(this.d);
            if (V0 == null) {
                V0 = d7c.h0;
            }
            Paint paint = V0;
            float f2 = 64.0f;
            if (uo6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = cn.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!uo6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - cn.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = uo6.a0;
        q4b q4bVar = this.c;
        q4b q4bVar2 = this.a;
        if (z2) {
            q4bVar2.setPadding(q4bVar.getTextWidth(), 0, 0, 0);
        } else {
            q4bVar2.setPadding(0, 0, q4bVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
