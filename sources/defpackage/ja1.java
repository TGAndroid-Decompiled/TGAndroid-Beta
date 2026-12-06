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
public final class ja1 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        int i;
        String str;
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i2;
        boolean z3;
        ?? r12;
        int i3;
        la1 la1Var = (la1) yfcVar.H;
        ka1 ka1Var = (ka1) view;
        View.OnClickListener onClickListener = yfcVar.E;
        int i4 = ka1Var.a;
        md0 md0Var = ka1Var.b;
        c29 c29Var = ka1Var.d;
        ImageView imageView = ka1Var.c;
        boolean z4 = la1Var.e;
        ArrayList arrayList = la1Var.c;
        ArrayList arrayList2 = la1Var.b;
        if (z4) {
            i = 2131231922;
        } else {
            i = 2131231778;
        }
        imageView.setImageResource(i);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        if (fg6.a0) {
            str = "\u202b";
        } else {
            str = "";
        }
        if (arrayList.size() == 1) {
            StringBuilder l = f10.l(str, "  ");
            b2 = 1;
            l.append(fg6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), fg6.t(message.date)));
        }
        byte b3 = la1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 != b2) {
                if (b3 != 2) {
                    if (b3 == 3) {
                        Drawable mutate = ka1Var.getContext().getResources().getDrawable(2131231942).mutate();
                        boolean z5 = z2;
                        mutate.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                        mutate.setColorFilter(new PorterDuffColorFilter(svb.x0(null, svb.r7, z5), PorterDuff.Mode.MULTIPLY));
                        spannableString.setSpan(new ImageSpan(mutate, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
                    }
                } else {
                    Drawable mutate2 = ka1Var.getContext().getResources().getDrawable(2131231940).mutate();
                    mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                    mutate2.setColorFilter(new PorterDuffColorFilter(svb.x0(null, svb.r7, false), PorterDuff.Mode.MULTIPLY));
                    spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
                }
            } else {
                if (ka1Var.h == null) {
                    Drawable mutate3 = ka1Var.getContext().getResources().getDrawable(2131231940).mutate();
                    i3 = 0;
                    mutate3.setBounds(0, 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                    qwb.x(c29Var, mutate3, svb.A6, null, PorterDuff.Mode.MULTIPLY);
                    ka1Var.h = mutate3;
                } else {
                    i3 = 0;
                }
                spannableString.setSpan(new ImageSpan(ka1Var.h, i3), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (ka1Var.f == null) {
                Drawable mutate4 = ka1Var.getContext().getResources().getDrawable(2131231942).mutate();
                i2 = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                qwb.x(c29Var, mutate4, svb.A6, null, PorterDuff.Mode.MULTIPLY);
                ka1Var.f = mutate4;
            } else {
                i2 = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(ka1Var.f, i2), str.length(), str.length() + 1, 33);
        }
        if (la1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i5 = 0; i5 < Math.min(3, arrayList2.size()); i5++) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(ai3.t((TLObject) arrayList2.get(i5)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(fg6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(uic.h(i4).f());
            c29Var.setAllowEmojiStatus(r12);
            c29 c29Var2 = ka1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            c29Var2.z(obj, null, sb.toString(), spannableString, false, false);
            md0Var.setVisibility(r12);
            c29Var.n.f();
            c29Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i6 = 0; i6 < min; i6++) {
                md0Var.b(i6, i4, (TLObject) arrayList3.get(i6));
            }
            z3 = false;
            md0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            c29Var.setAllowEmojiStatus(true);
            c29 c29Var3 = ka1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            c29Var3.z(obj, null, null, spannableString2, false, false);
            md0Var.setVisibility(8);
            c29Var.e = false;
        }
        imageView.setTag(la1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = yfcVar.e;
        ii2 ii2Var = ka1Var.e;
        if (ii2Var == null) {
            return;
        }
        ii2Var.a(z6, z3);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new ka1(context, i);
    }
}
