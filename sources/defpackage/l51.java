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
public final class l51 extends FrameLayout {
    public final yoa a;
    public final osa b;
    public final yoa c;
    public final wqb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public l51(Context context, wqb wqbVar) {
        super(context);
        int i;
        int i2;
        this.d = wqbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232206);
        imageView.setPadding(hm.L(9.0f), hm.L(9.0f), hm.L(9.0f), hm.L(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int L = hm.L(36.0f);
        int i3 = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.w0(null, i3, false));
        wrb M = asb.M(i3);
        imageView.setBackground(K);
        asb.j(imageView, K, M, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 27));
        addView(imageView, dve.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        this.a = yoaVar;
        yoaVar.setTextSize(15);
        asb.W(yoaVar, brb.G6, null);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        yoaVar.setGravity(i);
        addView(yoaVar, dve.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        yoa yoaVar2 = new yoa(context);
        this.c = yoaVar2;
        yoaVar2.setTextSize(14);
        int i4 = brb.z6;
        asb.W(yoaVar2, i4, null);
        if (nd6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        yoaVar2.setGravity(i2);
        addView(yoaVar2, dve.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        osa osaVar = new osa(context);
        this.b = osaVar;
        osaVar.setTextSize(1, 13.0f);
        osaVar.setMaxLines(1);
        osaVar.setEllipsize(TextUtils.TruncateAt.END);
        asb.X(osaVar, i4, wqbVar);
        osaVar.setGravity(nd6.a0 ? 5 : 3);
        osaVar.r = false;
        osaVar.setUseAlphaForEmoji(false);
        op7.i(osaVar);
        addView(osaVar, dve.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = brb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = brb.j0;
            }
            Paint paint = U0;
            float f2 = 64.0f;
            if (nd6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float L = hm.L(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!nd6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(L, measuredHeight, width - hm.L(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = nd6.a0;
        yoa yoaVar = this.c;
        yoa yoaVar2 = this.a;
        if (z2) {
            yoaVar2.setPadding(yoaVar.getTextWidth(), 0, 0, 0);
        } else {
            yoaVar2.setPadding(0, 0, yoaVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
