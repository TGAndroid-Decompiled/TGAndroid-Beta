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
public final class e69 extends HorizontalScrollView {
    public bf8 a;
    public n69 b;
    public final gwb c;
    public final Paint d;
    public int e;
    public float f;
    public final s69 h;

    public e69(s69 s69Var, Activity activity) {
        super(activity);
        this.h = s69Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        gwb gwbVar = new gwb((byte) 12, activity, this);
        this.c = gwbVar;
        gwbVar.setOrientation(0);
        gwbVar.setGravity(16);
        gwbVar.setPadding(ul.M(3.0f), 0, ul.M(3.0f), 0);
        addView(gwbVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            gwb gwbVar = this.c;
            if (i < gwbVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = gwbVar.getChildAt(i);
                int left = childAt.getLeft() - ul.M(30.0f);
                int M = ul.M(30.0f) + childAt.getRight();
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
                gwbVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        bf8 bf8Var = this.a;
        if (bf8Var != null) {
            canvas2 = canvas;
            ((u69) bf8Var.b).k0(canvas2, (e69) bf8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        n69 n69Var = this.b;
        if (n69Var != null) {
            float width = getWidth() + getScrollX();
            u69 u69Var = n69Var.a;
            RectF rectF = u69Var.q0;
            float f = u69Var.b0;
            rectF.set(getScrollX() + f, 0.0f + u69Var.c0, width - f, getHeight() - u69Var.d0);
            u69Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<c69> arrayList) {
        TLRPC.Document document;
        gwb gwbVar = this.c;
        gwbVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            c69 c69Var = arrayList.get(i);
            Context context = getContext();
            byte b = c69Var.a;
            if (b == 2) {
                document = (TLRPC.Document) c69Var.c.get(0);
            } else {
                document = null;
            }
            d69 d69Var = new d69(this.h, context, b, document);
            d69Var.setOnClickListener(new w0(this, i, (byte) 22));
            d69Var.setContentDescription(c69Var.b);
            gwbVar.addView(d69Var, new LinearLayout.LayoutParams(ul.M(34.0f), ul.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
