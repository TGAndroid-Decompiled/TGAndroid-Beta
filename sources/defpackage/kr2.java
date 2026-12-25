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
public final class kr2 extends h01 {
    public static final int s1 = 0;
    public final gl2 k1;
    public final ImageView l1;
    public final br2 m1;
    private Path n1;
    public int o1;
    public my2 p1;
    public tz q1;
    public boolean r1;

    public kr2(Context context, z6c z6cVar) {
        super(1, z6cVar, context, true);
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
        imageView.setBackground(d7c.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new te1(this, context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231251);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(d7c.d0(1090519039, 1, -1));
        imageView2.setOnClickListener(new x91(this, (byte) 18));
        br2 br2Var = new br2(this, context);
        this.m1 = br2Var;
        br2Var.c = 1.0f;
        br2Var.a();
        br2Var.invalidate();
        gl2 gl2Var = new gl2(context, (byte) 2);
        gl2Var.setOrientation(1);
        gr2 gr2Var = new gr2(this, context);
        gl2Var.b = gr2Var;
        gr2Var.a(this.o1);
        gl2Var.c = new fr2(this, context);
        gl2Var.d = new jr2(this, context);
        o4d o4dVar = new o4d(context, this.K0);
        o4dVar.setAdapter(new dr2(gl2Var, (byte) 0));
        gl2Var.addView(o4dVar, eff.l(1.0f, -1, 0));
        gl2Var.addView(br2Var, eff.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, eff.o(28, 28));
        linearLayout2.addView(o4dVar.m(8, false), eff.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, eff.o(28, 28));
        gl2Var.addView(linearLayout2, eff.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.k1 = gl2Var;
        linearLayout.addView(gl2Var, eff.o(-1, 0));
        ar2 ar2Var = new ar2(this, context, linearLayout);
        ar2Var.addView(linearLayout);
        this.Q = ar2Var;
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
        gl2 gl2Var = this.k1;
        if (i2 != 5 && (findFocus = gl2Var.findFocus()) != null) {
            findFocus.clearFocus();
            cn.x1(findFocus);
        }
        if (i2 != 3) {
            ((gr2) gl2Var.b).a(i);
        }
        if (i2 != 0) {
            fr2 fr2Var = (fr2) gl2Var.c;
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            fr2Var.n.o1 = i;
            float[] fArr = fr2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                if (f2 <= 0.5f) {
                    d = 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f);
                } else {
                    d = hd9.d(1.0f, f2, 0.22f, 1.0f);
                }
                fr2Var.d = f - d;
                fr2Var.e = fArr[0] / 360.0f;
            }
            fr2Var.invalidate();
        }
        if (i2 != 1) {
            br2 br2Var = this.m1;
            br2Var.c = Color.alpha(i) / 255.0f;
            br2Var.a();
            br2Var.invalidate();
        }
        jr2 jr2Var = (jr2) gl2Var.d;
        jr2Var.e = true;
        jr2Var.a.b();
        jr2Var.b.b();
        jr2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = jr2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(jr2Var.f.o1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        jr2Var.e = false;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        my2 my2Var = this.p1;
        if (my2Var != null) {
            my2Var.accept(Integer.valueOf(this.o1));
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
