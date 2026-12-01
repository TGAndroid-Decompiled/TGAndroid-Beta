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
public final class q39 extends HorizontalScrollView {
    public sc8 a;
    public y39 b;
    public final ntb c;
    public final Paint d;
    public int e;
    public float f;
    public final e49 h;

    public q39(e49 e49Var, Activity activity) {
        super(activity);
        this.h = e49Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        ntb ntbVar = new ntb((byte) 12, activity, this);
        this.c = ntbVar;
        ntbVar.setOrientation(0);
        ntbVar.setGravity(16);
        ntbVar.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        addView(ntbVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            ntb ntbVar = this.c;
            if (i < ntbVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = ntbVar.getChildAt(i);
                int left = childAt.getLeft() - gl.M(30.0f);
                int M = gl.M(30.0f) + childAt.getRight();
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
                ntbVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        sc8 sc8Var = this.a;
        if (sc8Var != null) {
            canvas2 = canvas;
            ((g49) sc8Var.b).j0(canvas2, (q39) sc8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        y39 y39Var = this.b;
        if (y39Var != null) {
            float width = getWidth() + getScrollX();
            g49 g49Var = y39Var.a;
            RectF rectF = g49Var.q0;
            float f = g49Var.b0;
            rectF.set(getScrollX() + f, 0.0f + g49Var.c0, width - f, getHeight() - g49Var.d0);
            g49Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<o39> arrayList) {
        TLRPC.Document document;
        ntb ntbVar = this.c;
        ntbVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            o39 o39Var = arrayList.get(i);
            Context context = getContext();
            byte b = o39Var.a;
            if (b == 2) {
                document = (TLRPC.Document) o39Var.c.get(0);
            } else {
                document = null;
            }
            p39 p39Var = new p39(this.h, context, b, document);
            p39Var.setOnClickListener(new w0(this, i, (byte) 20));
            p39Var.setContentDescription(o39Var.b);
            ntbVar.addView(p39Var, new LinearLayout.LayoutParams(gl.M(34.0f), gl.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
