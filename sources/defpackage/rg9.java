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
public final class rg9 extends HorizontalScrollView {
    public il8 a;
    public ah9 b;
    public final csd c;
    public final Paint d;
    public int e;
    public float f;
    public final fh9 h;

    public rg9(fh9 fh9Var, Activity activity) {
        super(activity);
        this.h = fh9Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        csd csdVar = new csd((byte) 12, activity, this);
        this.c = csdVar;
        csdVar.setOrientation(0);
        csdVar.setGravity(16);
        csdVar.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
        addView(csdVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            csd csdVar = this.c;
            if (i < csdVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = csdVar.getChildAt(i);
                int left = childAt.getLeft() - an.M(30.0f);
                int M = an.M(30.0f) + childAt.getRight();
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
                csdVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        il8 il8Var = this.a;
        if (il8Var != null) {
            canvas2 = canvas;
            ((hh9) il8Var.c).s0(canvas2, (rg9) il8Var.b, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        ah9 ah9Var = this.b;
        if (ah9Var != null) {
            float width = getWidth() + getScrollX();
            hh9 hh9Var = ah9Var.a;
            RectF rectF = hh9Var.t0;
            float f = hh9Var.e0;
            rectF.set(getScrollX() + f, 0.0f + hh9Var.f0, width - f, getHeight() - hh9Var.g0);
            hh9Var.s0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<pg9> arrayList) {
        TLRPC.Document document;
        csd csdVar = this.c;
        csdVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            pg9 pg9Var = arrayList.get(i);
            Context context = getContext();
            byte b = pg9Var.a;
            if (b == 2) {
                document = (TLRPC.Document) pg9Var.c.get(0);
            } else {
                document = null;
            }
            qg9 qg9Var = new qg9(this.h, context, b, document);
            qg9Var.setOnClickListener(new v0(this, i, (byte) 22));
            qg9Var.setContentDescription(pg9Var.b);
            csdVar.addView(qg9Var, new LinearLayout.LayoutParams(an.M(34.0f), an.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
