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
public final class l33 extends rz0 {
    public final FrameLayout O1;
    public final g61 P1;
    public final g61 Q1;
    public final ArrayList R1;
    public final HashSet S1;
    public boolean T1;
    public hhc U1;

    public l33(Activity activity, HashSet hashSet) {
        super(activity, null, false, false, new b83());
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.S1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        H(svb.h5);
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.O1 = frameLayout;
        LinearLayout l = gu2.l(activity, 1);
        frameLayout.addView(l, n0f.e(-1, -1, 119));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131231275);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, n0f.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        b7f.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final l33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l33 l33Var = this.b;
                switch (b) {
                    case 0:
                        l33Var.dismiss();
                        return;
                    case 1:
                        l33Var.T0(false);
                        return;
                    default:
                        l33Var.T0(true);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = ul.M(80.0f);
        int i = svb.Di;
        ShapeDrawable K = svb.K(M, svb.w0(i, this.H0));
        mwb M2 = qwb.M(i);
        nvb nvbVar = this.H0;
        frameLayout2.setBackground(K);
        qwb.j(frameLayout2, K, M2, null, nvbVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131231096);
        frameLayout2.addView(imageView2, n0f.e(56, 56, 17));
        l.addView(frameLayout2, n0f.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = svb.G6;
        db6 a = s8f.a(activity, 20.0f, i2, true, this.H0);
        a.setText(fg6.M0(2131749230, null));
        a.setGravity(17);
        l.addView(a, n0f.t(-1, -2, 1, 2, 0, 2, 4));
        db6 a2 = s8f.a(activity, 14.0f, i2, false, this.H0);
        a2.setText(ul.U2(fg6.M0(2131749231, null)));
        a2.setGravity(17);
        a2.setMaxWidth(uk5.a(a2.getText(), a2.getPaint()));
        l.addView(a2, n0f.t(-1, -2, 1, 2, 0, 2, 23));
        hhc hhcVar = this.U1;
        if (hhcVar != null) {
            hhcVar.O(false);
        }
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.j1.setItemAnimator(ee3Var);
        this.j1.setOnItemClickListener(new yv2(this, (byte) 5));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout l2 = gu2.l(activity, 0);
        l2.setPadding(ul.M(14.0f) + this.s0, ul.M(14.0f), ul.M(14.0f) + this.s0, ul.M(14.0f));
        frameLayout3.addView(l2, n0f.e(-1, -2, 87));
        g61 g61Var = new g61(this.H0, activity, true);
        this.P1 = g61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new ro2(2131232646, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) fg6.M0(2131749228, null));
        g61Var.i(spannableStringBuilder, false, true);
        l2.addView(g61Var, n0f.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
        g61Var.setOnClickListener(new View.OnClickListener(this) {
            public final l33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l33 l33Var = this.b;
                switch (b) {
                    case 0:
                        l33Var.dismiss();
                        return;
                    case 1:
                        l33Var.T0(false);
                        return;
                    default:
                        l33Var.T0(true);
                        return;
                }
            }
        });
        g61 g61Var2 = new g61(this.H0, activity, true);
        this.Q1 = g61Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new ro2(2131232648, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) fg6.M0(2131749229, null));
        g61Var2.i(spannableStringBuilder2, false, true);
        l2.addView(g61Var2, n0f.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
        g61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final l33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l33 l33Var = this.b;
                switch (b) {
                    case 0:
                        l33Var.dismiss();
                        return;
                    case 1:
                        l33Var.T0(false);
                        return;
                    default:
                        l33Var.T0(true);
                        return;
                }
            }
        });
        this.b.addView(frameLayout3, n0f.e(-1, -2, 87));
        ce9 ce9Var = this.j1;
        int i3 = this.s0;
        ce9Var.setPadding(i3, 0, i3, ul.M(76.0f));
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, 0, true, new ga2(this, (byte) 14), this.H0);
        this.U1 = hhcVar;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        return fg6.M0(2131749230, null);
    }

    public final void T0(boolean z) {
        g61 g61Var;
        if (this.T1) {
            return;
        }
        this.T1 = true;
        if (z) {
            g61Var = this.Q1;
        } else {
            g61Var = this.P1;
        }
        g61 g61Var2 = g61Var;
        g61Var2.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.S1);
        TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
        createconferencecall.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(createconferencecall, new zj1(this, g61Var2, z, hashSet, (byte) 3));
    }
}
