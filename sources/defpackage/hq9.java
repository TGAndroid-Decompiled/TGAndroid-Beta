package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class hq9 extends tj9 implements vsb, drb {
    public final ysb n;
    public final wk9 r;
    public fq9 s;
    public final ArrayList w;
    public boolean x;

    public hq9(Context context, ysb ysbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = ysbVar;
        f(gl.M(16.0f), gl.M(1.0f), gl.M(16.0f), gl.M(8.0f));
        wk9 wk9Var = new wk9(context, ysbVar);
        this.r = wk9Var;
        wk9Var.setPadding(gl.M(2.0f), gl.M(1.0f), gl.M(2.0f), gl.M(1.0f));
        wk9Var.setAllowNewlines(false);
        wk9Var.setInputType(147457);
        wk9Var.setGravity(8388659);
        wk9Var.setTextSize(1, Math.max(8, vja.S0 - 2));
        wk9Var.setTypeface(gl.o1("fonts/rmedium.ttf"));
        wk9Var.setTextColorKey(ctb.Fi);
        wk9Var.setAccentHint(true);
        wk9Var.setHint(ve6.M0(2131754005, null));
        wk9Var.setListener(new ic9(this, (byte) 5));
        wk9Var.setDelegate(new fg9(this, (byte) 8));
        addView(wk9Var, uxe.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Fi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        erb erbVar;
        fq9 fq9Var = this.s;
        if (fq9Var != null) {
            erbVar = ((om9) fq9Var).a.getTextSelectionHelper();
        } else {
            erbVar = null;
        }
        if (erbVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            k(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                orb orbVar = (orb) arrayList.get(i);
                canvas.save();
                canvas.translate(orbVar.getX(), orbVar.getY());
                erbVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        xk0 xk0Var;
        fq9 fq9Var = this.s;
        if (fq9Var != null && (xk0Var = this.a) != null) {
            long j = xk0Var.t;
            TL_iv.RichText f = fr9.f(this.r.getText());
            HashMap hashMap = ((om9) fq9Var).a.u3;
            if (f != null && !(f instanceof TL_iv.textEmpty)) {
                hashMap.put(Long.valueOf(j), f);
            } else {
                hashMap.remove(Long.valueOf(j));
            }
        }
    }

    public xk0 getRow() {
        return this.a;
    }

    @Override
    public final void k(ArrayList arrayList) {
        wk9 wk9Var = this.r;
        Layout layout = wk9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new eq9(layout, wk9Var.getPaddingLeft() + wk9Var.getLeft(), wk9Var.getPaddingTop() + wk9Var.getTop(), (byte) 0));
    }

    @Override
    public final void updateColors() {
        wk9 wk9Var = this.r;
        wk9Var.updateColors();
        int i = ctb.Fi;
        ysb ysbVar = this.n;
        wk9Var.setTextColor(ctb.v0(i, ysbVar));
        wk9Var.setHintTextColor(ctb.p1(0.5f, ctb.v0(i, ysbVar)));
    }
}
