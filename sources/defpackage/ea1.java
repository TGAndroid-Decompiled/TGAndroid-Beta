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
public final class ea1 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        int i;
        String str;
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i2;
        boolean z3;
        ?? r12;
        int i3;
        ga1 ga1Var = (ga1) rfcVar.H;
        fa1 fa1Var = (fa1) view;
        View.OnClickListener onClickListener = rfcVar.E;
        int i4 = fa1Var.a;
        hd0 hd0Var = fa1Var.b;
        t19 t19Var = fa1Var.d;
        ImageView imageView = fa1Var.c;
        boolean z4 = ga1Var.e;
        ArrayList arrayList = ga1Var.c;
        ArrayList arrayList2 = ga1Var.b;
        if (z4) {
            i = 2131231922;
        } else {
            i = 2131231778;
        }
        imageView.setImageResource(i);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        if (ag6.a0) {
            str = "\u202b";
        } else {
            str = "";
        }
        if (arrayList.size() == 1) {
            StringBuilder l = a10.l(str, "  ");
            b2 = 1;
            l.append(ag6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), ag6.t(message.date)));
        }
        byte b3 = ga1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 != b2) {
                if (b3 != 2) {
                    if (b3 == 3) {
                        Drawable mutate = fa1Var.getContext().getResources().getDrawable(2131231942).mutate();
                        boolean z5 = z2;
                        mutate.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                        mutate.setColorFilter(new PorterDuffColorFilter(lvb.w0(null, lvb.r7, z5), PorterDuff.Mode.MULTIPLY));
                        spannableString.setSpan(new ImageSpan(mutate, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
                    }
                } else {
                    Drawable mutate2 = fa1Var.getContext().getResources().getDrawable(2131231940).mutate();
                    mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                    mutate2.setColorFilter(new PorterDuffColorFilter(lvb.w0(null, lvb.r7, false), PorterDuff.Mode.MULTIPLY));
                    spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
                }
            } else {
                if (fa1Var.h == null) {
                    Drawable mutate3 = fa1Var.getContext().getResources().getDrawable(2131231940).mutate();
                    i3 = 0;
                    mutate3.setBounds(0, 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                    jwb.x(t19Var, mutate3, lvb.A6, null, PorterDuff.Mode.MULTIPLY);
                    fa1Var.h = mutate3;
                } else {
                    i3 = 0;
                }
                spannableString.setSpan(new ImageSpan(fa1Var.h, i3), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (fa1Var.f == null) {
                Drawable mutate4 = fa1Var.getContext().getResources().getDrawable(2131231942).mutate();
                i2 = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                jwb.x(t19Var, mutate4, lvb.A6, null, PorterDuff.Mode.MULTIPLY);
                fa1Var.f = mutate4;
            } else {
                i2 = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(fa1Var.f, i2), str.length(), str.length() + 1, 33);
        }
        if (ga1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i5 = 0; i5 < Math.min(3, arrayList2.size()); i5++) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(uh3.t((TLObject) arrayList2.get(i5)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(ag6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(nic.h(i4).f());
            t19Var.setAllowEmojiStatus(r12);
            t19 t19Var2 = fa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            t19Var2.x(obj, null, sb.toString(), spannableString, false, false);
            hd0Var.setVisibility(r12);
            t19Var.r.f();
            t19Var.f = true;
            int min = Math.min(3, arrayList3.size());
            for (int i6 = 0; i6 < min; i6++) {
                hd0Var.b(i6, i4, (TLObject) arrayList3.get(i6));
            }
            z3 = false;
            hd0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            t19Var.setAllowEmojiStatus(true);
            t19 t19Var3 = fa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            t19Var3.x(obj, null, null, spannableString2, false, false);
            hd0Var.setVisibility(8);
            t19Var.f = false;
        }
        imageView.setTag(ga1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = rfcVar.e;
        di2 di2Var = fa1Var.e;
        if (di2Var == null) {
            return;
        }
        di2Var.a(z6, z3);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new fa1(context, i);
    }
}
