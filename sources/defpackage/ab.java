package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class ab extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        int i;
        bb bbVar = (bb) view;
        if (zqcVar.H == null) {
            bbVar.setAsShowMore((ib) zqcVar.I);
            return;
        }
        int i2 = zqcVar.A;
        String charSequence = zqcVar.m.toString();
        View.OnClickListener onClickListener = zqcVar.E;
        ib ibVar = (ib) zqcVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i3 = ibVar.J;
        int i4 = ibVar.L;
        TextView textView = bbVar.b;
        textView.setTextColor(i4);
        int p1 = j6c.p1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(j6c.p1(0.6f, i4), mode));
        imageView2.setBackground(j6c.W(0, j6c.p1(0.15f, i4), cm.M(4.0f), cm.M(4.0f)));
        if (i2 == 0) {
            i = 2131232108;
        } else {
            i = 2131232368;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(j6c.p1(0.1f, ibVar.L));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new bb(context);
    }
}
