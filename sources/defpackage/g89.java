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
public final class g89 extends HorizontalScrollView {
    public qe8 a;
    public o89 b;
    public final syb c;
    public final Paint d;
    public int e;
    public float f;
    public final u89 h;

    public g89(u89 u89Var, Activity activity) {
        super(activity);
        this.h = u89Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        syb sybVar = new syb((byte) 11, activity, this);
        this.c = sybVar;
        sybVar.setOrientation(0);
        sybVar.setGravity(16);
        sybVar.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        addView(sybVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            syb sybVar = this.c;
            if (i < sybVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = sybVar.getChildAt(i);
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
                sybVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        qe8 qe8Var = this.a;
        if (qe8Var != null) {
            canvas2 = canvas;
            ((w89) qe8Var.b).l0(canvas2, (g89) qe8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        o89 o89Var = this.b;
        if (o89Var != null) {
            float width = getWidth() + getScrollX();
            w89 w89Var = o89Var.a;
            RectF rectF = w89Var.q0;
            float f = w89Var.b0;
            rectF.set(getScrollX() + f, 0.0f + w89Var.c0, width - f, getHeight() - w89Var.d0);
            w89Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<e89> arrayList) {
        TLRPC.Document document;
        syb sybVar = this.c;
        sybVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            e89 e89Var = arrayList.get(i);
            Context context = getContext();
            byte b = e89Var.a;
            if (b == 2) {
                document = (TLRPC.Document) e89Var.c.get(0);
            } else {
                document = null;
            }
            f89 f89Var = new f89(this.h, context, b, document);
            f89Var.setOnClickListener(new w0(this, i, (byte) 22));
            f89Var.setContentDescription(e89Var.b);
            sybVar.addView(f89Var, new LinearLayout.LayoutParams(bm.M(34.0f), bm.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
