package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class ab extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        int i;
        bb bbVar = (bb) view;
        if (affVar.H == null) {
            bbVar.setAsShowMore((ib) affVar.I);
            return;
        }
        int i2 = affVar.A;
        String charSequence = affVar.m.toString();
        View.OnClickListener onClickListener = affVar.E;
        ib ibVar = (ib) affVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i3 = ibVar.J;
        int i4 = ibVar.L;
        TextView textView = bbVar.b;
        textView.setTextColor(i4);
        int q1 = ave.q1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(q1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(ave.q1(0.6f, i4), mode));
        imageView2.setBackground(ave.X(0, ave.q1(0.15f, i4), pm.M(4.0f), pm.M(4.0f)));
        if (i2 == 0) {
            i = 2131232109;
        } else {
            i = 2131232369;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(ave.q1(0.1f, ibVar.L));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new bb(context);
    }
}
