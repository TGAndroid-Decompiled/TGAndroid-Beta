package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class c39 extends FrameLayout {
    public float a;
    public final b39 b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public boolean e;
    public boolean f;
    public float h;
    public float n;
    public TLRPC.Document r;
    public boolean s;
    public final q19 w;

    public c39(q19 q19Var, Context context) {
        super(context);
        this.w = q19Var;
        this.f = true;
        b39 b39Var = new b39(this, context);
        this.b = b39Var;
        ImageReceiver imageReceiver = new ImageReceiver(b39Var);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(b39Var);
        this.d = imageReceiver2;
        imageReceiver.x0 = false;
        imageReceiver2.x0 = false;
        setClipChildren(false);
        addView(b39Var, tzg.e(-1, -2, 21));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        float f;
        boolean z4 = this.e;
        b39 b39Var = this.b;
        float f2 = 0.0f;
        if (z4 != z2) {
            this.e = z2;
            if (!z3) {
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                this.h = f;
            }
            b39Var.invalidate();
        }
        if (this.f != z) {
            this.f = z;
            if (!z3) {
                if (z) {
                    f2 = 1.0f;
                }
                this.n = f2;
            }
            b39Var.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.H();
        this.d.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.J();
        this.d.J();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = (int) (this.w.v3 * 0.6f);
        b39 b39Var = this.b;
        ViewGroup.LayoutParams layoutParams = b39Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = b39Var.getLayoutParams();
        int M = i3 - an.M(16.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (i3 * 0.7f), 1073741824));
    }
}
