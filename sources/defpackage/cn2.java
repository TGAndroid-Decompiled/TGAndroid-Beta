package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class cn2 extends FrameLayout {
    public final vn a;
    public final View b;
    public final hvb c;

    public cn2(Context context, hvb hvbVar) {
        super(context);
        int i;
        this.c = hvbVar;
        vn vnVar = new vn(context, false, false, false);
        this.a = vnVar;
        int i2 = lvb.G6;
        jwb.U(vnVar, i2, hvbVar);
        vnVar.setTextSize(pl.M(14.0f));
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        vnVar.setGravity(i);
        vnVar.setImportantForAccessibility(2);
        vnVar.setOnWidthUpdatedListener(new be2(this, (byte) 9));
        addView(vnVar, j0f.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        jwb.x(this, mutate, i2, hvbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, j0f.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + pl.M(1.0f);
        boolean z = ag6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(46.0f), 1073741824));
        a();
    }

    public void setColor(int i) {
        hvb hvbVar = this.c;
        int v0 = lvb.v0(i, hvbVar);
        jwb.U(this.a, i, hvbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
    }
}
