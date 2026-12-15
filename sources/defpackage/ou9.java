package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class ou9 extends xn9 implements zxb, iwb {
    public final cyb n;
    public final bp9 r;
    public mu9 s;
    public final ArrayList w;
    public boolean x;

    public ou9(Context context, cyb cybVar) {
        super(context);
        this.w = new ArrayList();
        this.n = cybVar;
        f(bm.M(16.0f), bm.M(1.0f), bm.M(16.0f), bm.M(8.0f));
        bp9 bp9Var = new bp9(context, cybVar);
        this.r = bp9Var;
        bp9Var.setPadding(bm.M(2.0f), bm.M(1.0f), bm.M(2.0f), bm.M(1.0f));
        bp9Var.setAllowNewlines(false);
        bp9Var.setInputType(147457);
        bp9Var.setGravity(8388659);
        bp9Var.setTextSize(1, Math.max(8, joa.S0 - 2));
        bp9Var.setTypeface(bm.q1("fonts/rmedium.ttf"));
        bp9Var.setTextColorKey(gyb.xi);
        bp9Var.setAccentHint(true);
        bp9Var.setHint(ki6.M0(2131754005, null));
        bp9Var.setListener(new lv8(this, (byte) 9));
        bp9Var.setDelegate(new wn9(this, (byte) 7));
        addView(bp9Var, l3f.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.xi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        jwb jwbVar;
        mu9 mu9Var = this.s;
        if (mu9Var != null) {
            jwbVar = ((tq9) mu9Var).a.getTextSelectionHelper();
        } else {
            jwbVar = null;
        }
        if (jwbVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            j(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                twb twbVar = (twb) arrayList.get(i);
                canvas.save();
                canvas.translate(twbVar.getX(), twbVar.getY());
                jwbVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        wl0 wl0Var;
        mu9 mu9Var = this.s;
        if (mu9Var != null && (wl0Var = this.a) != null) {
            long j = wl0Var.t;
            TL_iv.RichText f = lv9.f(this.r.getText());
            HashMap hashMap = ((tq9) mu9Var).a.v3;
            if (f != null && !(f instanceof TL_iv.textEmpty)) {
                hashMap.put(Long.valueOf(j), f);
            } else {
                hashMap.remove(Long.valueOf(j));
            }
        }
    }

    public wl0 getRow() {
        return this.a;
    }

    @Override
    public final void j(ArrayList arrayList) {
        bp9 bp9Var = this.r;
        Layout layout = bp9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new lu9(layout, bp9Var.getPaddingLeft() + bp9Var.getLeft(), bp9Var.getPaddingTop() + bp9Var.getTop(), (byte) 0));
    }

    @Override
    public final void updateColors() {
        bp9 bp9Var = this.r;
        bp9Var.updateColors();
        int i = gyb.xi;
        cyb cybVar = this.n;
        bp9Var.setTextColor(gyb.u0(i, cybVar));
        bp9Var.setHintTextColor(gyb.p1(0.5f, gyb.u0(i, cybVar)));
    }
}
