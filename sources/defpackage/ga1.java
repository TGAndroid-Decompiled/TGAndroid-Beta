package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class ga1 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        int i;
        String str;
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i2;
        boolean z3;
        ?? r12;
        int i3;
        ia1 ia1Var = (ia1) affVar.H;
        ha1 ha1Var = (ha1) view;
        View.OnClickListener onClickListener = affVar.E;
        int i4 = ha1Var.a;
        de0 de0Var = ha1Var.b;
        f09 f09Var = ha1Var.d;
        ImageView imageView = ha1Var.c;
        boolean z4 = ia1Var.e;
        ArrayList arrayList = ia1Var.c;
        ArrayList arrayList2 = ia1Var.b;
        if (z4) {
            i = 2131231928;
        } else {
            i = 2131231784;
        }
        imageView.setImageResource(i);
        fac facVar = (fac) arrayList.get(0);
        if (rf6.a0) {
            str = "\u202b";
        } else {
            str = "";
        }
        if (arrayList.size() == 1) {
            StringBuilder l = c50.l(str, "  ");
            b2 = 1;
            l.append(rf6.t(facVar.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), rf6.t(facVar.date)));
        }
        byte b3 = ia1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 != b2) {
                if (b3 != 2) {
                    if (b3 == 3) {
                        Drawable mutate = ha1Var.getContext().getResources().getDrawable(2131231948).mutate();
                        boolean z5 = z2;
                        mutate.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                        mutate.setColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.l7, z5), PorterDuff.Mode.MULTIPLY));
                        spannableString.setSpan(new ImageSpan(mutate, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
                    }
                } else {
                    Drawable mutate2 = ha1Var.getContext().getResources().getDrawable(2131231946).mutate();
                    mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                    mutate2.setColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.l7, false), PorterDuff.Mode.MULTIPLY));
                    spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
                }
            } else {
                if (ha1Var.h == null) {
                    Drawable mutate3 = ha1Var.getContext().getResources().getDrawable(2131231946).mutate();
                    i3 = 0;
                    mutate3.setBounds(0, 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                    bwe.x(f09Var, mutate3, ave.u6, null, PorterDuff.Mode.MULTIPLY);
                    ha1Var.h = mutate3;
                } else {
                    i3 = 0;
                }
                spannableString.setSpan(new ImageSpan(ha1Var.h, i3), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (ha1Var.f == null) {
                Drawable mutate4 = ha1Var.getContext().getResources().getDrawable(2131231948).mutate();
                i2 = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                bwe.x(f09Var, mutate4, ave.u6, null, PorterDuff.Mode.MULTIPLY);
                ha1Var.f = mutate4;
            } else {
                i2 = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(ha1Var.f, i2), str.length(), str.length() + 1, 33);
        }
        if (ia1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i5 = 0; i5 < Math.min(3, arrayList2.size()); i5++) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(nth.t((TLObject) arrayList2.get(i5)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(rf6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(zhf.h(i4).f());
            f09Var.setAllowEmojiStatus(r12);
            f09 f09Var2 = ha1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            f09Var2.v(obj, null, sb.toString(), spannableString, false, false);
            de0Var.setVisibility(r12);
            f09Var.n.f();
            f09Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i6 = 0; i6 < min; i6++) {
                de0Var.b(i6, i4, (TLObject) arrayList3.get(i6));
            }
            z3 = false;
            de0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            f09Var.setAllowEmojiStatus(true);
            f09 f09Var3 = ha1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            f09Var3.v(obj, null, null, spannableString2, false, false);
            de0Var.setVisibility(8);
            f09Var.e = false;
        }
        imageView.setTag(ia1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = affVar.e;
        xg2 xg2Var = ha1Var.e;
        if (xg2Var == null) {
            return;
        }
        xg2Var.a(z6, z3);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new ha1(context, i);
    }
}
