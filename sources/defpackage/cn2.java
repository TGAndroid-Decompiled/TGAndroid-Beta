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
public final class cn2 extends sy0 {
    public static final int s1 = 0;
    public final ah2 k1;
    public final ImageView l1;
    public final tm2 m1;
    private Path n1;
    public int o1;
    public au2 p1;
    public yy q1;
    public boolean r1;

    public cn2(Context context, wue wueVar) {
        super(1, wueVar, context, true);
        this.n1 = new Path();
        E(-14342875);
        Drawable mutate = context.getResources().getDrawable(2131232760).mutate();
        this.t0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, pm.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setImageResource(2131232569);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(ave.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new sc1(this, context, (byte) 21));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231251);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(ave.d0(1090519039, 1, -1));
        imageView2.setOnClickListener(new d81(this, (byte) 18));
        tm2 tm2Var = new tm2(this, context);
        this.m1 = tm2Var;
        tm2Var.c = 1.0f;
        tm2Var.a();
        tm2Var.invalidate();
        ah2 ah2Var = new ah2(context, (byte) 2);
        ah2Var.setOrientation(1);
        ym2 ym2Var = new ym2(this, context);
        ah2Var.b = ym2Var;
        ym2Var.a(this.o1);
        ah2Var.c = new xm2(this, context);
        ah2Var.d = new bn2(this, context);
        urf urfVar = new urf(context, this.K0);
        urfVar.setAdapter(new vm2(ah2Var, (byte) 0));
        ah2Var.addView(urfVar, g2i.l(1.0f, -1, 0));
        ah2Var.addView(tm2Var, g2i.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, g2i.o(28, 28));
        linearLayout2.addView(urfVar.k(8, false), g2i.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, g2i.o(28, 28));
        ah2Var.addView(linearLayout2, g2i.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.k1 = ah2Var;
        linearLayout.addView(ah2Var, g2i.o(-1, 0));
        sm2 sm2Var = new sm2(this, context, linearLayout);
        sm2Var.addView(linearLayout);
        this.Q = sm2Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        au2 au2Var = this.p1;
        if (au2Var != null) {
            au2Var.accept(Integer.valueOf(this.o1));
        }
    }

    @Override
    public final void show() {
        yy yyVar = this.q1;
        boolean z = false;
        switch (yyVar.a) {
            case 7:
                if (((Bitmap) yyVar.c) != null) {
                    z = true;
                    break;
                }
                break;
        }
        if (!z) {
            this.l1.setVisibility(8);
        }
        super.show();
    }

    public final void z0(int i, int i2) {
        boolean z;
        float u;
        View findFocus;
        if (!this.r1) {
            if (i2 != 2) {
                return;
            }
            this.r1 = true;
        }
        ah2 ah2Var = this.k1;
        if (i2 != 5 && (findFocus = ah2Var.findFocus()) != null) {
            findFocus.clearFocus();
            pm.x1(findFocus);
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
            xm2Var.n.o1 = i;
            float[] fArr = xm2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                if (f2 <= 0.5f) {
                    u = 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f);
                } else {
                    u = dd8.u(1.0f, f2, 0.22f, 1.0f);
                }
                xm2Var.d = f - u;
                xm2Var.e = fArr[0] / 360.0f;
            }
            xm2Var.invalidate();
        }
        if (i2 != 1) {
            tm2 tm2Var = this.m1;
            tm2Var.c = Color.alpha(i) / 255.0f;
            tm2Var.a();
            tm2Var.invalidate();
        }
        bn2 bn2Var = (bn2) ah2Var.d;
        bn2Var.e = true;
        bn2Var.a.b();
        bn2Var.b.b();
        bn2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = bn2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(bn2Var.f.o1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        bn2Var.e = false;
    }
}
