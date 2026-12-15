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
public final class rka extends LinearLayout implements oxb {
    public final rxb a;
    public final ad0 b;
    public final mf0 c;
    public final sva d;
    public final TextView e;
    public final ImageView f;
    public final om h;
    public final om n;
    public int r;

    public rka(Context context, rxb rxbVar) {
        super(context);
        this.a = rxbVar;
        setOrientation(0);
        this.b = new ad0((rxb) null);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(14.0f));
        sva svaVar = new sva(context);
        this.d = svaVar;
        svaVar.setTextSize(15);
        svaVar.setTypeface(bm.o());
        xyb.W(svaVar, vxb.A6, rxbVar);
        this.h = new om(bm.M(24.0f), 7, svaVar, false);
        this.n = new om(bm.M(24.0f), 7, svaVar, false);
        svaVar.addOnAttachStateChangeListener(new id(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        xyb.X(textView, vxb.Bi, rxbVar);
        int M = bm.M(10.0f);
        int i = vxb.xi;
        ShapeDrawable Y = vxb.Y(M, vxb.u0(i, rxbVar));
        tyb M2 = xyb.M(i);
        textView.setBackground(Y);
        xyb.j(textView, Y, M2, null, rxbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232069);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        xyb.s(imageView, vxb.g6, rxbVar, PorterDuff.Mode.SRC_IN);
        if (fi6.a0) {
            svaVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, x2f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, x2f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(svaVar, x2f.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(mf0Var, x2f.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        svaVar.setGravity(19);
        addView(mf0Var, x2f.t(28, 28, 19, 18, 0, 18, 0));
        addView(svaVar, x2f.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, x2f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, x2f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.ii));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rka.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = vxb.A6;
        rxb rxbVar = this.a;
        int u0 = vxb.u0(i, rxbVar);
        sva svaVar = this.d;
        svaVar.setTextColor(u0);
        TextView textView = this.e;
        vxb.A1(vxb.u0(vxb.xi, rxbVar), textView.getBackground());
        textView.invalidate();
        int u02 = vxb.u0(vxb.g6, rxbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = vxb.ii;
        this.n.k(Integer.valueOf(vxb.u0(i3, rxbVar)));
        try {
            om omVar = this.h;
            if (omVar != null) {
                omVar.k(Integer.valueOf(vxb.u0(i3, rxbVar)));
                svaVar.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
