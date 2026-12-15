package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class lu9 extends vn9 implements xxb, gwb {
    public final ayb n;
    public final zo9 r;
    public ju9 s;
    public final ArrayList w;
    public boolean x;

    public lu9(Context context, ayb aybVar) {
        super(context);
        this.w = new ArrayList();
        this.n = aybVar;
        f(bm.M(16.0f), bm.M(1.0f), bm.M(16.0f), bm.M(8.0f));
        zo9 zo9Var = new zo9(context, aybVar);
        this.r = zo9Var;
        zo9Var.setPadding(bm.M(2.0f), bm.M(1.0f), bm.M(2.0f), bm.M(1.0f));
        zo9Var.setAllowNewlines(false);
        zo9Var.setInputType(147457);
        zo9Var.setGravity(8388659);
        zo9Var.setTextSize(1, Math.max(8, hoa.S0 - 2));
        zo9Var.setTypeface(bm.q1("fonts/rmedium.ttf"));
        zo9Var.setTextColorKey(eyb.xi);
        zo9Var.setAccentHint(true);
        zo9Var.setHint(ii6.M0(2131754005, null));
        zo9Var.setListener(new jv8(this, (byte) 9));
        zo9Var.setDelegate(new un9(this, (byte) 7));
        addView(zo9Var, j3f.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.xi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hwb hwbVar;
        ju9 ju9Var = this.s;
        if (ju9Var != null) {
            hwbVar = ((rq9) ju9Var).a.getTextSelectionHelper();
        } else {
            hwbVar = null;
        }
        if (hwbVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            j(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                rwb rwbVar = (rwb) arrayList.get(i);
                canvas.save();
                canvas.translate(rwbVar.getX(), rwbVar.getY());
                hwbVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        wl0 wl0Var;
        ju9 ju9Var = this.s;
        if (ju9Var != null && (wl0Var = this.a) != null) {
            long j = wl0Var.t;
            TL_iv.RichText f = iv9.f(this.r.getText());
            HashMap hashMap = ((rq9) ju9Var).a.v3;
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
        zo9 zo9Var = this.r;
        Layout layout = zo9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new iu9(layout, zo9Var.getPaddingLeft() + zo9Var.getLeft(), zo9Var.getPaddingTop() + zo9Var.getTop(), (byte) 0));
    }

    @Override
    public final void updateColors() {
        zo9 zo9Var = this.r;
        zo9Var.updateColors();
        int i = eyb.xi;
        ayb aybVar = this.n;
        zo9Var.setTextColor(eyb.u0(i, aybVar));
        zo9Var.setHintTextColor(eyb.p1(0.5f, eyb.u0(i, aybVar)));
    }
}
