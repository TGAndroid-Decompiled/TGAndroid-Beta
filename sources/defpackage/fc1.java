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
public final class fc1 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        int i;
        String str;
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i2;
        boolean z3;
        ?? r12;
        int i3;
        hc1 hc1Var = (hc1) yrcVar.H;
        gc1 gc1Var = (gc1) view;
        View.OnClickListener onClickListener = yrcVar.E;
        int i4 = gc1Var.a;
        df0 df0Var = gc1Var.b;
        ub9 ub9Var = gc1Var.d;
        ImageView imageView = gc1Var.c;
        boolean z4 = hc1Var.e;
        ArrayList arrayList = hc1Var.c;
        ArrayList arrayList2 = hc1Var.b;
        if (z4) {
            i = 2131231928;
        } else {
            i = 2131231784;
        }
        imageView.setImageResource(i);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        if (uo6.a0) {
            str = "\u202b";
        } else {
            str = "";
        }
        if (arrayList.size() == 1) {
            StringBuilder l = y50.l(str, "  ");
            b2 = 1;
            l.append(uo6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), uo6.t(message.date)));
        }
        byte b3 = hc1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 != b2) {
                if (b3 != 2) {
                    if (b3 == 3) {
                        Drawable mutate = gc1Var.getContext().getResources().getDrawable(2131231948).mutate();
                        boolean z5 = z2;
                        mutate.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                        mutate.setColorFilter(new PorterDuffColorFilter(d7c.v0(null, d7c.l7, z5), PorterDuff.Mode.MULTIPLY));
                        spannableString.setSpan(new ImageSpan(mutate, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
                    }
                } else {
                    Drawable mutate2 = gc1Var.getContext().getResources().getDrawable(2131231946).mutate();
                    mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                    mutate2.setColorFilter(new PorterDuffColorFilter(d7c.v0(null, d7c.l7, false), PorterDuff.Mode.MULTIPLY));
                    spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
                }
            } else {
                if (gc1Var.h == null) {
                    Drawable mutate3 = gc1Var.getContext().getResources().getDrawable(2131231946).mutate();
                    i3 = 0;
                    mutate3.setBounds(0, 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                    f8c.x(ub9Var, mutate3, d7c.u6, null, PorterDuff.Mode.MULTIPLY);
                    gc1Var.h = mutate3;
                } else {
                    i3 = 0;
                }
                spannableString.setSpan(new ImageSpan(gc1Var.h, i3), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (gc1Var.f == null) {
                Drawable mutate4 = gc1Var.getContext().getResources().getDrawable(2131231948).mutate();
                i2 = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                f8c.x(ub9Var, mutate4, d7c.u6, null, PorterDuff.Mode.MULTIPLY);
                gc1Var.f = mutate4;
            } else {
                i2 = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(gc1Var.f, i2), str.length(), str.length() + 1, 33);
        }
        if (hc1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i5 = 0; i5 < Math.min(3, arrayList2.size()); i5++) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(im3.t((TLObject) arrayList2.get(i5)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(uo6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(yuc.h(i4).f());
            ub9Var.setAllowEmojiStatus(r12);
            ub9 ub9Var2 = gc1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            ub9Var2.v(obj, null, sb.toString(), spannableString, false, false);
            df0Var.setVisibility(r12);
            ub9Var.n.f();
            ub9Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i6 = 0; i6 < min; i6++) {
                df0Var.b(i6, i4, (TLObject) arrayList3.get(i6));
            }
            z3 = false;
            df0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            ub9Var.setAllowEmojiStatus(true);
            ub9 ub9Var3 = gc1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            ub9Var3.v(obj, null, null, spannableString2, false, false);
            df0Var.setVisibility(8);
            ub9Var.e = false;
        }
        imageView.setTag(hc1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = yrcVar.e;
        dl2 dl2Var = gc1Var.e;
        if (dl2Var == null) {
            return;
        }
        dl2Var.a(z6, z3);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new gc1(context, i);
    }
}
