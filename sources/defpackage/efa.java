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
public final class efa extends LinearLayout implements tue {
    public final wue a;
    public final nd0 b;
    public final wf0 c;
    public final kpa d;
    public final TextView e;
    public final ImageView f;
    public final cn h;
    public final cn n;
    public int r;

    public efa(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
        setOrientation(0);
        this.b = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(14.0f));
        kpa kpaVar = new kpa(context);
        this.d = kpaVar;
        kpaVar.setTextSize(15);
        kpaVar.setTypeface(pm.o());
        bwe.W(kpaVar, ave.A6, wueVar);
        this.h = new cn(pm.M(24.0f), 7, kpaVar, false);
        this.n = new cn(pm.M(24.0f), 7, kpaVar, false);
        kpaVar.addOnAttachStateChangeListener(new ie(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(pm.M(6.66f), 0, pm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        bwe.X(textView, ave.Bi, wueVar);
        int M = pm.M(10.0f);
        int i = ave.xi;
        ShapeDrawable Z = ave.Z(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        textView.setBackground(Z);
        bwe.j(textView, Z, M2, null, wueVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232074);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.g6, wueVar, PorterDuff.Mode.SRC_IN);
        if (rf6.a0) {
            kpaVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, g2i.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, g2i.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(kpaVar, g2i.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(wf0Var, g2i.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        kpaVar.setGravity(19);
        addView(wf0Var, g2i.t(28, 28, 19, 18, 0, 18, 0));
        addView(kpaVar, g2i.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, g2i.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, g2i.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.ii));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.efa.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = ave.A6;
        wue wueVar = this.a;
        int u0 = ave.u0(i, wueVar);
        kpa kpaVar = this.d;
        kpaVar.setTextColor(u0);
        TextView textView = this.e;
        ave.B1(ave.u0(ave.xi, wueVar), textView.getBackground());
        textView.invalidate();
        int u02 = ave.u0(ave.g6, wueVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = ave.ii;
        this.n.k(Integer.valueOf(ave.u0(i3, wueVar)));
        try {
            cn cnVar = this.h;
            if (cnVar != null) {
                cnVar.k(Integer.valueOf(ave.u0(i3, wueVar)));
                kpaVar.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
