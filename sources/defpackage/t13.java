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
public final class t13 extends oy0 {
    public final FrameLayout S1;
    public final d51 T1;
    public final d51 U1;
    public final ArrayList V1;
    public final HashSet W1;
    public boolean X1;
    public jdc Y1;

    public t13(Activity activity, HashSet hashSet) {
        super(activity, null, false, false, new j63());
        ArrayList arrayList = new ArrayList();
        this.V1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.W1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        L(xrb.h5);
        this.s = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        LinearLayout l = se4.l(activity, 1);
        frameLayout.addView(l, rwe.e(-1, -1, 119));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131231275);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, rwe.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        c3f.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final t13 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                t13 t13Var = this.b;
                switch (b) {
                    case 0:
                        t13Var.dismiss();
                        return;
                    case 1:
                        t13Var.Z0(false);
                        return;
                    default:
                        t13Var.Z0(true);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = hl.M(80.0f);
        int i = xrb.Fi;
        ShapeDrawable K = xrb.K(M, xrb.v0(i, this.J0));
        rsb M2 = vsb.M(i);
        trb trbVar = this.J0;
        frameLayout2.setBackground(K);
        vsb.j(frameLayout2, K, M2, null, trbVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131231096);
        frameLayout2.addView(imageView2, rwe.e(56, 56, 17));
        l.addView(frameLayout2, rwe.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = xrb.G6;
        v86 a = r4f.a(activity, 20.0f, i2, true, this.J0);
        a.setText(xd6.M0(2131749229, null));
        a.setGravity(17);
        l.addView(a, rwe.t(-1, -2, 1, 2, 0, 2, 4));
        v86 a2 = r4f.a(activity, 14.0f, i2, false, this.J0);
        a2.setText(hl.T2(xd6.M0(2131749230, null)));
        a2.setGravity(17);
        a2.setMaxWidth(ni5.a(a2.getText(), a2.getPaint()));
        l.addView(a2, rwe.t(-1, -2, 1, 2, 0, 2, 23));
        jdc jdcVar = this.Y1;
        if (jdcVar != null) {
            jdcVar.O(false);
        }
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.n1.setItemAnimator(lc3Var);
        this.n1.setOnItemClickListener(new hu2(this, (byte) 5));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout l2 = se4.l(activity, 0);
        l2.setPadding(hl.M(14.0f) + this.u0, hl.M(14.0f), hl.M(14.0f) + this.u0, hl.M(14.0f));
        frameLayout3.addView(l2, rwe.e(-1, -2, 87));
        d51 d51Var = new d51(this.J0, activity, true);
        this.T1 = d51Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new gn2(2131232641, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) xd6.M0(2131749227, null));
        d51Var.i(spannableStringBuilder, false, true);
        l2.addView(d51Var, rwe.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
        d51Var.setOnClickListener(new View.OnClickListener(this) {
            public final t13 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                t13 t13Var = this.b;
                switch (b) {
                    case 0:
                        t13Var.dismiss();
                        return;
                    case 1:
                        t13Var.Z0(false);
                        return;
                    default:
                        t13Var.Z0(true);
                        return;
                }
            }
        });
        d51 d51Var2 = new d51(this.J0, activity, true);
        this.U1 = d51Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new gn2(2131232643, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) xd6.M0(2131749228, null));
        d51Var2.i(spannableStringBuilder2, false, true);
        l2.addView(d51Var2, rwe.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
        d51Var2.setOnClickListener(new View.OnClickListener(this) {
            public final t13 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                t13 t13Var = this.b;
                switch (b) {
                    case 0:
                        t13Var.dismiss();
                        return;
                    case 1:
                        t13Var.Z0(false);
                        return;
                    default:
                        t13Var.Z0(true);
                        return;
                }
            }
        });
        this.b.addView(frameLayout3, rwe.e(-1, -2, 87));
        ra9 ra9Var = this.n1;
        int i3 = this.u0;
        ra9Var.setPadding(i3, 0, i3, hl.M(76.0f));
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.a, 0, true, new u82(this, (byte) 14), this.J0);
        this.Y1 = jdcVar;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        return xd6.M0(2131749229, null);
    }

    public final void Z0(boolean z) {
        d51 d51Var;
        if (this.X1) {
            return;
        }
        this.X1 = true;
        if (z) {
            d51Var = this.U1;
        } else {
            d51Var = this.T1;
        }
        d51 d51Var2 = d51Var;
        d51Var2.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.W1);
        TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
        createconferencecall.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(createconferencecall, new ui1(this, d51Var2, z, hashSet, (byte) 3));
    }
}
