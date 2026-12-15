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
public final class i89 extends HorizontalScrollView {
    public se8 a;
    public q89 b;
    public final uyb c;
    public final Paint d;
    public int e;
    public float f;
    public final w89 h;

    public i89(w89 w89Var, Activity activity) {
        super(activity);
        this.h = w89Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        uyb uybVar = new uyb((byte) 11, activity, this);
        this.c = uybVar;
        uybVar.setOrientation(0);
        uybVar.setGravity(16);
        uybVar.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        addView(uybVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            uyb uybVar = this.c;
            if (i < uybVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = uybVar.getChildAt(i);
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
                uybVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        se8 se8Var = this.a;
        if (se8Var != null) {
            canvas2 = canvas;
            ((y89) se8Var.b).l0(canvas2, (i89) se8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        q89 q89Var = this.b;
        if (q89Var != null) {
            float width = getWidth() + getScrollX();
            y89 y89Var = q89Var.a;
            RectF rectF = y89Var.q0;
            float f = y89Var.b0;
            rectF.set(getScrollX() + f, 0.0f + y89Var.c0, width - f, getHeight() - y89Var.d0);
            y89Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<g89> arrayList) {
        TLRPC.Document document;
        uyb uybVar = this.c;
        uybVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            g89 g89Var = arrayList.get(i);
            Context context = getContext();
            byte b = g89Var.a;
            if (b == 2) {
                document = (TLRPC.Document) g89Var.c.get(0);
            } else {
                document = null;
            }
            h89 h89Var = new h89(this.h, context, b, document);
            h89Var.setOnClickListener(new w0(this, i, (byte) 22));
            h89Var.setContentDescription(g89Var.b);
            uybVar.addView(h89Var, new LinearLayout.LayoutParams(bm.M(34.0f), bm.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
