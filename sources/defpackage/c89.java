package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class c89 extends HorizontalScrollView {
    public me8 a;
    public k89 b;
    public final jyb c;
    public final Paint d;
    public int e;
    public float f;
    public final q89 h;

    public c89(q89 q89Var, Activity activity) {
        super(activity);
        this.h = q89Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        jyb jybVar = new jyb((byte) 11, activity, this);
        this.c = jybVar;
        jybVar.setOrientation(0);
        jybVar.setGravity(16);
        jybVar.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        addView(jybVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            jyb jybVar = this.c;
            if (i < jybVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = jybVar.getChildAt(i);
                int left = childAt.getLeft() - bm.M(30.0f);
                int M = bm.M(30.0f) + childAt.getRight();
                if (left < getScrollX()) {
                    if (z) {
                        smoothScrollTo(left, 0);
                    } else {
                        scrollTo(left, 0);
                    }
                } else {
                    if (M > getWidth() + getScrollX()) {
                        if (z) {
                            smoothScrollTo(M - getWidth(), 0);
                        } else {
                            scrollTo(M - getWidth(), 0);
                        }
                    }
                }
                jybVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        me8 me8Var = this.a;
        if (me8Var != null) {
            canvas2 = canvas;
            ((s89) me8Var.b).l0(canvas2, (c89) me8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        k89 k89Var = this.b;
        if (k89Var != null) {
            float width = getWidth() + getScrollX();
            s89 s89Var = k89Var.a;
            RectF rectF = s89Var.q0;
            float f = s89Var.b0;
            rectF.set(getScrollX() + f, 0.0f + s89Var.c0, width - f, getHeight() - s89Var.d0);
            s89Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<a89> arrayList) {
        TLRPC.Document document;
        jyb jybVar = this.c;
        jybVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            a89 a89Var = arrayList.get(i);
            Context context = getContext();
            byte b = a89Var.a;
            if (b == 2) {
                document = (TLRPC.Document) a89Var.c.get(0);
            } else {
                document = null;
            }
            b89 b89Var = new b89(this.h, context, b, document);
            b89Var.setOnClickListener(new w0(this, i, (byte) 22));
            b89Var.setContentDescription(a89Var.b);
            jybVar.addView(b89Var, new LinearLayout.LayoutParams(bm.M(34.0f), bm.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
