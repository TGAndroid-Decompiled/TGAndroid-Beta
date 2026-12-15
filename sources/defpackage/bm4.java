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
public class bm4 extends pi3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final ex3 C0 = new ex3(this, (byte) 6);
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
        dq7 dq7Var = wk0Var2.y;
        if (dq7Var == null) {
            dq7Var = new dq7();
            wk0Var2.y = dq7Var;
        }
        wk0.f(dq7Var, q);
    }

    @Override
    public final Dialog P() {
        String str;
        String str2;
        qd qdVar = new qd(K(), (byte) 0);
        sk0 sk0Var = this.D0.d;
        String str3 = null;
        if (sk0Var != null) {
            str = sk0Var.a;
        } else {
            str = null;
        }
        bd bdVar = (bd) qdVar.c;
        bdVar.d = str;
        View inflate = LayoutInflater.from(bdVar.a).inflate(2131492911, (ViewGroup) null);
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
        if (n3e.b(this.D0.c())) {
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
        bdVar.f = str3;
        bdVar.g = vk0Var;
        bdVar.k = inflate;
        ee Z = qdVar.Z();
        Z.setCanceledOnTouchOutside(false);
        return Z;
    }

    public final int Q(int i) {
        Context n = n();
        ht4 k = k();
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
        dq7 dq7Var = wk0Var.v;
        if (dq7Var == null) {
            dq7Var = new dq7();
            wk0Var.v = dq7Var;
        }
        wk0.f(dq7Var, Boolean.TRUE);
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        ht4 k = k();
        int i = 0;
        if (k != null) {
            wk0 wk0Var = (wk0) new lx8(k).g(wk0.class);
            this.D0 = wk0Var;
            dq7 dq7Var = wk0Var.x;
            if (dq7Var == null) {
                dq7Var = new dq7();
                wk0Var.x = dq7Var;
            }
            dq7Var.d(this, new xl4(this, (byte) 0));
            wk0 wk0Var2 = this.D0;
            dq7 dq7Var2 = wk0Var2.y;
            if (dq7Var2 == null) {
                dq7Var2 = new dq7();
                wk0Var2.y = dq7Var2;
            }
            dq7Var2.d(this, new yl4(this, (byte) 0));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(am4.a());
        } else {
            Context n = n();
            if (n != null) {
                i = n.getColor(2131099681);
            }
            this.E0 = i;
        }
        this.F0 = Q(16842808);
    }
}
