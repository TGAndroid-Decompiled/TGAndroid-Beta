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
public class uk4 extends sh3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final gw3 C0 = new gw3(this, (byte) 6);
    public lk0 D0;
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
        lk0 lk0Var = this.D0;
        lk0Var.w = 0;
        lk0Var.d(1);
        lk0 lk0Var2 = this.D0;
        String q = q(2131689608);
        sn7 sn7Var = lk0Var2.y;
        if (sn7Var == null) {
            sn7Var = new sn7();
            lk0Var2.y = sn7Var;
        }
        lk0.f(sn7Var, q);
    }

    @Override
    public final Dialog P() {
        String str;
        String str2;
        md mdVar = new md(K(), (byte) 0);
        hk0 hk0Var = this.D0.d;
        String str3 = null;
        if (hk0Var != null) {
            str = hk0Var.a;
        } else {
            str = null;
        }
        yc ycVar = (yc) mdVar.c;
        ycVar.d = str;
        View inflate = LayoutInflater.from(ycVar.a).inflate(2131492911, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(2131296438);
        if (textView != null) {
            this.D0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(2131296435);
        if (textView2 != null) {
            hk0 hk0Var2 = this.D0.d;
            if (hk0Var2 != null) {
                str2 = hk0Var2.b;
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
        if (dzd.b(this.D0.c())) {
            str3 = q(2131689577);
        } else {
            lk0 lk0Var = this.D0;
            String str4 = lk0Var.i;
            if (str4 != null) {
                str3 = str4;
            } else {
                hk0 hk0Var3 = lk0Var.d;
                if (hk0Var3 != null && (str3 = hk0Var3.c) == null) {
                    str3 = "";
                }
            }
        }
        kk0 kk0Var = new kk0(this);
        ycVar.f = str3;
        ycVar.g = kk0Var;
        ycVar.k = inflate;
        rd b0 = mdVar.b0();
        b0.setCanceledOnTouchOutside(false);
        return b0;
    }

    public final int Q(int i) {
        Context n = n();
        ds4 k = k();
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
        lk0 lk0Var = this.D0;
        sn7 sn7Var = lk0Var.v;
        if (sn7Var == null) {
            sn7Var = new sn7();
            lk0Var.v = sn7Var;
        }
        lk0.f(sn7Var, Boolean.TRUE);
    }

    @Override
    public final void z(Bundle bundle) {
        int i;
        super.z(bundle);
        ds4 k = k();
        if (k != null) {
            lk0 lk0Var = (lk0) new yc9(k).m(lk0.class);
            this.D0 = lk0Var;
            sn7 sn7Var = lk0Var.x;
            if (sn7Var == null) {
                sn7Var = new sn7();
                lk0Var.x = sn7Var;
            }
            sn7Var.d(this, new oz3(this, (byte) 3));
            lk0 lk0Var2 = this.D0;
            sn7 sn7Var2 = lk0Var2.y;
            if (sn7Var2 == null) {
                sn7Var2 = new sn7();
                lk0Var2.y = sn7Var2;
            }
            sn7Var2.d(this, new vu2(this));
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
