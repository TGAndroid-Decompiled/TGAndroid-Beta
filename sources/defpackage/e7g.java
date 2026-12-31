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
public final class e7g extends FrameLayout {
    public static final int f = 0;
    public final wue a;
    public final pf9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public e7g(Context context, wue wueVar) {
        super(context);
        pf9 pf9Var = new pf9(this);
        this.b = pf9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = wueVar;
        int u0 = ave.u0(ave.Rl, wueVar);
        pf9Var.B = u0;
        pf9Var.A = u0;
        pf9Var.z = u0;
        pf9Var.x = ave.q1(0.1f, u0);
        pf9Var.j = false;
        pf9Var.i = false;
        pf9Var.k();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        pf9 pf9Var = this.b;
        float[] fArr = pf9Var.e;
        float M = pm.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = pf9Var.e;
        float M2 = pm.M(10.0f);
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
        rectF2.set(0.0f, 0.0f, pm.M(3.0f), getHeight());
        pf9Var.f(canvas, rectF2, 1.0f);
        canvas.restore();
    }

    public void setWebPage(tcd tcdVar) {
        boolean z;
        float f2;
        removeAllViews();
        if (tcdVar.photo != null) {
            z = true;
        } else {
            z = false;
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        String str = tcdVar.site_name;
        wue wueVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(pm.o());
            textView.setText(tcdVar.site_name);
            textView.setTextSize(1, 14.0f);
            bwe.X(textView, ave.Rl, wueVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (tcdVar.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(pm.o());
            textView2.setText(tcdVar.title);
            textView2.setTextSize(1, 14.0f);
            bwe.X(textView2, ave.d5, wueVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (tcdVar.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(tcdVar.description);
            textView3.setTextSize(1, 13.0f);
            bwe.X(textView3, ave.d5, wueVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, g2i.o(-1, -2));
        }
        if (z) {
            f2 = 56.0f;
        } else {
            f2 = 0.0f;
        }
        addView(linearLayout, g2i.d(-1, -2.0f, 51, 0.0f, 0.0f, f2, 0.0f));
        if (z) {
            wf0 wf0Var = new wf0(getContext());
            wf0Var.setRoundRadius(pm.M(6.0f));
            int M = pm.M(6.0f);
            int i = ave.d5;
            ShapeDrawable Z = ave.Z(M, ave.q1(0.08f, ave.u0(i, wueVar)));
            xve K = bwe.K(0.08f, i);
            wf0Var.setBackground(Z);
            bwe.j(wf0Var, Z, K, null, wueVar);
            addView(wf0Var, g2i.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize y = le4.y(tcdVar.photo.sizes, 40, false, null, false);
            wf0Var.h(1, 0L, tq5.f(le4.y(tcdVar.photo.sizes, pm.M(36.0f), false, y, true), tcdVar.photo), tq5.f(y, tcdVar.photo), tcdVar, "48_48", "48_48_b", null);
        }
        setPadding(pm.M(10.0f), pm.M(2.0f), pm.M(7.0f), pm.M(6.0f));
    }
}
