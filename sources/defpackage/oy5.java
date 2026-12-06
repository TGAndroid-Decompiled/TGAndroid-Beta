package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ProfileActivity;
public final class oy5 extends View {
    private final Path E;
    public final int[] F;
    public final int[] G;
    public Paint H;
    public Paint I;
    public LinearGradient J;
    public final Matrix K;
    public final sy5 L;
    public boolean a;
    public final Bitmap b;
    public final Paint c;
    public Bitmap d;
    public final Paint e;
    public final float f;
    public final float h;
    public final int n;
    private final Path r;
    public final RectF s;
    public float w;
    public float x;
    public float y;

    public oy5(sy5 sy5Var, Context context) {
        super(context);
        float f;
        this.L = sy5Var;
        this.r = new Path();
        this.s = new RectF();
        this.E = new Path();
        this.F = new int[2];
        this.G = new int[2];
        this.K = new Matrix();
        View view = sy5Var.f;
        Rect rect = sy5Var.G;
        if (view != null && (view.getParent() instanceof View)) {
            this.f = view.getY() + ((View) view.getParent()).getY();
            if (sy5Var.S) {
                f = Math.min(ul.M(68.0f), Math.max(0.0f, view.getY() + ((View) view.getParent()).getY() + view.getHeight()));
            } else {
                f = 0.0f;
            }
            this.h = f;
        } else {
            this.f = 0.0f;
            this.h = 0.0f;
        }
        this.n = qo2.o(0, sy5Var.s);
        if (sy5Var.t && (view instanceof ric) && (sy5Var.c instanceof ProfileActivity)) {
            this.c = new Paint(3);
            Bitmap createBitmap = Bitmap.createBitmap(rect.width() + view.getWidth(), rect.height() + view.getHeight(), Bitmap.Config.ARGB_8888);
            this.b = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            canvas.translate(rect.left, rect.top);
            view.draw(canvas);
        } else {
            this.c = null;
            this.b = null;
        }
        if (!sy5Var.u && !sy5Var.v) {
            return;
        }
        this.e = new Paint(3);
        view.setAlpha(0.0f);
        ViewGroup viewGroup = sy5Var.b;
        ox4 ox4Var = new ox4(this, (byte) 13);
        if (viewGroup == null) {
            o1a.d(ox4Var);
            return;
        }
        int i = o1a.P;
        ul.l2(new iy9(viewGroup, ox4Var, (byte) 1), 15.0f);
    }

    public final boolean a() {
        int[] iArr;
        int[] iArr2;
        this.E.rewind();
        getLocationInWindow(this.G);
        ArrayList arrayList = this.L.Y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            View view = (View) obj;
            if (view.isShown() && view.getAlpha() > 0.0f) {
                view.getLocationInWindow(this.F);
                ((py5) view).f(new ny5(this, iArr2[0] - iArr[0], iArr2[1] - iArr[1], (byte) 0));
            }
        }
        return !this.E.isEmpty();
    }

    public final void b(float f, float f2, Path path) {
        this.E.addPath(path, f, f2);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy5.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        sy5 sy5Var = this.L;
        yl0.d(sy5Var.n, this);
        ViewGroup viewGroup = sy5Var.H;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    public void setProgress(float f) {
        if (this.y == f) {
            return;
        }
        this.y = f;
        invalidate();
    }
}
