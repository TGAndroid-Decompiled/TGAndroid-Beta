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
public class sp4 extends dl3 {
    public final Handler E0 = new Handler(Looper.getMainLooper());
    public final rz3 F0 = new rz3(this, (byte) 6);
    public hl0 G0;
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
        hl0 hl0Var = this.G0;
        hl0Var.w = 0;
        hl0Var.d(1);
        hl0 hl0Var2 = this.G0;
        String q = q(2131689608);
        ew7 ew7Var = hl0Var2.y;
        if (ew7Var == null) {
            ew7Var = new ew7();
            hl0Var2.y = ew7Var;
        }
        hl0.f(ew7Var, q);
    }

    @Override
    public final Dialog P() {
        String str;
        String str2;
        rd rdVar = new rd(K());
        dl0 dl0Var = this.G0.d;
        String str3 = null;
        if (dl0Var != null) {
            str = dl0Var.a;
        } else {
            str = null;
        }
        bd bdVar = (bd) rdVar.c;
        bdVar.d = str;
        View inflate = LayoutInflater.from(bdVar.a).inflate(2131492911, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(2131296438);
        if (textView != null) {
            this.G0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(2131296435);
        if (textView2 != null) {
            dl0 dl0Var2 = this.G0.d;
            if (dl0Var2 != null) {
                str2 = dl0Var2.b;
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
        if (bee.b(this.G0.c())) {
            str3 = q(2131689577);
        } else {
            hl0 hl0Var = this.G0;
            String str4 = hl0Var.i;
            if (str4 != null) {
                str3 = str4;
            } else {
                dl0 dl0Var3 = hl0Var.d;
                if (dl0Var3 != null && (str3 = dl0Var3.c) == null) {
                    str3 = "";
                }
            }
        }
        gl0 gl0Var = new gl0(this);
        bdVar.f = str3;
        bdVar.g = gl0Var;
        bdVar.k = inflate;
        fe f0 = rdVar.f0();
        f0.setCanceledOnTouchOutside(false);
        return f0;
    }

    public final int Q(int i) {
        Context n = n();
        dx4 k = k();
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
        hl0 hl0Var = this.G0;
        ew7 ew7Var = hl0Var.v;
        if (ew7Var == null) {
            ew7Var = new ew7();
            hl0Var.v = ew7Var;
        }
        hl0.f(ew7Var, Boolean.TRUE);
    }

    @Override
    public final void z(Bundle bundle) {
        int i;
        super.z(bundle);
        dx4 k = k();
        if (k != null) {
            hl0 hl0Var = (hl0) new d99(k).t(hl0.class);
            this.G0 = hl0Var;
            ew7 ew7Var = hl0Var.x;
            if (ew7Var == null) {
                ew7Var = new ew7();
                hl0Var.x = ew7Var;
            }
            ew7Var.d(this, new hn4(this, (byte) 1));
            hl0 hl0Var2 = this.G0;
            ew7 ew7Var2 = hl0Var2.y;
            if (ew7Var2 == null) {
                ew7Var2 = new ew7();
                hl0Var2.y = ew7Var2;
            }
            ew7Var2.d(this, new kn4(this));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.H0 = Q(rp4.a());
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
