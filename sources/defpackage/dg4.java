package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class dg4 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        Drawable drawable;
        fg4 fg4Var = (fg4) view;
        eg4 eg4Var = (eg4) zqcVar.H;
        int i = fg4.V;
        ArrayList arrayList = fg4Var.d;
        ArrayList arrayList2 = fg4Var.U;
        if (arrayList2 != null) {
            ArrayList arrayList3 = eg4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    dh4 dh4Var = (dh4) arrayList.get(i2);
                    int i3 = ((TL_feed.InterestCategory) arrayList3.get(i2)).id;
                    dh4Var.a(eg4Var.b.contains(Integer.valueOf(i3)), true);
                    dh4Var.setOnClickListener(new v0(eg4Var, i3, (byte) 7));
                }
                return;
            }
        }
        fg4Var.U = new ArrayList(eg4Var.a);
        fg4Var.b();
        ArrayList arrayList4 = eg4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            dh4 dh4Var2 = new dh4(fg4Var, fg4Var.getContext());
            dh4Var2.setTextSize(13.0f);
            dh4Var2.setTypeface(cm.o());
            dh4Var2.setIncludeFontPadding(false);
            dh4Var2.setGravity(17);
            dh4Var2.setText(interestCategory.title);
            dh4Var2.setPadding(cm.M(8.0f), 0, cm.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                pm pmVar = new pm(cm.M(19.0f), dh4Var2);
                dh4Var2.a = pmVar;
                pmVar.y = Integer.valueOf(fg4Var.b);
                dh4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = dh4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = m14.g(str);
                    if (drawable == null) {
                        drawable = m14.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        dh4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, cm.M(19.0f), cm.M(19.0f));
                dh4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                dh4Var2.setCompoundDrawablePadding(cm.M(5.0f));
            }
            dh4Var2.a(eg4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            nkf.a(dh4Var2);
            dh4Var2.setContentDescription(interestCategory.title);
            dh4Var2.setOnClickListener(new tj3(eg4Var, interestCategory, (byte) 11));
            arrayList.add(dh4Var2);
            fg4Var.addView(dh4Var2);
        }
    }

    @Override
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        eg4 eg4Var = (eg4) zqcVar.H;
        eg4 eg4Var2 = (eg4) zqcVar2.H;
        if (eg4Var.a.equals(eg4Var2.a) && eg4Var.b.equals(eg4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        ih4 ih4Var = new ih4(i, f6cVar, context);
        ih4Var.c.setText(on6.M0(2131747909, null));
        return ih4Var;
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
