package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class ku9 extends un9 implements vxb, ewb {
    public final yxb n;
    public final yo9 r;
    public iu9 s;
    public final ArrayList w;
    public boolean x;

    public ku9(Context context, yxb yxbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = yxbVar;
        f(bm.M(16.0f), bm.M(1.0f), bm.M(16.0f), bm.M(8.0f));
        yo9 yo9Var = new yo9(context, yxbVar);
        this.r = yo9Var;
        yo9Var.setPadding(bm.M(2.0f), bm.M(1.0f), bm.M(2.0f), bm.M(1.0f));
        yo9Var.setAllowNewlines(false);
        yo9Var.setInputType(147457);
        yo9Var.setGravity(8388659);
        yo9Var.setTextSize(1, Math.max(8, goa.S0 - 2));
        yo9Var.setTypeface(bm.q1("fonts/rmedium.ttf"));
        yo9Var.setTextColorKey(cyb.xi);
        yo9Var.setAccentHint(true);
        yo9Var.setHint(hi6.M0(2131754005, null));
        yo9Var.setListener(new iv8(this, (byte) 9));
        yo9Var.setDelegate(new tn9(this, (byte) 7));
        addView(yo9Var, h3f.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.xi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        fwb fwbVar;
        iu9 iu9Var = this.s;
        if (iu9Var != null) {
            fwbVar = ((qq9) iu9Var).a.getTextSelectionHelper();
        } else {
            fwbVar = null;
        }
        if (fwbVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            j(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                pwb pwbVar = (pwb) arrayList.get(i);
                canvas.save();
                canvas.translate(pwbVar.getX(), pwbVar.getY());
                fwbVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        wl0 wl0Var;
        iu9 iu9Var = this.s;
        if (iu9Var != null && (wl0Var = this.a) != null) {
            long j = wl0Var.t;
            TL_iv.RichText f = hv9.f(this.r.getText());
            HashMap hashMap = ((qq9) iu9Var).a.v3;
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
        yo9 yo9Var = this.r;
        Layout layout = yo9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new hu9(layout, yo9Var.getPaddingLeft() + yo9Var.getLeft(), yo9Var.getPaddingTop() + yo9Var.getTop(), (byte) 0));
    }

    @Override
    public final void updateColors() {
        yo9 yo9Var = this.r;
        yo9Var.updateColors();
        int i = cyb.xi;
        yxb yxbVar = this.n;
        yo9Var.setTextColor(cyb.u0(i, yxbVar));
        yo9Var.setHintTextColor(cyb.p1(0.5f, cyb.u0(i, yxbVar)));
    }
}
