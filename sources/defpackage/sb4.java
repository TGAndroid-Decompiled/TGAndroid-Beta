package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class sb4 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        Drawable drawable;
        vb4 vb4Var = (vb4) view;
        tb4 tb4Var = (tb4) becVar.H;
        int i = vb4.e;
        ArrayList arrayList = vb4Var.d;
        int i2 = 0;
        if (arrayList != null) {
            ArrayList arrayList2 = tb4Var.a;
            if (arrayList.equals(arrayList2)) {
                while (i2 < arrayList2.size()) {
                    int i3 = i2 + 1;
                    ub4 ub4Var = (ub4) vb4Var.getChildAt(i3);
                    int i4 = ((TL_feed.InterestCategory) arrayList2.get(i2)).id;
                    ub4Var.a(tb4Var.b.contains(Integer.valueOf(i4)), true);
                    ub4Var.setOnClickListener(new w0(tb4Var, i4, (byte) 7));
                    i2 = i3;
                }
                return;
            }
        }
        vb4Var.d = new ArrayList(tb4Var.a);
        while (vb4Var.getChildCount() > 1) {
            vb4Var.removeViewAt(vb4Var.getChildCount() - 1);
        }
        ArrayList arrayList3 = tb4Var.a;
        int size = arrayList3.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList3.get(i5);
            i5++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            ub4 ub4Var2 = new ub4(vb4Var, vb4Var.getContext());
            ub4Var2.setTextSize(13.0f);
            ub4Var2.setTypeface(ol.o());
            ub4Var2.setIncludeFontPadding(false);
            ub4Var2.setGravity(17);
            ub4Var2.setText(interestCategory.title);
            ub4Var2.setPadding(ol.M(8.0f), 0, ol.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                bm bmVar = new bm(ol.M(19.0f), ub4Var2);
                ub4Var2.a = bmVar;
                bmVar.y = Integer.valueOf(vb4Var.c);
                ub4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = ub4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = sx3.g(str);
                    if (drawable == null) {
                        drawable = sx3.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        ub4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, ol.M(19.0f), ol.M(19.0f));
                ub4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                ub4Var2.setCompoundDrawablePadding(ol.M(5.0f));
            }
            ub4Var2.a(tb4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            d5f.a(ub4Var2);
            ub4Var2.setContentDescription(interestCategory.title);
            ub4Var2.setOnClickListener(new ig3(tb4Var, interestCategory, (byte) 11));
            vb4Var.addView(ub4Var2);
        }
    }

    @Override
    public final boolean c(bec becVar, bec becVar2) {
        tb4 tb4Var = (tb4) becVar.H;
        tb4 tb4Var2 = (tb4) becVar2.H;
        if (tb4Var.a.equals(tb4Var2.a) && tb4Var.b.equals(tb4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new vb4(i, rtbVar, context);
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
