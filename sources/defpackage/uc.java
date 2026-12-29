package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class uc extends LinearLayout implements ax7 {
    public static final int h = 0;
    public final int a;
    public final e b;
    public final ule c;
    public final tc d;
    public int e;
    public boolean f;

    public uc(Context context, int i, e eVar, ule uleVar) {
        super(context);
        this.e = Integer.MAX_VALUE;
        this.a = i;
        this.b = eVar;
        this.c = uleVar;
        setOrientation(0);
        setGravity(16);
        tc tcVar = new tc(this, context);
        this.d = tcVar;
        tcVar.setOnClickListener(new j1(this, (byte) 7));
        u0i.b(tcVar, 0.05f, 1.2f);
        addView(tcVar, euh.r(-2, 26, 16));
        a();
    }

    public final void a() {
        String str;
        String M0;
        nc c = nc.c(this.a);
        y7d y7dVar = c.d;
        int i = yle.Fe;
        ule uleVar = this.c;
        int u0 = yle.u0(i, uleVar);
        if (y7dVar == null) {
            str = null;
        } else if (!TextUtils.isEmpty(y7dVar.model_name)) {
            str = y7dVar.model_name;
        } else {
            str = y7dVar.model;
        }
        tc tcVar = this.d;
        TextView textView = tcVar.a;
        TextView textView2 = tcVar.b;
        if (TextUtils.isEmpty(str)) {
            str = fj6.M0(2131754273, null);
        }
        textView.setText(str);
        tcVar.a.setTextColor(u0);
        String b = c.b();
        b.getClass();
        int i2 = 0;
        char c2 = 65535;
        switch (b.hashCode()) {
            case -1289163222:
                if (b.equals("expert")) {
                    c2 = 0;
                    break;
                }
                break;
            case 3135580:
                if (b.equals("fast")) {
                    c2 = 1;
                    break;
                }
                break;
            case 111384492:
                if (b.equals("ultra")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                M0 = fj6.M0(2131754279, null);
                break;
            case 1:
                M0 = fj6.M0(2131754278, null);
                break;
            case 2:
                M0 = fj6.M0(2131754275, null);
                break;
            default:
                M0 = fj6.M0(2131754277, null);
                break;
        }
        textView2.setText(M0);
        textView2.setTextColor(yle.q1(0.5f, u0));
        textView2.setVisibility((y7dVar == null || !y7dVar.effort_supported) ? 8 : 8);
        if (!this.f || tcVar.getBackground() != null) {
            this.f = true;
            int M = nm.M(13.0f);
            int q1 = yle.q1(0.06f, yle.u0(i, uleVar));
            int q12 = yle.q1(0.12f, u0);
            tcVar.setBackground(yle.h0(M, M, M, M, q1, q12, q12));
        }
        tcVar.requestLayout();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bd bdVar;
        if (i == ex7.g4) {
            a();
            e eVar = this.b;
            if ((eVar instanceof yv1) && (bdVar = ((yv1) eVar).xc) != null) {
                xc xcVar = bdVar.H;
                if (bdVar.c.g(bdVar)) {
                    xcVar.c();
                    xcVar.d(true);
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.a).a(this, ex7.g4);
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.a).n(this, ex7.g4);
    }

    public void setChipMaxWidth(int i) {
        if (this.e != i) {
            this.e = i;
            this.d.requestLayout();
        }
    }
}
