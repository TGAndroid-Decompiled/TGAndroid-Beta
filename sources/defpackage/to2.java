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
public final class to2 extends vy0 {
    public static final int p1 = 0;
    public final qi2 h1;
    public final ImageView i1;
    public final ko2 j1;
    private Path k1;
    public int l1;
    public vv2 m1;
    public oy n1;
    public boolean o1;

    public to2(Context context, iwb iwbVar) {
        super(1, iwbVar, context, true);
        this.k1 = new Path();
        H(-14342875);
        Drawable mutate = context.getResources().getDrawable(2131232755).mutate();
        this.q0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, bm.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setImageResource(2131232564);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(nwb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new cd1(this, context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231248);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(nwb.f0(1090519039, 1, -1));
        imageView2.setOnClickListener(new u81(this, (byte) 17));
        ko2 ko2Var = new ko2(this, context);
        this.j1 = ko2Var;
        ko2Var.c = 1.0f;
        ko2Var.a();
        ko2Var.invalidate();
        qi2 qi2Var = new qi2(context, (byte) 2);
        qi2Var.setOrientation(1);
        po2 po2Var = new po2(this, context);
        qi2Var.b = po2Var;
        po2Var.a(this.l1);
        qi2Var.c = new oo2(this, context);
        qi2Var.d = new so2(this, context);
        mrc mrcVar = new mrc(context, this.H0);
        mrcVar.setAdapter(new mo2(qi2Var, (byte) 0));
        qi2Var.addView(mrcVar, k1f.l(1.0f, -1, 0));
        qi2Var.addView(ko2Var, k1f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, k1f.o(28, 28));
        linearLayout2.addView(mrcVar.k(8, false), k1f.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, k1f.o(28, 28));
        qi2Var.addView(linearLayout2, k1f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.h1 = qi2Var;
        linearLayout.addView(qi2Var, k1f.o(-1, 0));
        jo2 jo2Var = new jo2(this, context, linearLayout);
        jo2Var.addView(linearLayout);
        this.N = jo2Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        vv2 vv2Var = this.m1;
        if (vv2Var != null) {
            vv2Var.accept(Integer.valueOf(this.l1));
        }
    }

    @Override
    public final void show() {
        oy oyVar = this.n1;
        boolean z = false;
        switch (oyVar.a) {
            case 6:
                if (((Bitmap) oyVar.c) != null) {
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
        float B;
        View findFocus;
        if (!this.o1) {
            if (i2 != 2) {
                return;
            }
            this.o1 = true;
        }
        qi2 qi2Var = this.h1;
        if (i2 != 5 && (findFocus = qi2Var.findFocus()) != null) {
            findFocus.clearFocus();
            bm.w1(findFocus);
        }
        if (i2 != 3) {
            ((po2) qi2Var.b).a(i);
        }
        if (i2 != 0) {
            oo2 oo2Var = (oo2) qi2Var.c;
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            oo2Var.n.l1 = i;
            float[] fArr = oo2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                if (f2 <= 0.5f) {
                    B = 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f);
                } else {
                    B = j07.B(1.0f, f2, 0.22f, 1.0f);
                }
                oo2Var.d = f - B;
                oo2Var.e = fArr[0] / 360.0f;
            }
            oo2Var.invalidate();
        }
        if (i2 != 1) {
            ko2 ko2Var = this.j1;
            ko2Var.c = Color.alpha(i) / 255.0f;
            ko2Var.a();
            ko2Var.invalidate();
        }
        so2 so2Var = (so2) qi2Var.d;
        so2Var.e = true;
        so2Var.a.b();
        so2Var.b.b();
        so2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = so2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(so2Var.f.l1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        so2Var.e = false;
    }
}
