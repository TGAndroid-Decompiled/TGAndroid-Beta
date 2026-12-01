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
public class ak4 extends yg3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final lv3 C0 = new lv3(this, (byte) 6);
    public xj0 D0;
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
        xj0 xj0Var = this.D0;
        xj0Var.w = 0;
        xj0Var.d(1);
        xj0 xj0Var2 = this.D0;
        String q = q(2131689608);
        cn7 cn7Var = xj0Var2.y;
        if (cn7Var == null) {
            cn7Var = new cn7();
            xj0Var2.y = cn7Var;
        }
        xj0.f(cn7Var, q);
    }

    @Override
    public final Dialog P() {
        String str;
        String str2;
        dd ddVar = new dd(K(), (byte) 0);
        tj0 tj0Var = this.D0.d;
        String str3 = null;
        if (tj0Var != null) {
            str = tj0Var.a;
        } else {
            str = null;
        }
        pc pcVar = (pc) ddVar.c;
        pcVar.d = str;
        View inflate = LayoutInflater.from(pcVar.a).inflate(2131492911, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(2131296438);
        if (textView != null) {
            this.D0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(2131296435);
        if (textView2 != null) {
            tj0 tj0Var2 = this.D0.d;
            if (tj0Var2 != null) {
                str2 = tj0Var2.b;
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
        if (eyd.b(this.D0.c())) {
            str3 = q(2131689577);
        } else {
            xj0 xj0Var = this.D0;
            String str4 = xj0Var.i;
            if (str4 != null) {
                str3 = str4;
            } else {
                tj0 tj0Var3 = xj0Var.d;
                if (tj0Var3 != null && (str3 = tj0Var3.c) == null) {
                    str3 = "";
                }
            }
        }
        wj0 wj0Var = new wj0(this);
        pcVar.f = str3;
        pcVar.g = wj0Var;
        pcVar.k = inflate;
        id b0 = ddVar.b0();
        b0.setCanceledOnTouchOutside(false);
        return b0;
    }

    public final int Q(int i) {
        Context n = n();
        ir4 k = k();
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
        xj0 xj0Var = this.D0;
        cn7 cn7Var = xj0Var.v;
        if (cn7Var == null) {
            cn7Var = new cn7();
            xj0Var.v = cn7Var;
        }
        xj0.f(cn7Var, Boolean.TRUE);
    }

    @Override
    public final void z(Bundle bundle) {
        int i;
        super.z(bundle);
        ir4 k = k();
        if (k != null) {
            xj0 xj0Var = (xj0) new xm8(k).r(xj0.class);
            this.D0 = xj0Var;
            cn7 cn7Var = xj0Var.x;
            if (cn7Var == null) {
                cn7Var = new cn7();
                xj0Var.x = cn7Var;
            }
            cn7Var.d(this, new sq3(this));
            xj0 xj0Var2 = this.D0;
            cn7 cn7Var2 = xj0Var2.y;
            if (cn7Var2 == null) {
                cn7Var2 = new cn7();
                xj0Var2.y = cn7Var2;
            }
            cn7Var2.d(this, new th4(this, (byte) 1));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(zj4.a());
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
