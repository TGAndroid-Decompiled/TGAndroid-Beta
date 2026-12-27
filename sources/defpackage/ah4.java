package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class ah4 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        Drawable drawable;
        ch4 ch4Var = (ch4) view;
        bh4 bh4Var = (bh4) lceVar.H;
        int i = ch4.V;
        ArrayList arrayList = ch4Var.d;
        ArrayList arrayList2 = ch4Var.U;
        if (arrayList2 != null) {
            ArrayList arrayList3 = bh4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    ai4 ai4Var = (ai4) arrayList.get(i2);
                    int i3 = ((TL_feed.InterestCategory) arrayList3.get(i2)).id;
                    ai4Var.a(bh4Var.b.contains(Integer.valueOf(i3)), true);
                    ai4Var.setOnClickListener(new v0(bh4Var, i3, (byte) 7));
                }
                return;
            }
        }
        ch4Var.U = new ArrayList(bh4Var.a);
        ch4Var.b();
        ArrayList arrayList4 = bh4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            ai4 ai4Var2 = new ai4(ch4Var, ch4Var.getContext());
            ai4Var2.setTextSize(13.0f);
            ai4Var2.setTypeface(an.o());
            ai4Var2.setIncludeFontPadding(false);
            ai4Var2.setGravity(17);
            ai4Var2.setText(interestCategory.title);
            ai4Var2.setPadding(an.M(8.0f), 0, an.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                nn nnVar = new nn(an.M(19.0f), ai4Var2);
                ai4Var2.a = nnVar;
                nnVar.y = Integer.valueOf(ch4Var.b);
                ai4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = ai4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = p24.g(str);
                    if (drawable == null) {
                        drawable = p24.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        ai4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, an.M(19.0f), an.M(19.0f));
                ai4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                ai4Var2.setCompoundDrawablePadding(an.M(5.0f));
            }
            ai4Var2.a(bh4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            m6h.a(ai4Var2);
            ai4Var2.setContentDescription(interestCategory.title);
            ai4Var2.setOnClickListener(new qk3(bh4Var, interestCategory, (byte) 11));
            arrayList.add(ai4Var2);
            ch4Var.addView(ai4Var2);
        }
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        bh4 bh4Var = (bh4) lceVar.H;
        bh4 bh4Var2 = (bh4) lceVar2.H;
        if (bh4Var.a.equals(bh4Var2.a) && bh4Var.b.equals(bh4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        fi4 fi4Var = new fi4(i, krdVar, context);
        fi4Var.c.setText(qo6.M0(2131747868, null));
        return fi4Var;
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
