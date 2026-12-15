package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class uka extends LinearLayout implements vxb {
    public final yxb a;
    public final ad0 b;
    public final mf0 c;
    public final vva d;
    public final TextView e;
    public final ImageView f;
    public final om h;
    public final om n;
    public int r;

    public uka(Context context, yxb yxbVar) {
        super(context);
        this.a = yxbVar;
        setOrientation(0);
        this.b = new ad0((yxb) null);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(14.0f));
        vva vvaVar = new vva(context);
        this.d = vvaVar;
        vvaVar.setTextSize(15);
        vvaVar.setTypeface(bm.o());
        ezb.W(vvaVar, cyb.A6, yxbVar);
        this.h = new om(bm.M(24.0f), 7, vvaVar, false);
        this.n = new om(bm.M(24.0f), 7, vvaVar, false);
        vvaVar.addOnAttachStateChangeListener(new id(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        ezb.X(textView, cyb.Bi, yxbVar);
        int M = bm.M(10.0f);
        int i = cyb.xi;
        ShapeDrawable Y = cyb.Y(M, cyb.u0(i, yxbVar));
        azb M2 = ezb.M(i);
        textView.setBackground(Y);
        ezb.j(textView, Y, M2, null, yxbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232069);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ezb.s(imageView, cyb.g6, yxbVar, PorterDuff.Mode.SRC_IN);
        if (hi6.a0) {
            vvaVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, h3f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, h3f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(vvaVar, h3f.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(mf0Var, h3f.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        vvaVar.setGravity(19);
        addView(mf0Var, h3f.t(28, 28, 19, 18, 0, 18, 0));
        addView(vvaVar, h3f.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, h3f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, h3f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.ii));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uka.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = cyb.A6;
        yxb yxbVar = this.a;
        int u0 = cyb.u0(i, yxbVar);
        vva vvaVar = this.d;
        vvaVar.setTextColor(u0);
        TextView textView = this.e;
        cyb.A1(cyb.u0(cyb.xi, yxbVar), textView.getBackground());
        textView.invalidate();
        int u02 = cyb.u0(cyb.g6, yxbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = cyb.ii;
        this.n.k(Integer.valueOf(cyb.u0(i3, yxbVar)));
        try {
            om omVar = this.h;
            if (omVar != null) {
                omVar.k(Integer.valueOf(cyb.u0(i3, yxbVar)));
                vvaVar.invalidate();
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
