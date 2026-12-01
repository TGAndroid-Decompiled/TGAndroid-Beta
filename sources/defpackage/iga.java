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
public final class iga extends LinearLayout implements ssb {
    public final vsb a;
    public final bc0 b;
    public final ne0 c;
    public final ara d;
    public final TextView e;
    public final ImageView f;
    public final tl h;
    public final tl n;
    public int r;

    public iga(Context context, vsb vsbVar) {
        super(context);
        this.a = vsbVar;
        setOrientation(0);
        this.b = new bc0((vsb) null);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(14.0f));
        ara araVar = new ara(context);
        this.d = araVar;
        araVar.setTextSize(15);
        araVar.setTypeface(gl.o());
        xtb.W(araVar, zsb.G6, vsbVar);
        this.h = new tl(gl.M(24.0f), 7, araVar, false);
        this.n = new tl(gl.M(24.0f), 7, araVar, false);
        araVar.addOnAttachStateChangeListener(new wc(this, (byte) 19));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(gl.M(6.66f), 0, gl.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        xtb.X(textView, zsb.Ji, vsbVar);
        int M = gl.M(10.0f);
        int i = zsb.Fi;
        ShapeDrawable b0 = zsb.b0(M, zsb.v0(i, vsbVar));
        ttb M2 = xtb.M(i);
        textView.setBackground(b0);
        xtb.j(textView, b0, M2, null, vsbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232067);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        xtb.s(imageView, zsb.m6, vsbVar, PorterDuff.Mode.SRC_IN);
        if (ue6.a0) {
            araVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, rxe.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, rxe.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(araVar, rxe.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(ne0Var, rxe.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        araVar.setGravity(19);
        addView(ne0Var, rxe.t(28, 28, 19, 18, 0, 18, 0));
        addView(araVar, rxe.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, rxe.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, rxe.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.qi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iga.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = zsb.G6;
        vsb vsbVar = this.a;
        int v0 = zsb.v0(i, vsbVar);
        ara araVar = this.d;
        araVar.setTextColor(v0);
        TextView textView = this.e;
        zsb.A1(zsb.v0(zsb.Fi, vsbVar), textView.getBackground());
        textView.invalidate();
        int v02 = zsb.v0(zsb.m6, vsbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (v02 != i2 || imageView.getColorFilter() == null) {
            this.r = v02;
            imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = zsb.qi;
        this.n.k(Integer.valueOf(zsb.v0(i3, vsbVar)));
        try {
            tl tlVar = this.h;
            if (tlVar != null) {
                tlVar.k(Integer.valueOf(zsb.v0(i3, vsbVar)));
                araVar.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
