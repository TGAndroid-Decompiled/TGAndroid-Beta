package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class hh4 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        Drawable drawable;
        jh4 jh4Var = (jh4) view;
        ih4 ih4Var = (ih4) htcVar.H;
        int i = jh4.V;
        ArrayList arrayList = jh4Var.d;
        ArrayList arrayList2 = jh4Var.U;
        if (arrayList2 != null) {
            ArrayList arrayList3 = ih4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    hi4 hi4Var = (hi4) arrayList.get(i2);
                    int i3 = ((TL_feed.InterestCategory) arrayList3.get(i2)).id;
                    hi4Var.a(ih4Var.b.contains(Integer.valueOf(i3)), true);
                    hi4Var.setOnClickListener(new v0(ih4Var, i3, (byte) 7));
                }
                return;
            }
        }
        jh4Var.U = new ArrayList(ih4Var.a);
        jh4Var.b();
        ArrayList arrayList4 = ih4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            hi4 hi4Var2 = new hi4(jh4Var, jh4Var.getContext());
            hi4Var2.setTextSize(13.0f);
            hi4Var2.setTypeface(cn.o());
            hi4Var2.setIncludeFontPadding(false);
            hi4Var2.setGravity(17);
            hi4Var2.setText(interestCategory.title);
            hi4Var2.setPadding(cn.M(8.0f), 0, cn.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                pn pnVar = new pn(cn.M(19.0f), hi4Var2);
                hi4Var2.a = pnVar;
                pnVar.y = Integer.valueOf(jh4Var.b);
                hi4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = hi4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = u24.g(str);
                    if (drawable == null) {
                        drawable = u24.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        hi4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, cn.M(19.0f), cn.M(19.0f));
                hi4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                hi4Var2.setCompoundDrawablePadding(cn.M(5.0f));
            }
            hi4Var2.a(ih4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            anf.a(hi4Var2);
            hi4Var2.setContentDescription(interestCategory.title);
            hi4Var2.setOnClickListener(new yk3(ih4Var, interestCategory, (byte) 11));
            arrayList.add(hi4Var2);
            jh4Var.addView(hi4Var2);
        }
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        ih4 ih4Var = (ih4) htcVar.H;
        ih4 ih4Var2 = (ih4) htcVar2.H;
        if (ih4Var.a.equals(ih4Var2.a) && ih4Var.b.equals(ih4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        mi4 mi4Var = new mi4(i, h8cVar, context);
        mi4Var.c.setText(xo6.M0(2131747865, null));
        return mi4Var;
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
