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
public final class eua extends LinearLayout implements hrd {
    public final krd a;
    public final je0 b;
    public final vg0 c;
    public final i5b d;
    public final TextView e;
    public final ImageView f;
    public final nn h;
    public final nn n;
    public int r;

    public eua(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        setOrientation(0);
        this.b = new je0((krd) null);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(14.0f));
        i5b i5bVar = new i5b(context);
        this.d = i5bVar;
        i5bVar.setTextSize(15);
        i5bVar.setTypeface(an.o());
        qsd.W(i5bVar, ord.A6, krdVar);
        this.h = new nn(an.M(24.0f), 7, i5bVar, false);
        this.n = new nn(an.M(24.0f), 7, i5bVar, false);
        i5bVar.addOnAttachStateChangeListener(new ke(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(an.M(6.66f), 0, an.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        qsd.X(textView, ord.Bi, krdVar);
        int M = an.M(10.0f);
        int i = ord.xi;
        ShapeDrawable Z = ord.Z(M, ord.u0(i, krdVar));
        msd M2 = qsd.M(i);
        textView.setBackground(Z);
        qsd.j(textView, Z, M2, null, krdVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232074);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qsd.s(imageView, ord.g6, krdVar, PorterDuff.Mode.SRC_IN);
        if (qo6.a0) {
            i5bVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, tzg.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, tzg.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(i5bVar, tzg.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(vg0Var, tzg.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        i5bVar.setGravity(19);
        addView(vg0Var, tzg.t(28, 28, 19, 18, 0, 18, 0));
        addView(i5bVar, tzg.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, tzg.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, tzg.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.ii));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eua.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = ord.A6;
        krd krdVar = this.a;
        int u0 = ord.u0(i, krdVar);
        i5b i5bVar = this.d;
        i5bVar.setTextColor(u0);
        TextView textView = this.e;
        ord.B1(ord.u0(ord.xi, krdVar), textView.getBackground());
        textView.invalidate();
        int u02 = ord.u0(ord.g6, krdVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = ord.ii;
        this.n.k(Integer.valueOf(ord.u0(i3, krdVar)));
        try {
            nn nnVar = this.h;
            if (nnVar != null) {
                nnVar.k(Integer.valueOf(ord.u0(i3, krdVar)));
                i5bVar.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
