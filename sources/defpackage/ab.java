package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class ab extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        int i;
        bb bbVar = (bb) view;
        if (yrcVar.H == null) {
            bbVar.setAsShowMore((ib) yrcVar.I);
            return;
        }
        int i2 = yrcVar.A;
        String charSequence = yrcVar.m.toString();
        View.OnClickListener onClickListener = yrcVar.E;
        ib ibVar = (ib) yrcVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i3 = ibVar.J;
        int i4 = ibVar.L;
        TextView textView = bbVar.b;
        textView.setTextColor(i4);
        int q1 = d7c.q1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(q1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(d7c.q1(0.6f, i4), mode));
        imageView2.setBackground(d7c.X(0, d7c.q1(0.15f, i4), cn.M(4.0f), cn.M(4.0f)));
        if (i2 == 0) {
            i = 2131232109;
        } else {
            i = 2131232369;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(d7c.q1(0.1f, ibVar.L));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new bb(context);
    }
}
