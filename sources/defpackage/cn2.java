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
public final class cn2 extends nx0 {
    public static final int t1 = 0;
    public final bh2 l1;
    public final ImageView m1;
    public final um2 n1;
    private Path o1;
    public int p1;
    public yt2 q1;
    public qx r1;
    public boolean s1;

    public cn2(Context context, trb trbVar) {
        super(1, trbVar, context, true);
        this.o1 = new Path();
        K(-14342875);
        Drawable mutate = context.getResources().getDrawable(2131232747).mutate();
        this.s0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, hl.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setImageResource(2131232557);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(xrb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new ub1(this, context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231248);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(xrb.f0(1090519039, 1, -1));
        imageView2.setOnClickListener(new t81(this, (byte) 16));
        um2 um2Var = new um2(this, context);
        this.n1 = um2Var;
        um2Var.c = 1.0f;
        um2Var.a();
        um2Var.invalidate();
        bh2 bh2Var = new bh2(context, (byte) 2);
        bh2Var.setOrientation(1);
        zm2 zm2Var = new zm2(this, context);
        bh2Var.b = zm2Var;
        zm2Var.a(this.p1);
        bh2Var.c = new ym2(this, context);
        bh2Var.d = new bn2(this, context);
        umc umcVar = new umc(context, this.J0);
        umcVar.setAdapter(new wm2(bh2Var, (byte) 0));
        bh2Var.addView(umcVar, rwe.l(1.0f, -1, 0));
        bh2Var.addView(um2Var, rwe.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, rwe.o(28, 28));
        linearLayout2.addView(umcVar.l(8, false), rwe.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, rwe.o(28, 28));
        bh2Var.addView(linearLayout2, rwe.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.l1 = bh2Var;
        linearLayout.addView(bh2Var, rwe.o(-1, 0));
        tm2 tm2Var = new tm2(this, context, linearLayout);
        tm2Var.addView(linearLayout);
        this.O = tm2Var;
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
        bh2 bh2Var = this.l1;
        if (i2 != 5 && (findFocus = bh2Var.findFocus()) != null) {
            findFocus.clearFocus();
            hl.u1(findFocus);
        }
        if (i2 != 3) {
            ((zm2) bh2Var.b).a(i);
        }
        if (i2 != 0) {
            ym2 ym2Var = (ym2) bh2Var.c;
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            ym2Var.n.p1 = i;
            float[] fArr = ym2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                if (f2 <= 0.5f) {
                    B = 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f);
                } else {
                    B = uv6.B(1.0f, f2, 0.22f, 1.0f);
                }
                ym2Var.d = f - B;
                ym2Var.e = fArr[0] / 360.0f;
            }
            ym2Var.invalidate();
        }
        if (i2 != 1) {
            um2 um2Var = this.n1;
            um2Var.c = Color.alpha(i) / 255.0f;
            um2Var.a();
            um2Var.invalidate();
        }
        bn2 bn2Var = (bn2) bh2Var.d;
        bn2Var.e = true;
        bn2Var.a.b();
        bn2Var.b.b();
        bn2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = bn2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(bn2Var.f.p1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        bn2Var.e = false;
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
