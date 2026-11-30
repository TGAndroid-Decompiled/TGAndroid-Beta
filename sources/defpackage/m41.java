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
    public final qoa a;
    public final fsa b;
    public final qoa c;
    public final kqb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public m41(Context context, kqb kqbVar) {
        super(context);
        int i;
        int i2;
        this.d = kqbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232208);
        imageView.setPadding(gl.M(9.0f), gl.M(9.0f), gl.M(9.0f), gl.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = gl.M(36.0f);
        int i3 = pqb.Fi;
        ShapeDrawable K = pqb.K(M, pqb.w0(null, i3, false));
        jrb M2 = nrb.M(i3);
        imageView.setBackground(K);
        nrb.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 26));
        addView(imageView, que.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        qoa qoaVar = new qoa(context);
        this.a = qoaVar;
        qoaVar.setTextSize(15);
        nrb.W(qoaVar, pqb.G6, null);
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        qoaVar.setGravity(i);
        addView(qoaVar, que.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        qoa qoaVar2 = new qoa(context);
        this.c = qoaVar2;
        qoaVar2.setTextSize(14);
        int i4 = pqb.z6;
        nrb.W(qoaVar2, i4, null);
        if (sc6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        qoaVar2.setGravity(i2);
        addView(qoaVar2, que.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        fsa fsaVar = new fsa(context);
        this.b = fsaVar;
        fsaVar.setTextSize(1, 13.0f);
        fsaVar.setMaxLines(1);
        fsaVar.setEllipsize(TextUtils.TruncateAt.END);
        nrb.X(fsaVar, i4, kqbVar);
        fsaVar.setGravity(sc6.a0 ? 5 : 3);
        fsaVar.r = false;
        fsaVar.setUseAlphaForEmoji(false);
        ep7.i(fsaVar);
        addView(fsaVar, que.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = pqb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = pqb.j0;
            }
            Paint paint = U0;
            float f2 = 64.0f;
            if (sc6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = gl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!sc6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - gl.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = sc6.a0;
        qoa qoaVar = this.c;
        qoa qoaVar2 = this.a;
        if (z2) {
            qoaVar2.setPadding(qoaVar.getTextWidth(), 0, 0, 0);
        } else {
            qoaVar2.setPadding(0, 0, qoaVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
