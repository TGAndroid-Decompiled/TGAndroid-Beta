package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class ab extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        int i;
        bb bbVar = (bb) view;
        if (zhcVar.H == null) {
            bbVar.setAsShowMore((ib) zhcVar.I);
            return;
        }
        int i2 = zhcVar.A;
        String charSequence = zhcVar.m.toString();
        View.OnClickListener onClickListener = zhcVar.E;
        ib ibVar = (ib) zhcVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i3 = ibVar.G;
        int i4 = ibVar.I;
        TextView textView = bbVar.b;
        textView.setTextColor(i4);
        int p1 = vxb.p1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(vxb.p1(0.6f, i4), mode));
        imageView2.setBackground(vxb.W(0, vxb.p1(0.15f, i4), bm.M(4.0f), bm.M(4.0f)));
        if (i2 == 0) {
            i = 2131232104;
        } else {
            i = 2131232364;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(vxb.p1(0.1f, ibVar.I));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new bb(context);
    }
}
