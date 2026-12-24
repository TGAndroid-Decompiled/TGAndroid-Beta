package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class b3a extends mw9 implements e8c, l6c {
    public final h8c n;
    public final px9 r;
    public z2a s;
    public final ArrayList w;
    public boolean x;

    public b3a(Context context, h8c h8cVar) {
        super(context);
        this.w = new ArrayList();
        this.n = h8cVar;
        f(cn.M(16.0f), cn.M(1.0f), cn.M(16.0f), cn.M(8.0f));
        px9 px9Var = new px9(context, h8cVar);
        this.r = px9Var;
        px9Var.setPadding(cn.M(2.0f), cn.M(1.0f), cn.M(2.0f), cn.M(1.0f));
        px9Var.setAllowNewlines(false);
        px9Var.setInputType(147457);
        px9Var.setGravity(8388659);
        px9Var.setTextSize(1, Math.max(8, yxa.S0 - 2));
        px9Var.setTypeface(cn.r1("fonts/rmedium.ttf"));
        px9Var.setTextColorKey(l8c.xi);
        px9Var.setAccentHint(true);
        px9Var.setHint(xo6.M0(2131753973, null));
        px9Var.setListener(new dw8(this, (byte) 12));
        px9Var.setDelegate(new jk9(this, (byte) 12));
        addView(px9Var, mgf.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.xi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        m6c m6cVar;
        z2a z2aVar = this.s;
        if (z2aVar != null) {
            m6cVar = ((iz9) z2aVar).a.getTextSelectionHelper();
        } else {
            m6cVar = null;
        }
        if (m6cVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            g(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                w6c w6cVar = (w6c) arrayList.get(i);
                canvas.save();
                canvas.translate(w6cVar.getX(), w6cVar.getY());
                m6cVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g(ArrayList arrayList) {
        px9 px9Var = this.r;
        Layout layout = px9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new y2a(layout, px9Var.getPaddingLeft() + px9Var.getLeft(), px9Var.getPaddingTop() + px9Var.getTop(), (byte) 0));
    }

    public nn0 getRow() {
        return this.a;
    }

    public final void h() {
        nn0 nn0Var;
        z2a z2aVar = this.s;
        if (z2aVar != null && (nn0Var = this.a) != null) {
            long j = nn0Var.t;
            TL_iv.RichText f = y3a.f(this.r.getText());
            HashMap hashMap = ((iz9) z2aVar).a.x3;
            if (f != null && !(f instanceof TL_iv.textEmpty)) {
                hashMap.put(Long.valueOf(j), f);
            } else {
                hashMap.remove(Long.valueOf(j));
            }
        }
    }

    @Override
    public final void updateColors() {
        px9 px9Var = this.r;
        px9Var.updateColors();
        int i = l8c.xi;
        h8c h8cVar = this.n;
        px9Var.setTextColor(l8c.u0(i, h8cVar));
        px9Var.setHintTextColor(l8c.q1(0.5f, l8c.u0(i, h8cVar)));
    }
}
