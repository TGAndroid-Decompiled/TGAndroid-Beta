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
public class vl4 extends ni3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final gx3 C0 = new gx3(this, (byte) 6);
    public vk0 D0;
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
        vk0 vk0Var = this.D0;
        vk0Var.w = 0;
        vk0Var.d(1);
        vk0 vk0Var2 = this.D0;
        String q = q(2131689608);
        hr7 hr7Var = vk0Var2.y;
        if (hr7Var == null) {
            hr7Var = new hr7();
            vk0Var2.y = hr7Var;
        }
        vk0.f(hr7Var, q);
    }

    @Override
    public final Dialog P() {
        String str;
        String str2;
        qd qdVar = new qd(K(), (byte) 0);
        rk0 rk0Var = this.D0.d;
        String str3 = null;
        if (rk0Var != null) {
            str = rk0Var.a;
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
            rk0 rk0Var2 = this.D0.d;
            if (rk0Var2 != null) {
                str2 = rk0Var2.b;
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
        if (c6e.b(this.D0.c())) {
            str3 = q(2131689577);
        } else {
            vk0 vk0Var = this.D0;
            String str4 = vk0Var.i;
            if (str4 != null) {
                str3 = str4;
            } else {
                rk0 rk0Var3 = vk0Var.d;
                if (rk0Var3 != null && (str3 = rk0Var3.c) == null) {
                    str3 = "";
                }
            }
        }
        uk0 uk0Var = new uk0(this);
        bdVar.f = str3;
        bdVar.g = uk0Var;
        bdVar.k = inflate;
        ee a0 = qdVar.a0();
        a0.setCanceledOnTouchOutside(false);
        return a0;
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
        vk0 vk0Var = this.D0;
        hr7 hr7Var = vk0Var.v;
        if (hr7Var == null) {
            hr7Var = new hr7();
            vk0Var.v = hr7Var;
        }
        vk0.f(hr7Var, Boolean.TRUE);
    }

    @Override
    public final void z(Bundle bundle) {
        int i;
        super.z(bundle);
        ht4 k = k();
        if (k != null) {
            vk0 vk0Var = (vk0) new wh8(k).p0(vk0.class);
            this.D0 = vk0Var;
            hr7 hr7Var = vk0Var.x;
            if (hr7Var == null) {
                hr7Var = new hr7();
                vk0Var.x = hr7Var;
            }
            hr7Var.d(this, new cq6(this, (byte) 29));
            vk0 vk0Var2 = this.D0;
            hr7 hr7Var2 = vk0Var2.y;
            if (hr7Var2 == null) {
                hr7Var2 = new hr7();
                vk0Var2.y = hr7Var2;
            }
            hr7Var2.d(this, new gm3(this, (byte) 3));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(ul4.a());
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
