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
public final class ra1 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        int i;
        String str;
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i2;
        boolean z3;
        ?? r12;
        int i3;
        ta1 ta1Var = (ta1) zhcVar.H;
        sa1 sa1Var = (sa1) view;
        View.OnClickListener onClickListener = zhcVar.E;
        int i4 = sa1Var.a;
        sd0 sd0Var = sa1Var.b;
        d49 d49Var = sa1Var.d;
        ImageView imageView = sa1Var.c;
        boolean z4 = ta1Var.e;
        ArrayList arrayList = ta1Var.c;
        ArrayList arrayList2 = ta1Var.b;
        if (z4) {
            i = 2131231923;
        } else {
            i = 2131231779;
        }
        imageView.setImageResource(i);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        if (fi6.a0) {
            str = "\u202b";
        } else {
            str = "";
        }
        if (arrayList.size() == 1) {
            StringBuilder m = o40.m(str, "  ");
            b2 = 1;
            m.append(fi6.t(message.date));
            spannableString = new SpannableString(m.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), fi6.t(message.date)));
        }
        byte b3 = ta1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 != b2) {
                if (b3 != 2) {
                    if (b3 == 3) {
                        Drawable mutate = sa1Var.getContext().getResources().getDrawable(2131231943).mutate();
                        boolean z5 = z2;
                        mutate.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                        mutate.setColorFilter(new PorterDuffColorFilter(vxb.v0(null, vxb.l7, z5), PorterDuff.Mode.MULTIPLY));
                        spannableString.setSpan(new ImageSpan(mutate, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
                    }
                } else {
                    Drawable mutate2 = sa1Var.getContext().getResources().getDrawable(2131231941).mutate();
                    mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                    mutate2.setColorFilter(new PorterDuffColorFilter(vxb.v0(null, vxb.l7, false), PorterDuff.Mode.MULTIPLY));
                    spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
                }
            } else {
                if (sa1Var.h == null) {
                    Drawable mutate3 = sa1Var.getContext().getResources().getDrawable(2131231941).mutate();
                    i3 = 0;
                    mutate3.setBounds(0, 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                    xyb.x(d49Var, mutate3, vxb.u6, null, PorterDuff.Mode.MULTIPLY);
                    sa1Var.h = mutate3;
                } else {
                    i3 = 0;
                }
                spannableString.setSpan(new ImageSpan(sa1Var.h, i3), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (sa1Var.f == null) {
                Drawable mutate4 = sa1Var.getContext().getResources().getDrawable(2131231943).mutate();
                i2 = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                xyb.x(d49Var, mutate4, vxb.u6, null, PorterDuff.Mode.MULTIPLY);
                sa1Var.f = mutate4;
            } else {
                i2 = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(sa1Var.f, i2), str.length(), str.length() + 1, 33);
        }
        if (ta1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i5 = 0; i5 < Math.min(3, arrayList2.size()); i5++) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(ri3.t((TLObject) arrayList2.get(i5)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(fi6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(wkc.h(i4).f());
            d49Var.setAllowEmojiStatus(r12);
            d49 d49Var2 = sa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            d49Var2.z(obj, null, sb.toString(), spannableString, false, false);
            sd0Var.setVisibility(r12);
            d49Var.n.f();
            d49Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i6 = 0; i6 < min; i6++) {
                sd0Var.b(i6, i4, (TLObject) arrayList3.get(i6));
            }
            z3 = false;
            sd0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            d49Var.setAllowEmojiStatus(true);
            d49 d49Var3 = sa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            d49Var3.z(obj, null, null, spannableString2, false, false);
            sd0Var.setVisibility(8);
            d49Var.e = false;
        }
        imageView.setTag(ta1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = zhcVar.e;
        yi2 yi2Var = sa1Var.e;
        if (yi2Var == null) {
            return;
        }
        yi2Var.a(z6, z3);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new sa1(context, i);
    }
}
