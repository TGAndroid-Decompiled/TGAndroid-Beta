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
public final class g33 extends lz0 {
    public final FrameLayout O1;
    public final a61 P1;
    public final a61 Q1;
    public final ArrayList R1;
    public final HashSet S1;
    public boolean T1;
    public kfc U1;

    public g33(Activity activity, HashSet hashSet) {
        super(activity, null, false, false, new w73());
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
        LinearLayout m = wt2.m(activity, 1);
        frameLayout.addView(m, sye.e(-1, -1, 119));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131231275);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, sye.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        d5f.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final g33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g33 g33Var = this.b;
                switch (b) {
                    case 0:
                        g33Var.dismiss();
                        return;
                    case 1:
                        g33Var.T0(false);
                        return;
                    default:
                        g33Var.T0(true);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = ol.M(80.0f);
        int i = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i, this.H0));
        qub M2 = uub.M(i);
        rtb rtbVar = this.H0;
        frameLayout2.setBackground(K);
        uub.j(frameLayout2, K, M2, null, rtbVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131231096);
        frameLayout2.addView(imageView2, sye.e(56, 56, 17));
        m.addView(frameLayout2, sye.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = wtb.G6;
        ma6 a = t6f.a(activity, 20.0f, i2, true, this.H0);
        a.setText(of6.M0(2131749229, null));
        a.setGravity(17);
        m.addView(a, sye.t(-1, -2, 1, 2, 0, 2, 4));
        ma6 a2 = t6f.a(activity, 14.0f, i2, false, this.H0);
        a2.setText(ol.T2(of6.M0(2131749230, null)));
        a2.setGravity(17);
        a2.setMaxWidth(ek5.a(a2.getText(), a2.getPaint()));
        m.addView(a2, sye.t(-1, -2, 1, 2, 0, 2, 23));
        kfc kfcVar = this.U1;
        if (kfcVar != null) {
            kfcVar.O(false);
        }
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        this.j1.setOnItemClickListener(new dv2(this, (byte) 6));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout m2 = wt2.m(activity, 0);
        m2.setPadding(ol.M(14.0f) + this.s0, ol.M(14.0f), ol.M(14.0f) + this.s0, ol.M(14.0f));
        frameLayout3.addView(m2, sye.e(-1, -2, 87));
        a61 a61Var = new a61(this.H0, activity, true);
        this.P1 = a61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new mo2(2131232642, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) of6.M0(2131749227, null));
        a61Var.i(spannableStringBuilder, false, true);
        m2.addView(a61Var, sye.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
        a61Var.setOnClickListener(new View.OnClickListener(this) {
            public final g33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g33 g33Var = this.b;
                switch (b) {
                    case 0:
                        g33Var.dismiss();
                        return;
                    case 1:
                        g33Var.T0(false);
                        return;
                    default:
                        g33Var.T0(true);
                        return;
                }
            }
        });
        a61 a61Var2 = new a61(this.H0, activity, true);
        this.Q1 = a61Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new mo2(2131232644, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) of6.M0(2131749228, null));
        a61Var2.i(spannableStringBuilder2, false, true);
        m2.addView(a61Var2, sye.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
        a61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final g33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g33 g33Var = this.b;
                switch (b) {
                    case 0:
                        g33Var.dismiss();
                        return;
                    case 1:
                        g33Var.T0(false);
                        return;
                    default:
                        g33Var.T0(true);
                        return;
                }
            }
        });
        this.b.addView(frameLayout3, sye.e(-1, -2, 87));
        lc9 lc9Var = this.j1;
        int i3 = this.s0;
        lc9Var.setPadding(i3, 0, i3, ol.M(76.0f));
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(lc9Var, getContext(), this.a, 0, true, new ba2(this, (byte) 14), this.H0);
        this.U1 = kfcVar;
        return kfcVar;
    }

    @Override
    public final CharSequence E0() {
        return of6.M0(2131749229, null);
    }

    public final void T0(boolean z) {
        a61 a61Var;
        if (this.T1) {
            return;
        }
        this.T1 = true;
        if (z) {
            a61Var = this.Q1;
        } else {
            a61Var = this.P1;
        }
        a61 a61Var2 = a61Var;
        a61Var2.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.S1);
        TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
        createconferencecall.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(createconferencecall, new tj1(this, a61Var2, z, hashSet, (byte) 3));
    }
}
