package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class hu9 extends rn9 implements oxb, xvb {
    public final rxb n;
    public final vo9 r;
    public fu9 s;
    public final ArrayList w;
    public boolean x;

    public hu9(Context context, rxb rxbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = rxbVar;
        f(bm.M(16.0f), bm.M(1.0f), bm.M(16.0f), bm.M(8.0f));
        vo9 vo9Var = new vo9(context, rxbVar);
        this.r = vo9Var;
        vo9Var.setPadding(bm.M(2.0f), bm.M(1.0f), bm.M(2.0f), bm.M(1.0f));
        vo9Var.setAllowNewlines(false);
        vo9Var.setInputType(147457);
        vo9Var.setGravity(8388659);
        vo9Var.setTextSize(1, Math.max(8, doa.S0 - 2));
        vo9Var.setTypeface(bm.q1("fonts/rmedium.ttf"));
        vo9Var.setTextColorKey(vxb.xi);
        vo9Var.setAccentHint(true);
        vo9Var.setHint(fi6.M0(2131754005, null));
        vo9Var.setListener(new fv8(this, (byte) 9));
        vo9Var.setDelegate(new qn9(this, (byte) 7));
        addView(vo9Var, x2f.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.xi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yvb yvbVar;
        fu9 fu9Var = this.s;
        if (fu9Var != null) {
            yvbVar = ((nq9) fu9Var).a.getTextSelectionHelper();
        } else {
            yvbVar = null;
        }
        if (yvbVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            j(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                iwb iwbVar = (iwb) arrayList.get(i);
                canvas.save();
                canvas.translate(iwbVar.getX(), iwbVar.getY());
                yvbVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        wl0 wl0Var;
        fu9 fu9Var = this.s;
        if (fu9Var != null && (wl0Var = this.a) != null) {
            long j = wl0Var.t;
            TL_iv.RichText f = ev9.f(this.r.getText());
            HashMap hashMap = ((nq9) fu9Var).a.v3;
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
        vo9 vo9Var = this.r;
        Layout layout = vo9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new eu9(layout, vo9Var.getPaddingLeft() + vo9Var.getLeft(), vo9Var.getPaddingTop() + vo9Var.getTop(), (byte) 0));
    }

    @Override
    public final void updateColors() {
        vo9 vo9Var = this.r;
        vo9Var.updateColors();
        int i = vxb.xi;
        rxb rxbVar = this.n;
        vo9Var.setTextColor(vxb.u0(i, rxbVar));
        vo9Var.setHintTextColor(vxb.p1(0.5f, vxb.u0(i, rxbVar)));
    }
}
