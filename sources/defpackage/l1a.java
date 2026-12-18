package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class l1a extends uu9 implements c6c, j4c {
    public final f6c n;
    public final yv9 r;
    public j1a s;
    public final ArrayList w;
    public boolean x;

    public l1a(Context context, f6c f6cVar) {
        super(context);
        this.w = new ArrayList();
        this.n = f6cVar;
        f(cm.M(16.0f), cm.M(1.0f), cm.M(16.0f), cm.M(8.0f));
        yv9 yv9Var = new yv9(context, f6cVar);
        this.r = yv9Var;
        yv9Var.setPadding(cm.M(2.0f), cm.M(1.0f), cm.M(2.0f), cm.M(1.0f));
        yv9Var.setAllowNewlines(false);
        yv9Var.setInputType(147457);
        yv9Var.setGravity(8388659);
        yv9Var.setTextSize(1, Math.max(8, hwa.S0 - 2));
        yv9Var.setTypeface(cm.q1("fonts/rmedium.ttf"));
        yv9Var.setTextColorKey(j6c.xi);
        yv9Var.setAccentHint(true);
        yv9Var.setHint(on6.M0(2131754005, null));
        yv9Var.setListener(new it8(this, (byte) 11));
        yv9Var.setDelegate(new dp9(this, (byte) 9));
        addView(yv9Var, zdf.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.xi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        k4c k4cVar;
        j1a j1aVar = this.s;
        if (j1aVar != null) {
            k4cVar = ((qx9) j1aVar).a.getTextSelectionHelper();
        } else {
            k4cVar = null;
        }
        if (k4cVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            j(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                u4c u4cVar = (u4c) arrayList.get(i);
                canvas.save();
                canvas.translate(u4cVar.getX(), u4cVar.getY());
                k4cVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        mm0 mm0Var;
        j1a j1aVar = this.s;
        if (j1aVar != null && (mm0Var = this.a) != null) {
            long j = mm0Var.t;
            TL_iv.RichText f = i2a.f(this.r.getText());
            HashMap hashMap = ((qx9) j1aVar).a.y3;
            if (f != null && !(f instanceof TL_iv.textEmpty)) {
                hashMap.put(Long.valueOf(j), f);
            } else {
                hashMap.remove(Long.valueOf(j));
            }
        }
    }

    public mm0 getRow() {
        return this.a;
    }

    @Override
    public final void j(ArrayList arrayList) {
        yv9 yv9Var = this.r;
        Layout layout = yv9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new i1a(layout, yv9Var.getPaddingLeft() + yv9Var.getLeft(), yv9Var.getPaddingTop() + yv9Var.getTop(), (byte) 0));
    }

    @Override
    public final void updateColors() {
        yv9 yv9Var = this.r;
        yv9Var.updateColors();
        int i = j6c.xi;
        f6c f6cVar = this.n;
        yv9Var.setTextColor(j6c.u0(i, f6cVar));
        yv9Var.setHintTextColor(j6c.p1(0.5f, j6c.u0(i, f6cVar)));
    }
}
