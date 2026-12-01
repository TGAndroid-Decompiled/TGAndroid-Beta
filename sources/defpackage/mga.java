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
public final class mga extends LinearLayout implements xsb {
    public final atb a;
    public final bc0 b;
    public final ne0 c;
    public final era d;
    public final TextView e;
    public final ImageView f;
    public final tl h;
    public final tl n;
    public int r;

    public mga(Context context, atb atbVar) {
        super(context);
        this.a = atbVar;
        setOrientation(0);
        this.b = new bc0((atb) null);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(14.0f));
        era eraVar = new era(context);
        this.d = eraVar;
        eraVar.setTextSize(15);
        eraVar.setTypeface(gl.o());
        cub.W(eraVar, etb.G6, atbVar);
        this.h = new tl(gl.M(24.0f), 7, eraVar, false);
        this.n = new tl(gl.M(24.0f), 7, eraVar, false);
        eraVar.addOnAttachStateChangeListener(new wc(this, (byte) 19));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(gl.M(6.66f), 0, gl.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        cub.X(textView, etb.Ji, atbVar);
        int M = gl.M(10.0f);
        int i = etb.Fi;
        ShapeDrawable b0 = etb.b0(M, etb.v0(i, atbVar));
        ytb M2 = cub.M(i);
        textView.setBackground(b0);
        cub.j(textView, b0, M2, null, atbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232067);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cub.s(imageView, etb.m6, atbVar, PorterDuff.Mode.SRC_IN);
        if (ue6.a0) {
            eraVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, vxe.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, vxe.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(eraVar, vxe.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(ne0Var, vxe.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        eraVar.setGravity(19);
        addView(ne0Var, vxe.t(28, 28, 19, 18, 0, 18, 0));
        addView(eraVar, vxe.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, vxe.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, vxe.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.qi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mga.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = etb.G6;
        atb atbVar = this.a;
        int v0 = etb.v0(i, atbVar);
        era eraVar = this.d;
        eraVar.setTextColor(v0);
        TextView textView = this.e;
        etb.A1(etb.v0(etb.Fi, atbVar), textView.getBackground());
        textView.invalidate();
        int v02 = etb.v0(etb.m6, atbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (v02 != i2 || imageView.getColorFilter() == null) {
            this.r = v02;
            imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = etb.qi;
        this.n.k(Integer.valueOf(etb.v0(i3, atbVar)));
        try {
            tl tlVar = this.h;
            if (tlVar != null) {
                tlVar.k(Integer.valueOf(etb.v0(i3, atbVar)));
                eraVar.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
