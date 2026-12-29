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
public final class qo2 extends dz0 {
    public static final int s1 = 0;
    public final ni2 k1;
    public final ImageView l1;
    public final ho2 m1;
    private Path n1;
    public int o1;
    public pv2 p1;
    public cz q1;
    public boolean r1;

    public qo2(Context context, ule uleVar) {
        super(1, uleVar, context, true);
        this.n1 = new Path();
        E(-14342875);
        Drawable mutate = context.getResources().getDrawable(2131232760).mutate();
        this.t0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, nm.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setImageResource(2131232569);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(yle.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new hd1(this, context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231251);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(yle.d0(1090519039, 1, -1));
        imageView2.setOnClickListener(new p81(this, (byte) 18));
        ho2 ho2Var = new ho2(this, context);
        this.m1 = ho2Var;
        ho2Var.c = 1.0f;
        ho2Var.a();
        ho2Var.invalidate();
        ni2 ni2Var = new ni2(context, (byte) 2);
        ni2Var.setOrientation(1);
        mo2 mo2Var = new mo2(this, context);
        ni2Var.b = mo2Var;
        mo2Var.a(this.o1);
        ni2Var.c = new lo2(this, context);
        ni2Var.d = new po2(this, context);
        qjf qjfVar = new qjf(context, this.K0);
        qjfVar.setAdapter(new jo2(ni2Var, (byte) 0));
        ni2Var.addView(qjfVar, euh.l(1.0f, -1, 0));
        ni2Var.addView(ho2Var, euh.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, euh.o(28, 28));
        linearLayout2.addView(qjfVar.l(8, false), euh.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, euh.o(28, 28));
        ni2Var.addView(linearLayout2, euh.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.k1 = ni2Var;
        linearLayout.addView(ni2Var, euh.o(-1, 0));
        go2 go2Var = new go2(this, context, linearLayout);
        go2Var.addView(linearLayout);
        this.Q = go2Var;
    }

    public final void A0(int i, int i2) {
        boolean z;
        float d;
        View findFocus;
        if (!this.r1) {
            if (i2 != 2) {
                return;
            }
            this.r1 = true;
        }
        ni2 ni2Var = this.k1;
        if (i2 != 5 && (findFocus = ni2Var.findFocus()) != null) {
            findFocus.clearFocus();
            nm.x1(findFocus);
        }
        if (i2 != 3) {
            ((mo2) ni2Var.b).a(i);
        }
        if (i2 != 0) {
            lo2 lo2Var = (lo2) ni2Var.c;
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            lo2Var.n.o1 = i;
            float[] fArr = lo2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                if (f2 <= 0.5f) {
                    d = 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f);
                } else {
                    d = y69.d(1.0f, f2, 0.22f, 1.0f);
                }
                lo2Var.d = f - d;
                lo2Var.e = fArr[0] / 360.0f;
            }
            lo2Var.invalidate();
        }
        if (i2 != 1) {
            ho2 ho2Var = this.m1;
            ho2Var.c = Color.alpha(i) / 255.0f;
            ho2Var.a();
            ho2Var.invalidate();
        }
        po2 po2Var = (po2) ni2Var.d;
        po2Var.e = true;
        po2Var.a.b();
        po2Var.b.b();
        po2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = po2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(po2Var.f.o1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        po2Var.e = false;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        pv2 pv2Var = this.p1;
        if (pv2Var != null) {
            pv2Var.accept(Integer.valueOf(this.o1));
        }
    }

    @Override
    public final void show() {
        cz czVar = this.q1;
        boolean z = false;
        switch (czVar.a) {
            case 6:
                if (((Bitmap) czVar.c) != null) {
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
}
