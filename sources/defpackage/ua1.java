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
public final class ua1 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        int i;
        String str;
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i2;
        boolean z3;
        ?? r12;
        int i3;
        wa1 wa1Var = (wa1) d3fVar.H;
        va1 va1Var = (va1) view;
        View.OnClickListener onClickListener = d3fVar.E;
        int i4 = va1Var.a;
        ie0 ie0Var = va1Var.b;
        t39 t39Var = va1Var.d;
        ImageView imageView = va1Var.c;
        boolean z4 = wa1Var.e;
        ArrayList arrayList = wa1Var.c;
        ArrayList arrayList2 = wa1Var.b;
        if (z4) {
            i = 2131231928;
        } else {
            i = 2131231784;
        }
        imageView.setImageResource(i);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        if (ki6.a0) {
            str = "\u202b";
        } else {
            str = "";
        }
        if (arrayList.size() == 1) {
            StringBuilder l = h50.l(str, "  ");
            b2 = 1;
            l.append(ki6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), ki6.t(message.date)));
        }
        byte b3 = wa1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 != b2) {
                if (b3 != 2) {
                    if (b3 == 3) {
                        Drawable mutate = va1Var.getContext().getResources().getDrawable(2131231948).mutate();
                        boolean z5 = z2;
                        mutate.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                        mutate.setColorFilter(new PorterDuffColorFilter(aje.v0(null, aje.l7, z5), PorterDuff.Mode.MULTIPLY));
                        spannableString.setSpan(new ImageSpan(mutate, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
                    }
                } else {
                    Drawable mutate2 = va1Var.getContext().getResources().getDrawable(2131231946).mutate();
                    mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                    mutate2.setColorFilter(new PorterDuffColorFilter(aje.v0(null, aje.l7, false), PorterDuff.Mode.MULTIPLY));
                    spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
                }
            } else {
                if (va1Var.h == null) {
                    Drawable mutate3 = va1Var.getContext().getResources().getDrawable(2131231946).mutate();
                    i3 = 0;
                    mutate3.setBounds(0, 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                    cke.x(t39Var, mutate3, aje.u6, null, PorterDuff.Mode.MULTIPLY);
                    va1Var.h = mutate3;
                } else {
                    i3 = 0;
                }
                spannableString.setSpan(new ImageSpan(va1Var.h, i3), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (va1Var.f == null) {
                Drawable mutate4 = va1Var.getContext().getResources().getDrawable(2131231948).mutate();
                i2 = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                cke.x(t39Var, mutate4, aje.u6, null, PorterDuff.Mode.MULTIPLY);
                va1Var.f = mutate4;
            } else {
                i2 = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(va1Var.f, i2), str.length(), str.length() + 1, 33);
        }
        if (wa1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i5 = 0; i5 < Math.min(3, arrayList2.size()); i5++) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(fj3.t((TLObject) arrayList2.get(i5)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(ki6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(b6f.h(i4).f());
            t39Var.setAllowEmojiStatus(r12);
            t39 t39Var2 = va1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            t39Var2.w(obj, null, sb.toString(), spannableString, false, false);
            ie0Var.setVisibility(r12);
            t39Var.n.f();
            t39Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i6 = 0; i6 < min; i6++) {
                ie0Var.b(i6, i4, (TLObject) arrayList3.get(i6));
            }
            z3 = false;
            ie0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            t39Var.setAllowEmojiStatus(true);
            t39 t39Var3 = va1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            t39Var3.w(obj, null, null, spannableString2, false, false);
            ie0Var.setVisibility(8);
            t39Var.e = false;
        }
        imageView.setTag(wa1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = d3fVar.e;
        ji2 ji2Var = va1Var.e;
        if (ji2Var == null) {
            return;
        }
        ji2Var.a(z6, z3);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new va1(context, i);
    }
}
