package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class ep9 extends qi9 implements qrb, xpb {
    public final trb n;
    public final tj9 r;
    public cp9 s;
    public final ArrayList w;
    public boolean x;

    public ep9(Context context, trb trbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = trbVar;
        f(hl.M(16.0f), hl.M(1.0f), hl.M(16.0f), hl.M(8.0f));
        tj9 tj9Var = new tj9(context, trbVar);
        this.r = tj9Var;
        tj9Var.setPadding(hl.M(2.0f), hl.M(1.0f), hl.M(2.0f), hl.M(1.0f));
        tj9Var.setAllowNewlines(false);
        tj9Var.setInputType(147457);
        tj9Var.setGravity(8388659);
        tj9Var.setTextSize(1, Math.max(8, qia.S0 - 2));
        tj9Var.setTypeface(hl.o1("fonts/rmedium.ttf"));
        tj9Var.setTextColorKey(xrb.Fi);
        tj9Var.setAccentHint(true);
        tj9Var.setHint(xd6.M0(2131754005, null));
        tj9Var.setListener(new es8(this, (byte) 10));
        tj9Var.setDelegate(new pi9(this, (byte) 7));
        addView(tj9Var, rwe.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Fi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ypb ypbVar;
        cp9 cp9Var = this.s;
        if (cp9Var != null) {
            ypbVar = ((ll9) cp9Var).a.getTextSelectionHelper();
        } else {
            ypbVar = null;
        }
        if (ypbVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            k(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                iqb iqbVar = (iqb) arrayList.get(i);
                canvas.save();
                canvas.translate(iqbVar.getX(), iqbVar.getY());
                ypbVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        mk0 mk0Var;
        cp9 cp9Var = this.s;
        if (cp9Var != null && (mk0Var = this.a) != null) {
            long j = mk0Var.t;
            TL_iv.RichText f = cq9.f(this.r.getText());
            HashMap hashMap = ((ll9) cp9Var).a.u3;
            if (f != null && !(f instanceof TL_iv.textEmpty)) {
                hashMap.put(Long.valueOf(j), f);
            } else {
                hashMap.remove(Long.valueOf(j));
            }
        }
    }

    public mk0 getRow() {
        return this.a;
    }

    @Override
    public final void k(ArrayList arrayList) {
        tj9 tj9Var = this.r;
        Layout layout = tj9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new bp9(layout, tj9Var.getPaddingLeft() + tj9Var.getLeft(), tj9Var.getPaddingTop() + tj9Var.getTop(), (byte) 0));
    }

    @Override
    public final void updateColors() {
        tj9 tj9Var = this.r;
        tj9Var.updateColors();
        int i = xrb.Fi;
        trb trbVar = this.n;
        tj9Var.setTextColor(xrb.v0(i, trbVar));
        tj9Var.setHintTextColor(xrb.p1(0.5f, xrb.v0(i, trbVar)));
    }
}
