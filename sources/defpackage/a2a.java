package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class a2a extends lv9 implements w6c, e5c {
    public final z6c n;
    public final pw9 r;
    public y1a s;
    public final ArrayList w;
    public boolean x;

    public a2a(Context context, z6c z6cVar) {
        super(context);
        this.w = new ArrayList();
        this.n = z6cVar;
        f(cn.M(16.0f), cn.M(1.0f), cn.M(16.0f), cn.M(8.0f));
        pw9 pw9Var = new pw9(context, z6cVar);
        this.r = pw9Var;
        pw9Var.setPadding(cn.M(2.0f), cn.M(1.0f), cn.M(2.0f), cn.M(1.0f));
        pw9Var.setAllowNewlines(false);
        pw9Var.setInputType(147457);
        pw9Var.setGravity(8388659);
        pw9Var.setTextSize(1, Math.max(8, xwa.S0 - 2));
        pw9Var.setTypeface(cn.r1("fonts/rmedium.ttf"));
        pw9Var.setTextColorKey(d7c.xi);
        pw9Var.setAccentHint(true);
        pw9Var.setHint(uo6.M0(2131753973, null));
        pw9Var.setListener(new dv8(this, (byte) 12));
        pw9Var.setDelegate(new zj9(this, (byte) 11));
        addView(pw9Var, eff.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.xi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        f5c f5cVar;
        y1a y1aVar = this.s;
        if (y1aVar != null) {
            f5cVar = ((gy9) y1aVar).a.getTextSelectionHelper();
        } else {
            f5cVar = null;
        }
        if (f5cVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            g(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                p5c p5cVar = (p5c) arrayList.get(i);
                canvas.save();
                canvas.translate(p5cVar.getX(), p5cVar.getY());
                f5cVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g(ArrayList arrayList) {
        pw9 pw9Var = this.r;
        Layout layout = pw9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new x1a(layout, pw9Var.getPaddingLeft() + pw9Var.getLeft(), pw9Var.getPaddingTop() + pw9Var.getTop(), (byte) 0));
    }

    public mn0 getRow() {
        return this.a;
    }

    public final void h() {
        mn0 mn0Var;
        y1a y1aVar = this.s;
        if (y1aVar != null && (mn0Var = this.a) != null) {
            long j = mn0Var.t;
            TL_iv.RichText f = x2a.f(this.r.getText());
            HashMap hashMap = ((gy9) y1aVar).a.x3;
            if (f != null && !(f instanceof TL_iv.textEmpty)) {
                hashMap.put(Long.valueOf(j), f);
            } else {
                hashMap.remove(Long.valueOf(j));
            }
        }
    }

    @Override
    public final void updateColors() {
        pw9 pw9Var = this.r;
        pw9Var.updateColors();
        int i = d7c.xi;
        z6c z6cVar = this.n;
        pw9Var.setTextColor(d7c.u0(i, z6cVar));
        pw9Var.setHintTextColor(d7c.q1(0.5f, d7c.u0(i, z6cVar)));
    }
}
