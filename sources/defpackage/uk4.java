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
public class uk4 extends rh3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final fw3 C0 = new fw3(this, (byte) 6);
    public kk0 D0;
    public int E0;
    public int F0;
    public ImageView G0;
    public TextView H0;

    @Override
    public final void E() {
        this.V = true;
        this.B0.removeCallbacksAndMessages(null);
    }

    @Override
    public final void F() {
        this.V = true;
        kk0 kk0Var = this.D0;
        kk0Var.w = 0;
        kk0Var.d(1);
        kk0 kk0Var2 = this.D0;
        String q = q(2131689608);
        sn7 sn7Var = kk0Var2.y;
        if (sn7Var == null) {
            sn7Var = new sn7();
            kk0Var2.y = sn7Var;
        }
        kk0.f(sn7Var, q);
    }

    @Override
    public final Dialog P() {
        String str;
        String str2;
        ld ldVar = new ld(K(), (byte) 0);
        gk0 gk0Var = this.D0.d;
        String str3 = null;
        if (gk0Var != null) {
            str = gk0Var.a;
        } else {
            str = null;
        }
        xc xcVar = (xc) ldVar.c;
        xcVar.d = str;
        View inflate = LayoutInflater.from(xcVar.a).inflate(2131492911, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(2131296438);
        if (textView != null) {
            this.D0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(2131296435);
        if (textView2 != null) {
            gk0 gk0Var2 = this.D0.d;
            if (gk0Var2 != null) {
                str2 = gk0Var2.b;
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
        this.G0 = (ImageView) inflate.findViewById(2131296437);
        this.H0 = (TextView) inflate.findViewById(2131296436);
        if (ezd.b(this.D0.c())) {
            str3 = q(2131689577);
        } else {
            kk0 kk0Var = this.D0;
            String str4 = kk0Var.i;
            if (str4 != null) {
                str3 = str4;
            } else {
                gk0 gk0Var3 = kk0Var.d;
                if (gk0Var3 != null && (str3 = gk0Var3.c) == null) {
                    str3 = "";
                }
            }
        }
        jk0 jk0Var = new jk0(this);
        xcVar.f = str3;
        xcVar.g = jk0Var;
        xcVar.k = inflate;
        qd b0 = ldVar.b0();
        b0.setCanceledOnTouchOutside(false);
        return b0;
    }

    public final int Q(int i) {
        Context n = n();
        cs4 k = k();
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
        kk0 kk0Var = this.D0;
        sn7 sn7Var = kk0Var.v;
        if (sn7Var == null) {
            sn7Var = new sn7();
            kk0Var.v = sn7Var;
        }
        kk0.f(sn7Var, Boolean.TRUE);
    }

    @Override
    public final void z(Bundle bundle) {
        int i;
        super.z(bundle);
        cs4 k = k();
        if (k != null) {
            kk0 kk0Var = (kk0) new yc9(k).m(kk0.class);
            this.D0 = kk0Var;
            sn7 sn7Var = kk0Var.x;
            if (sn7Var == null) {
                sn7Var = new sn7();
                kk0Var.x = sn7Var;
            }
            sn7Var.d(this, new nz3(this, (byte) 3));
            kk0 kk0Var2 = this.D0;
            sn7 sn7Var2 = kk0Var2.y;
            if (sn7Var2 == null) {
                sn7Var2 = new sn7();
                kk0Var2.y = sn7Var2;
            }
            sn7Var2.d(this, new uu2(this));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(tk4.a());
        } else {
            Context n = n();
            if (n != null) {
                i = n.getColor(2131099681);
            } else {
                i = 0;
            }
            this.E0 = i;
        }
        this.F0 = Q(16842808);
    }
}
