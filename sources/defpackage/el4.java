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
public class el4 extends rh3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final hw3 C0 = new hw3(this, (byte) 6);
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
        do7 do7Var = lk0Var2.y;
        if (do7Var == null) {
            do7Var = new do7();
            lk0Var2.y = do7Var;
        }
        lk0.f(do7Var, q);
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
        if (t0e.b(this.D0.c())) {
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
        ls4 k = k();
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
        do7 do7Var = lk0Var.v;
        if (do7Var == null) {
            do7Var = new do7();
            lk0Var.v = do7Var;
        }
        lk0.f(do7Var, Boolean.TRUE);
    }

    @Override
    public final void z(Bundle bundle) {
        int i;
        super.z(bundle);
        ls4 k = k();
        if (k != null) {
            lk0 lk0Var = (lk0) new mc9(k).j(lk0.class);
            this.D0 = lk0Var;
            do7 do7Var = lk0Var.x;
            if (do7Var == null) {
                do7Var = new do7();
                lk0Var.x = do7Var;
            }
            do7Var.d(this, new or3(this));
            lk0 lk0Var2 = this.D0;
            do7 do7Var2 = lk0Var2.y;
            if (do7Var2 == null) {
                do7Var2 = new do7();
                lk0Var2.y = do7Var2;
            }
            do7Var2.d(this, new yi4(this, (byte) 1));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(dl4.a());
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
