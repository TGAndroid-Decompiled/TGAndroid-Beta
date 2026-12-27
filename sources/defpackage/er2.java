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
public final class er2 extends d01 {
    public static final int s1 = 0;
    public final zk2 k1;
    public final ImageView l1;
    public final vq2 m1;
    private Path n1;
    public int o1;
    public gy2 p1;
    public rz q1;
    public boolean r1;

    public er2(Context context, krd krdVar) {
        super(1, krdVar, context, true);
        this.n1 = new Path();
        E(-14342875);
        Drawable mutate = context.getResources().getDrawable(2131232760).mutate();
        this.t0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, an.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setImageResource(2131232569);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(ord.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new pe1(this, context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231251);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(ord.d0(1090519039, 1, -1));
        imageView2.setOnClickListener(new t91(this, (byte) 18));
        vq2 vq2Var = new vq2(this, context);
        this.m1 = vq2Var;
        vq2Var.c = 1.0f;
        vq2Var.a();
        vq2Var.invalidate();
        zk2 zk2Var = new zk2(context, (byte) 2);
        zk2Var.setOrientation(1);
        ar2 ar2Var = new ar2(this, context);
        zk2Var.b = ar2Var;
        ar2Var.a(this.o1);
        zk2Var.c = new zq2(this, context);
        zk2Var.d = new dr2(this, context);
        fpe fpeVar = new fpe(context, this.K0);
        fpeVar.setAdapter(new xq2(zk2Var, (byte) 0));
        zk2Var.addView(fpeVar, tzg.l(1.0f, -1, 0));
        zk2Var.addView(vq2Var, tzg.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, tzg.o(28, 28));
        linearLayout2.addView(fpeVar.k(8, false), tzg.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, tzg.o(28, 28));
        zk2Var.addView(linearLayout2, tzg.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.k1 = zk2Var;
        linearLayout.addView(zk2Var, tzg.o(-1, 0));
        uq2 uq2Var = new uq2(this, context, linearLayout);
        uq2Var.addView(linearLayout);
        this.Q = uq2Var;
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
        zk2 zk2Var = this.k1;
        if (i2 != 5 && (findFocus = zk2Var.findFocus()) != null) {
            findFocus.clearFocus();
            an.x1(findFocus);
        }
        if (i2 != 3) {
            ((ar2) zk2Var.b).a(i);
        }
        if (i2 != 0) {
            zq2 zq2Var = (zq2) zk2Var.c;
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            zq2Var.n.o1 = i;
            float[] fArr = zq2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                if (f2 <= 0.5f) {
                    d = 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f);
                } else {
                    d = de9.d(1.0f, f2, 0.22f, 1.0f);
                }
                zq2Var.d = f - d;
                zq2Var.e = fArr[0] / 360.0f;
            }
            zq2Var.invalidate();
        }
        if (i2 != 1) {
            vq2 vq2Var = this.m1;
            vq2Var.c = Color.alpha(i) / 255.0f;
            vq2Var.a();
            vq2Var.invalidate();
        }
        dr2 dr2Var = (dr2) zk2Var.d;
        dr2Var.e = true;
        dr2Var.a.b();
        dr2Var.b.b();
        dr2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = dr2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(dr2Var.f.o1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        dr2Var.e = false;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        gy2 gy2Var = this.p1;
        if (gy2Var != null) {
            gy2Var.accept(Integer.valueOf(this.o1));
        }
    }

    @Override
    public final void show() {
        rz rzVar = this.q1;
        boolean z = false;
        switch (rzVar.a) {
            case 6:
                if (((Bitmap) rzVar.c) != null) {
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
