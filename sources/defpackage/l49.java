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
public final class l49 extends HorizontalScrollView {
    public md8 a;
    public v49 b;
    public final kub c;
    public final Paint d;
    public int e;
    public float f;
    public final a59 h;

    public l49(a59 a59Var, Activity activity) {
        super(activity);
        this.h = a59Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        kub kubVar = new kub((byte) 12, activity, this);
        this.c = kubVar;
        kubVar.setOrientation(0);
        kubVar.setGravity(16);
        kubVar.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
        addView(kubVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            kub kubVar = this.c;
            if (i < kubVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = kubVar.getChildAt(i);
                int left = childAt.getLeft() - pl.M(30.0f);
                int M = pl.M(30.0f) + childAt.getRight();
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
                kubVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        md8 md8Var = this.a;
        if (md8Var != null) {
            canvas2 = canvas;
            ((c59) md8Var.b).k0(canvas2, (l49) md8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        v49 v49Var = this.b;
        if (v49Var != null) {
            float width = getWidth() + getScrollX();
            c59 c59Var = v49Var.a;
            RectF rectF = c59Var.q0;
            float f = c59Var.b0;
            rectF.set(getScrollX() + f, 0.0f + c59Var.c0, width - f, getHeight() - c59Var.d0);
            c59Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<j49> arrayList) {
        TLRPC.Document document;
        kub kubVar = this.c;
        kubVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            j49 j49Var = arrayList.get(i);
            Context context = getContext();
            byte b = j49Var.a;
            if (b == 2) {
                document = (TLRPC.Document) j49Var.c.get(0);
            } else {
                document = null;
            }
            k49 k49Var = new k49(this.h, context, b, document);
            k49Var.setOnClickListener(new w0(this, i, (byte) 21));
            k49Var.setContentDescription(j49Var.b);
            kubVar.addView(k49Var, new LinearLayout.LayoutParams(pl.M(34.0f), pl.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
