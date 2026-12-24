package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class ab extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        int i;
        bb bbVar = (bb) view;
        if (htcVar.H == null) {
            bbVar.setAsShowMore((ib) htcVar.I);
            return;
        }
        int i2 = htcVar.A;
        String charSequence = htcVar.m.toString();
        View.OnClickListener onClickListener = htcVar.E;
        ib ibVar = (ib) htcVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i3 = ibVar.J;
        int i4 = ibVar.L;
        TextView textView = bbVar.b;
        textView.setTextColor(i4);
        int q1 = l8c.q1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(q1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(l8c.q1(0.6f, i4), mode));
        imageView2.setBackground(l8c.X(0, l8c.q1(0.15f, i4), cn.M(4.0f), cn.M(4.0f)));
        if (i2 == 0) {
            i = 2131232109;
        } else {
            i = 2131232369;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(l8c.q1(0.1f, ibVar.L));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new bb(context);
    }
}
