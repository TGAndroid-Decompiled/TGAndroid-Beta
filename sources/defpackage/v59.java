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
public final class v59 extends HorizontalScrollView {
    public ue8 a;
    public e69 b;
    public final zvb c;
    public final Paint d;
    public int e;
    public float f;
    public final j69 h;

    public v59(j69 j69Var, Activity activity) {
        super(activity);
        this.h = j69Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        zvb zvbVar = new zvb((byte) 12, activity, this);
        this.c = zvbVar;
        zvbVar.setOrientation(0);
        zvbVar.setGravity(16);
        zvbVar.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
        addView(zvbVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            zvb zvbVar = this.c;
            if (i < zvbVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = zvbVar.getChildAt(i);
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
                zvbVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        ue8 ue8Var = this.a;
        if (ue8Var != null) {
            canvas2 = canvas;
            ((l69) ue8Var.b).k0(canvas2, (v59) ue8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        e69 e69Var = this.b;
        if (e69Var != null) {
            float width = getWidth() + getScrollX();
            l69 l69Var = e69Var.a;
            RectF rectF = l69Var.q0;
            float f = l69Var.b0;
            rectF.set(getScrollX() + f, 0.0f + l69Var.c0, width - f, getHeight() - l69Var.d0);
            l69Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<t59> arrayList) {
        TLRPC.Document document;
        zvb zvbVar = this.c;
        zvbVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            t59 t59Var = arrayList.get(i);
            Context context = getContext();
            byte b = t59Var.a;
            if (b == 2) {
                document = (TLRPC.Document) t59Var.c.get(0);
            } else {
                document = null;
            }
            u59 u59Var = new u59(this.h, context, b, document);
            u59Var.setOnClickListener(new w0(this, i, (byte) 22));
            u59Var.setContentDescription(t59Var.b);
            zvbVar.addView(u59Var, new LinearLayout.LayoutParams(pl.M(34.0f), pl.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
