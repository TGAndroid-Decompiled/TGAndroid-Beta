package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class qa4 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        Drawable drawable;
        ta4 ta4Var = (ta4) view;
        ra4 ra4Var = (ra4) ebcVar.H;
        int i = ta4.e;
        ArrayList arrayList = ta4Var.d;
        int i2 = 0;
        if (arrayList != null) {
            ArrayList arrayList2 = ra4Var.a;
            if (arrayList.equals(arrayList2)) {
                while (i2 < arrayList2.size()) {
                    int i3 = i2 + 1;
                    sa4 sa4Var = (sa4) ta4Var.getChildAt(i3);
                    int i4 = ((TL_feed.InterestCategory) arrayList2.get(i2)).id;
                    sa4Var.a(ra4Var.b.contains(Integer.valueOf(i4)), true);
                    sa4Var.setOnClickListener(new w0(ra4Var, i4, (byte) 7));
                    i2 = i3;
                }
                return;
            }
        }
        ta4Var.d = new ArrayList(ra4Var.a);
        while (ta4Var.getChildCount() > 1) {
            ta4Var.removeViewAt(ta4Var.getChildCount() - 1);
        }
        ArrayList arrayList3 = ra4Var.a;
        int size = arrayList3.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList3.get(i5);
            i5++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            sa4 sa4Var2 = new sa4(ta4Var, ta4Var.getContext());
            sa4Var2.setTextSize(13.0f);
            sa4Var2.setTypeface(hm.o());
            sa4Var2.setIncludeFontPadding(false);
            sa4Var2.setGravity(17);
            sa4Var2.setText(interestCategory.title);
            sa4Var2.setPadding(hm.L(8.0f), 0, hm.L(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                um umVar = new um(hm.L(19.0f), sa4Var2);
                sa4Var2.a = umVar;
                umVar.y = Integer.valueOf(ta4Var.c);
                sa4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = sa4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = uw3.g(str);
                    if (drawable == null) {
                        drawable = uw3.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        sa4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, hm.L(19.0f), hm.L(19.0f));
                sa4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                sa4Var2.setCompoundDrawablePadding(hm.L(5.0f));
            }
            sa4Var2.a(ra4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            s1f.a(sa4Var2);
            sa4Var2.setContentDescription(interestCategory.title);
            sa4Var2.setOnClickListener(new sf3(ra4Var, interestCategory, (byte) 11));
            ta4Var.addView(sa4Var2);
        }
    }

    @Override
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        ra4 ra4Var = (ra4) ebcVar.H;
        ra4 ra4Var2 = (ra4) ebcVar2.H;
        if (ra4Var.a.equals(ra4Var2.a) && ra4Var.b.equals(ra4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ta4(i, wqbVar, context);
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
