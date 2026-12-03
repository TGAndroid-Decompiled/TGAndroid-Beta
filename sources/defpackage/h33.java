package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class h33 extends mz0 {
    public final FrameLayout O1;
    public final b61 P1;
    public final b61 Q1;
    public final ArrayList R1;
    public final HashSet S1;
    public boolean T1;
    public lfc U1;

    public h33(Activity activity, HashSet hashSet) {
        super(activity, null, false, false, new x73());
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.S1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        I(wtb.h5);
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.O1 = frameLayout;
        LinearLayout l = zt2.l(activity, 1);
        frameLayout.addView(l, sye.e(-1, -1, 119));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131231275);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, sye.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        d5f.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final h33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h33 h33Var = this.b;
                switch (b) {
                    case 0:
                        h33Var.dismiss();
                        return;
                    case 1:
                        h33Var.T0(false);
                        return;
                    default:
                        h33Var.T0(true);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = pl.M(80.0f);
        int i = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i, this.H0));
        qub M2 = uub.M(i);
        stb stbVar = this.H0;
        frameLayout2.setBackground(K);
        uub.j(frameLayout2, K, M2, null, stbVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131231096);
        frameLayout2.addView(imageView2, sye.e(56, 56, 17));
        l.addView(frameLayout2, sye.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = wtb.G6;
        oa6 a = t6f.a(activity, 20.0f, i2, true, this.H0);
        a.setText(qf6.M0(2131749229, null));
        a.setGravity(17);
        l.addView(a, sye.t(-1, -2, 1, 2, 0, 2, 4));
        oa6 a2 = t6f.a(activity, 14.0f, i2, false, this.H0);
        a2.setText(pl.U2(qf6.M0(2131749230, null)));
        a2.setGravity(17);
        a2.setMaxWidth(gk5.a(a2.getText(), a2.getPaint()));
        l.addView(a2, sye.t(-1, -2, 1, 2, 0, 2, 23));
        lfc lfcVar = this.U1;
        if (lfcVar != null) {
            lfcVar.O(false);
        }
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        zd3Var.o(k63.h);
        zd3Var.n(350L);
        this.j1.setItemAnimator(zd3Var);
        this.j1.setOnItemClickListener(new ev2(this, (byte) 6));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout l2 = zt2.l(activity, 0);
        l2.setPadding(pl.M(14.0f) + this.s0, pl.M(14.0f), pl.M(14.0f) + this.s0, pl.M(14.0f));
        frameLayout3.addView(l2, sye.e(-1, -2, 87));
        b61 b61Var = new b61(this.H0, activity, true);
        this.P1 = b61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new no2(2131232642, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) qf6.M0(2131749227, null));
        b61Var.i(spannableStringBuilder, false, true);
        l2.addView(b61Var, sye.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
        b61Var.setOnClickListener(new View.OnClickListener(this) {
            public final h33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h33 h33Var = this.b;
                switch (b) {
                    case 0:
                        h33Var.dismiss();
                        return;
                    case 1:
                        h33Var.T0(false);
                        return;
                    default:
                        h33Var.T0(true);
                        return;
                }
            }
        });
        b61 b61Var2 = new b61(this.H0, activity, true);
        this.Q1 = b61Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new no2(2131232644, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) qf6.M0(2131749228, null));
        b61Var2.i(spannableStringBuilder2, false, true);
        l2.addView(b61Var2, sye.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
        b61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final h33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h33 h33Var = this.b;
                switch (b) {
                    case 0:
                        h33Var.dismiss();
                        return;
                    case 1:
                        h33Var.T0(false);
                        return;
                    default:
                        h33Var.T0(true);
                        return;
                }
            }
        });
        this.b.addView(frameLayout3, sye.e(-1, -2, 87));
        mc9 mc9Var = this.j1;
        int i3 = this.s0;
        mc9Var.setPadding(i3, 0, i3, pl.M(76.0f));
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, true, new ca2(this, (byte) 14), this.H0);
        this.U1 = lfcVar;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        return qf6.M0(2131749229, null);
    }

    public final void T0(boolean z) {
        b61 b61Var;
        if (this.T1) {
            return;
        }
        this.T1 = true;
        if (z) {
            b61Var = this.Q1;
        } else {
            b61Var = this.P1;
        }
        b61 b61Var2 = b61Var;
        b61Var2.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.S1);
        TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
        createconferencecall.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(createconferencecall, new uj1(this, b61Var2, z, hashSet, (byte) 3));
    }
}
