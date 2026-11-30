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
public final class bea extends LinearLayout implements hqb {
    public final kqb a;
    public final rb0 b;
    public final de0 c;
    public final qoa d;
    public final TextView e;
    public final ImageView f;
    public final tl h;
    public final tl n;
    public int r;

    public bea(Context context, kqb kqbVar) {
        super(context);
        this.a = kqbVar;
        setOrientation(0);
        this.b = new rb0((kqb) null);
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(gl.M(14.0f));
        qoa qoaVar = new qoa(context);
        this.d = qoaVar;
        qoaVar.setTextSize(15);
        qoaVar.setTypeface(gl.o());
        nrb.W(qoaVar, pqb.G6, kqbVar);
        this.h = new tl(gl.M(24.0f), 7, qoaVar, false);
        this.n = new tl(gl.M(24.0f), 7, qoaVar, false);
        qoaVar.addOnAttachStateChangeListener(new wc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(gl.M(6.66f), 0, gl.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        nrb.X(textView, pqb.Ji, kqbVar);
        int M = gl.M(10.0f);
        int i = pqb.Fi;
        ShapeDrawable b0 = pqb.b0(M, pqb.v0(i, kqbVar));
        jrb M2 = nrb.M(i);
        textView.setBackground(b0);
        nrb.j(textView, b0, M2, null, kqbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232067);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        nrb.s(imageView, pqb.m6, kqbVar, PorterDuff.Mode.SRC_IN);
        if (sc6.a0) {
            qoaVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, que.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, que.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(qoaVar, que.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(de0Var, que.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        qoaVar.setGravity(19);
        addView(de0Var, que.t(28, 28, 19, 18, 0, 18, 0));
        addView(qoaVar, que.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, que.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, que.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.qi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bea.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = pqb.G6;
        kqb kqbVar = this.a;
        int v0 = pqb.v0(i, kqbVar);
        qoa qoaVar = this.d;
        qoaVar.setTextColor(v0);
        TextView textView = this.e;
        pqb.A1(pqb.v0(pqb.Fi, kqbVar), textView.getBackground());
        textView.invalidate();
        int v02 = pqb.v0(pqb.m6, kqbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (v02 != i2 || imageView.getColorFilter() == null) {
            this.r = v02;
            imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = pqb.qi;
        this.n.k(Integer.valueOf(pqb.v0(i3, kqbVar)));
        try {
            tl tlVar = this.h;
            if (tlVar != null) {
                tlVar.k(Integer.valueOf(pqb.v0(i3, kqbVar)));
                qoaVar.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
