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
public final class hc1 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        int i;
        String str;
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i2;
        boolean z3;
        ?? r12;
        int i3;
        jc1 jc1Var = (jc1) htcVar.H;
        ic1 ic1Var = (ic1) view;
        View.OnClickListener onClickListener = htcVar.E;
        int i4 = ic1Var.a;
        df0 df0Var = ic1Var.b;
        tc9 tc9Var = ic1Var.d;
        ImageView imageView = ic1Var.c;
        boolean z4 = jc1Var.e;
        ArrayList arrayList = jc1Var.c;
        ArrayList arrayList2 = jc1Var.b;
        if (z4) {
            i = 2131231928;
        } else {
            i = 2131231784;
        }
        imageView.setImageResource(i);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        if (xo6.a0) {
            str = "\u202b";
        } else {
            str = "";
        }
        if (arrayList.size() == 1) {
            StringBuilder l = y50.l(str, "  ");
            b2 = 1;
            l.append(xo6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), xo6.t(message.date)));
        }
        byte b3 = jc1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 != b2) {
                if (b3 != 2) {
                    if (b3 == 3) {
                        Drawable mutate = ic1Var.getContext().getResources().getDrawable(2131231948).mutate();
                        boolean z5 = z2;
                        mutate.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                        mutate.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.l7, z5), PorterDuff.Mode.MULTIPLY));
                        spannableString.setSpan(new ImageSpan(mutate, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
                    }
                } else {
                    Drawable mutate2 = ic1Var.getContext().getResources().getDrawable(2131231946).mutate();
                    mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                    mutate2.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.l7, false), PorterDuff.Mode.MULTIPLY));
                    spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
                }
            } else {
                if (ic1Var.h == null) {
                    Drawable mutate3 = ic1Var.getContext().getResources().getDrawable(2131231946).mutate();
                    i3 = 0;
                    mutate3.setBounds(0, 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                    n9c.x(tc9Var, mutate3, l8c.u6, null, PorterDuff.Mode.MULTIPLY);
                    ic1Var.h = mutate3;
                } else {
                    i3 = 0;
                }
                spannableString.setSpan(new ImageSpan(ic1Var.h, i3), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (ic1Var.f == null) {
                Drawable mutate4 = ic1Var.getContext().getResources().getDrawable(2131231948).mutate();
                i2 = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                n9c.x(tc9Var, mutate4, l8c.u6, null, PorterDuff.Mode.MULTIPLY);
                ic1Var.f = mutate4;
            } else {
                i2 = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(ic1Var.f, i2), str.length(), str.length() + 1, 33);
        }
        if (jc1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i5 = 0; i5 < Math.min(3, arrayList2.size()); i5++) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(km3.t((TLObject) arrayList2.get(i5)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(xo6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(hwc.h(i4).f());
            tc9Var.setAllowEmojiStatus(r12);
            tc9 tc9Var2 = ic1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            tc9Var2.v(obj, null, sb.toString(), spannableString, false, false);
            df0Var.setVisibility(r12);
            tc9Var.n.f();
            tc9Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i6 = 0; i6 < min; i6++) {
                df0Var.b(i6, i4, (TLObject) arrayList3.get(i6));
            }
            z3 = false;
            df0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            tc9Var.setAllowEmojiStatus(true);
            tc9 tc9Var3 = ic1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            tc9Var3.v(obj, null, null, spannableString2, false, false);
            df0Var.setVisibility(8);
            tc9Var.e = false;
        }
        imageView.setTag(jc1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = htcVar.e;
        fl2 fl2Var = ic1Var.e;
        if (fl2Var == null) {
            return;
        }
        fl2Var.a(z6, z3);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new ic1(context, i);
    }
}
