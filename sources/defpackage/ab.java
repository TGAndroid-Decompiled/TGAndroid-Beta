package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class ab extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        int i;
        bb bbVar = (bb) view;
        if (ykcVar.H == null) {
            bbVar.setAsShowMore((ib) ykcVar.I);
            return;
        }
        int i2 = ykcVar.A;
        String charSequence = ykcVar.m.toString();
        View.OnClickListener onClickListener = ykcVar.E;
        ib ibVar = (ib) ykcVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i3 = ibVar.G;
        int i4 = ibVar.I;
        TextView textView = bbVar.b;
        textView.setTextColor(i4);
        int p1 = p0c.p1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(p0c.p1(0.6f, i4), mode));
        imageView2.setBackground(p0c.X(0, p0c.p1(0.15f, i4), bm.M(4.0f), bm.M(4.0f)));
        if (i2 == 0) {
            i = 2131232108;
        } else {
            i = 2131232368;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(p0c.p1(0.1f, ibVar.I));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new bb(context);
    }
}
