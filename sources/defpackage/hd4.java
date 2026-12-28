package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class hd4 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        Drawable drawable;
        jd4 jd4Var = (jd4) view;
        id4 id4Var = (id4) d3fVar.H;
        int i = jd4.V;
        ArrayList arrayList = jd4Var.d;
        ArrayList arrayList2 = jd4Var.U;
        if (arrayList2 != null) {
            ArrayList arrayList3 = id4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    he4 he4Var = (he4) arrayList.get(i2);
                    int i3 = ((f8d) arrayList3.get(i2)).id;
                    he4Var.a(id4Var.b.contains(Integer.valueOf(i3)), true);
                    he4Var.setOnClickListener(new v0(id4Var, i3, (byte) 7));
                }
                return;
            }
        }
        jd4Var.U = new ArrayList(id4Var.a);
        jd4Var.b();
        ArrayList arrayList4 = id4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            f8d f8dVar = (f8d) obj;
            he4 he4Var2 = new he4(jd4Var, jd4Var.getContext());
            he4Var2.setTextSize(13.0f);
            he4Var2.setTypeface(nm.o());
            he4Var2.setIncludeFontPadding(false);
            he4Var2.setGravity(17);
            he4Var2.setText(f8dVar.title);
            he4Var2.setPadding(nm.M(8.0f), 0, nm.M(11.0f), 0);
            if (f8dVar.emoji_document_id != 0) {
                an anVar = new an(nm.M(19.0f), he4Var2);
                he4Var2.a = anVar;
                anVar.y = Integer.valueOf(jd4Var.b);
                he4Var2.a.j(f8dVar.emoji_document_id, false);
                drawable = he4Var2.a;
            } else {
                String str = f8dVar.emoji;
                if (str != null) {
                    drawable = nz3.g(str);
                    if (drawable == null) {
                        drawable = nz3.g(f8dVar.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        he4Var2.setText(f8dVar.emoji + " " + f8dVar.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, nm.M(19.0f), nm.M(19.0f));
                he4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                he4Var2.setCompoundDrawablePadding(nm.M(5.0f));
            }
            he4Var2.a(id4Var.b.contains(Integer.valueOf(f8dVar.id)), false);
            cxh.a(he4Var2);
            he4Var2.setContentDescription(f8dVar.title);
            he4Var2.setOnClickListener(new uh3(id4Var, f8dVar, (byte) 11));
            arrayList.add(he4Var2);
            jd4Var.addView(he4Var2);
        }
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        id4 id4Var = (id4) d3fVar.H;
        id4 id4Var2 = (id4) d3fVar2.H;
        if (id4Var.a.equals(id4Var2.a) && id4Var.b.equals(id4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        me4 me4Var = new me4(i, wieVar, context);
        me4Var.c.setText(ki6.M0(2131747868, null));
        return me4Var;
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
