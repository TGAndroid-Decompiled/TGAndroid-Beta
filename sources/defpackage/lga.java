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
public final class lga extends LinearLayout implements vsb {
    public final ysb a;
    public final bc0 b;
    public final ne0 c;
    public final dra d;
    public final TextView e;
    public final ImageView f;
    public final tl h;
    public final tl n;
    public int r;

    public lga(Context context, ysb ysbVar) {
        super(context);
        this.a = ysbVar;
        setOrientation(0);
        this.b = new bc0((ysb) null);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(14.0f));
        dra draVar = new dra(context);
        this.d = draVar;
        draVar.setTextSize(15);
        draVar.setTypeface(gl.o());
        aub.W(draVar, ctb.G6, ysbVar);
        this.h = new tl(gl.M(24.0f), 7, draVar, false);
        this.n = new tl(gl.M(24.0f), 7, draVar, false);
        draVar.addOnAttachStateChangeListener(new wc(this, (byte) 19));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(gl.M(6.66f), 0, gl.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        aub.X(textView, ctb.Ji, ysbVar);
        int M = gl.M(10.0f);
        int i = ctb.Fi;
        ShapeDrawable b0 = ctb.b0(M, ctb.v0(i, ysbVar));
        wtb M2 = aub.M(i);
        textView.setBackground(b0);
        aub.j(textView, b0, M2, null, ysbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232067);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        aub.s(imageView, ctb.m6, ysbVar, PorterDuff.Mode.SRC_IN);
        if (ve6.a0) {
            draVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, uxe.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, uxe.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(draVar, uxe.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(ne0Var, uxe.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        draVar.setGravity(19);
        addView(ne0Var, uxe.t(28, 28, 19, 18, 0, 18, 0));
        addView(draVar, uxe.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, uxe.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, uxe.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.qi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lga.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = ctb.G6;
        ysb ysbVar = this.a;
        int v0 = ctb.v0(i, ysbVar);
        dra draVar = this.d;
        draVar.setTextColor(v0);
        TextView textView = this.e;
        ctb.A1(ctb.v0(ctb.Fi, ysbVar), textView.getBackground());
        textView.invalidate();
        int v02 = ctb.v0(ctb.m6, ysbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (v02 != i2 || imageView.getColorFilter() == null) {
            this.r = v02;
            imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = ctb.qi;
        this.n.k(Integer.valueOf(ctb.v0(i3, ysbVar)));
        try {
            tl tlVar = this.h;
            if (tlVar != null) {
                tlVar.k(Integer.valueOf(ctb.v0(i3, ysbVar)));
                draVar.invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
