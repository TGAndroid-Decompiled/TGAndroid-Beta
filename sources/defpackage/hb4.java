package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class hb4 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        Drawable drawable;
        jb4 jb4Var = (jb4) view;
        ib4 ib4Var = (ib4) affVar.H;
        int i = jb4.V;
        ArrayList arrayList = jb4Var.d;
        ArrayList arrayList2 = jb4Var.U;
        if (arrayList2 != null) {
            ArrayList arrayList3 = ib4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    hc4 hc4Var = (hc4) arrayList.get(i2);
                    int i3 = ((cjd) arrayList3.get(i2)).id;
                    hc4Var.a(ib4Var.b.contains(Integer.valueOf(i3)), true);
                    hc4Var.setOnClickListener(new v0(ib4Var, i3, (byte) 7));
                }
                return;
            }
        }
        jb4Var.U = new ArrayList(ib4Var.a);
        jb4Var.b();
        ArrayList arrayList4 = ib4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            cjd cjdVar = (cjd) obj;
            hc4 hc4Var2 = new hc4(jb4Var, jb4Var.getContext());
            hc4Var2.setTextSize(13.0f);
            hc4Var2.setTypeface(pm.o());
            hc4Var2.setIncludeFontPadding(false);
            hc4Var2.setGravity(17);
            hc4Var2.setText(cjdVar.title);
            hc4Var2.setPadding(pm.M(8.0f), 0, pm.M(11.0f), 0);
            if (cjdVar.emoji_document_id != 0) {
                cn cnVar = new cn(pm.M(19.0f), hc4Var2);
                hc4Var2.a = cnVar;
                cnVar.y = Integer.valueOf(jb4Var.b);
                hc4Var2.a.j(cjdVar.emoji_document_id, false);
                drawable = hc4Var2.a;
            } else {
                String str = cjdVar.emoji;
                if (str != null) {
                    drawable = wx3.g(str);
                    if (drawable == null) {
                        drawable = wx3.g(cjdVar.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        hc4Var2.setText(cjdVar.emoji + " " + cjdVar.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, pm.M(19.0f), pm.M(19.0f));
                hc4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                hc4Var2.setCompoundDrawablePadding(pm.M(5.0f));
            }
            hc4Var2.a(ib4Var.b.contains(Integer.valueOf(cjdVar.id)), false);
            u8i.a(hc4Var2);
            hc4Var2.setContentDescription(cjdVar.title);
            hc4Var2.setOnClickListener(new ug3(ib4Var, cjdVar, (byte) 10));
            arrayList.add(hc4Var2);
            jb4Var.addView(hc4Var2);
        }
    }

    @Override
    public final boolean c(aff affVar, aff affVar2) {
        ib4 ib4Var = (ib4) affVar.H;
        ib4 ib4Var2 = (ib4) affVar2.H;
        if (ib4Var.a.equals(ib4Var2.a) && ib4Var.b.equals(ib4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        mc4 mc4Var = new mc4(i, wueVar, context);
        mc4Var.c.setText(rf6.M0(2131747835, null));
        return mc4Var;
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
