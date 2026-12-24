package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class iw9 extends sp9 implements h0c, pyb {
    public final k0c n;
    public final wq9 r;
    public gw9 s;
    public final ArrayList w;
    public boolean x;

    public iw9(Context context, k0c k0cVar) {
        super(context);
        this.w = new ArrayList();
        this.n = k0cVar;
        f(bm.M(16.0f), bm.M(1.0f), bm.M(16.0f), bm.M(8.0f));
        wq9 wq9Var = new wq9(context, k0cVar);
        this.r = wq9Var;
        wq9Var.setPadding(bm.M(2.0f), bm.M(1.0f), bm.M(2.0f), bm.M(1.0f));
        wq9Var.setAllowNewlines(false);
        wq9Var.setInputType(147457);
        wq9Var.setGravity(8388659);
        wq9Var.setTextSize(1, Math.max(8, hqa.T0 - 2));
        wq9Var.setTypeface(bm.r1("fonts/rmedium.ttf"));
        wq9Var.setTextColorKey(p0c.xi);
        wq9Var.setAccentHint(true);
        wq9Var.setHint(wi6.M0(2131754005, null));
        wq9Var.setListener(new hm8(this, (byte) 12));
        wq9Var.setDelegate(new gh9(this, (byte) 10));
        addView(wq9Var, n6f.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.xi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        qyb qybVar;
        gw9 gw9Var = this.s;
        if (gw9Var != null) {
            qybVar = ((os9) gw9Var).a.getTextSelectionHelper();
        } else {
            qybVar = null;
        }
        if (qybVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            j(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                azb azbVar = (azb) arrayList.get(i);
                canvas.save();
                canvas.translate(azbVar.getX(), azbVar.getY());
                qybVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        vl0 vl0Var;
        gw9 gw9Var = this.s;
        if (gw9Var != null && (vl0Var = this.a) != null) {
            long j = vl0Var.t;
            TL_iv.RichText f = fx9.f(this.r.getText());
            HashMap hashMap = ((os9) gw9Var).a.u3;
            if (f != null && !(f instanceof TL_iv.textEmpty)) {
                hashMap.put(Long.valueOf(j), f);
            } else {
                hashMap.remove(Long.valueOf(j));
            }
        }
    }

    public vl0 getRow() {
        return this.a;
    }

    @Override
    public final void j(ArrayList arrayList) {
        wq9 wq9Var = this.r;
        Layout layout = wq9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new fw9(layout, wq9Var.getPaddingLeft() + wq9Var.getLeft(), wq9Var.getPaddingTop() + wq9Var.getTop(), (byte) 0));
    }

    @Override
    public final void updateColors() {
        wq9 wq9Var = this.r;
        wq9Var.updateColors();
        int i = p0c.xi;
        k0c k0cVar = this.n;
        wq9Var.setTextColor(p0c.u0(i, k0cVar));
        wq9Var.setHintTextColor(p0c.p1(0.5f, p0c.u0(i, k0cVar)));
    }
}
