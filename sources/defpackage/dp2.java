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
public final class dp2 extends ry0 {
    public static final int p1 = 0;
    public final cj2 h1;
    public final ImageView i1;
    public final uo2 j1;
    private Path k1;
    public int l1;
    public dw2 m1;
    public oy n1;
    public boolean o1;

    public dp2(Context context, k0c k0cVar) {
        super(1, k0cVar, context, true);
        this.k1 = new Path();
        G(-14342875);
        Drawable mutate = context.getResources().getDrawable(2131232759).mutate();
        this.q0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, bm.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setImageResource(2131232568);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(p0c.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new cd1(this, context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231250);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(p0c.d0(1090519039, 1, -1));
        imageView2.setOnClickListener(new u81(this, (byte) 17));
        uo2 uo2Var = new uo2(this, context);
        this.j1 = uo2Var;
        uo2Var.c = 1.0f;
        uo2Var.a();
        uo2Var.invalidate();
        cj2 cj2Var = new cj2(context, (byte) 2);
        cj2Var.setOrientation(1);
        zo2 zo2Var = new zo2(this, context);
        cj2Var.b = zo2Var;
        zo2Var.a(this.l1);
        cj2Var.c = new yo2(this, context);
        cj2Var.d = new cp2(this, context);
        owc owcVar = new owc(context, this.H0);
        owcVar.setAdapter(new wo2(cj2Var, (byte) 0));
        cj2Var.addView(owcVar, n6f.l(1.0f, -1, 0));
        cj2Var.addView(uo2Var, n6f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, n6f.o(28, 28));
        linearLayout2.addView(owcVar.n(8, false), n6f.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, n6f.o(28, 28));
        cj2Var.addView(linearLayout2, n6f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.h1 = cj2Var;
        linearLayout.addView(cj2Var, n6f.o(-1, 0));
        to2 to2Var = new to2(this, context, linearLayout);
        to2Var.addView(linearLayout);
        this.N = to2Var;
    }

    public final void A0(int i, int i2) {
        boolean z;
        float z2;
        View findFocus;
        if (!this.o1) {
            if (i2 != 2) {
                return;
            }
            this.o1 = true;
        }
        cj2 cj2Var = this.h1;
        if (i2 != 5 && (findFocus = cj2Var.findFocus()) != null) {
            findFocus.clearFocus();
            bm.x1(findFocus);
        }
        if (i2 != 3) {
            ((zo2) cj2Var.b).a(i);
        }
        if (i2 != 0) {
            yo2 yo2Var = (yo2) cj2Var.c;
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            yo2Var.n.l1 = i;
            float[] fArr = yo2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                if (f2 <= 0.5f) {
                    z2 = 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f);
                } else {
                    z2 = j47.z(1.0f, f2, 0.22f, 1.0f);
                }
                yo2Var.d = f - z2;
                yo2Var.e = fArr[0] / 360.0f;
            }
            yo2Var.invalidate();
        }
        if (i2 != 1) {
            uo2 uo2Var = this.j1;
            uo2Var.c = Color.alpha(i) / 255.0f;
            uo2Var.a();
            uo2Var.invalidate();
        }
        cp2 cp2Var = (cp2) cj2Var.d;
        cp2Var.e = true;
        cp2Var.a.b();
        cp2Var.b.b();
        cp2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = cp2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(cp2Var.f.l1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        cp2Var.e = false;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        dw2 dw2Var = this.m1;
        if (dw2Var != null) {
            dw2Var.accept(Integer.valueOf(this.l1));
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
}
