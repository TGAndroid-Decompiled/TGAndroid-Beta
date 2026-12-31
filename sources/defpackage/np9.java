package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public final class np9 extends gj9 implements tue, zse {
    public final wue n;
    public final gk9 r;
    public vl9 s;
    public final ArrayList w;
    public boolean x;

    public np9(Context context, wue wueVar) {
        super(context);
        this.w = new ArrayList();
        this.n = wueVar;
        g(pm.M(16.0f), pm.M(1.0f), pm.M(16.0f), pm.M(8.0f));
        gk9 gk9Var = new gk9(context, wueVar);
        this.r = gk9Var;
        gk9Var.setPadding(pm.M(2.0f), pm.M(1.0f), pm.M(2.0f), pm.M(1.0f));
        gk9Var.setAllowNewlines(false);
        gk9Var.setInputType(147457);
        gk9Var.setGravity(8388659);
        gk9Var.setTextSize(1, Math.max(8, oia.S0 - 2));
        gk9Var.setTypeface(pm.r1("fonts/rmedium.ttf"));
        gk9Var.setTextColorKey(ave.xi);
        gk9Var.setAccentHint(true);
        gk9Var.setHint(rf6.M0(2131753973, null));
        gk9Var.setListener(new je8(this, (byte) 14));
        gk9Var.setDelegate(new s09(this, (byte) 17));
        addView(gk9Var, g2i.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.xi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ate ateVar;
        vl9 vl9Var = this.s;
        if (vl9Var != null) {
            ateVar = vl9Var.a.getTextSelectionHelper();
        } else {
            ateVar = null;
        }
        if (ateVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            f(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                kte kteVar = (kte) arrayList.get(i);
                canvas.save();
                canvas.translate(kteVar.getX(), kteVar.getY());
                ateVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void f(ArrayList arrayList) {
        gk9 gk9Var = this.r;
        Layout layout = gk9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new lp9(layout, gk9Var.getPaddingLeft() + gk9Var.getLeft(), gk9Var.getPaddingTop() + gk9Var.getTop(), (byte) 0));
    }

    public hm0 getRow() {
        return this.a;
    }

    public final void h() {
        hm0 hm0Var;
        vl9 vl9Var = this.s;
        if (vl9Var != null && (hm0Var = this.a) != null) {
            long j = hm0Var.t;
            urc f = eq9.f(this.r.getText());
            HashMap hashMap = vl9Var.a.x3;
            if (f != null && !(f instanceof isc)) {
                hashMap.put(Long.valueOf(j), f);
            } else {
                hashMap.remove(Long.valueOf(j));
            }
        }
    }

    @Override
    public final void updateColors() {
        gk9 gk9Var = this.r;
        gk9Var.updateColors();
        int i = ave.xi;
        wue wueVar = this.n;
        gk9Var.setTextColor(ave.u0(i, wueVar));
        gk9Var.setHintTextColor(ave.q1(0.5f, ave.u0(i, wueVar)));
    }
}
