package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class eq9 extends qj9 implements ssb, arb {
    public final vsb n;
    public final tk9 r;
    public cq9 s;
    public final ArrayList w;
    public boolean x;

    public eq9(Context context, vsb vsbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = vsbVar;
        f(gl.M(16.0f), gl.M(1.0f), gl.M(16.0f), gl.M(8.0f));
        tk9 tk9Var = new tk9(context, vsbVar);
        this.r = tk9Var;
        tk9Var.setPadding(gl.M(2.0f), gl.M(1.0f), gl.M(2.0f), gl.M(1.0f));
        tk9Var.setAllowNewlines(false);
        tk9Var.setInputType(147457);
        tk9Var.setGravity(8388659);
        tk9Var.setTextSize(1, Math.max(8, sja.S0 - 2));
        tk9Var.setTypeface(gl.o1("fonts/rmedium.ttf"));
        tk9Var.setTextColorKey(zsb.Fi);
        tk9Var.setAccentHint(true);
        tk9Var.setHint(ue6.M0(2131754005, null));
        tk9Var.setListener(new fc9(this, (byte) 5));
        tk9Var.setDelegate(new cg9(this, (byte) 8));
        addView(tk9Var, rxe.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.Fi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        brb brbVar;
        cq9 cq9Var = this.s;
        if (cq9Var != null) {
            brbVar = ((lm9) cq9Var).a.getTextSelectionHelper();
        } else {
            brbVar = null;
        }
        if (brbVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            k(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                lrb lrbVar = (lrb) arrayList.get(i);
                canvas.save();
                canvas.translate(lrbVar.getX(), lrbVar.getY());
                brbVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        xk0 xk0Var;
        cq9 cq9Var = this.s;
        if (cq9Var != null && (xk0Var = this.a) != null) {
            long j = xk0Var.t;
            TL_iv.RichText f = cr9.f(this.r.getText());
            HashMap hashMap = ((lm9) cq9Var).a.u3;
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
        tk9 tk9Var = this.r;
        Layout layout = tk9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new bq9(layout, tk9Var.getPaddingLeft() + tk9Var.getLeft(), tk9Var.getPaddingTop() + tk9Var.getTop(), (byte) 0));
    }

    @Override
    public final void updateColors() {
        tk9 tk9Var = this.r;
        tk9Var.updateColors();
        int i = zsb.Fi;
        vsb vsbVar = this.n;
        tk9Var.setTextColor(zsb.v0(i, vsbVar));
        tk9Var.setHintTextColor(zsb.p1(0.5f, zsb.v0(i, vsbVar)));
    }
}
