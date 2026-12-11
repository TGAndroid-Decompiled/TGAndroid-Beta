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
    public final ewb c;

    public ln2(Context context, ewb ewbVar) {
        super(context);
        int i;
        this.c = ewbVar;
        io ioVar = new io(context, false, false, false);
        this.a = ioVar;
        int i2 = jwb.G6;
        hxb.U(ioVar, i2, ewbVar);
        ioVar.setTextSize(am.M(14.0f));
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ioVar.setGravity(i);
        ioVar.setImportantForAccessibility(2);
        ioVar.setOnWidthUpdatedListener(new je2(this, (byte) 9));
        addView(ioVar, b1f.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        hxb.x(this, mutate, i2, ewbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, b1f.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + am.M(1.0f);
        boolean z = jh6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(46.0f), 1073741824));
        a();
    }

    public void setColor(int i) {
        ewb ewbVar = this.c;
        int w0 = jwb.w0(i, ewbVar);
        hxb.U(this.a, i, ewbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
    }
}
