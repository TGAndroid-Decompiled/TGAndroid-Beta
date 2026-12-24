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
public final class mr2 extends i01 {
    public static final int s1 = 0;
    public final il2 k1;
    public final ImageView l1;
    public final dr2 m1;
    private Path n1;
    public int o1;
    public oy2 p1;
    public tz q1;
    public boolean r1;

    public mr2(Context context, h8c h8cVar) {
        super(1, h8cVar, context, true);
        this.n1 = new Path();
        F(-14342875);
        Drawable mutate = context.getResources().getDrawable(2131232760).mutate();
        this.t0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, cn.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setImageResource(2131232569);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(l8c.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new ve1(this, context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231251);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(l8c.d0(1090519039, 1, -1));
        imageView2.setOnClickListener(new z91(this, (byte) 18));
        dr2 dr2Var = new dr2(this, context);
        this.m1 = dr2Var;
        dr2Var.c = 1.0f;
        dr2Var.a();
        dr2Var.invalidate();
        il2 il2Var = new il2(context, (byte) 2);
        il2Var.setOrientation(1);
        ir2 ir2Var = new ir2(this, context);
        il2Var.b = ir2Var;
        ir2Var.a(this.o1);
        il2Var.c = new hr2(this, context);
        il2Var.d = new lr2(this, context);
        z5d z5dVar = new z5d(context, this.K0);
        z5dVar.setAdapter(new fr2(il2Var, (byte) 0));
        il2Var.addView(z5dVar, mgf.l(1.0f, -1, 0));
        il2Var.addView(dr2Var, mgf.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, mgf.o(28, 28));
        linearLayout2.addView(z5dVar.m(8, false), mgf.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, mgf.o(28, 28));
        il2Var.addView(linearLayout2, mgf.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.k1 = il2Var;
        linearLayout.addView(il2Var, mgf.o(-1, 0));
        cr2 cr2Var = new cr2(this, context, linearLayout);
        cr2Var.addView(linearLayout);
        this.Q = cr2Var;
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
        il2 il2Var = this.k1;
        if (i2 != 5 && (findFocus = il2Var.findFocus()) != null) {
            findFocus.clearFocus();
            cn.x1(findFocus);
        }
        if (i2 != 3) {
            ((ir2) il2Var.b).a(i);
        }
        if (i2 != 0) {
            hr2 hr2Var = (hr2) il2Var.c;
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            hr2Var.n.o1 = i;
            float[] fArr = hr2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                if (f2 <= 0.5f) {
                    d = 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f);
                } else {
                    d = dg9.d(1.0f, f2, 0.22f, 1.0f);
                }
                hr2Var.d = f - d;
                hr2Var.e = fArr[0] / 360.0f;
            }
            hr2Var.invalidate();
        }
        if (i2 != 1) {
            dr2 dr2Var = this.m1;
            dr2Var.c = Color.alpha(i) / 255.0f;
            dr2Var.a();
            dr2Var.invalidate();
        }
        lr2 lr2Var = (lr2) il2Var.d;
        lr2Var.e = true;
        lr2Var.a.b();
        lr2Var.b.b();
        lr2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = lr2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(lr2Var.f.o1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        lr2Var.e = false;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        oy2 oy2Var = this.p1;
        if (oy2Var != null) {
            oy2Var.accept(Integer.valueOf(this.o1));
        }
    }

    @Override
    public final void show() {
        tz tzVar = this.q1;
        boolean z = false;
        switch (tzVar.a) {
            case 6:
                if (((Bitmap) tzVar.c) != null) {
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
