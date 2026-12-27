package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class ab extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        int i;
        bb bbVar = (bb) view;
        if (lceVar.H == null) {
            bbVar.setAsShowMore((ib) lceVar.I);
            return;
        }
        int i2 = lceVar.A;
        String charSequence = lceVar.m.toString();
        View.OnClickListener onClickListener = lceVar.E;
        ib ibVar = (ib) lceVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i3 = ibVar.J;
        int i4 = ibVar.L;
        TextView textView = bbVar.b;
        textView.setTextColor(i4);
        int q1 = ord.q1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(q1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(ord.q1(0.6f, i4), mode));
        imageView2.setBackground(ord.X(0, ord.q1(0.15f, i4), an.M(4.0f), an.M(4.0f)));
        if (i2 == 0) {
            i = 2131232109;
        } else {
            i = 2131232369;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(ord.q1(0.1f, ibVar.L));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new bb(context);
    }
}
