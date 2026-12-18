package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class mjd extends FrameLayout {
    public static final int f = 0;
    public final f6c a;
    public final ar9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public mjd(Context context, f6c f6cVar) {
        super(context);
        ar9 ar9Var = new ar9(this);
        this.b = ar9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = f6cVar;
        int u0 = j6c.u0(j6c.Rl, f6cVar);
        ar9Var.B = u0;
        ar9Var.A = u0;
        ar9Var.z = u0;
        ar9Var.x = j6c.p1(0.1f, u0);
        ar9Var.j = false;
        ar9Var.i = false;
        ar9Var.k();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        ar9 ar9Var = this.b;
        float[] fArr = ar9Var.e;
        float M = cm.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = ar9Var.e;
        float M2 = cm.M(10.0f);
        fArr2[5] = M2;
        fArr2[4] = M2;
        fArr2[3] = M2;
        fArr2[2] = M2;
        this.e.rewind();
        this.e.addRoundRect(rectF, fArr2, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.e);
        this.b.e(canvas, rectF, 1.0f, false, false);
        RectF rectF2 = this.d;
        rectF2.set(0.0f, 0.0f, cm.M(3.0f), getHeight());
        ar9Var.f(canvas, rectF2, 1.0f);
        canvas.restore();
    }

    public void setWebPage(TLRPC.WebPage webPage) {
        boolean z;
        float f2;
        removeAllViews();
        if (webPage.photo != null) {
            z = true;
        } else {
            z = false;
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        String str = webPage.site_name;
        f6c f6cVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(cm.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            m7c.X(textView, j6c.Rl, f6cVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(cm.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            m7c.X(textView2, j6c.d5, f6cVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            m7c.X(textView3, j6c.d5, f6cVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, zdf.o(-1, -2));
        }
        if (z) {
            f2 = 56.0f;
        } else {
            f2 = 0.0f;
        }
        addView(linearLayout, zdf.d(-1, -2.0f, 51, 0.0f, 0.0f, f2, 0.0f));
        if (z) {
            xf0 xf0Var = new xf0(getContext());
            xf0Var.setRoundRadius(cm.M(6.0f));
            int M = cm.M(6.0f);
            int i = j6c.d5;
            ShapeDrawable Y = j6c.Y(M, j6c.p1(0.08f, j6c.u0(i, f6cVar)));
            i7c K = m7c.K(0.08f, i);
            xf0Var.setBackground(Y);
            m7c.j(xf0Var, Y, K, null, f6cVar);
            addView(xf0Var, zdf.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize x = kj4.x(webPage.photo.sizes, 40, false, null, false);
            xf0Var.h(1, 0L, qy5.f(kj4.x(webPage.photo.sizes, cm.M(36.0f), false, x, true), webPage.photo), qy5.f(x, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(cm.M(10.0f), cm.M(2.0f), cm.M(7.0f), cm.M(6.0f));
    }
}
