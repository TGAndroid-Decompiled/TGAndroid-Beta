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
public class kl4 extends di3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final qw3 C0 = new qw3(this, (byte) 6);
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
        qp7 qp7Var = vk0Var2.y;
        if (qp7Var == null) {
            qp7Var = new qp7();
            vk0Var2.y = qp7Var;
        }
        vk0.f(qp7Var, q);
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
        if (q1e.b(this.D0.c())) {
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
        ts4 k = k();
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
        qp7 qp7Var = vk0Var.v;
        if (qp7Var == null) {
            qp7Var = new qp7();
            vk0Var.v = qp7Var;
        }
        vk0.f(qp7Var, Boolean.TRUE);
    }

    @Override
    public final void z(Bundle bundle) {
        int i;
        super.z(bundle);
        ts4 k = k();
        if (k != null) {
            vk0 vk0Var = (vk0) new dk9(k).k(vk0.class);
            this.D0 = vk0Var;
            qp7 qp7Var = vk0Var.x;
            if (qp7Var == null) {
                qp7Var = new qp7();
                vk0Var.x = qp7Var;
            }
            qp7Var.d(this, new wr3(this, (byte) 4));
            vk0 vk0Var2 = this.D0;
            qp7 qp7Var2 = vk0Var2.y;
            if (qp7Var2 == null) {
                qp7Var2 = new qp7();
                vk0Var2.y = qp7Var2;
            }
            qp7Var2.d(this, new xu9(this, (byte) 29));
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
