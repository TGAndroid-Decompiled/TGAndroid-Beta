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
public final class r79 extends HorizontalScrollView {
    public ed8 a;
    public z79 b;
    public final oje c;
    public final Paint d;
    public int e;
    public float f;
    public final g89 h;

    public r79(g89 g89Var, Activity activity) {
        super(activity);
        this.h = g89Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        oje ojeVar = new oje((byte) 13, activity, this);
        this.c = ojeVar;
        ojeVar.setOrientation(0);
        ojeVar.setGravity(16);
        ojeVar.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        addView(ojeVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            oje ojeVar = this.c;
            if (i < ojeVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = ojeVar.getChildAt(i);
                int left = childAt.getLeft() - nm.M(30.0f);
                int M = nm.M(30.0f) + childAt.getRight();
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
                ojeVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        ed8 ed8Var = this.a;
        if (ed8Var != null) {
            canvas2 = canvas;
            ((i89) ed8Var.c).s0(canvas2, (r79) ed8Var.b, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        z79 z79Var = this.b;
        if (z79Var != null) {
            float width = getWidth() + getScrollX();
            i89 i89Var = z79Var.a;
            RectF rectF = i89Var.t0;
            float f = i89Var.e0;
            rectF.set(getScrollX() + f, 0.0f + i89Var.f0, width - f, getHeight() - i89Var.g0);
            i89Var.s0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<p79> arrayList) {
        TLRPC.Document document;
        oje ojeVar = this.c;
        ojeVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            p79 p79Var = arrayList.get(i);
            Context context = getContext();
            byte b = p79Var.a;
            if (b == 2) {
                document = (TLRPC.Document) p79Var.c.get(0);
            } else {
                document = null;
            }
            q79 q79Var = new q79(this.h, context, b, document);
            q79Var.setOnClickListener(new v0(this, i, (byte) 22));
            q79Var.setContentDescription(p79Var.b);
            ojeVar.addView(q79Var, new LinearLayout.LayoutParams(nm.M(34.0f), nm.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
