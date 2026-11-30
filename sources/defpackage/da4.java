package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class da4 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        Drawable drawable;
        ga4 ga4Var = (ga4) view;
        ea4 ea4Var = (ea4) accVar.H;
        int i = ga4.e;
        ArrayList arrayList = ga4Var.d;
        int i2 = 0;
        if (arrayList != null) {
            ArrayList arrayList2 = ea4Var.a;
            if (arrayList.equals(arrayList2)) {
                while (i2 < arrayList2.size()) {
                    int i3 = i2 + 1;
                    fa4 fa4Var = (fa4) ga4Var.getChildAt(i3);
                    int i4 = ((TL_feed.InterestCategory) arrayList2.get(i2)).id;
                    fa4Var.a(ea4Var.b.contains(Integer.valueOf(i4)), true);
                    fa4Var.setOnClickListener(new w0(ea4Var, i4, (byte) 7));
                    i2 = i3;
                }
                return;
            }
        }
        ga4Var.d = new ArrayList(ea4Var.a);
        while (ga4Var.getChildCount() > 1) {
            ga4Var.removeViewAt(ga4Var.getChildCount() - 1);
        }
        ArrayList arrayList3 = ea4Var.a;
        int size = arrayList3.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList3.get(i5);
            i5++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            fa4 fa4Var2 = new fa4(ga4Var, ga4Var.getContext());
            fa4Var2.setTextSize(13.0f);
            fa4Var2.setTypeface(hl.o());
            fa4Var2.setIncludeFontPadding(false);
            fa4Var2.setGravity(17);
            fa4Var2.setText(interestCategory.title);
            fa4Var2.setPadding(hl.M(8.0f), 0, hl.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                ul ulVar = new ul(hl.M(19.0f), fa4Var2);
                fa4Var2.a = ulVar;
                ulVar.y = Integer.valueOf(ga4Var.c);
                fa4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = fa4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = bw3.g(str);
                    if (drawable == null) {
                        drawable = bw3.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        fa4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, hl.M(19.0f), hl.M(19.0f));
                fa4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                fa4Var2.setCompoundDrawablePadding(hl.M(5.0f));
            }
            fa4Var2.a(ea4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            c3f.a(fa4Var2);
            fa4Var2.setContentDescription(interestCategory.title);
            fa4Var2.setOnClickListener(new ve3(ea4Var, interestCategory, (byte) 11));
            ga4Var.addView(fa4Var2);
        }
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        ea4 ea4Var = (ea4) accVar.H;
        ea4 ea4Var2 = (ea4) accVar2.H;
        if (ea4Var.a.equals(ea4Var2.a) && ea4Var.b.equals(ea4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new ga4(i, trbVar, context);
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
