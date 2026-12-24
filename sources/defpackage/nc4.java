package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class nc4 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        Drawable drawable;
        pc4 pc4Var = (pc4) view;
        oc4 oc4Var = (oc4) ykcVar.H;
        int i = pc4.S;
        ArrayList arrayList = pc4Var.d;
        ArrayList arrayList2 = pc4Var.R;
        if (arrayList2 != null) {
            ArrayList arrayList3 = oc4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    nd4 nd4Var = (nd4) arrayList.get(i2);
                    int i3 = ((TL_feed.InterestCategory) arrayList3.get(i2)).id;
                    nd4Var.a(oc4Var.b.contains(Integer.valueOf(i3)), true);
                    nd4Var.setOnClickListener(new w0(oc4Var, i3, (byte) 7));
                }
                return;
            }
        }
        pc4Var.R = new ArrayList(oc4Var.a);
        pc4Var.b();
        ArrayList arrayList4 = oc4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            nd4 nd4Var2 = new nd4(pc4Var, pc4Var.getContext());
            nd4Var2.setTextSize(13.0f);
            nd4Var2.setTypeface(bm.o());
            nd4Var2.setIncludeFontPadding(false);
            nd4Var2.setGravity(17);
            nd4Var2.setText(interestCategory.title);
            nd4Var2.setPadding(bm.M(8.0f), 0, bm.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                om omVar = new om(bm.M(19.0f), nd4Var2);
                nd4Var2.a = omVar;
                omVar.y = Integer.valueOf(pc4Var.b);
                nd4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = nd4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = sy3.g(str);
                    if (drawable == null) {
                        drawable = sy3.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        nd4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, bm.M(19.0f), bm.M(19.0f));
                nd4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                nd4Var2.setCompoundDrawablePadding(bm.M(5.0f));
            }
            nd4Var2.a(oc4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            bdf.a(nd4Var2);
            nd4Var2.setContentDescription(interestCategory.title);
            nd4Var2.setOnClickListener(new bh3(oc4Var, interestCategory, (byte) 11));
            arrayList.add(nd4Var2);
            pc4Var.addView(nd4Var2);
        }
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        oc4 oc4Var = (oc4) ykcVar.H;
        oc4 oc4Var2 = (oc4) ykcVar2.H;
        if (oc4Var.a.equals(oc4Var2.a) && oc4Var.b.equals(oc4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        sd4 sd4Var = new sd4(i, k0cVar, context);
        sd4Var.c.setText(wi6.M0(2131747896, null));
        return sd4Var;
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
