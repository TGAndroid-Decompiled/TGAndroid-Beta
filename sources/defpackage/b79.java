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
public final class b79 extends HorizontalScrollView {
    public ld8 a;
    public j79 b;
    public final xwb c;
    public final Paint d;
    public int e;
    public float f;
    public final o79 h;

    public b79(o79 o79Var, Activity activity) {
        super(activity);
        this.h = o79Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        xwb xwbVar = new xwb((byte) 11, activity, this);
        this.c = xwbVar;
        xwbVar.setOrientation(0);
        xwbVar.setGravity(16);
        xwbVar.setPadding(am.M(3.0f), 0, am.M(3.0f), 0);
        addView(xwbVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            xwb xwbVar = this.c;
            if (i < xwbVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = xwbVar.getChildAt(i);
                int left = childAt.getLeft() - am.M(30.0f);
                int M = am.M(30.0f) + childAt.getRight();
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
                xwbVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        ld8 ld8Var = this.a;
        if (ld8Var != null) {
            canvas2 = canvas;
            ((r79) ld8Var.b).l0(canvas2, (b79) ld8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        j79 j79Var = this.b;
        if (j79Var != null) {
            float width = getWidth() + getScrollX();
            r79 r79Var = j79Var.a;
            RectF rectF = r79Var.q0;
            float f = r79Var.b0;
            rectF.set(getScrollX() + f, 0.0f + r79Var.c0, width - f, getHeight() - r79Var.d0);
            r79Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<z69> arrayList) {
        TLRPC.Document document;
        xwb xwbVar = this.c;
        xwbVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            z69 z69Var = arrayList.get(i);
            Context context = getContext();
            byte b = z69Var.a;
            if (b == 2) {
                document = (TLRPC.Document) z69Var.c.get(0);
            } else {
                document = null;
            }
            a79 a79Var = new a79(this.h, context, b, document);
            a79Var.setOnClickListener(new w0(this, i, (byte) 22));
            a79Var.setContentDescription(z69Var.b);
            xwbVar.addView(a79Var, new LinearLayout.LayoutParams(am.M(34.0f), am.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
