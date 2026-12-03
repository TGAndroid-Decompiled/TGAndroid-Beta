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
public final class ko2 extends ly0 {
    public static final int p1 = 0;
    public final ii2 h1;
    public final ImageView i1;
    public final co2 j1;
    private Path k1;
    public int l1;
    public mv2 m1;
    public ey n1;
    public boolean o1;

    public ko2(Context context, stb stbVar) {
        super(1, stbVar, context, true);
        this.k1 = new Path();
        H(-14342875);
        Drawable mutate = context.getResources().getDrawable(2131232748).mutate();
        this.q0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, pl.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setImageResource(2131232558);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(wtb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new sc1(this, context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231248);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(wtb.f0(1090519039, 1, -1));
        imageView2.setOnClickListener(new s91(this, (byte) 16));
        co2 co2Var = new co2(this, context);
        this.j1 = co2Var;
        co2Var.c = 1.0f;
        co2Var.a();
        co2Var.invalidate();
        ii2 ii2Var = new ii2(context, (byte) 2);
        ii2Var.setOrientation(1);
        ho2 ho2Var = new ho2(this, context);
        ii2Var.b = ho2Var;
        ho2Var.a(this.l1);
        ii2Var.c = new go2(this, context);
        ii2Var.d = new jo2(this, context);
        woc wocVar = new woc(context, this.H0);
        wocVar.setAdapter(new eo2(ii2Var, (byte) 0));
        ii2Var.addView(wocVar, sye.l(1.0f, -1, 0));
        ii2Var.addView(co2Var, sye.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, sye.o(28, 28));
        linearLayout2.addView(wocVar.k(8, false), sye.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, sye.o(28, 28));
        ii2Var.addView(linearLayout2, sye.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.h1 = ii2Var;
        linearLayout.addView(ii2Var, sye.o(-1, 0));
        bo2 bo2Var = new bo2(this, context, linearLayout);
        bo2Var.addView(linearLayout);
        this.N = bo2Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        mv2 mv2Var = this.m1;
        if (mv2Var != null) {
            mv2Var.accept(Integer.valueOf(this.l1));
        }
    }

    @Override
    public final void show() {
        ey eyVar = this.n1;
        boolean z = false;
        switch (eyVar.a) {
            case 6:
                if (((Bitmap) eyVar.c) != null) {
                    z = true;
                    break;
                }
                break;
        }
        if (!z) {
            this.i1.setVisibility(8);
        }
        super.show();
    }

    public final void z0(int i, int i2) {
        boolean z;
        float z2;
        View findFocus;
        if (!this.o1) {
            if (i2 != 2) {
                return;
            }
            this.o1 = true;
        }
        ii2 ii2Var = this.h1;
        if (i2 != 5 && (findFocus = ii2Var.findFocus()) != null) {
            findFocus.clearFocus();
            pl.v1(findFocus);
        }
        if (i2 != 3) {
            ((ho2) ii2Var.b).a(i);
        }
        if (i2 != 0) {
            go2 go2Var = (go2) ii2Var.c;
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            go2Var.n.l1 = i;
            float[] fArr = go2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                if (f2 <= 0.5f) {
                    z2 = 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f);
                } else {
                    z2 = x07.z(1.0f, f2, 0.22f, 1.0f);
                }
                go2Var.d = f - z2;
                go2Var.e = fArr[0] / 360.0f;
            }
            go2Var.invalidate();
        }
        if (i2 != 1) {
            co2 co2Var = this.j1;
            co2Var.c = Color.alpha(i) / 255.0f;
            co2Var.a();
            co2Var.invalidate();
        }
        jo2 jo2Var = (jo2) ii2Var.d;
        jo2Var.e = true;
        jo2Var.a.b();
        jo2Var.b.b();
        jo2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = jo2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(jo2Var.f.l1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        jo2Var.e = false;
    }
}
