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
public final class u66 extends View {
    private final Path H;
    public final int[] I;
    public final int[] J;
    public Paint K;
    public Paint L;
    public LinearGradient M;
    public final Matrix N;
    public final y66 O;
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

    public u66(y66 y66Var, Context context) {
        super(context);
        float f;
        this.O = y66Var;
        this.r = new Path();
        this.s = new RectF();
        this.H = new Path();
        this.I = new int[2];
        this.J = new int[2];
        this.N = new Matrix();
        View view = y66Var.f;
        Rect rect = y66Var.G;
        if (view != null && (view.getParent() instanceof View)) {
            this.f = view.getY() + ((View) view.getParent()).getY();
            if (y66Var.S) {
                f = Math.min(an.M(68.0f), Math.max(0.0f, view.getY() + ((View) view.getParent()).getY() + view.getHeight()));
            } else {
                f = 0.0f;
            }
            this.h = f;
        } else {
            this.f = 0.0f;
            this.h = 0.0f;
        }
        this.n = gr2.p(0, y66Var.s);
        if (y66Var.t && (view instanceof jfe) && (y66Var.c instanceof ProfileActivity)) {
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
        if (!y66Var.u && !y66Var.v) {
            return;
        }
        this.e = new Paint(3);
        view.setAlpha(0.0f);
        ViewGroup viewGroup = y66Var.b;
        j35 j35Var = new j35(this, (byte) 13);
        if (viewGroup == null) {
            ica.d(j35Var);
            return;
        }
        int i = ica.S;
        an.n2(new pu9(viewGroup, j35Var, (byte) 6), 15.0f);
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
                ((v66) view).e(new t66(this, iArr2[0] - iArr[0], iArr2[1] - iArr[1], (byte) 0));
            }
        }
        return !this.H.isEmpty();
    }

    public final void b(float f, float f2, Path path) {
        this.H.addPath(path, f, f2);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u66.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        y66 y66Var = this.O;
        rn0.d(y66Var.n, this);
        ViewGroup viewGroup = y66Var.H;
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
