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
public final class tia extends LinearLayout implements kvb {
    public final nvb a;
    public final uc0 b;
    public final gf0 c;
    public final tta d;
    public final TextView e;
    public final ImageView f;
    public final hm h;
    public final hm n;
    public int r;

    public tia(Context context, nvb nvbVar) {
        super(context);
        this.a = nvbVar;
        setOrientation(0);
        this.b = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(14.0f));
        tta ttaVar = new tta(context);
        this.d = ttaVar;
        ttaVar.setTextSize(15);
        ttaVar.setTypeface(ul.o());
        qwb.W(ttaVar, svb.G6, nvbVar);
        this.h = new hm(ul.M(24.0f), 7, ttaVar, false);
        this.n = new hm(ul.M(24.0f), 7, ttaVar, false);
        ttaVar.addOnAttachStateChangeListener(new jd(this, (byte) 19));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(ul.M(6.66f), 0, ul.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        qwb.X(textView, svb.Hi, nvbVar);
        int M = ul.M(10.0f);
        int i = svb.Di;
        ShapeDrawable b0 = svb.b0(M, svb.w0(i, nvbVar));
        mwb M2 = qwb.M(i);
        textView.setBackground(b0);
        qwb.j(textView, b0, M2, null, nvbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232067);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qwb.s(imageView, svb.m6, nvbVar, PorterDuff.Mode.SRC_IN);
        if (fg6.a0) {
            ttaVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, n0f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, n0f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(ttaVar, n0f.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(gf0Var, n0f.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        ttaVar.setGravity(19);
        addView(gf0Var, n0f.t(28, 28, 19, 18, 0, 18, 0));
        addView(ttaVar, n0f.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, n0f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, n0f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.oi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tia.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = svb.G6;
        nvb nvbVar = this.a;
        int w0 = svb.w0(i, nvbVar);
        tta ttaVar = this.d;
        ttaVar.setTextColor(w0);
        TextView textView = this.e;
        svb.C1(svb.w0(svb.Di, nvbVar), textView.getBackground());
        textView.invalidate();
        int w02 = svb.w0(svb.m6, nvbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (w02 != i2 || imageView.getColorFilter() == null) {
            this.r = w02;
            imageView.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = svb.oi;
        this.n.k(Integer.valueOf(svb.w0(i3, nvbVar)));
        try {
            hm hmVar = this.h;
            if (hmVar != null) {
                hmVar.k(Integer.valueOf(svb.w0(i3, nvbVar)));
                ttaVar.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
