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
public final class hja extends LinearLayout implements bwb {
    public final ewb a;
    public final zc0 b;
    public final lf0 c;
    public final kua d;
    public final TextView e;
    public final ImageView f;
    public final nm h;
    public final nm n;
    public int r;

    public hja(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
        setOrientation(0);
        this.b = new zc0((ewb) null);
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(am.M(14.0f));
        kua kuaVar = new kua(context);
        this.d = kuaVar;
        kuaVar.setTextSize(15);
        kuaVar.setTypeface(am.o());
        hxb.W(kuaVar, jwb.G6, ewbVar);
        this.h = new nm(am.M(24.0f), 7, kuaVar, false);
        this.n = new nm(am.M(24.0f), 7, kuaVar, false);
        kuaVar.addOnAttachStateChangeListener(new hd(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(am.M(6.66f), 0, am.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        hxb.X(textView, jwb.Hi, ewbVar);
        int M = am.M(10.0f);
        int i = jwb.Di;
        ShapeDrawable b0 = jwb.b0(M, jwb.w0(i, ewbVar));
        dxb M2 = hxb.M(i);
        textView.setBackground(b0);
        hxb.j(textView, b0, M2, null, ewbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232069);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hxb.s(imageView, jwb.m6, ewbVar, PorterDuff.Mode.SRC_IN);
        if (jh6.a0) {
            kuaVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, b1f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, b1f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(kuaVar, b1f.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(lf0Var, b1f.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        kuaVar.setGravity(19);
        addView(lf0Var, b1f.t(28, 28, 19, 18, 0, 18, 0));
        addView(kuaVar, b1f.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, b1f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, b1f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.oi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hja.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = jwb.G6;
        ewb ewbVar = this.a;
        int w0 = jwb.w0(i, ewbVar);
        kua kuaVar = this.d;
        kuaVar.setTextColor(w0);
        TextView textView = this.e;
        jwb.C1(jwb.w0(jwb.Di, ewbVar), textView.getBackground());
        textView.invalidate();
        int w02 = jwb.w0(jwb.m6, ewbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (w02 != i2 || imageView.getColorFilter() == null) {
            this.r = w02;
            imageView.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = jwb.oi;
        this.n.k(Integer.valueOf(jwb.w0(i3, ewbVar)));
        try {
            nm nmVar = this.h;
            if (nmVar != null) {
                nmVar.k(Integer.valueOf(jwb.w0(i3, ewbVar)));
                kuaVar.invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
