package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class tb4 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        Drawable drawable;
        wb4 wb4Var = (wb4) view;
        ub4 ub4Var = (ub4) cecVar.H;
        int i = wb4.e;
        ArrayList arrayList = wb4Var.d;
        int i2 = 0;
        if (arrayList != null) {
            ArrayList arrayList2 = ub4Var.a;
            if (arrayList.equals(arrayList2)) {
                while (i2 < arrayList2.size()) {
                    int i3 = i2 + 1;
                    vb4 vb4Var = (vb4) wb4Var.getChildAt(i3);
                    int i4 = ((TL_feed.InterestCategory) arrayList2.get(i2)).id;
                    vb4Var.a(ub4Var.b.contains(Integer.valueOf(i4)), true);
                    vb4Var.setOnClickListener(new w0(ub4Var, i4, (byte) 7));
                    i2 = i3;
                }
                return;
            }
        }
        wb4Var.d = new ArrayList(ub4Var.a);
        while (wb4Var.getChildCount() > 1) {
            wb4Var.removeViewAt(wb4Var.getChildCount() - 1);
        }
        ArrayList arrayList3 = ub4Var.a;
        int size = arrayList3.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList3.get(i5);
            i5++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            vb4 vb4Var2 = new vb4(wb4Var, wb4Var.getContext());
            vb4Var2.setTextSize(13.0f);
            vb4Var2.setTypeface(ol.o());
            vb4Var2.setIncludeFontPadding(false);
            vb4Var2.setGravity(17);
            vb4Var2.setText(interestCategory.title);
            vb4Var2.setPadding(ol.M(8.0f), 0, ol.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                bm bmVar = new bm(ol.M(19.0f), vb4Var2);
                vb4Var2.a = bmVar;
                bmVar.y = Integer.valueOf(wb4Var.c);
                vb4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = vb4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = sx3.g(str);
                    if (drawable == null) {
                        drawable = sx3.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        vb4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, ol.M(19.0f), ol.M(19.0f));
                vb4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                vb4Var2.setCompoundDrawablePadding(ol.M(5.0f));
            }
            vb4Var2.a(ub4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            e5f.a(vb4Var2);
            vb4Var2.setContentDescription(interestCategory.title);
            vb4Var2.setOnClickListener(new ig3(ub4Var, interestCategory, (byte) 11));
            wb4Var.addView(vb4Var2);
        }
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        ub4 ub4Var = (ub4) cecVar.H;
        ub4 ub4Var2 = (ub4) cecVar2.H;
        if (ub4Var.a.equals(ub4Var2.a) && ub4Var.b.equals(ub4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new wb4(i, stbVar, context);
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
