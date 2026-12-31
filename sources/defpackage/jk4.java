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
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
public class jk4 extends nh3 {
    public final Handler E0 = new Handler(Looper.getMainLooper());
    public final bt3 F0 = new bt3(this, (byte) 8);
    public el0 G0;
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
        el0 el0Var = this.G0;
        el0Var.w = 0;
        el0Var.d(1);
        el0 el0Var2 = this.G0;
        String q = q(2131689608);
        hn7 hn7Var = el0Var2.y;
        if (hn7Var == null) {
            hn7Var = new hn7();
            el0Var2.y = hn7Var;
        }
        el0.f(hn7Var, q);
    }

    @Override
    public final Dialog P() {
        String str;
        String str2;
        pe peVar = new pe(K());
        al0 al0Var = this.G0.d;
        String str3 = null;
        if (al0Var != null) {
            str = al0Var.a;
        } else {
            str = null;
        }
        ae aeVar = (ae) peVar.c;
        aeVar.f = str;
        View inflate = LayoutInflater.from((ContextThemeWrapper) aeVar.c).inflate(2131492911, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(2131296438);
        if (textView != null) {
            this.G0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(2131296435);
        if (textView2 != null) {
            al0 al0Var2 = this.G0.d;
            if (al0Var2 != null) {
                str2 = al0Var2.b;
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
        if (a2h.b(this.G0.c())) {
            str3 = q(2131689577);
        } else {
            el0 el0Var = this.G0;
            String str4 = el0Var.i;
            if (str4 != null) {
                str3 = str4;
            } else {
                al0 al0Var3 = el0Var.d;
                if (al0Var3 != null && (str3 = al0Var3.c) == null) {
                    str3 = "";
                }
            }
        }
        dl0 dl0Var = new dl0(this, (byte) 1);
        aeVar.g = str3;
        aeVar.j = dl0Var;
        aeVar.i = inflate;
        cf s = peVar.s();
        s.setCanceledOnTouchOutside(false);
        return s;
    }

    public final int Q(int i) {
        Context n = n();
        pr4 k = k();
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
        el0 el0Var = this.G0;
        hn7 hn7Var = el0Var.v;
        if (hn7Var == null) {
            hn7Var = new hn7();
            el0Var.v = hn7Var;
        }
        el0.f(hn7Var, Boolean.TRUE);
    }

    @Override
    public final void z(Bundle bundle) {
        int i;
        super.z(bundle);
        pr4 k = k();
        if (k != null) {
            el0 el0Var = (el0) new w6b(k).b(el0.class);
            this.G0 = el0Var;
            hn7 hn7Var = el0Var.x;
            if (hn7Var == null) {
                hn7Var = new hn7();
                el0Var.x = hn7Var;
            }
            hn7Var.d(this, new lh3(this, (byte) 4));
            el0 el0Var2 = this.G0;
            hn7 hn7Var2 = el0Var2.y;
            if (hn7Var2 == null) {
                hn7Var2 = new hn7();
                el0Var2.y = hn7Var2;
            }
            hn7Var2.d(this, new b93(this));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.H0 = Q(ik4.a());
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
