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
public final class f91 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        int i;
        String str;
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i2;
        boolean z3;
        ?? r12;
        int i3;
        h91 h91Var = (h91) accVar.H;
        g91 g91Var = (g91) view;
        View.OnClickListener onClickListener = accVar.E;
        int i4 = g91Var.a;
        jc0 jc0Var = g91Var.b;
        qy8 qy8Var = g91Var.d;
        ImageView imageView = g91Var.c;
        boolean z4 = h91Var.e;
        ArrayList arrayList = h91Var.c;
        ArrayList arrayList2 = h91Var.b;
        if (z4) {
            i = 2131231922;
        } else {
            i = 2131231778;
        }
        imageView.setImageResource(i);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        if (xd6.a0) {
            str = "\u202b";
        } else {
            str = "";
        }
        if (arrayList.size() == 1) {
            StringBuilder l = b00.l(str, "  ");
            b2 = 1;
            l.append(xd6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), xd6.t(message.date)));
        }
        byte b3 = h91Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 != b2) {
                if (b3 != 2) {
                    if (b3 == 3) {
                        Drawable mutate = g91Var.getContext().getResources().getDrawable(2131231942).mutate();
                        boolean z5 = z2;
                        mutate.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                        mutate.setColorFilter(new PorterDuffColorFilter(xrb.w0(null, xrb.r7, z5), PorterDuff.Mode.MULTIPLY));
                        spannableString.setSpan(new ImageSpan(mutate, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
                    }
                } else {
                    Drawable mutate2 = g91Var.getContext().getResources().getDrawable(2131231940).mutate();
                    mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                    mutate2.setColorFilter(new PorterDuffColorFilter(xrb.w0(null, xrb.r7, false), PorterDuff.Mode.MULTIPLY));
                    spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
                }
            } else {
                if (g91Var.h == null) {
                    Drawable mutate3 = g91Var.getContext().getResources().getDrawable(2131231940).mutate();
                    i3 = 0;
                    mutate3.setBounds(0, 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                    vsb.x(qy8Var, mutate3, xrb.A6, null, PorterDuff.Mode.MULTIPLY);
                    g91Var.h = mutate3;
                } else {
                    i3 = 0;
                }
                spannableString.setSpan(new ImageSpan(g91Var.h, i3), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (g91Var.f == null) {
                Drawable mutate4 = g91Var.getContext().getResources().getDrawable(2131231942).mutate();
                i2 = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                vsb.x(qy8Var, mutate4, xrb.A6, null, PorterDuff.Mode.MULTIPLY);
                g91Var.f = mutate4;
            } else {
                i2 = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(g91Var.f, i2), str.length(), str.length() + 1, 33);
        }
        if (h91Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i5 = 0; i5 < Math.min(3, arrayList2.size()); i5++) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(ig3.t((TLObject) arrayList2.get(i5)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(xd6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(wec.h(i4).f());
            qy8Var.setAllowEmojiStatus(r12);
            qy8 qy8Var2 = g91Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            qy8Var2.z(obj, null, sb.toString(), spannableString, false, false);
            jc0Var.setVisibility(r12);
            qy8Var.r.f();
            qy8Var.f = true;
            int min = Math.min(3, arrayList3.size());
            for (int i6 = 0; i6 < min; i6++) {
                jc0Var.b(i6, i4, (TLObject) arrayList3.get(i6));
            }
            z3 = false;
            jc0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            qy8Var.setAllowEmojiStatus(true);
            qy8 qy8Var3 = g91Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            qy8Var3.z(obj, null, null, spannableString2, false, false);
            jc0Var.setVisibility(8);
            qy8Var.f = false;
        }
        imageView.setTag(h91Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = accVar.e;
        yg2 yg2Var = g91Var.e;
        if (yg2Var == null) {
            return;
        }
        yg2Var.a(z6, z3);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new g91(context, i);
    }
}
