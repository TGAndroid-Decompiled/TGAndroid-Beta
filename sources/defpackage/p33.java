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
public final class p33 extends wz0 {
    public final FrameLayout O1;
    public final l61 P1;
    public final l61 Q1;
    public final ArrayList R1;
    public final HashSet S1;
    public boolean T1;
    public rhc U1;

    public p33(Activity activity, HashSet hashSet) {
        super(activity, null, false, false, new e83());
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.S1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        H(jwb.h5);
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.O1 = frameLayout;
        LinearLayout l = ku2.l(activity, 1);
        frameLayout.addView(l, b1f.e(-1, -1, 119));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131231275);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, b1f.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        n7f.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final p33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p33 p33Var = this.b;
                switch (b) {
                    case 0:
                        p33Var.dismiss();
                        return;
                    case 1:
                        p33Var.T0(false);
                        return;
                    default:
                        p33Var.T0(true);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = am.M(80.0f);
        int i = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.w0(i, this.H0));
        dxb M2 = hxb.M(i);
        ewb ewbVar = this.H0;
        frameLayout2.setBackground(K);
        hxb.j(frameLayout2, K, M2, null, ewbVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131231096);
        frameLayout2.addView(imageView2, b1f.e(56, 56, 17));
        l.addView(frameLayout2, b1f.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = jwb.G6;
        hc6 a = e9f.a(activity, 20.0f, i2, true, this.H0);
        a.setText(jh6.M0(2131749213, null));
        a.setGravity(17);
        l.addView(a, b1f.t(-1, -2, 1, 2, 0, 2, 4));
        hc6 a2 = e9f.a(activity, 14.0f, i2, false, this.H0);
        a2.setText(am.V2(jh6.M0(2131749214, null)));
        a2.setGravity(17);
        a2.setMaxWidth(xl5.a(a2.getText(), a2.getPaint()));
        l.addView(a2, b1f.t(-1, -2, 1, 2, 0, 2, 23));
        rhc rhcVar = this.U1;
        if (rhcVar != null) {
            rhcVar.O(false);
        }
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63.h);
        he3Var.n(350L);
        this.j1.setItemAnimator(he3Var);
        this.j1.setOnItemClickListener(new lv2(this, (byte) 6));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout l2 = ku2.l(activity, 0);
        l2.setPadding(am.M(14.0f) + this.s0, am.M(14.0f), am.M(14.0f) + this.s0, am.M(14.0f));
        frameLayout3.addView(l2, b1f.e(-1, -2, 87));
        l61 l61Var = new l61(this.H0, activity, true);
        this.P1 = l61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new wo2(2131232648, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) jh6.M0(2131749211, null));
        l61Var.i(spannableStringBuilder, false, true);
        l2.addView(l61Var, b1f.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
        l61Var.setOnClickListener(new View.OnClickListener(this) {
            public final p33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p33 p33Var = this.b;
                switch (b) {
                    case 0:
                        p33Var.dismiss();
                        return;
                    case 1:
                        p33Var.T0(false);
                        return;
                    default:
                        p33Var.T0(true);
                        return;
                }
            }
        });
        l61 l61Var2 = new l61(this.H0, activity, true);
        this.Q1 = l61Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new wo2(2131232650, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) jh6.M0(2131749212, null));
        l61Var2.i(spannableStringBuilder2, false, true);
        l2.addView(l61Var2, b1f.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
        l61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final p33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p33 p33Var = this.b;
                switch (b) {
                    case 0:
                        p33Var.dismiss();
                        return;
                    case 1:
                        p33Var.T0(false);
                        return;
                    default:
                        p33Var.T0(true);
                        return;
                }
            }
        });
        this.b.addView(frameLayout3, b1f.e(-1, -2, 87));
        ye9 ye9Var = this.j1;
        int i3 = this.s0;
        ye9Var.setPadding(i3, 0, i3, am.M(76.0f));
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(ye9Var, getContext(), this.a, 0, true, new ia2(this, (byte) 14), this.H0);
        this.U1 = rhcVar;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        return jh6.M0(2131749213, null);
    }

    public final void T0(boolean z) {
        l61 l61Var;
        if (this.T1) {
            return;
        }
        this.T1 = true;
        if (z) {
            l61Var = this.Q1;
        } else {
            l61Var = this.P1;
        }
        l61 l61Var2 = l61Var;
        l61Var2.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.S1);
        TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
        createconferencecall.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(createconferencecall, new bk1(this, l61Var2, z, hashSet, (byte) 3));
    }
}
