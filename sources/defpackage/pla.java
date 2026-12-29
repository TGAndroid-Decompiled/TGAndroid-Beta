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
public final class pla extends LinearLayout implements rle {
    public final ule a;
    public final sd0 b;
    public final cg0 c;
    public final bwa d;
    public final TextView e;
    public final ImageView f;
    public final an h;
    public final an n;
    public int r;

    public pla(Context context, ule uleVar) {
        super(context);
        this.a = uleVar;
        setOrientation(0);
        this.b = new sd0((ule) null);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(14.0f));
        bwa bwaVar = new bwa(context);
        this.d = bwaVar;
        bwaVar.setTextSize(15);
        bwaVar.setTypeface(nm.o());
        ane.W(bwaVar, yle.A6, uleVar);
        this.h = new an(nm.M(24.0f), 7, bwaVar, false);
        this.n = new an(nm.M(24.0f), 7, bwaVar, false);
        bwaVar.addOnAttachStateChangeListener(new ge(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(nm.M(6.66f), 0, nm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        ane.X(textView, yle.Bi, uleVar);
        int M = nm.M(10.0f);
        int i = yle.xi;
        ShapeDrawable Z = yle.Z(M, yle.u0(i, uleVar));
        wme M2 = ane.M(i);
        textView.setBackground(Z);
        ane.j(textView, Z, M2, null, uleVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232074);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ane.s(imageView, yle.g6, uleVar, PorterDuff.Mode.SRC_IN);
        if (fj6.a0) {
            bwaVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, euh.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, euh.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(bwaVar, euh.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(cg0Var, euh.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        bwaVar.setGravity(19);
        addView(cg0Var, euh.t(28, 28, 19, 18, 0, 18, 0));
        addView(bwaVar, euh.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, euh.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, euh.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.ii));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pla.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = yle.A6;
        ule uleVar = this.a;
        int u0 = yle.u0(i, uleVar);
        bwa bwaVar = this.d;
        bwaVar.setTextColor(u0);
        TextView textView = this.e;
        yle.B1(yle.u0(yle.xi, uleVar), textView.getBackground());
        textView.invalidate();
        int u02 = yle.u0(yle.g6, uleVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = yle.ii;
        this.n.k(Integer.valueOf(yle.u0(i3, uleVar)));
        try {
            an anVar = this.h;
            if (anVar != null) {
                anVar.k(Integer.valueOf(yle.u0(i3, uleVar)));
                bwaVar.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
