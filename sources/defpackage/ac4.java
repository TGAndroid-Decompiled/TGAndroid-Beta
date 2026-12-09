package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class ac4 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        Drawable drawable;
        cc4 cc4Var = (cc4) view;
        bc4 bc4Var = (bc4) sgcVar.H;
        int i = cc4.S;
        ArrayList arrayList = cc4Var.d;
        ArrayList arrayList2 = cc4Var.R;
        if (arrayList2 != null) {
            ArrayList arrayList3 = bc4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    ad4 ad4Var = (ad4) arrayList.get(i2);
                    int i3 = ((TL_feed.InterestCategory) arrayList3.get(i2)).id;
                    ad4Var.a(bc4Var.b.contains(Integer.valueOf(i3)), true);
                    ad4Var.setOnClickListener(new w0(bc4Var, i3, (byte) 7));
                }
                return;
            }
        }
        cc4Var.R = new ArrayList(bc4Var.a);
        cc4Var.b();
        ArrayList arrayList4 = bc4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            ad4 ad4Var2 = new ad4(cc4Var, cc4Var.getContext());
            ad4Var2.setTextSize(13.0f);
            ad4Var2.setTypeface(bm.o());
            ad4Var2.setIncludeFontPadding(false);
            ad4Var2.setGravity(17);
            ad4Var2.setText(interestCategory.title);
            ad4Var2.setPadding(bm.M(8.0f), 0, bm.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                om omVar = new om(bm.M(19.0f), ad4Var2);
                ad4Var2.a = omVar;
                omVar.y = Integer.valueOf(cc4Var.b);
                ad4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = ad4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = dy3.g(str);
                    if (drawable == null) {
                        drawable = dy3.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        ad4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, bm.M(19.0f), bm.M(19.0f));
                ad4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                ad4Var2.setCompoundDrawablePadding(bm.M(5.0f));
            }
            ad4Var2.a(bc4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            w7f.a(ad4Var2);
            ad4Var2.setContentDescription(interestCategory.title);
            ad4Var2.setOnClickListener(new tg3(bc4Var, interestCategory, (byte) 11));
            arrayList.add(ad4Var2);
            cc4Var.addView(ad4Var2);
        }
    }

    @Override
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        bc4 bc4Var = (bc4) sgcVar.H;
        bc4 bc4Var2 = (bc4) sgcVar2.H;
        if (bc4Var.a.equals(bc4Var2.a) && bc4Var.b.equals(bc4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        fd4 fd4Var = new fd4(i, iwbVar, context);
        fd4Var.c.setText(kh6.M0(2131747969, null));
        return fd4Var;
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
