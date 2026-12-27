package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
public class pq4 extends am3 {
    public final Handler E0 = new Handler(Looper.getMainLooper());
    public final u04 F0 = new u04(this, (byte) 6);
    public em0 G0;
    public int H0;
    public int I0;
    public ImageView J0;
    public TextView K0;

    @Override
    public final void E() {
        this.Y = true;
        this.E0.removeCallbacksAndMessages(null);
    }

    @Override
    public final void F() {
        this.Y = true;
        em0 em0Var = this.G0;
        em0Var.w = 0;
        em0Var.d(1);
        em0 em0Var2 = this.G0;
        String q = q(2131689608);
        lx7 lx7Var = em0Var2.y;
        if (lx7Var == null) {
            lx7Var = new lx7();
            em0Var2.y = lx7Var;
        }
        em0.f(lx7Var, q);
    }

    @Override
    public final Dialog P() {
        String str;
        String str2;
        re reVar = new re(K());
        am0 am0Var = this.G0.d;
        String str3 = null;
        if (am0Var != null) {
            str = am0Var.a;
        } else {
            str = null;
        }
        ce ceVar = (ce) reVar.c;
        ceVar.d = str;
        View inflate = LayoutInflater.from(ceVar.a).inflate(2131492911, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(2131296438);
        if (textView != null) {
            this.G0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(2131296435);
        if (textView2 != null) {
            am0 am0Var2 = this.G0.d;
            if (am0Var2 != null) {
                str2 = am0Var2.b;
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str2);
            }
        }
        this.J0 = (ImageView) inflate.findViewById(2131296437);
        this.K0 = (TextView) inflate.findViewById(2131296436);
        if (b0g.b(this.G0.c())) {
            str3 = q(2131689577);
        } else {
            em0 em0Var = this.G0;
            String str4 = em0Var.i;
            if (str4 != null) {
                str3 = str4;
            } else {
                am0 am0Var3 = em0Var.d;
                if (am0Var3 != null && (str3 = am0Var3.c) == null) {
                    str3 = "";
                }
            }
        }
        dm0 dm0Var = new dm0(this);
        ceVar.f = str3;
        ceVar.g = dm0Var;
        ceVar.k = inflate;
        ef f0 = reVar.f0();
        f0.setCanceledOnTouchOutside(false);
        return f0;
    }

    public final int Q(int i) {
        Context n = n();
        by4 k = k();
        if (n != null && k != null) {
            TypedValue typedValue = new TypedValue();
            n.getTheme().resolveAttribute(i, typedValue, true);
            TypedArray obtainStyledAttributes = k.obtainStyledAttributes(typedValue.data, new int[]{i});
            int color = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            return color;
        }
        Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
        return 0;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        em0 em0Var = this.G0;
        lx7 lx7Var = em0Var.v;
        if (lx7Var == null) {
            lx7Var = new lx7();
            em0Var.v = lx7Var;
        }
        em0.f(lx7Var, Boolean.TRUE);
    }

    @Override
    public final void z(Bundle bundle) {
        int i;
        super.z(bundle);
        by4 k = k();
        if (k != null) {
            em0 em0Var = (em0) new qs8(k).V0(em0.class);
            this.G0 = em0Var;
            lx7 lx7Var = em0Var.x;
            if (lx7Var == null) {
                lx7Var = new lx7();
                em0Var.x = lx7Var;
            }
            lx7Var.d(this, new hk3(this, (byte) 7));
            em0 em0Var2 = this.G0;
            lx7 lx7Var2 = em0Var2.y;
            if (lx7Var2 == null) {
                lx7Var2 = new lx7();
                em0Var2.y = lx7Var2;
            }
            lx7Var2.d(this, new bl3(this, (byte) 3));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.H0 = Q(oq4.a());
        } else {
            Context n = n();
            if (n != null) {
                i = n.getColor(2131099681);
            } else {
                i = 0;
            }
            this.H0 = i;
        }
        this.I0 = Q(16842808);
    }
}
