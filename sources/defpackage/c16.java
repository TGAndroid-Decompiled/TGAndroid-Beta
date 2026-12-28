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
public final class c16 extends View {
    private final Path H;
    public final int[] I;
    public final int[] J;
    public Paint K;
    public Paint L;
    public LinearGradient M;
    public final Matrix N;
    public final g16 O;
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

    public c16(g16 g16Var, Context context) {
        super(context);
        float f;
        this.O = g16Var;
        this.r = new Path();
        this.s = new RectF();
        this.H = new Path();
        this.I = new int[2];
        this.J = new int[2];
        this.N = new Matrix();
        View view = g16Var.f;
        Rect rect = g16Var.G;
        if (view != null && (view.getParent() instanceof View)) {
            this.f = view.getY() + ((View) view.getParent()).getY();
            if (g16Var.S) {
                f = Math.min(nm.M(68.0f), Math.max(0.0f, view.getY() + ((View) view.getParent()).getY() + view.getHeight()));
            } else {
                f = 0.0f;
            }
            this.h = f;
        } else {
            this.f = 0.0f;
            this.h = 0.0f;
        }
        this.n = ro2.p(0, g16Var.s);
        if (g16Var.t && (view instanceof y5f) && (g16Var.c instanceof ProfileActivity)) {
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
        if (!g16Var.u && !g16Var.v) {
            return;
        }
        this.e = new Paint(3);
        view.setAlpha(0.0f);
        ViewGroup viewGroup = g16Var.b;
        iz4 iz4Var = new iz4(this, (byte) 13);
        if (viewGroup == null) {
            q2a.d(iz4Var);
            return;
        }
        int i = q2a.S;
        nm.n2(new jl9(viewGroup, iz4Var, (byte) 6), 15.0f);
    }

    public final boolean a() {
        int[] iArr;
        int[] iArr2;
        this.H.rewind();
        getLocationInWindow(this.J);
        ArrayList arrayList = this.O.Y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            View view = (View) obj;
            if (view.isShown() && view.getAlpha() > 0.0f) {
                view.getLocationInWindow(this.I);
                ((d16) view).e(new b16(this, iArr2[0] - iArr[0], iArr2[1] - iArr[1], (byte) 0));
            }
        }
        return !this.H.isEmpty();
    }

    public final void b(float f, float f2, Path path) {
        this.H.addPath(path, f, f2);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c16.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        g16 g16Var = this.O;
        vm0.d(g16Var.n, this);
        ViewGroup viewGroup = g16Var.H;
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
