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
public final class oa1 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        int i;
        String str;
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i2;
        boolean z3;
        ?? r12;
        int i3;
        qa1 qa1Var = (qa1) ggcVar.H;
        pa1 pa1Var = (pa1) view;
        View.OnClickListener onClickListener = ggcVar.E;
        int i4 = pa1Var.a;
        rd0 rd0Var = pa1Var.b;
        b39 b39Var = pa1Var.d;
        ImageView imageView = pa1Var.c;
        boolean z4 = qa1Var.e;
        ArrayList arrayList = qa1Var.c;
        ArrayList arrayList2 = qa1Var.b;
        if (z4) {
            i = 2131231923;
        } else {
            i = 2131231779;
        }
        imageView.setImageResource(i);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        if (jh6.a0) {
            str = "\u202b";
        } else {
            str = "";
        }
        if (arrayList.size() == 1) {
            StringBuilder l = j10.l(str, "  ");
            b2 = 1;
            l.append(jh6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), jh6.t(message.date)));
        }
        byte b3 = qa1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 != b2) {
                if (b3 != 2) {
                    if (b3 == 3) {
                        Drawable mutate = pa1Var.getContext().getResources().getDrawable(2131231943).mutate();
                        boolean z5 = z2;
                        mutate.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                        mutate.setColorFilter(new PorterDuffColorFilter(jwb.x0(null, jwb.r7, z5), PorterDuff.Mode.MULTIPLY));
                        spannableString.setSpan(new ImageSpan(mutate, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
                    }
                } else {
                    Drawable mutate2 = pa1Var.getContext().getResources().getDrawable(2131231941).mutate();
                    mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                    mutate2.setColorFilter(new PorterDuffColorFilter(jwb.x0(null, jwb.r7, false), PorterDuff.Mode.MULTIPLY));
                    spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
                }
            } else {
                if (pa1Var.h == null) {
                    Drawable mutate3 = pa1Var.getContext().getResources().getDrawable(2131231941).mutate();
                    i3 = 0;
                    mutate3.setBounds(0, 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                    hxb.x(b39Var, mutate3, jwb.A6, null, PorterDuff.Mode.MULTIPLY);
                    pa1Var.h = mutate3;
                } else {
                    i3 = 0;
                }
                spannableString.setSpan(new ImageSpan(pa1Var.h, i3), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (pa1Var.f == null) {
                Drawable mutate4 = pa1Var.getContext().getResources().getDrawable(2131231943).mutate();
                i2 = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                hxb.x(b39Var, mutate4, jwb.A6, null, PorterDuff.Mode.MULTIPLY);
                pa1Var.f = mutate4;
            } else {
                i2 = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(pa1Var.f, i2), str.length(), str.length() + 1, 33);
        }
        if (qa1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i5 = 0; i5 < Math.min(3, arrayList2.size()); i5++) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(fi3.t((TLObject) arrayList2.get(i5)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(jh6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(djc.h(i4).f());
            b39Var.setAllowEmojiStatus(r12);
            b39 b39Var2 = pa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            b39Var2.x(obj, null, sb.toString(), spannableString, false, false);
            rd0Var.setVisibility(r12);
            b39Var.n.f();
            b39Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i6 = 0; i6 < min; i6++) {
                rd0Var.b(i6, i4, (TLObject) arrayList3.get(i6));
            }
            z3 = false;
            rd0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            b39Var.setAllowEmojiStatus(true);
            b39 b39Var3 = pa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            b39Var3.x(obj, null, null, spannableString2, false, false);
            rd0Var.setVisibility(8);
            b39Var.e = false;
        }
        imageView.setTag(qa1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = ggcVar.e;
        mi2 mi2Var = pa1Var.e;
        if (mi2Var == null) {
            return;
        }
        mi2Var.a(z6, z3);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new pa1(context, i);
    }
}
