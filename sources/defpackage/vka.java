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
public final class vka extends LinearLayout implements xxb {
    public final ayb a;
    public final ad0 b;
    public final mf0 c;
    public final wva d;
    public final TextView e;
    public final ImageView f;
    public final om h;
    public final om n;
    public int r;

    public vka(Context context, ayb aybVar) {
        super(context);
        this.a = aybVar;
        setOrientation(0);
        this.b = new ad0((ayb) null);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(14.0f));
        wva wvaVar = new wva(context);
        this.d = wvaVar;
        wvaVar.setTextSize(15);
        wvaVar.setTypeface(bm.o());
        gzb.W(wvaVar, eyb.A6, aybVar);
        this.h = new om(bm.M(24.0f), 7, wvaVar, false);
        this.n = new om(bm.M(24.0f), 7, wvaVar, false);
        wvaVar.addOnAttachStateChangeListener(new id(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        gzb.X(textView, eyb.Bi, aybVar);
        int M = bm.M(10.0f);
        int i = eyb.xi;
        ShapeDrawable Y = eyb.Y(M, eyb.u0(i, aybVar));
        czb M2 = gzb.M(i);
        textView.setBackground(Y);
        gzb.j(textView, Y, M2, null, aybVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232069);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        gzb.s(imageView, eyb.g6, aybVar, PorterDuff.Mode.SRC_IN);
        if (ii6.a0) {
            wvaVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, j3f.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, j3f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(wvaVar, j3f.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(mf0Var, j3f.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        wvaVar.setGravity(19);
        addView(mf0Var, j3f.t(28, 28, 19, 18, 0, 18, 0));
        addView(wvaVar, j3f.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, j3f.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, j3f.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.ii));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vka.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = eyb.A6;
        ayb aybVar = this.a;
        int u0 = eyb.u0(i, aybVar);
        wva wvaVar = this.d;
        wvaVar.setTextColor(u0);
        TextView textView = this.e;
        eyb.A1(eyb.u0(eyb.xi, aybVar), textView.getBackground());
        textView.invalidate();
        int u02 = eyb.u0(eyb.g6, aybVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = eyb.ii;
        this.n.k(Integer.valueOf(eyb.u0(i3, aybVar)));
        try {
            om omVar = this.h;
            if (omVar != null) {
                omVar.k(Integer.valueOf(eyb.u0(i3, aybVar)));
                wvaVar.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
