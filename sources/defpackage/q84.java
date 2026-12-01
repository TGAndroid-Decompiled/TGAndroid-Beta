package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class q84 extends LinearLayout {
    public final ImageView a;
    public final t96 b;
    public final t96 c;

    public q84(int i, atb atbVar, Context context) {
        super(context);
        float f;
        float f2;
        setOrientation(0);
        if (i == 1) {
            f = 11.0f;
        } else {
            f = 32.0f;
        }
        int M = gl.M(f);
        int M2 = gl.M(i == 1 ? 11.0f : 32.0f);
        if (i == 1) {
            f2 = 8.0f;
        } else {
            f2 = 12.0f;
        }
        setPadding(M, 0, M2, gl.M(f2));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = etb.G6;
        cub.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, vxe.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        t96 t96Var = new t96(context, null);
        this.b = t96Var;
        t96Var.setTypeface(gl.o());
        t96Var.setTextSize(1, 14.0f);
        cub.X(t96Var, i2, atbVar);
        int i3 = etb.Xc;
        cub.G(t96Var, i3, atbVar);
        linearLayout.addView(t96Var, vxe.t(-1, -2, 7, 0, 0, 0, 3));
        t96 t96Var2 = new t96(context, null);
        this.c = t96Var2;
        t96Var2.setTextSize(1, 14.0f);
        cub.X(t96Var2, etb.z6, atbVar);
        cub.G(t96Var2, i3, atbVar);
        linearLayout.addView(t96Var2, vxe.r(-1, -2, 7));
        addView(linearLayout, vxe.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.a.setImageResource(i);
        this.b.setText(charSequence);
        this.c.setText(charSequence2);
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
