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
public final class bc1 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        int i;
        String str;
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i2;
        boolean z3;
        ?? r12;
        int i3;
        dc1 dc1Var = (dc1) lceVar.H;
        cc1 cc1Var = (cc1) view;
        View.OnClickListener onClickListener = lceVar.E;
        int i4 = cc1Var.a;
        bf0 bf0Var = cc1Var.b;
        pc9 pc9Var = cc1Var.d;
        ImageView imageView = cc1Var.c;
        boolean z4 = dc1Var.e;
        ArrayList arrayList = dc1Var.c;
        ArrayList arrayList2 = dc1Var.b;
        if (z4) {
            i = 2131231928;
        } else {
            i = 2131231784;
        }
        imageView.setImageResource(i);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        if (qo6.a0) {
            str = "\u202b";
        } else {
            str = "";
        }
        if (arrayList.size() == 1) {
            StringBuilder l = w50.l(str, "  ");
            b2 = 1;
            l.append(qo6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), qo6.t(message.date)));
        }
        byte b3 = dc1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 != b2) {
                if (b3 != 2) {
                    if (b3 == 3) {
                        Drawable mutate = cc1Var.getContext().getResources().getDrawable(2131231948).mutate();
                        boolean z5 = z2;
                        mutate.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                        mutate.setColorFilter(new PorterDuffColorFilter(ord.v0(null, ord.l7, z5), PorterDuff.Mode.MULTIPLY));
                        spannableString.setSpan(new ImageSpan(mutate, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
                    }
                } else {
                    Drawable mutate2 = cc1Var.getContext().getResources().getDrawable(2131231946).mutate();
                    mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                    mutate2.setColorFilter(new PorterDuffColorFilter(ord.v0(null, ord.l7, false), PorterDuff.Mode.MULTIPLY));
                    spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
                }
            } else {
                if (cc1Var.h == null) {
                    Drawable mutate3 = cc1Var.getContext().getResources().getDrawable(2131231946).mutate();
                    i3 = 0;
                    mutate3.setBounds(0, 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                    qsd.x(pc9Var, mutate3, ord.u6, null, PorterDuff.Mode.MULTIPLY);
                    cc1Var.h = mutate3;
                } else {
                    i3 = 0;
                }
                spannableString.setSpan(new ImageSpan(cc1Var.h, i3), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (cc1Var.f == null) {
                Drawable mutate4 = cc1Var.getContext().getResources().getDrawable(2131231948).mutate();
                i2 = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                qsd.x(pc9Var, mutate4, ord.u6, null, PorterDuff.Mode.MULTIPLY);
                cc1Var.f = mutate4;
            } else {
                i2 = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(cc1Var.f, i2), str.length(), str.length() + 1, 33);
        }
        if (dc1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i5 = 0; i5 < Math.min(3, arrayList2.size()); i5++) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(dm3.t((TLObject) arrayList2.get(i5)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(qo6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(mfe.h(i4).f());
            pc9Var.setAllowEmojiStatus(r12);
            pc9 pc9Var2 = cc1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            pc9Var2.t(obj, null, sb.toString(), spannableString, false, false);
            bf0Var.setVisibility(r12);
            pc9Var.n.f();
            pc9Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i6 = 0; i6 < min; i6++) {
                bf0Var.b(i6, i4, (TLObject) arrayList3.get(i6));
            }
            z3 = false;
            bf0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            pc9Var.setAllowEmojiStatus(true);
            pc9 pc9Var3 = cc1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            pc9Var3.t(obj, null, null, spannableString2, false, false);
            bf0Var.setVisibility(8);
            pc9Var.e = false;
        }
        imageView.setTag(dc1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = lceVar.e;
        wk2 wk2Var = cc1Var.e;
        if (wk2Var == null) {
            return;
        }
        wk2Var.a(z6, z3);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new cc1(context, i);
    }
}
