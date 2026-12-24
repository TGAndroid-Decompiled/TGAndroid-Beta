package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class nua extends gtc {
    static {
        gtc.h(new gtc());
    }

    public static htc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        htc M = htc.M(nua.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        boolean z2;
        int i;
        float f;
        long j = htcVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        oua ouaVar = (oua) view;
        int i4 = htcVar.k;
        CharSequence charSequence = htcVar.m;
        CharSequence charSequence2 = htcVar.n;
        CharSequence charSequence3 = htcVar.o;
        TextView textView = ouaVar.e;
        TextView textView2 = ouaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        ouaVar.n = z2;
        FrameLayout frameLayout = ouaVar.c;
        if (i4 != 0) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        float f2 = 0.0f;
        if (i4 == 0) {
            f = cn.M(2.0f);
        } else {
            f = 0.0f;
        }
        textView.setTranslationX(f);
        if (i4 == 0) {
            f2 = cn.M(2.0f);
        }
        textView2.setTranslationX(f2);
        ouaVar.b.b(i2, i3);
        ouaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        ouaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        ouaVar.setValue(charSequence3);
        ouaVar.updateColors();
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new oua(context, h8cVar);
    }
}
