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
public final class l79 extends HorizontalScrollView {
    public gg8 a;
    public t79 b;
    public final bxb c;
    public final Paint d;
    public int e;
    public float f;
    public final y79 h;

    public l79(y79 y79Var, Activity activity) {
        super(activity);
        this.h = y79Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        bxb bxbVar = new bxb((byte) 12, activity, this);
        this.c = bxbVar;
        bxbVar.setOrientation(0);
        bxbVar.setGravity(16);
        bxbVar.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        addView(bxbVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            bxb bxbVar = this.c;
            if (i < bxbVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = bxbVar.getChildAt(i);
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
                bxbVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        gg8 gg8Var = this.a;
        if (gg8Var != null) {
            canvas2 = canvas;
            ((a89) gg8Var.b).k0(canvas2, (l79) gg8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        t79 t79Var = this.b;
        if (t79Var != null) {
            float width = getWidth() + getScrollX();
            a89 a89Var = t79Var.a;
            RectF rectF = a89Var.q0;
            float f = a89Var.b0;
            rectF.set(getScrollX() + f, 0.0f + a89Var.c0, width - f, getHeight() - a89Var.d0);
            a89Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<j79> arrayList) {
        TLRPC.Document document;
        bxb bxbVar = this.c;
        bxbVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            j79 j79Var = arrayList.get(i);
            Context context = getContext();
            byte b = j79Var.a;
            if (b == 2) {
                document = (TLRPC.Document) j79Var.c.get(0);
            } else {
                document = null;
            }
            k79 k79Var = new k79(this.h, context, b, document);
            k79Var.setOnClickListener(new w0(this, i, (byte) 22));
            k79Var.setContentDescription(j79Var.b);
            bxbVar.addView(k79Var, new LinearLayout.LayoutParams(bm.M(34.0f), bm.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
