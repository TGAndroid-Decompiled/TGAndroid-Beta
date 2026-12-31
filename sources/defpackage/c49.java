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
public final class c49 extends HorizontalScrollView {
    public ga8 a;
    public m49 b;
    public final nve c;
    public final Paint d;
    public int e;
    public float f;
    public final r49 h;

    public c49(r49 r49Var, Activity activity) {
        super(activity);
        this.h = r49Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        nve nveVar = new nve((byte) 13, activity, this);
        this.c = nveVar;
        nveVar.setOrientation(0);
        nveVar.setGravity(16);
        nveVar.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        addView(nveVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            nve nveVar = this.c;
            if (i < nveVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = nveVar.getChildAt(i);
                int left = childAt.getLeft() - pm.M(30.0f);
                int M = pm.M(30.0f) + childAt.getRight();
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
                nveVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        ga8 ga8Var = this.a;
        if (ga8Var != null) {
            canvas2 = canvas;
            ((t49) ga8Var.c).r0(canvas2, (c49) ga8Var.b, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        m49 m49Var = this.b;
        if (m49Var != null) {
            float width = getWidth() + getScrollX();
            t49 t49Var = m49Var.a;
            RectF rectF = t49Var.t0;
            float f = t49Var.e0;
            rectF.set(getScrollX() + f, 0.0f + t49Var.f0, width - f, getHeight() - t49Var.g0);
            t49Var.s0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<a49> arrayList) {
        TLRPC.Document document;
        nve nveVar = this.c;
        nveVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            a49 a49Var = arrayList.get(i);
            Context context = getContext();
            byte b = a49Var.a;
            if (b == 2) {
                document = (TLRPC.Document) a49Var.c.get(0);
            } else {
                document = null;
            }
            b49 b49Var = new b49(this.h, context, b, document);
            b49Var.setOnClickListener(new v0(this, i, (byte) 22));
            b49Var.setContentDescription(a49Var.b);
            nveVar.addView(b49Var, new LinearLayout.LayoutParams(pm.M(34.0f), pm.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
