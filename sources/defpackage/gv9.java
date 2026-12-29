package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class gv9 extends to9 implements rle, xje {
    public final ule n;
    public final wp9 r;
    public ev9 s;
    public final ArrayList w;
    public boolean x;

    public gv9(Context context, ule uleVar) {
        super(context);
        this.w = new ArrayList();
        this.n = uleVar;
        f(nm.M(16.0f), nm.M(1.0f), nm.M(16.0f), nm.M(8.0f));
        wp9 wp9Var = new wp9(context, uleVar);
        this.r = wp9Var;
        wp9Var.setPadding(nm.M(2.0f), nm.M(1.0f), nm.M(2.0f), nm.M(1.0f));
        wp9Var.setAllowNewlines(false);
        wp9Var.setInputType(147457);
        wp9Var.setGravity(8388659);
        wp9Var.setTextSize(1, Math.max(8, apa.S0 - 2));
        wp9Var.setTypeface(nm.r1("fonts/rmedium.ttf"));
        wp9Var.setTextColorKey(yle.xi);
        wp9Var.setAccentHint(true);
        wp9Var.setHint(fj6.M0(2131753973, null));
        wp9Var.setListener(new xa8(this, (byte) 17));
        wp9Var.setDelegate(new o79(this, (byte) 15));
        addView(wp9Var, euh.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.xi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yje yjeVar;
        ev9 ev9Var = this.s;
        if (ev9Var != null) {
            yjeVar = ((mr9) ev9Var).a.getTextSelectionHelper();
        } else {
            yjeVar = null;
        }
        if (yjeVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            h(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                ike ikeVar = (ike) arrayList.get(i);
                canvas.save();
                canvas.translate(ikeVar.getX(), ikeVar.getY());
                yjeVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        nm0 nm0Var;
        ev9 ev9Var = this.s;
        if (ev9Var != null && (nm0Var = this.a) != null) {
            long j = nm0Var.t;
            TL_iv.RichText f = dw9.f(this.r.getText());
            HashMap hashMap = ((mr9) ev9Var).a.x3;
            if (f != null && !(f instanceof TL_iv.textEmpty)) {
                hashMap.put(Long.valueOf(j), f);
            } else {
                hashMap.remove(Long.valueOf(j));
            }
        }
    }

    public nm0 getRow() {
        return this.a;
    }

    @Override
    public final void h(ArrayList arrayList) {
        wp9 wp9Var = this.r;
        Layout layout = wp9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new dv9(layout, wp9Var.getPaddingLeft() + wp9Var.getLeft(), wp9Var.getPaddingTop() + wp9Var.getTop(), (byte) 0));
    }

    @Override
    public final void updateColors() {
        wp9 wp9Var = this.r;
        wp9Var.updateColors();
        int i = yle.xi;
        ule uleVar = this.n;
        wp9Var.setTextColor(yle.u0(i, uleVar));
        wp9Var.setHintTextColor(yle.q1(0.5f, yle.u0(i, uleVar)));
    }
}
