package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class up2 extends FrameLayout {
    public final ip a;
    public final View b;
    public final krd c;

    public up2(Context context, krd krdVar) {
        super(context);
        int i;
        this.c = krdVar;
        ip ipVar = new ip(context, false, false, false);
        this.a = ipVar;
        int i2 = ord.A6;
        qsd.U(ipVar, i2, krdVar);
        ipVar.setTextSize(an.M(14.0f));
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ipVar.setGravity(i);
        ipVar.setImportantForAccessibility(2);
        ipVar.setOnWidthUpdatedListener(new xc2(this, (byte) 11));
        addView(ipVar, tzg.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230875).mutate();
        qsd.x(this, mutate, i2, krdVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, tzg.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + an.M(1.0f);
        boolean z = qo6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(46.0f), 1073741824));
        a();
    }

    public void setColor(int i) {
        krd krdVar = this.c;
        int u0 = ord.u0(i, krdVar);
        qsd.U(this.a, i, krdVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
    }
}
