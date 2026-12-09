package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class ln2 extends FrameLayout {
    public final io a;
    public final View b;
    public final iwb c;

    public ln2(Context context, iwb iwbVar) {
        super(context);
        int i;
        this.c = iwbVar;
        io ioVar = new io(context, false, false, false);
        this.a = ioVar;
        int i2 = nwb.G6;
        lxb.U(ioVar, i2, iwbVar);
        ioVar.setTextSize(bm.M(14.0f));
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ioVar.setGravity(i);
        ioVar.setImportantForAccessibility(2);
        ioVar.setOnWidthUpdatedListener(new ab2(this, (byte) 11));
        addView(ioVar, k1f.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        lxb.x(this, mutate, i2, iwbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, k1f.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + bm.M(1.0f);
        boolean z = kh6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(46.0f), 1073741824));
        a();
    }

    public void setColor(int i) {
        iwb iwbVar = this.c;
        int w0 = nwb.w0(i, iwbVar);
        lxb.U(this.a, i, iwbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
    }
}
