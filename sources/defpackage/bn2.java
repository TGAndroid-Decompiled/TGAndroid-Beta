package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class bn2 extends nx0 {
    public static final int t1 = 0;
    public final ah2 l1;
    public final ImageView m1;
    public final tm2 n1;
    private Path o1;
    public int p1;
    public yt2 q1;
    public qx r1;
    public boolean s1;

    public bn2(Context context, kqb kqbVar) {
        super(1, kqbVar, context, true);
        this.o1 = new Path();
        K(-14342875);
        Drawable mutate = context.getResources().getDrawable(2131232747).mutate();
        this.s0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, gl.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setImageResource(2131232557);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(pqb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new ub1(this, context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231248);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(pqb.f0(1090519039, 1, -1));
        imageView2.setOnClickListener(new t81(this, (byte) 16));
        tm2 tm2Var = new tm2(this, context);
        this.n1 = tm2Var;
        tm2Var.c = 1.0f;
        tm2Var.a();
        tm2Var.invalidate();
        ah2 ah2Var = new ah2(context, (byte) 2);
        ah2Var.setOrientation(1);
        ym2 ym2Var = new ym2(this, context);
        ah2Var.b = ym2Var;
        ym2Var.a(this.p1);
        ah2Var.c = new xm2(this, context);
        ah2Var.d = new an2(this, context);
        mlc mlcVar = new mlc(context, this.J0);
        mlcVar.setAdapter(new vm2(ah2Var, (byte) 0));
        ah2Var.addView(mlcVar, que.l(1.0f, -1, 0));
        ah2Var.addView(tm2Var, que.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, que.o(28, 28));
        linearLayout2.addView(mlcVar.l(8, false), que.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, que.o(28, 28));
        ah2Var.addView(linearLayout2, que.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.l1 = ah2Var;
        linearLayout.addView(ah2Var, que.o(-1, 0));
        sm2 sm2Var = new sm2(this, context, linearLayout);
        sm2Var.addView(linearLayout);
        this.O = sm2Var;
    }

    public final void F0(int i, int i2) {
        boolean z;
        float B;
        View findFocus;
        if (!this.s1) {
            if (i2 != 2) {
                return;
            }
            this.s1 = true;
        }
        ah2 ah2Var = this.l1;
        if (i2 != 5 && (findFocus = ah2Var.findFocus()) != null) {
            findFocus.clearFocus();
            gl.u1(findFocus);
        }
        if (i2 != 3) {
            ((ym2) ah2Var.b).a(i);
        }
        if (i2 != 0) {
            xm2 xm2Var = (xm2) ah2Var.c;
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            xm2Var.n.p1 = i;
            float[] fArr = xm2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                if (f2 <= 0.5f) {
                    B = 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f);
                } else {
                    B = uv6.B(1.0f, f2, 0.22f, 1.0f);
                }
                xm2Var.d = f - B;
                xm2Var.e = fArr[0] / 360.0f;
            }
            xm2Var.invalidate();
        }
        if (i2 != 1) {
            tm2 tm2Var = this.n1;
            tm2Var.c = Color.alpha(i) / 255.0f;
            tm2Var.a();
            tm2Var.invalidate();
        }
        an2 an2Var = (an2) ah2Var.d;
        an2Var.e = true;
        an2Var.a.b();
        an2Var.b.b();
        an2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = an2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(an2Var.f.p1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        an2Var.e = false;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        yt2 yt2Var = this.q1;
        if (yt2Var != null) {
            yt2Var.accept(Integer.valueOf(this.p1));
        }
    }

    @Override
    public final void show() {
        qx qxVar = this.r1;
        boolean z = false;
        switch (qxVar.a) {
            case 6:
                if (((Bitmap) qxVar.c) != null) {
                    z = true;
                    break;
                }
                break;
        }
        if (!z) {
            this.m1.setVisibility(8);
        }
        super.show();
    }
}
