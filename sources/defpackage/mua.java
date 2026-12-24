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
public final class mua extends LinearLayout implements e8c {
    public final h8c a;
    public final le0 b;
    public final yg0 c;
    public final p5b d;
    public final TextView e;
    public final ImageView f;
    public final pn h;
    public final pn n;
    public int r;

    public mua(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        setOrientation(0);
        this.b = new le0((h8c) null);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(14.0f));
        p5b p5bVar = new p5b(context);
        this.d = p5bVar;
        p5bVar.setTextSize(15);
        p5bVar.setTypeface(cn.o());
        n9c.W(p5bVar, l8c.A6, h8cVar);
        this.h = new pn(cn.M(24.0f), 7, p5bVar, false);
        this.n = new pn(cn.M(24.0f), 7, p5bVar, false);
        p5bVar.addOnAttachStateChangeListener(new ke(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(cn.M(6.66f), 0, cn.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        n9c.X(textView, l8c.Bi, h8cVar);
        int M = cn.M(10.0f);
        int i = l8c.xi;
        ShapeDrawable Z = l8c.Z(M, l8c.u0(i, h8cVar));
        j9c M2 = n9c.M(i);
        textView.setBackground(Z);
        n9c.j(textView, Z, M2, null, h8cVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232074);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        n9c.s(imageView, l8c.g6, h8cVar, PorterDuff.Mode.SRC_IN);
        if (xo6.a0) {
            p5bVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, mgf.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, mgf.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(p5bVar, mgf.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(yg0Var, mgf.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        p5bVar.setGravity(19);
        addView(yg0Var, mgf.t(28, 28, 19, 18, 0, 18, 0));
        addView(p5bVar, mgf.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, mgf.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, mgf.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.ii));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mua.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = l8c.A6;
        h8c h8cVar = this.a;
        int u0 = l8c.u0(i, h8cVar);
        p5b p5bVar = this.d;
        p5bVar.setTextColor(u0);
        TextView textView = this.e;
        l8c.B1(l8c.u0(l8c.xi, h8cVar), textView.getBackground());
        textView.invalidate();
        int u02 = l8c.u0(l8c.g6, h8cVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = l8c.ii;
        this.n.k(Integer.valueOf(l8c.u0(i3, h8cVar)));
        try {
            pn pnVar = this.h;
            if (pnVar != null) {
                pnVar.k(Integer.valueOf(l8c.u0(i3, h8cVar)));
                p5bVar.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
