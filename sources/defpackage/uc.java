package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.ui.ActionBar.e;
public final class uc extends LinearLayout implements kp7 {
    public static final int h = 0;
    public final int a;
    public final e b;
    public final wqb c;
    public final tc d;
    public int e;
    public boolean f;

    public uc(Context context, int i, e eVar, wqb wqbVar) {
        super(context);
        this.e = Integer.MAX_VALUE;
        this.a = i;
        this.b = eVar;
        this.c = wqbVar;
        setOrientation(0);
        setGravity(16);
        tc tcVar = new tc(this, context);
        this.d = tcVar;
        tcVar.setOnClickListener(new k1(this, (byte) 7));
        s1f.b(tcVar, 0.05f, 1.2f);
        addView(tcVar, dve.r(-2, 26, 16));
        a();
    }

    public final void a() {
        String str;
        String M0;
        nc c = nc.c(this.a);
        TL_agent.settings settingsVar = c.d;
        int i = brb.Le;
        wqb wqbVar = this.c;
        int v0 = brb.v0(i, wqbVar);
        if (settingsVar == null) {
            str = null;
        } else if (!TextUtils.isEmpty(settingsVar.model_name)) {
            str = settingsVar.model_name;
        } else {
            str = settingsVar.model;
        }
        tc tcVar = this.d;
        TextView textView = tcVar.a;
        TextView textView2 = tcVar.b;
        if (TextUtils.isEmpty(str)) {
            str = nd6.M0(2131754281, null);
        }
        textView.setText(str);
        tcVar.a.setTextColor(v0);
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
                M0 = nd6.M0(2131754287, null);
                break;
            case 1:
                M0 = nd6.M0(2131754286, null);
                break;
            case 2:
                M0 = nd6.M0(2131754283, null);
                break;
            default:
                M0 = nd6.M0(2131754285, null);
                break;
        }
        textView2.setText(M0);
        textView2.setTextColor(brb.p1(0.5f, v0));
        textView2.setVisibility((settingsVar == null || !settingsVar.effort_supported) ? 8 : 8);
        if (!this.f || tcVar.getBackground() != null) {
            this.f = true;
            int L = hm.L(13.0f);
            int p1 = brb.p1(0.06f, brb.v0(i, wqbVar));
            int p12 = brb.p1(0.12f, v0);
            tcVar.setBackground(brb.i0(L, L, L, L, p1, p12, p12));
        }
        tcVar.requestLayout();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bd bdVar;
        if (i == op7.b4) {
            a();
            e eVar = this.b;
            if ((eVar instanceof zv1) && (bdVar = ((zv1) eVar).fc) != null) {
                xc xcVar = bdVar.E;
                if (bdVar.c.d(bdVar)) {
                    xcVar.c();
                    xcVar.d(true);
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.a).a(this, op7.b4);
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.a).n(this, op7.b4);
    }

    public void setChipMaxWidth(int i) {
        if (this.e != i) {
            this.e = i;
            this.d.requestLayout();
        }
    }
}
