package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class ab extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        int i;
        bb bbVar = (bb) view;
        if (sgcVar.H == null) {
            bbVar.setAsShowMore((ib) sgcVar.I);
            return;
        }
        int i2 = sgcVar.A;
        String charSequence = sgcVar.m.toString();
        View.OnClickListener onClickListener = sgcVar.E;
        ib ibVar = (ib) sgcVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i3 = ibVar.G;
        int i4 = ibVar.I;
        TextView textView = bbVar.b;
        textView.setTextColor(i4);
        int r1 = nwb.r1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(r1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(nwb.r1(0.6f, i4), mode));
        imageView2.setBackground(nwb.Z(0, nwb.r1(0.15f, i4), bm.M(4.0f), bm.M(4.0f)));
        if (i2 == 0) {
            i = 2131232104;
        } else {
            i = 2131232364;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(nwb.r1(0.1f, ibVar.I));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new bb(context);
    }
}
