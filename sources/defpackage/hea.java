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
public final class hea extends LinearLayout implements tqb {
    public final wqb a;
    public final rc0 b;
    public final df0 c;
    public final yoa d;
    public final TextView e;
    public final ImageView f;
    public final um h;
    public final um n;
    public int r;

    public hea(Context context, wqb wqbVar) {
        super(context);
        this.a = wqbVar;
        setOrientation(0);
        this.b = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(14.0f));
        yoa yoaVar = new yoa(context);
        this.d = yoaVar;
        yoaVar.setTextSize(15);
        yoaVar.setTypeface(hm.o());
        asb.W(yoaVar, brb.G6, wqbVar);
        this.h = new um(hm.L(24.0f), 7, yoaVar, false);
        this.n = new um(hm.L(24.0f), 7, yoaVar, false);
        yoaVar.addOnAttachStateChangeListener(new xd(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(hm.L(6.66f), 0, hm.L(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        asb.X(textView, brb.Ji, wqbVar);
        int L = hm.L(10.0f);
        int i = brb.Fi;
        ShapeDrawable b0 = brb.b0(L, brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        textView.setBackground(b0);
        asb.j(textView, b0, M, null, wqbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232065);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(imageView, brb.m6, wqbVar, PorterDuff.Mode.SRC_IN);
        if (nd6.a0) {
            yoaVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, dve.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, dve.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(yoaVar, dve.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(df0Var, dve.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        yoaVar.setGravity(19);
        addView(df0Var, dve.t(28, 28, 19, 18, 0, 18, 0));
        addView(yoaVar, dve.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, dve.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, dve.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.qi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hea.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = brb.G6;
        wqb wqbVar = this.a;
        int v0 = brb.v0(i, wqbVar);
        yoa yoaVar = this.d;
        yoaVar.setTextColor(v0);
        TextView textView = this.e;
        brb.A1(brb.v0(brb.Fi, wqbVar), textView.getBackground());
        textView.invalidate();
        int v02 = brb.v0(brb.m6, wqbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (v02 != i2 || imageView.getColorFilter() == null) {
            this.r = v02;
            imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = brb.qi;
        this.n.k(Integer.valueOf(brb.v0(i3, wqbVar)));
        try {
            um umVar = this.h;
            if (umVar != null) {
                umVar.k(Integer.valueOf(brb.v0(i3, wqbVar)));
                yoaVar.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
