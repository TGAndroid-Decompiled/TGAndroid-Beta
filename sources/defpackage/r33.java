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
public final class r33 extends wz0 {
    public final FrameLayout O1;
    public final l61 P1;
    public final l61 Q1;
    public final ArrayList R1;
    public final HashSet S1;
    public boolean T1;
    public bic U1;

    public r33(Activity activity, HashSet hashSet) {
        super(activity, null, false, false, new g83());
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.S1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        I(nwb.h5);
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.O1 = frameLayout;
        LinearLayout l = lu2.l(activity, 1);
        frameLayout.addView(l, k1f.e(-1, -1, 119));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131231275);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, k1f.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        w7f.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r33 r33Var = this.b;
                switch (b) {
                    case 0:
                        r33Var.dismiss();
                        return;
                    case 1:
                        r33Var.T0(false);
                        return;
                    default:
                        r33Var.T0(true);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = bm.M(80.0f);
        int i = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.w0(i, this.H0));
        hxb M2 = lxb.M(i);
        iwb iwbVar = this.H0;
        frameLayout2.setBackground(K);
        lxb.j(frameLayout2, K, M2, null, iwbVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131231096);
        frameLayout2.addView(imageView2, k1f.e(56, 56, 17));
        l.addView(frameLayout2, k1f.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = nwb.G6;
        ic6 a = n9f.a(activity, 20.0f, i2, true, this.H0);
        a.setText(kh6.M0(2131749221, null));
        a.setGravity(17);
        l.addView(a, k1f.t(-1, -2, 1, 2, 0, 2, 4));
        ic6 a2 = n9f.a(activity, 14.0f, i2, false, this.H0);
        a2.setText(bm.V2(kh6.M0(2131749222, null)));
        a2.setGravity(17);
        a2.setMaxWidth(yl5.a(a2.getText(), a2.getPaint()));
        l.addView(a2, k1f.t(-1, -2, 1, 2, 0, 2, 23));
        bic bicVar = this.U1;
        if (bicVar != null) {
            bicVar.O(false);
        }
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        this.j1.setItemAnimator(je3Var);
        this.j1.setOnItemClickListener(new nv2(this, (byte) 6));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout l2 = lu2.l(activity, 0);
        l2.setPadding(bm.M(14.0f) + this.s0, bm.M(14.0f), bm.M(14.0f) + this.s0, bm.M(14.0f));
        frameLayout3.addView(l2, k1f.e(-1, -2, 87));
        l61 l61Var = new l61(this.H0, activity, true);
        this.P1 = l61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new wo2(2131232648, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) kh6.M0(2131749219, null));
        l61Var.i(spannableStringBuilder, false, true);
        l2.addView(l61Var, k1f.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
        l61Var.setOnClickListener(new View.OnClickListener(this) {
            public final r33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r33 r33Var = this.b;
                switch (b) {
                    case 0:
                        r33Var.dismiss();
                        return;
                    case 1:
                        r33Var.T0(false);
                        return;
                    default:
                        r33Var.T0(true);
                        return;
                }
            }
        });
        l61 l61Var2 = new l61(this.H0, activity, true);
        this.Q1 = l61Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new wo2(2131232650, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) kh6.M0(2131749220, null));
        l61Var2.i(spannableStringBuilder2, false, true);
        l2.addView(l61Var2, k1f.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
        l61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final r33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r33 r33Var = this.b;
                switch (b) {
                    case 0:
                        r33Var.dismiss();
                        return;
                    case 1:
                        r33Var.T0(false);
                        return;
                    default:
                        r33Var.T0(true);
                        return;
                }
            }
        });
        this.b.addView(frameLayout3, k1f.e(-1, -2, 87));
        hf9 hf9Var = this.j1;
        int i3 = this.s0;
        hf9Var.setPadding(i3, 0, i3, bm.M(76.0f));
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, true, new ka2(this, (byte) 14), this.H0);
        this.U1 = bicVar;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        return kh6.M0(2131749221, null);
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
        ConnectionsManager.getInstance(this.a).sendRequest(createconferencecall, new ek1(this, l61Var2, z, hashSet, (byte) 3));
    }
}
