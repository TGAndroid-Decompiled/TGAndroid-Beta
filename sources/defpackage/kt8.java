package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class kt8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final kd6 c;
    public LinearLayout d;
    public final q38 e;
    public final ViewGroup f;
    public boolean h;
    public final lt8 n;

    public kt8(lt8 lt8Var, Context context, int i) {
        super(context);
        int i2;
        bd4 bd4Var;
        this.n = lt8Var;
        setOrientation(1);
        gu8 gu8Var = (gu8) lt8Var.m1.get(i);
        byte b = gu8Var.a;
        if (b == 0) {
            ?? li0Var = new li0(context, lt8Var.K0);
            li0Var.b.setOnScrollListener(new et8(lt8Var, (byte) 1));
            bd4Var = li0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                bd4Var = new qu8(context, lt8Var.a);
            } else if (b == 10) {
                bd4Var = new ys8(context, lt8Var.K0);
            } else {
                bd4Var = new ucf(context, lt8Var.v1, lt8Var.a, gu8Var.a, lt8Var.K0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            bd4 bd4Var2 = new bd4(i2, lt8Var.K0, context);
            bd4Var2.b.setOnScrollListener(new et8(lt8Var, (byte) 0));
            bd4Var = bd4Var2;
        }
        this.f = bd4Var;
        addView(bd4Var);
        this.e = bd4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = aje.d5;
        rh4.w(textView, i3, lt8Var.K0, 1, 20.0f);
        addView(textView, nqh.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        kd6 kd6Var = new kd6(context, null);
        this.c = kd6Var;
        kd6Var.setGravity(1);
        kd6Var.setTextSize(1, 15.0f);
        cke.X(kd6Var, i3, lt8Var.K0);
        if (!lt8Var.x1) {
            kd6Var.setLines(2);
        }
        addView(kd6Var, nqh.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof li0) {
                setTranslationY(0.0f);
                return super.drawChild(canvas, view, j);
            }
            setTranslationY(this.n.E1);
            canvas.save();
            canvas.clipRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextView textView = this.b;
        textView.setVisibility(0);
        ViewGroup viewGroup = this.f;
        boolean z = viewGroup instanceof li0;
        lt8 lt8Var = this.n;
        if (z) {
            ((li0) viewGroup).setTopOffset(lt8Var.E1);
        }
        viewGroup.getLayoutParams().height = lt8Var.s1;
        kd6 kd6Var = this.c;
        kd6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - nm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = nm.M(16.0f);
            textView.setVisibility(8);
            kd6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
