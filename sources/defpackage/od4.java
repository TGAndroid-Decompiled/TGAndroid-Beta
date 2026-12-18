package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class od4 extends LinearLayout {
    public final ImageView a;
    public final mi6 b;
    public final mi6 c;

    public od4(int i, f6c f6cVar, Context context) {
        super(context);
        float f;
        float f2;
        setOrientation(0);
        if (i == 1) {
            f = 11.0f;
        } else {
            f = 32.0f;
        }
        int M = cm.M(f);
        int M2 = cm.M(i == 1 ? 11.0f : 32.0f);
        if (i == 1) {
            f2 = 8.0f;
        } else {
            f2 = 12.0f;
        }
        setPadding(M, 0, M2, cm.M(f2));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = j6c.A6;
        m7c.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, zdf.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        mi6 mi6Var = new mi6(context, null);
        this.b = mi6Var;
        mi6Var.setTypeface(cm.o());
        mi6Var.setTextSize(1, 14.0f);
        m7c.X(mi6Var, i2, f6cVar);
        int i3 = j6c.Rc;
        m7c.G(mi6Var, i3, f6cVar);
        linearLayout.addView(mi6Var, zdf.t(-1, -2, 7, 0, 0, 0, 3));
        mi6 mi6Var2 = new mi6(context, null);
        this.c = mi6Var2;
        mi6Var2.setTextSize(1, 14.0f);
        m7c.X(mi6Var2, j6c.t6, f6cVar);
        m7c.G(mi6Var2, i3, f6cVar);
        linearLayout.addView(mi6Var2, zdf.r(-1, -2, 7));
        addView(linearLayout, zdf.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
