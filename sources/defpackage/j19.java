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
public final class j19 extends HorizontalScrollView {
    public ka8 a;
    public r19 b;
    public final drb c;
    public final Paint d;
    public int e;
    public float f;
    public final x19 h;

    public j19(x19 x19Var, Activity activity) {
        super(activity);
        this.h = x19Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        drb drbVar = new drb((byte) 12, activity, this);
        this.c = drbVar;
        drbVar.setOrientation(0);
        drbVar.setGravity(16);
        drbVar.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        addView(drbVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            drb drbVar = this.c;
            if (i < drbVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = drbVar.getChildAt(i);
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
                drbVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        ka8 ka8Var = this.a;
        if (ka8Var != null) {
            canvas2 = canvas;
            ((z19) ka8Var.b).i0(canvas2, (j19) ka8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        r19 r19Var = this.b;
        if (r19Var != null) {
            float width = getWidth() + getScrollX();
            z19 z19Var = r19Var.a;
            RectF rectF = z19Var.q0;
            float f = z19Var.b0;
            rectF.set(getScrollX() + f, 0.0f + z19Var.c0, width - f, getHeight() - z19Var.d0);
            z19Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<h19> arrayList) {
        TLRPC.Document document;
        drb drbVar = this.c;
        drbVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            h19 h19Var = arrayList.get(i);
            Context context = getContext();
            byte b = h19Var.a;
            if (b == 2) {
                document = (TLRPC.Document) h19Var.c.get(0);
            } else {
                document = null;
            }
            i19 i19Var = new i19(this.h, context, b, document);
            i19Var.setOnClickListener(new w0(this, i, (byte) 20));
            i19Var.setContentDescription(h19Var.b);
            drbVar.addView(i19Var, new LinearLayout.LayoutParams(gl.M(34.0f), gl.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
