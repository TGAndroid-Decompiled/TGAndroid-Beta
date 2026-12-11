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
public class kl4 extends ci3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final ow3 C0 = new ow3(this, (byte) 6);
    public wk0 D0;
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
        wk0 wk0Var = this.D0;
        wk0Var.w = 0;
        wk0Var.d(1);
        wk0 wk0Var2 = this.D0;
        String q = q(2131689608);
        dp7 dp7Var = wk0Var2.y;
        if (dp7Var == null) {
            dp7Var = new dp7();
            wk0Var2.y = dp7Var;
        }
        wk0.f(dp7Var, q);
    }

    @Override
    public final Dialog P() {
        String str;
        String str2;
        pd pdVar = new pd(K(), (byte) 0);
        sk0 sk0Var = this.D0.d;
        String str3 = null;
        if (sk0Var != null) {
            str = sk0Var.a;
        } else {
            str = null;
        }
        ad adVar = (ad) pdVar.c;
        adVar.d = str;
        View inflate = LayoutInflater.from(adVar.a).inflate(2131492911, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(2131296438);
        if (textView != null) {
            this.D0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(2131296435);
        if (textView2 != null) {
            sk0 sk0Var2 = this.D0.d;
            if (sk0Var2 != null) {
                str2 = sk0Var2.b;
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
        if (j1e.b(this.D0.c())) {
            str3 = q(2131689577);
        } else {
            wk0 wk0Var = this.D0;
            String str4 = wk0Var.i;
            if (str4 != null) {
                str3 = str4;
            } else {
                sk0 sk0Var3 = wk0Var.d;
                if (sk0Var3 != null && (str3 = sk0Var3.c) == null) {
                    str3 = "";
                }
            }
        }
        vk0 vk0Var = new vk0(this);
        adVar.f = str3;
        adVar.g = vk0Var;
        adVar.k = inflate;
        de a0 = pdVar.a0();
        a0.setCanceledOnTouchOutside(false);
        return a0;
    }

    public final int Q(int i) {
        Context n = n();
        rs4 k = k();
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
        wk0 wk0Var = this.D0;
        dp7 dp7Var = wk0Var.v;
        if (dp7Var == null) {
            dp7Var = new dp7();
            wk0Var.v = dp7Var;
        }
        wk0.f(dp7Var, Boolean.TRUE);
    }

    @Override
    public final void z(Bundle bundle) {
        int i;
        super.z(bundle);
        rs4 k = k();
        if (k != null) {
            wk0 wk0Var = (wk0) new uj9(k).k(wk0.class);
            this.D0 = wk0Var;
            dp7 dp7Var = wk0Var.x;
            if (dp7Var == null) {
                dp7Var = new dp7();
                wk0Var.x = dp7Var;
            }
            dp7Var.d(this, new dd3(this, (byte) 6));
            wk0 wk0Var2 = this.D0;
            dp7 dp7Var2 = wk0Var2.y;
            if (dp7Var2 == null) {
                dp7Var2 = new dp7();
                wk0Var2.y = dp7Var2;
            }
            dp7Var2.d(this, new fj4(this, (byte) 1));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(jl4.a());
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
