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
public final class t39 extends HorizontalScrollView {
    public vc8 a;
    public b49 b;
    public final qtb c;
    public final Paint d;
    public int e;
    public float f;
    public final h49 h;

    public t39(h49 h49Var, Activity activity) {
        super(activity);
        this.h = h49Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        qtb qtbVar = new qtb((byte) 12, activity, this);
        this.c = qtbVar;
        qtbVar.setOrientation(0);
        qtbVar.setGravity(16);
        qtbVar.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        addView(qtbVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            qtb qtbVar = this.c;
            if (i < qtbVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = qtbVar.getChildAt(i);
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
                qtbVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        vc8 vc8Var = this.a;
        if (vc8Var != null) {
            canvas2 = canvas;
            ((j49) vc8Var.b).j0(canvas2, (t39) vc8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        b49 b49Var = this.b;
        if (b49Var != null) {
            float width = getWidth() + getScrollX();
            j49 j49Var = b49Var.a;
            RectF rectF = j49Var.q0;
            float f = j49Var.b0;
            rectF.set(getScrollX() + f, 0.0f + j49Var.c0, width - f, getHeight() - j49Var.d0);
            j49Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<r39> arrayList) {
        TLRPC.Document document;
        qtb qtbVar = this.c;
        qtbVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            r39 r39Var = arrayList.get(i);
            Context context = getContext();
            byte b = r39Var.a;
            if (b == 2) {
                document = (TLRPC.Document) r39Var.c.get(0);
            } else {
                document = null;
            }
            s39 s39Var = new s39(this.h, context, b, document);
            s39Var.setOnClickListener(new w0(this, i, (byte) 20));
            s39Var.setContentDescription(r39Var.b);
            qtbVar.addView(s39Var, new LinearLayout.LayoutParams(gl.M(34.0f), gl.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
