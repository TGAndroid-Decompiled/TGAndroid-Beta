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
public final class uja extends LinearLayout implements tie {
    public final wie a;
    public final sd0 b;
    public final cg0 c;
    public final hua d;
    public final TextView e;
    public final ImageView f;
    public final an h;
    public final an n;
    public int r;

    public uja(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
        setOrientation(0);
        this.b = new sd0((wie) null);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(14.0f));
        hua huaVar = new hua(context);
        this.d = huaVar;
        huaVar.setTextSize(15);
        huaVar.setTypeface(nm.o());
        cke.W(huaVar, aje.A6, wieVar);
        this.h = new an(nm.M(24.0f), 7, huaVar, false);
        this.n = new an(nm.M(24.0f), 7, huaVar, false);
        huaVar.addOnAttachStateChangeListener(new ge(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(nm.M(6.66f), 0, nm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        cke.X(textView, aje.Bi, wieVar);
        int M = nm.M(10.0f);
        int i = aje.xi;
        ShapeDrawable Z = aje.Z(M, aje.u0(i, wieVar));
        yje M2 = cke.M(i);
        textView.setBackground(Z);
        cke.j(textView, Z, M2, null, wieVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232074);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cke.s(imageView, aje.g6, wieVar, PorterDuff.Mode.SRC_IN);
        if (ki6.a0) {
            huaVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, nqh.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, nqh.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(huaVar, nqh.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(cg0Var, nqh.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        huaVar.setGravity(19);
        addView(cg0Var, nqh.t(28, 28, 19, 18, 0, 18, 0));
        addView(huaVar, nqh.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, nqh.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, nqh.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.ii));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uja.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = aje.A6;
        wie wieVar = this.a;
        int u0 = aje.u0(i, wieVar);
        hua huaVar = this.d;
        huaVar.setTextColor(u0);
        TextView textView = this.e;
        aje.B1(aje.u0(aje.xi, wieVar), textView.getBackground());
        textView.invalidate();
        int u02 = aje.u0(aje.g6, wieVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = aje.ii;
        this.n.k(Integer.valueOf(aje.u0(i3, wieVar)));
        try {
            an anVar = this.h;
            if (anVar != null) {
                anVar.k(Integer.valueOf(aje.u0(i3, wieVar)));
                huaVar.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
