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
public final class da9 extends HorizontalScrollView {
    public if8 a;
    public la9 b;
    public final d1c c;
    public final Paint d;
    public int e;
    public float f;
    public final qa9 h;

    public da9(qa9 qa9Var, Activity activity) {
        super(activity);
        this.h = qa9Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        d1c d1cVar = new d1c((byte) 11, activity, this);
        this.c = d1cVar;
        d1cVar.setOrientation(0);
        d1cVar.setGravity(16);
        d1cVar.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        addView(d1cVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            d1c d1cVar = this.c;
            if (i < d1cVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = d1cVar.getChildAt(i);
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
                d1cVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        if8 if8Var = this.a;
        if (if8Var != null) {
            canvas2 = canvas;
            ((sa9) if8Var.b).k0(canvas2, (da9) if8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        la9 la9Var = this.b;
        if (la9Var != null) {
            float width = getWidth() + getScrollX();
            sa9 sa9Var = la9Var.a;
            RectF rectF = sa9Var.q0;
            float f = sa9Var.b0;
            rectF.set(getScrollX() + f, 0.0f + sa9Var.c0, width - f, getHeight() - sa9Var.d0);
            sa9Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<ba9> arrayList) {
        TLRPC.Document document;
        d1c d1cVar = this.c;
        d1cVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            ba9 ba9Var = arrayList.get(i);
            Context context = getContext();
            byte b = ba9Var.a;
            if (b == 2) {
                document = (TLRPC.Document) ba9Var.c.get(0);
            } else {
                document = null;
            }
            ca9 ca9Var = new ca9(this.h, context, b, document);
            ca9Var.setOnClickListener(new w0(this, i, (byte) 22));
            ca9Var.setContentDescription(ba9Var.b);
            d1cVar.addView(ca9Var, new LinearLayout.LayoutParams(bm.M(34.0f), bm.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
