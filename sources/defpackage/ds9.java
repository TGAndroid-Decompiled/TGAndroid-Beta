package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class ds9 extends ql9 implements evb, ltb {
    public final hvb n;
    public final tm9 r;
    public bs9 s;
    public final ArrayList w;
    public boolean x;

    public ds9(Context context, hvb hvbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = hvbVar;
        f(pl.M(16.0f), pl.M(1.0f), pl.M(16.0f), pl.M(8.0f));
        tm9 tm9Var = new tm9(context, hvbVar);
        this.r = tm9Var;
        tm9Var.setPadding(pl.M(2.0f), pl.M(1.0f), pl.M(2.0f), pl.M(1.0f));
        tm9Var.setAllowNewlines(false);
        tm9Var.setInputType(147457);
        tm9Var.setGravity(8388659);
        tm9Var.setTextSize(1, Math.max(8, tla.R0 - 2));
        tm9Var.setTypeface(pl.p1("fonts/rmedium.ttf"));
        tm9Var.setTextColorKey(lvb.Fi);
        tm9Var.setAccentHint(true);
        tm9Var.setHint(ag6.M0(2131754005, null));
        tm9Var.setListener(new vp8(this, (byte) 11));
        tm9Var.setDelegate(new pl9(this, (byte) 7));
        addView(tm9Var, j0f.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.Fi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        mtb mtbVar;
        bs9 bs9Var = this.s;
        if (bs9Var != null) {
            mtbVar = ((ko9) bs9Var).a.getTextSelectionHelper();
        } else {
            mtbVar = null;
        }
        if (mtbVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            k(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                wtb wtbVar = (wtb) arrayList.get(i);
                canvas.save();
                canvas.translate(wtbVar.getX(), wtbVar.getY());
                mtbVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        kl0 kl0Var;
        bs9 bs9Var = this.s;
        if (bs9Var != null && (kl0Var = this.a) != null) {
            long j = kl0Var.t;
            TL_iv.RichText f = bt9.f(this.r.getText());
            HashMap hashMap = ((ko9) bs9Var).a.u3;
            if (f != null && !(f instanceof TL_iv.textEmpty)) {
                hashMap.put(Long.valueOf(j), f);
            } else {
                hashMap.remove(Long.valueOf(j));
            }
        }
    }

    public kl0 getRow() {
        return this.a;
    }

    @Override
    public final void k(ArrayList arrayList) {
        tm9 tm9Var = this.r;
        Layout layout = tm9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new as9(layout, tm9Var.getPaddingLeft() + tm9Var.getLeft(), tm9Var.getPaddingTop() + tm9Var.getTop(), (byte) 0));
    }

    @Override
    public final void updateColors() {
        tm9 tm9Var = this.r;
        tm9Var.updateColors();
        int i = lvb.Fi;
        hvb hvbVar = this.n;
        tm9Var.setTextColor(lvb.v0(i, hvbVar));
        tm9Var.setHintTextColor(lvb.p1(0.5f, lvb.v0(i, hvbVar)));
    }
}
