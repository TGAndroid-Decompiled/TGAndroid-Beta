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
public final class r91 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        int i;
        String str;
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i2;
        boolean z3;
        ?? r12;
        int i3;
        t91 t91Var = (t91) cdcVar.H;
        s91 s91Var = (s91) view;
        View.OnClickListener onClickListener = cdcVar.E;
        int i4 = s91Var.a;
        tc0 tc0Var = s91Var.b;
        qz8 qz8Var = s91Var.d;
        ImageView imageView = s91Var.c;
        boolean z4 = t91Var.e;
        ArrayList arrayList = t91Var.c;
        ArrayList arrayList2 = t91Var.b;
        if (z4) {
            i = 2131231922;
        } else {
            i = 2131231778;
        }
        imageView.setImageResource(i);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        if (ue6.a0) {
            str = "\u202b";
        } else {
            str = "";
        }
        if (arrayList.size() == 1) {
            StringBuilder l = m00.l(str, "  ");
            b2 = 1;
            l.append(ue6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), ue6.t(message.date)));
        }
        byte b3 = t91Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 != b2) {
                if (b3 != 2) {
                    if (b3 == 3) {
                        Drawable mutate = s91Var.getContext().getResources().getDrawable(2131231942).mutate();
                        boolean z5 = z2;
                        mutate.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                        mutate.setColorFilter(new PorterDuffColorFilter(zsb.w0(null, zsb.r7, z5), PorterDuff.Mode.MULTIPLY));
                        spannableString.setSpan(new ImageSpan(mutate, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
                    }
                } else {
                    Drawable mutate2 = s91Var.getContext().getResources().getDrawable(2131231940).mutate();
                    mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                    mutate2.setColorFilter(new PorterDuffColorFilter(zsb.w0(null, zsb.r7, false), PorterDuff.Mode.MULTIPLY));
                    spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
                }
            } else {
                if (s91Var.h == null) {
                    Drawable mutate3 = s91Var.getContext().getResources().getDrawable(2131231940).mutate();
                    i3 = 0;
                    mutate3.setBounds(0, 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                    xtb.x(qz8Var, mutate3, zsb.A6, null, PorterDuff.Mode.MULTIPLY);
                    s91Var.h = mutate3;
                } else {
                    i3 = 0;
                }
                spannableString.setSpan(new ImageSpan(s91Var.h, i3), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (s91Var.f == null) {
                Drawable mutate4 = s91Var.getContext().getResources().getDrawable(2131231942).mutate();
                i2 = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                xtb.x(qz8Var, mutate4, zsb.A6, null, PorterDuff.Mode.MULTIPLY);
                s91Var.f = mutate4;
            } else {
                i2 = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(s91Var.f, i2), str.length(), str.length() + 1, 33);
        }
        if (t91Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i5 = 0; i5 < Math.min(3, arrayList2.size()); i5++) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(bh3.t((TLObject) arrayList2.get(i5)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(ue6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(yfc.h(i4).f());
            qz8Var.setAllowEmojiStatus(r12);
            qz8 qz8Var2 = s91Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            qz8Var2.y(obj, null, sb.toString(), spannableString, false, false);
            tc0Var.setVisibility(r12);
            qz8Var.r.f();
            qz8Var.f = true;
            int min = Math.min(3, arrayList3.size());
            for (int i6 = 0; i6 < min; i6++) {
                tc0Var.b(i6, i4, (TLObject) arrayList3.get(i6));
            }
            z3 = false;
            tc0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            qz8Var.setAllowEmojiStatus(true);
            qz8 qz8Var3 = s91Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            qz8Var3.y(obj, null, null, spannableString2, false, false);
            tc0Var.setVisibility(8);
            qz8Var.f = false;
        }
        imageView.setTag(t91Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = cdcVar.e;
        qh2 qh2Var = s91Var.e;
        if (qh2Var == null) {
            return;
        }
        qh2Var.a(z6, z3);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new s91(context, i);
    }
}
