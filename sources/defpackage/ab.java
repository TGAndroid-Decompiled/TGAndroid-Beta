package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class ab extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        int i;
        bb bbVar = (bb) view;
        if (gicVar.H == null) {
            bbVar.setAsShowMore((ib) gicVar.I);
            return;
        }
        int i2 = gicVar.A;
        String charSequence = gicVar.m.toString();
        View.OnClickListener onClickListener = gicVar.E;
        ib ibVar = (ib) gicVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i3 = ibVar.G;
        int i4 = ibVar.I;
        TextView textView = bbVar.b;
        textView.setTextColor(i4);
        int p1 = cyb.p1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(cyb.p1(0.6f, i4), mode));
        imageView2.setBackground(cyb.W(0, cyb.p1(0.15f, i4), bm.M(4.0f), bm.M(4.0f)));
        if (i2 == 0) {
            i = 2131232104;
        } else {
            i = 2131232364;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(cyb.p1(0.1f, ibVar.I));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new bb(context);
    }
}
