package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class nt9 extends an9 implements tie, bhe {
    public final wie n;
    public final do9 r;
    public lt9 s;
    public final ArrayList w;
    public boolean x;

    public nt9(Context context, wie wieVar) {
        super(context);
        this.w = new ArrayList();
        this.n = wieVar;
        f(nm.M(16.0f), nm.M(1.0f), nm.M(16.0f), nm.M(8.0f));
        do9 do9Var = new do9(context, wieVar);
        this.r = do9Var;
        do9Var.setPadding(nm.M(2.0f), nm.M(1.0f), nm.M(2.0f), nm.M(1.0f));
        do9Var.setAllowNewlines(false);
        do9Var.setInputType(147457);
        do9Var.setGravity(8388659);
        do9Var.setTextSize(1, Math.max(8, fna.S0 - 2));
        do9Var.setTypeface(nm.r1("fonts/rmedium.ttf"));
        do9Var.setTextColorKey(aje.xi);
        do9Var.setAccentHint(true);
        do9Var.setHint(ki6.M0(2131753973, null));
        do9Var.setListener(new f98(this, (byte) 17));
        do9Var.setDelegate(new tb9(this, (byte) 11));
        addView(do9Var, nqh.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.xi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        che cheVar;
        lt9 lt9Var = this.s;
        if (lt9Var != null) {
            cheVar = ((tp9) lt9Var).a.getTextSelectionHelper();
        } else {
            cheVar = null;
        }
        if (cheVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            h(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                mhe mheVar = (mhe) arrayList.get(i);
                canvas.save();
                canvas.translate(mheVar.getX(), mheVar.getY());
                cheVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        nm0 nm0Var;
        lt9 lt9Var = this.s;
        if (lt9Var != null && (nm0Var = this.a) != null) {
            long j = nm0Var.t;
            TL_iv.RichText f = ju9.f(this.r.getText());
            HashMap hashMap = ((tp9) lt9Var).a.x3;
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
        do9 do9Var = this.r;
        Layout layout = do9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new kt9(layout, do9Var.getPaddingLeft() + do9Var.getLeft(), do9Var.getPaddingTop() + do9Var.getTop(), (byte) 0));
    }

    @Override
    public final void updateColors() {
        do9 do9Var = this.r;
        do9Var.updateColors();
        int i = aje.xi;
        wie wieVar = this.n;
        do9Var.setTextColor(aje.u0(i, wieVar));
        do9Var.setHintTextColor(aje.q1(0.5f, aje.u0(i, wieVar)));
    }
}
