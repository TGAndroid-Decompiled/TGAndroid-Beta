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
public final class iia extends LinearLayout implements evb {
    public final hvb a;
    public final pc0 b;
    public final bf0 c;
    public final gta d;
    public final TextView e;
    public final ImageView f;
    public final cm h;
    public final cm n;
    public int r;

    public iia(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
        setOrientation(0);
        this.b = new pc0((hvb) null);
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(14.0f));
        gta gtaVar = new gta(context);
        this.d = gtaVar;
        gtaVar.setTextSize(15);
        gtaVar.setTypeface(pl.o());
        jwb.W(gtaVar, lvb.G6, hvbVar);
        this.h = new cm(pl.M(24.0f), 7, gtaVar, false);
        this.n = new cm(pl.M(24.0f), 7, gtaVar, false);
        gtaVar.addOnAttachStateChangeListener(new fd(this, (byte) 19));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(pl.M(6.66f), 0, pl.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        jwb.X(textView, lvb.Ji, hvbVar);
        int M = pl.M(10.0f);
        int i = lvb.Fi;
        ShapeDrawable b0 = lvb.b0(M, lvb.v0(i, hvbVar));
        fwb M2 = jwb.M(i);
        textView.setBackground(b0);
        jwb.j(textView, b0, M2, null, hvbVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232067);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        jwb.s(imageView, lvb.m6, hvbVar, PorterDuff.Mode.SRC_IN);
        if (ag6.a0) {
            gtaVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, j0f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, j0f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(gtaVar, j0f.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(bf0Var, j0f.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        gtaVar.setGravity(19);
        addView(bf0Var, j0f.t(28, 28, 19, 18, 0, 18, 0));
        addView(gtaVar, j0f.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, j0f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, j0f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.qi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iia.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = lvb.G6;
        hvb hvbVar = this.a;
        int v0 = lvb.v0(i, hvbVar);
        gta gtaVar = this.d;
        gtaVar.setTextColor(v0);
        TextView textView = this.e;
        lvb.A1(lvb.v0(lvb.Fi, hvbVar), textView.getBackground());
        textView.invalidate();
        int v02 = lvb.v0(lvb.m6, hvbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (v02 != i2 || imageView.getColorFilter() == null) {
            this.r = v02;
            imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = lvb.qi;
        this.n.k(Integer.valueOf(lvb.v0(i3, hvbVar)));
        try {
            cm cmVar = this.h;
            if (cmVar != null) {
                cmVar.k(Integer.valueOf(lvb.v0(i3, hvbVar)));
                gtaVar.invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
