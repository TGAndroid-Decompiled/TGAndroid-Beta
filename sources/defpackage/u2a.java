package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class u2a extends fw9 implements hrd, ppd {
    public final krd n;
    public final ix9 r;
    public s2a s;
    public final ArrayList w;
    public boolean x;

    public u2a(Context context, krd krdVar) {
        super(context);
        this.w = new ArrayList();
        this.n = krdVar;
        f(an.M(16.0f), an.M(1.0f), an.M(16.0f), an.M(8.0f));
        ix9 ix9Var = new ix9(context, krdVar);
        this.r = ix9Var;
        ix9Var.setPadding(an.M(2.0f), an.M(1.0f), an.M(2.0f), an.M(1.0f));
        ix9Var.setAllowNewlines(false);
        ix9Var.setInputType(147457);
        ix9Var.setGravity(8388659);
        ix9Var.setTextSize(1, Math.max(8, pxa.S0 - 2));
        ix9Var.setTypeface(an.r1("fonts/rmedium.ttf"));
        ix9Var.setTextColorKey(ord.xi);
        ix9Var.setAccentHint(true);
        ix9Var.setHint(qo6.M0(2131753973, null));
        ix9Var.setListener(new c89(this, (byte) 9));
        ix9Var.setDelegate(new ui9(this, (byte) 13));
        addView(ix9Var, tzg.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.xi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        qpd qpdVar;
        s2a s2aVar = this.s;
        if (s2aVar != null) {
            qpdVar = ((bz9) s2aVar).a.getTextSelectionHelper();
        } else {
            qpdVar = null;
        }
        if (qpdVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            g(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                aqd aqdVar = (aqd) arrayList.get(i);
                canvas.save();
                canvas.translate(aqdVar.getX(), aqdVar.getY());
                qpdVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g(ArrayList arrayList) {
        ix9 ix9Var = this.r;
        Layout layout = ix9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new r2a(layout, ix9Var.getPaddingLeft() + ix9Var.getLeft(), ix9Var.getPaddingTop() + ix9Var.getTop(), (byte) 0));
    }

    public jn0 getRow() {
        return this.a;
    }

    public final void h() {
        jn0 jn0Var;
        s2a s2aVar = this.s;
        if (s2aVar != null && (jn0Var = this.a) != null) {
            long j = jn0Var.t;
            TL_iv.RichText f = r3a.f(this.r.getText());
            HashMap hashMap = ((bz9) s2aVar).a.x3;
            if (f != null && !(f instanceof TL_iv.textEmpty)) {
                hashMap.put(Long.valueOf(j), f);
            } else {
                hashMap.remove(Long.valueOf(j));
            }
        }
    }

    @Override
    public final void updateColors() {
        ix9 ix9Var = this.r;
        ix9Var.updateColors();
        int i = ord.xi;
        krd krdVar = this.n;
        ix9Var.setTextColor(ord.u0(i, krdVar));
        ix9Var.setHintTextColor(ord.q1(0.5f, ord.u0(i, krdVar)));
    }
}
