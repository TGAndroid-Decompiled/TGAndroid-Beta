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
public final class f89 extends HorizontalScrollView {
    public pe8 a;
    public n89 b;
    public final qyb c;
    public final Paint d;
    public int e;
    public float f;
    public final t89 h;

    public f89(t89 t89Var, Activity activity) {
        super(activity);
        this.h = t89Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        qyb qybVar = new qyb((byte) 11, activity, this);
        this.c = qybVar;
        qybVar.setOrientation(0);
        qybVar.setGravity(16);
        qybVar.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        addView(qybVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            qyb qybVar = this.c;
            if (i < qybVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = qybVar.getChildAt(i);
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
                qybVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        pe8 pe8Var = this.a;
        if (pe8Var != null) {
            canvas2 = canvas;
            ((v89) pe8Var.b).l0(canvas2, (f89) pe8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        n89 n89Var = this.b;
        if (n89Var != null) {
            float width = getWidth() + getScrollX();
            v89 v89Var = n89Var.a;
            RectF rectF = v89Var.q0;
            float f = v89Var.b0;
            rectF.set(getScrollX() + f, 0.0f + v89Var.c0, width - f, getHeight() - v89Var.d0);
            v89Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<d89> arrayList) {
        TLRPC.Document document;
        qyb qybVar = this.c;
        qybVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            d89 d89Var = arrayList.get(i);
            Context context = getContext();
            byte b = d89Var.a;
            if (b == 2) {
                document = (TLRPC.Document) d89Var.c.get(0);
            } else {
                document = null;
            }
            e89 e89Var = new e89(this.h, context, b, document);
            e89Var.setOnClickListener(new w0(this, i, (byte) 22));
            e89Var.setContentDescription(d89Var.b);
            qybVar.addView(e89Var, new LinearLayout.LayoutParams(bm.M(34.0f), bm.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
