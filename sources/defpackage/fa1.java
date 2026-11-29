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
import org.telegram.tgnet.TLRPC;
public final class fa1 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        int i;
        String str;
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i2;
        boolean z3;
        ?? r12;
        int i3;
        ha1 ha1Var = (ha1) ebcVar.H;
        ga1 ga1Var = (ga1) view;
        View.OnClickListener onClickListener = ebcVar.E;
        int i4 = ga1Var.a;
        jd0 jd0Var = ga1Var.b;
        rx8 rx8Var = ga1Var.d;
        ImageView imageView = ga1Var.c;
        boolean z4 = ha1Var.e;
        ArrayList arrayList = ha1Var.c;
        ArrayList arrayList2 = ha1Var.b;
        if (z4) {
            i = 2131231920;
        } else {
            i = 2131231776;
        }
        imageView.setImageResource(i);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        if (nd6.a0) {
            str = "\u202b";
        } else {
            str = "";
        }
        if (arrayList.size() == 1) {
            StringBuilder l = b10.l(str, "  ");
            b2 = 1;
            l.append(nd6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), nd6.t(message.date)));
        }
        byte b3 = ha1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 != b2) {
                if (b3 != 2) {
                    if (b3 == 3) {
                        Drawable mutate = ga1Var.getContext().getResources().getDrawable(2131231940).mutate();
                        boolean z5 = z2;
                        mutate.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                        mutate.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.r7, z5), PorterDuff.Mode.MULTIPLY));
                        spannableString.setSpan(new ImageSpan(mutate, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
                    }
                } else {
                    Drawable mutate2 = ga1Var.getContext().getResources().getDrawable(2131231938).mutate();
                    mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                    mutate2.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.r7, false), PorterDuff.Mode.MULTIPLY));
                    spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
                }
            } else {
                if (ga1Var.h == null) {
                    Drawable mutate3 = ga1Var.getContext().getResources().getDrawable(2131231938).mutate();
                    i3 = 0;
                    mutate3.setBounds(0, 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                    asb.x(rx8Var, mutate3, brb.A6, null, PorterDuff.Mode.MULTIPLY);
                    ga1Var.h = mutate3;
                } else {
                    i3 = 0;
                }
                spannableString.setSpan(new ImageSpan(ga1Var.h, i3), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (ga1Var.f == null) {
                Drawable mutate4 = ga1Var.getContext().getResources().getDrawable(2131231940).mutate();
                i2 = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                asb.x(rx8Var, mutate4, brb.A6, null, PorterDuff.Mode.MULTIPLY);
                ga1Var.f = mutate4;
            } else {
                i2 = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(ga1Var.f, i2), str.length(), str.length() + 1, 33);
        }
        if (ha1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i5 = 0; i5 < Math.min(3, arrayList2.size()); i5++) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(fh3.t((TLObject) arrayList2.get(i5)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(nd6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(aec.h(i4).f());
            rx8Var.setAllowEmojiStatus(r12);
            rx8 rx8Var2 = ga1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            rx8Var2.z(obj, null, sb.toString(), spannableString, false, false);
            jd0Var.setVisibility(r12);
            rx8Var.r.f();
            rx8Var.f = true;
            int min = Math.min(3, arrayList3.size());
            for (int i6 = 0; i6 < min; i6++) {
                jd0Var.b(i6, i4, (TLObject) arrayList3.get(i6));
            }
            z3 = false;
            jd0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            rx8Var.setAllowEmojiStatus(true);
            rx8 rx8Var3 = ga1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            rx8Var3.z(obj, null, null, spannableString2, false, false);
            jd0Var.setVisibility(8);
            rx8Var.f = false;
        }
        imageView.setTag(ha1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = ebcVar.e;
        vh2 vh2Var = ga1Var.e;
        if (vh2Var == null) {
            return;
        }
        vh2Var.a(z6, z3);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ga1(context, i);
    }
}
