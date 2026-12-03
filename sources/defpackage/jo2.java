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
public final class jo2 extends ky0 {
    public static final int p1 = 0;
    public final hi2 h1;
    public final ImageView i1;
    public final bo2 j1;
    private Path k1;
    public int l1;
    public lv2 m1;
    public dy n1;
    public boolean o1;

    public jo2(Context context, rtb rtbVar) {
        super(1, rtbVar, context, true);
        this.k1 = new Path();
        H(-14342875);
        Drawable mutate = context.getResources().getDrawable(2131232748).mutate();
        this.q0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, ol.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setImageResource(2131232558);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(wtb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new rc1(this, context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231248);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(wtb.f0(1090519039, 1, -1));
        imageView2.setOnClickListener(new r91(this, (byte) 16));
        bo2 bo2Var = new bo2(this, context);
        this.j1 = bo2Var;
        bo2Var.c = 1.0f;
        bo2Var.a();
        bo2Var.invalidate();
        hi2 hi2Var = new hi2(context, (byte) 2);
        hi2Var.setOrientation(1);
        go2 go2Var = new go2(this, context);
        hi2Var.b = go2Var;
        go2Var.a(this.l1);
        hi2Var.c = new fo2(this, context);
        hi2Var.d = new io2(this, context);
        voc vocVar = new voc(context, this.H0);
        vocVar.setAdapter(new do2(hi2Var, (byte) 0));
        hi2Var.addView(vocVar, sye.l(1.0f, -1, 0));
        hi2Var.addView(bo2Var, sye.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, sye.o(28, 28));
        linearLayout2.addView(vocVar.k(8, false), sye.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, sye.o(28, 28));
        hi2Var.addView(linearLayout2, sye.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.h1 = hi2Var;
        linearLayout.addView(hi2Var, sye.o(-1, 0));
        ao2 ao2Var = new ao2(this, context, linearLayout);
        ao2Var.addView(linearLayout);
        this.N = ao2Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        lv2 lv2Var = this.m1;
        if (lv2Var != null) {
            lv2Var.accept(Integer.valueOf(this.l1));
        }
    }

    @Override
    public final void show() {
        dy dyVar = this.n1;
        boolean z = false;
        switch (dyVar.a) {
            case 6:
                if (((Bitmap) dyVar.c) != null) {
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
        hi2 hi2Var = this.h1;
        if (i2 != 5 && (findFocus = hi2Var.findFocus()) != null) {
            findFocus.clearFocus();
            ol.u1(findFocus);
        }
        if (i2 != 3) {
            ((go2) hi2Var.b).a(i);
        }
        if (i2 != 0) {
            fo2 fo2Var = (fo2) hi2Var.c;
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            fo2Var.n.l1 = i;
            float[] fArr = fo2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                if (f2 <= 0.5f) {
                    B = 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f);
                } else {
                    B = my6.B(1.0f, f2, 0.22f, 1.0f);
                }
                fo2Var.d = f - B;
                fo2Var.e = fArr[0] / 360.0f;
            }
            fo2Var.invalidate();
        }
        if (i2 != 1) {
            bo2 bo2Var = this.j1;
            bo2Var.c = Color.alpha(i) / 255.0f;
            bo2Var.a();
            bo2Var.invalidate();
        }
        io2 io2Var = (io2) hi2Var.d;
        io2Var.e = true;
        io2Var.a.b();
        io2Var.b.b();
        io2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = io2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(io2Var.f.l1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        io2Var.e = false;
    }
}
