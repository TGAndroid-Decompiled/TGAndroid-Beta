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
public final class oja extends LinearLayout implements fwb {
    public final iwb a;
    public final zc0 b;
    public final lf0 c;
    public final qua d;
    public final TextView e;
    public final ImageView f;
    public final om h;
    public final om n;
    public int r;

    public oja(Context context, iwb iwbVar) {
        super(context);
        this.a = iwbVar;
        setOrientation(0);
        this.b = new zc0((iwb) null);
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(bm.M(14.0f));
        qua quaVar = new qua(context);
        this.d = quaVar;
        quaVar.setTextSize(15);
        quaVar.setTypeface(bm.o());
        lxb.W(quaVar, nwb.G6, iwbVar);
        this.h = new om(bm.M(24.0f), 7, quaVar, false);
        this.n = new om(bm.M(24.0f), 7, quaVar, false);
        quaVar.addOnAttachStateChangeListener(new id(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        lxb.X(textView, nwb.Hi, iwbVar);
        int M = bm.M(10.0f);
        int i = nwb.Di;
        ShapeDrawable b0 = nwb.b0(M, nwb.w0(i, iwbVar));
        hxb M2 = lxb.M(i);
        textView.setBackground(b0);
        lxb.j(textView, b0, M2, null, iwbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232069);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        lxb.s(imageView, nwb.m6, iwbVar, PorterDuff.Mode.SRC_IN);
        if (kh6.a0) {
            quaVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, k1f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, k1f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(quaVar, k1f.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(lf0Var, k1f.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        quaVar.setGravity(19);
        addView(lf0Var, k1f.t(28, 28, 19, 18, 0, 18, 0));
        addView(quaVar, k1f.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, k1f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, k1f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.oi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oja.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = nwb.G6;
        iwb iwbVar = this.a;
        int w0 = nwb.w0(i, iwbVar);
        qua quaVar = this.d;
        quaVar.setTextColor(w0);
        TextView textView = this.e;
        nwb.C1(nwb.w0(nwb.Di, iwbVar), textView.getBackground());
        textView.invalidate();
        int w02 = nwb.w0(nwb.m6, iwbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (w02 != i2 || imageView.getColorFilter() == null) {
            this.r = w02;
            imageView.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = nwb.oi;
        this.n.k(Integer.valueOf(nwb.w0(i3, iwbVar)));
        try {
            om omVar = this.h;
            if (omVar != null) {
                omVar.k(Integer.valueOf(nwb.w0(i3, iwbVar)));
                quaVar.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
