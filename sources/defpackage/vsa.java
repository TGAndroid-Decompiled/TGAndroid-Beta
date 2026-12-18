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
public final class vsa extends LinearLayout implements c6c {
    public final f6c a;
    public final ld0 b;
    public final xf0 c;
    public final t3b d;
    public final TextView e;
    public final ImageView f;
    public final pm h;
    public final pm n;
    public int r;

    public vsa(Context context, f6c f6cVar) {
        super(context);
        this.a = f6cVar;
        setOrientation(0);
        this.b = new ld0((f6c) null);
        xf0 xf0Var = new xf0(context);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(14.0f));
        t3b t3bVar = new t3b(context);
        this.d = t3bVar;
        t3bVar.setTextSize(15);
        t3bVar.setTypeface(cm.o());
        m7c.W(t3bVar, j6c.A6, f6cVar);
        this.h = new pm(cm.M(24.0f), 7, t3bVar, false);
        this.n = new pm(cm.M(24.0f), 7, t3bVar, false);
        t3bVar.addOnAttachStateChangeListener(new jd(this, (byte) 18));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setPadding(cm.M(6.66f), 0, cm.M(6.66f), 0);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        m7c.X(textView, j6c.Bi, f6cVar);
        int M = cm.M(10.0f);
        int i = j6c.xi;
        ShapeDrawable Y = j6c.Y(M, j6c.u0(i, f6cVar));
        i7c M2 = m7c.M(i);
        textView.setBackground(Y);
        m7c.j(textView, Y, M2, null, f6cVar);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131232073);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        m7c.s(imageView, j6c.g6, f6cVar, PorterDuff.Mode.SRC_IN);
        if (on6.a0) {
            t3bVar.setGravity(21);
            imageView.setScaleX(-1.0f);
            addView(imageView, zdf.q(24, 24, 0.0f, 19, 12, 0, 0, 0));
            addView(textView, zdf.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
            addView(t3bVar, zdf.q(0, -1, 1.0f, 119, 18, 0, 0, 0));
            addView(xf0Var, zdf.t(28, 28, 21, 18, 0, 18, 0));
            return;
        }
        t3bVar.setGravity(19);
        addView(xf0Var, zdf.t(28, 28, 19, 18, 0, 18, 0));
        addView(t3bVar, zdf.q(0, -1, 1.0f, 119, 0, 0, 18, 0));
        addView(textView, zdf.q(-2, 20, 0.0f, 16, 0, 0, 0, 0));
        addView(imageView, zdf.q(24, 24, 0.0f, 21, 0, 0, 12, 0));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.ii));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824));
    }

    public void set(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vsa.set(int):void");
    }

    @Override
    public final void updateColors() {
        int i = j6c.A6;
        f6c f6cVar = this.a;
        int u0 = j6c.u0(i, f6cVar);
        t3b t3bVar = this.d;
        t3bVar.setTextColor(u0);
        TextView textView = this.e;
        j6c.A1(j6c.u0(j6c.xi, f6cVar), textView.getBackground());
        textView.invalidate();
        int u02 = j6c.u0(j6c.g6, f6cVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        if (u02 != i2 || imageView.getColorFilter() == null) {
            this.r = u02;
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        int i3 = j6c.ii;
        this.n.k(Integer.valueOf(j6c.u0(i3, f6cVar)));
        try {
            pm pmVar = this.h;
            if (pmVar != null) {
                pmVar.k(Integer.valueOf(j6c.u0(i3, f6cVar)));
                t3bVar.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
