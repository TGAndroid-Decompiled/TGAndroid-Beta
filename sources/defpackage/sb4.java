package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class sb4 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        Drawable drawable;
        ub4 ub4Var = (ub4) view;
        tb4 tb4Var = (tb4) rfcVar.H;
        int i = ub4.S;
        ArrayList arrayList = ub4Var.d;
        ArrayList arrayList2 = ub4Var.R;
        if (arrayList2 != null) {
            ArrayList arrayList3 = tb4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    sc4 sc4Var = (sc4) arrayList.get(i2);
                    int i3 = ((TL_feed.InterestCategory) arrayList3.get(i2)).id;
                    sc4Var.a(tb4Var.b.contains(Integer.valueOf(i3)), true);
                    sc4Var.setOnClickListener(new w0(tb4Var, i3, (byte) 7));
                }
                return;
            }
        }
        ub4Var.R = new ArrayList(tb4Var.a);
        ub4Var.b();
        ArrayList arrayList4 = tb4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            sc4 sc4Var2 = new sc4(ub4Var, ub4Var.getContext());
            sc4Var2.setTextSize(13.0f);
            sc4Var2.setTypeface(pl.o());
            sc4Var2.setIncludeFontPadding(false);
            sc4Var2.setGravity(17);
            sc4Var2.setText(interestCategory.title);
            sc4Var2.setPadding(pl.M(8.0f), 0, pl.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                cm cmVar = new cm(pl.M(19.0f), sc4Var2);
                sc4Var2.a = cmVar;
                cmVar.y = Integer.valueOf(ub4Var.b);
                sc4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = sc4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = ux3.g(str);
                    if (drawable == null) {
                        drawable = ux3.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        sc4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, pl.M(19.0f), pl.M(19.0f));
                sc4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                sc4Var2.setCompoundDrawablePadding(pl.M(5.0f));
            }
            sc4Var2.a(tb4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            x6f.a(sc4Var2);
            sc4Var2.setContentDescription(interestCategory.title);
            sc4Var2.setOnClickListener(new ig3(tb4Var, interestCategory, (byte) 11));
            arrayList.add(sc4Var2);
            ub4Var.addView(sc4Var2);
        }
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        tb4 tb4Var = (tb4) rfcVar.H;
        tb4 tb4Var2 = (tb4) rfcVar2.H;
        if (tb4Var.a.equals(tb4Var2.a) && tb4Var.b.equals(tb4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        xc4 xc4Var = new xc4(i, hvbVar, context);
        xc4Var.c.setText(ag6.M0(2131747977, null));
        return xc4Var;
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
