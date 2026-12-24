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
public final class oa1 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        int i;
        String str;
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i2;
        boolean z3;
        ?? r12;
        int i3;
        qa1 qa1Var = (qa1) ykcVar.H;
        pa1 pa1Var = (pa1) view;
        View.OnClickListener onClickListener = ykcVar.E;
        int i4 = pa1Var.a;
        sd0 sd0Var = pa1Var.b;
        d69 d69Var = pa1Var.d;
        ImageView imageView = pa1Var.c;
        boolean z4 = qa1Var.e;
        ArrayList arrayList = qa1Var.c;
        ArrayList arrayList2 = qa1Var.b;
        if (z4) {
            i = 2131231927;
        } else {
            i = 2131231783;
        }
        imageView.setImageResource(i);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        if (wi6.a0) {
            str = "\u202b";
        } else {
            str = "";
        }
        if (arrayList.size() == 1) {
            StringBuilder m = o40.m(str, "  ");
            b2 = 1;
            m.append(wi6.t(message.date));
            spannableString = new SpannableString(m.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), wi6.t(message.date)));
        }
        byte b3 = qa1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 != b2) {
                if (b3 != 2) {
                    if (b3 == 3) {
                        Drawable mutate = pa1Var.getContext().getResources().getDrawable(2131231947).mutate();
                        boolean z5 = z2;
                        mutate.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                        mutate.setColorFilter(new PorterDuffColorFilter(p0c.v0(null, p0c.l7, z5), PorterDuff.Mode.MULTIPLY));
                        spannableString.setSpan(new ImageSpan(mutate, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
                    }
                } else {
                    Drawable mutate2 = pa1Var.getContext().getResources().getDrawable(2131231945).mutate();
                    mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                    mutate2.setColorFilter(new PorterDuffColorFilter(p0c.v0(null, p0c.l7, false), PorterDuff.Mode.MULTIPLY));
                    spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
                }
            } else {
                if (pa1Var.h == null) {
                    Drawable mutate3 = pa1Var.getContext().getResources().getDrawable(2131231945).mutate();
                    i3 = 0;
                    mutate3.setBounds(0, 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                    r1c.x(d69Var, mutate3, p0c.u6, null, PorterDuff.Mode.MULTIPLY);
                    pa1Var.h = mutate3;
                } else {
                    i3 = 0;
                }
                spannableString.setSpan(new ImageSpan(pa1Var.h, i3), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (pa1Var.f == null) {
                Drawable mutate4 = pa1Var.getContext().getResources().getDrawable(2131231947).mutate();
                i2 = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                r1c.x(d69Var, mutate4, p0c.u6, null, PorterDuff.Mode.MULTIPLY);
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
                sb.append(qi3.t((TLObject) arrayList2.get(i5)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(wi6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(znc.h(i4).f());
            d69Var.setAllowEmojiStatus(r12);
            d69 d69Var2 = pa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            d69Var2.x(obj, null, sb.toString(), spannableString, false, false);
            sd0Var.setVisibility(r12);
            d69Var.n.f();
            d69Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i6 = 0; i6 < min; i6++) {
                sd0Var.b(i6, i4, (TLObject) arrayList3.get(i6));
            }
            z3 = false;
            sd0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            d69Var.setAllowEmojiStatus(true);
            d69 d69Var3 = pa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            d69Var3.x(obj, null, null, spannableString2, false, false);
            sd0Var.setVisibility(8);
            d69Var.e = false;
        }
        imageView.setTag(qa1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = ykcVar.e;
        yi2 yi2Var = pa1Var.e;
        if (yi2Var == null) {
            return;
        }
        yi2Var.a(z6, z3);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new pa1(context, i);
    }
}
