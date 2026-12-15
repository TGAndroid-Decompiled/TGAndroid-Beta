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
public final class c43 extends wz0 {
    public final FrameLayout O1;
    public final o61 P1;
    public final o61 Q1;
    public final ArrayList R1;
    public final HashSet S1;
    public boolean T1;
    public rjc U1;

    public c43(Activity activity, HashSet hashSet) {
        super(activity, null, false, false, new s83());
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.S1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        I(cyb.b5);
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.O1 = frameLayout;
        LinearLayout k = zu2.k(activity, 1);
        frameLayout.addView(k, h3f.e(-1, -1, 119));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131231275);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, h3f.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        r9f.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final c43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c43 c43Var = this.b;
                switch (b) {
                    case 0:
                        c43Var.dismiss();
                        return;
                    case 1:
                        c43Var.T0(false);
                        return;
                    default:
                        c43Var.T0(true);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = bm.M(80.0f);
        int i = cyb.xi;
        ShapeDrawable H = cyb.H(M, cyb.u0(i, this.H0));
        azb M2 = ezb.M(i);
        yxb yxbVar = this.H0;
        frameLayout2.setBackground(H);
        ezb.j(frameLayout2, H, M2, null, yxbVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131231096);
        frameLayout2.addView(imageView2, h3f.e(56, 56, 17));
        k.addView(frameLayout2, h3f.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = cyb.A6;
        fd6 a = kbf.a(activity, 20.0f, i2, true, this.H0);
        a.setText(hi6.M0(2131749204, null));
        a.setGravity(17);
        k.addView(a, h3f.t(-1, -2, 1, 2, 0, 2, 4));
        fd6 a2 = kbf.a(activity, 14.0f, i2, false, this.H0);
        a2.setText(bm.V2(hi6.M0(2131749205, null)));
        a2.setGravity(17);
        a2.setMaxWidth(um5.a(a2.getText(), a2.getPaint()));
        k.addView(a2, h3f.t(-1, -2, 1, 2, 0, 2, 23));
        rjc rjcVar = this.U1;
        if (rjcVar != null) {
            rjcVar.O(false);
        }
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        this.j1.setOnItemClickListener(new ow2(this, (byte) 5));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout k2 = zu2.k(activity, 0);
        k2.setPadding(bm.M(14.0f) + this.s0, bm.M(14.0f), bm.M(14.0f) + this.s0, bm.M(14.0f));
        frameLayout3.addView(k2, h3f.e(-1, -2, 87));
        o61 o61Var = new o61(this.H0, activity, true);
        this.P1 = o61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new ip2(2131232648, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) hi6.M0(2131749202, null));
        o61Var.i(spannableStringBuilder, false, true);
        k2.addView(o61Var, h3f.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
        o61Var.setOnClickListener(new View.OnClickListener(this) {
            public final c43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c43 c43Var = this.b;
                switch (b) {
                    case 0:
                        c43Var.dismiss();
                        return;
                    case 1:
                        c43Var.T0(false);
                        return;
                    default:
                        c43Var.T0(true);
                        return;
                }
            }
        });
        o61 o61Var2 = new o61(this.H0, activity, true);
        this.Q1 = o61Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new ip2(2131232650, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) hi6.M0(2131749203, null));
        o61Var2.i(spannableStringBuilder2, false, true);
        k2.addView(o61Var2, h3f.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
        o61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final c43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c43 c43Var = this.b;
                switch (b) {
                    case 0:
                        c43Var.dismiss();
                        return;
                    case 1:
                        c43Var.T0(false);
                        return;
                    default:
                        c43Var.T0(true);
                        return;
                }
            }
        });
        this.b.addView(frameLayout3, h3f.e(-1, -2, 87));
        dg9 dg9Var = this.j1;
        int i3 = this.s0;
        dg9Var.setPadding(i3, 0, i3, bm.M(76.0f));
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(dg9Var, getContext(), this.a, 0, true, new la2(this, (byte) 14), this.H0);
        this.U1 = rjcVar;
        return rjcVar;
    }

    @Override
    public final CharSequence E0() {
        return hi6.M0(2131749204, null);
    }

    public final void T0(boolean z) {
        o61 o61Var;
        if (this.T1) {
            return;
        }
        this.T1 = true;
        if (z) {
            o61Var = this.Q1;
        } else {
            o61Var = this.P1;
        }
        o61 o61Var2 = o61Var;
        o61Var2.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.S1);
        TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
        createconferencecall.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(createconferencecall, new ek1(this, o61Var2, z, hashSet, (byte) 3));
    }
}
