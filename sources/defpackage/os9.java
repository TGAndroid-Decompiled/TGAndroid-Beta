package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class os9 extends bm9 implements kvb, stb {
    public final nvb n;
    public final en9 r;
    public ms9 s;
    public final ArrayList w;
    public boolean x;

    public os9(Context context, nvb nvbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = nvbVar;
        f(ul.M(16.0f), ul.M(1.0f), ul.M(16.0f), ul.M(8.0f));
        en9 en9Var = new en9(context, nvbVar);
        this.r = en9Var;
        en9Var.setPadding(ul.M(2.0f), ul.M(1.0f), ul.M(2.0f), ul.M(1.0f));
        en9Var.setAllowNewlines(false);
        en9Var.setInputType(147457);
        en9Var.setGravity(8388659);
        en9Var.setTextSize(1, Math.max(8, fma.R0 - 2));
        en9Var.setTypeface(ul.p1("fonts/rmedium.ttf"));
        en9Var.setTextColorKey(svb.Di);
        en9Var.setAccentHint(true);
        en9Var.setHint(fg6.M0(2131754005, null));
        en9Var.setListener(new cp8(this, (byte) 10));
        en9Var.setDelegate(new am9(this, (byte) 7));
        addView(en9Var, n0f.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Di));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ttb ttbVar;
        ms9 ms9Var = this.s;
        if (ms9Var != null) {
            ttbVar = ((vo9) ms9Var).a.getTextSelectionHelper();
        } else {
            ttbVar = null;
        }
        if (ttbVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            j(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                dub dubVar = (dub) arrayList.get(i);
                canvas.save();
                canvas.translate(dubVar.getX(), dubVar.getY());
                ttbVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        ql0 ql0Var;
        ms9 ms9Var = this.s;
        if (ms9Var != null && (ql0Var = this.a) != null) {
            long j = ql0Var.t;
            TL_iv.RichText f = mt9.f(this.r.getText());
            HashMap hashMap = ((vo9) ms9Var).a.v3;
            if (f != null && !(f instanceof TL_iv.textEmpty)) {
                hashMap.put(Long.valueOf(j), f);
            } else {
                hashMap.remove(Long.valueOf(j));
            }
        }
    }

    public ql0 getRow() {
        return this.a;
    }

    @Override
    public final void j(ArrayList arrayList) {
        en9 en9Var = this.r;
        Layout layout = en9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new ls9(layout, en9Var.getPaddingLeft() + en9Var.getLeft(), en9Var.getPaddingTop() + en9Var.getTop(), (byte) 0));
    }

    @Override
    public final void updateColors() {
        en9 en9Var = this.r;
        en9Var.updateColors();
        int i = svb.Di;
        nvb nvbVar = this.n;
        en9Var.setTextColor(svb.w0(i, nvbVar));
        en9Var.setHintTextColor(svb.r1(0.5f, svb.w0(i, nvbVar)));
    }
}
