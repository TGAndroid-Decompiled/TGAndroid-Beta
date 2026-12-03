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
public final class da1 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        int i;
        String str;
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i2;
        boolean z3;
        ?? r12;
        int i3;
        fa1 fa1Var = (fa1) becVar.H;
        ea1 ea1Var = (ea1) view;
        View.OnClickListener onClickListener = becVar.E;
        int i4 = ea1Var.a;
        gd0 gd0Var = ea1Var.b;
        k09 k09Var = ea1Var.d;
        ImageView imageView = ea1Var.c;
        boolean z4 = fa1Var.e;
        ArrayList arrayList = fa1Var.c;
        ArrayList arrayList2 = fa1Var.b;
        if (z4) {
            i = 2131231922;
        } else {
            i = 2131231778;
        }
        imageView.setImageResource(i);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        if (of6.a0) {
            str = "\u202b";
        } else {
            str = "";
        }
        if (arrayList.size() == 1) {
            StringBuilder l = z00.l(str, "  ");
            b2 = 1;
            l.append(of6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), of6.t(message.date)));
        }
        byte b3 = fa1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 != b2) {
                if (b3 != 2) {
                    if (b3 == 3) {
                        Drawable mutate = ea1Var.getContext().getResources().getDrawable(2131231942).mutate();
                        boolean z5 = z2;
                        mutate.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                        mutate.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.r7, z5), PorterDuff.Mode.MULTIPLY));
                        spannableString.setSpan(new ImageSpan(mutate, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
                    }
                } else {
                    Drawable mutate2 = ea1Var.getContext().getResources().getDrawable(2131231940).mutate();
                    mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                    mutate2.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.r7, false), PorterDuff.Mode.MULTIPLY));
                    spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
                }
            } else {
                if (ea1Var.h == null) {
                    Drawable mutate3 = ea1Var.getContext().getResources().getDrawable(2131231940).mutate();
                    i3 = 0;
                    mutate3.setBounds(0, 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                    uub.x(k09Var, mutate3, wtb.A6, null, PorterDuff.Mode.MULTIPLY);
                    ea1Var.h = mutate3;
                } else {
                    i3 = 0;
                }
                spannableString.setSpan(new ImageSpan(ea1Var.h, i3), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (ea1Var.f == null) {
                Drawable mutate4 = ea1Var.getContext().getResources().getDrawable(2131231942).mutate();
                i2 = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                uub.x(k09Var, mutate4, wtb.A6, null, PorterDuff.Mode.MULTIPLY);
                ea1Var.f = mutate4;
            } else {
                i2 = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(ea1Var.f, i2), str.length(), str.length() + 1, 33);
        }
        if (fa1Var.a != 0) {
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
                sb.append(of6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(xgc.h(i4).f());
            k09Var.setAllowEmojiStatus(r12);
            k09 k09Var2 = ea1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            k09Var2.y(obj, null, sb.toString(), spannableString, false, false);
            gd0Var.setVisibility(r12);
            k09Var.r.f();
            k09Var.f = true;
            int min = Math.min(3, arrayList3.size());
            for (int i6 = 0; i6 < min; i6++) {
                gd0Var.b(i6, i4, (TLObject) arrayList3.get(i6));
            }
            z3 = false;
            gd0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            k09Var.setAllowEmojiStatus(true);
            k09 k09Var3 = ea1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            k09Var3.y(obj, null, null, spannableString2, false, false);
            gd0Var.setVisibility(8);
            k09Var.f = false;
        }
        imageView.setTag(fa1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = becVar.e;
        di2 di2Var = ea1Var.e;
        if (di2Var == null) {
            return;
        }
        di2Var.a(z6, z3);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new ea1(context, i);
    }
}
