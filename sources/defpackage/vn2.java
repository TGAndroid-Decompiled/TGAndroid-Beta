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
public final class vn2 extends yx0 {
    public static final int p1 = 0;
    public final uh2 h1;
    public final ImageView i1;
    public final nn2 j1;
    private Path k1;
    public int l1;
    public su2 m1;
    public px n1;
    public boolean o1;

    public vn2(Context context, vsb vsbVar) {
        super(1, vsbVar, context, true);
        this.k1 = new Path();
        H(-14342875);
        Drawable mutate = context.getResources().getDrawable(2131232747).mutate();
        this.q0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, gl.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setImageResource(2131232557);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(zsb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new fc1(this, context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231248);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(zsb.f0(1090519039, 1, -1));
        imageView2.setOnClickListener(new f91(this, (byte) 16));
        nn2 nn2Var = new nn2(this, context);
        this.j1 = nn2Var;
        nn2Var.c = 1.0f;
        nn2Var.a();
        nn2Var.invalidate();
        uh2 uh2Var = new uh2(context, (byte) 2);
        uh2Var.setOrientation(1);
        sn2 sn2Var = new sn2(this, context);
        uh2Var.b = sn2Var;
        sn2Var.a(this.l1);
        uh2Var.c = new rn2(this, context);
        uh2Var.d = new un2(this, context);
        unc uncVar = new unc(context, this.H0);
        uncVar.setAdapter(new pn2(uh2Var, (byte) 0));
        uh2Var.addView(uncVar, rxe.l(1.0f, -1, 0));
        uh2Var.addView(nn2Var, rxe.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, rxe.o(28, 28));
        linearLayout2.addView(uncVar.k(8, false), rxe.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, rxe.o(28, 28));
        uh2Var.addView(linearLayout2, rxe.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.h1 = uh2Var;
        linearLayout.addView(uh2Var, rxe.o(-1, 0));
        mn2 mn2Var = new mn2(this, context, linearLayout);
        mn2Var.addView(linearLayout);
        this.N = mn2Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        su2 su2Var = this.m1;
        if (su2Var != null) {
            su2Var.accept(Integer.valueOf(this.l1));
        }
    }

    @Override
    public final void show() {
        px pxVar = this.n1;
        boolean z = false;
        switch (pxVar.a) {
            case 6:
                if (((Bitmap) pxVar.c) != null) {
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
        uh2 uh2Var = this.h1;
        if (i2 != 5 && (findFocus = uh2Var.findFocus()) != null) {
            findFocus.clearFocus();
            gl.u1(findFocus);
        }
        if (i2 != 3) {
            ((sn2) uh2Var.b).a(i);
        }
        if (i2 != 0) {
            rn2 rn2Var = (rn2) uh2Var.c;
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            rn2Var.n.l1 = i;
            float[] fArr = rn2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                if (f2 <= 0.5f) {
                    B = 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f);
                } else {
                    B = rw6.B(1.0f, f2, 0.22f, 1.0f);
                }
                rn2Var.d = f - B;
                rn2Var.e = fArr[0] / 360.0f;
            }
            rn2Var.invalidate();
        }
        if (i2 != 1) {
            nn2 nn2Var = this.j1;
            nn2Var.c = Color.alpha(i) / 255.0f;
            nn2Var.a();
            nn2Var.invalidate();
        }
        un2 un2Var = (un2) uh2Var.d;
        un2Var.e = true;
        un2Var.a.b();
        un2Var.b.b();
        un2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = un2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(un2Var.f.l1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        un2Var.e = false;
    }
}
