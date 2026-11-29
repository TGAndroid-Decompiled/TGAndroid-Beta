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
public final class p23 extends nz0 {
    public final FrameLayout S1;
    public final c61 T1;
    public final c61 U1;
    public final ArrayList V1;
    public final HashSet W1;
    public boolean X1;
    public ncc Y1;

    public p23(Activity activity, HashSet hashSet) {
        super(activity, null, false, false, new f73());
        ArrayList arrayList = new ArrayList();
        this.V1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.W1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        L(brb.h5);
        this.s = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        LinearLayout m = ht2.m(activity, 1);
        frameLayout.addView(m, dve.e(-1, -1, 119));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131231273);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, dve.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        s1f.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final p23 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p23 p23Var = this.b;
                switch (b) {
                    case 0:
                        p23Var.dismiss();
                        return;
                    case 1:
                        p23Var.Z0(false);
                        return;
                    default:
                        p23Var.Z0(true);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int L = hm.L(80.0f);
        int i = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.v0(i, this.J0));
        wrb M = asb.M(i);
        wqb wqbVar = this.J0;
        frameLayout2.setBackground(K);
        asb.j(frameLayout2, K, M, null, wqbVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131231094);
        frameLayout2.addView(imageView2, dve.e(56, 56, 17));
        m.addView(frameLayout2, dve.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = brb.G6;
        n86 a = k3f.a(activity, 20.0f, i2, true, this.J0);
        a.setText(nd6.M0(2131749205, null));
        a.setGravity(17);
        m.addView(a, dve.t(-1, -2, 1, 2, 0, 2, 4));
        n86 a2 = k3f.a(activity, 14.0f, i2, false, this.J0);
        a2.setText(hm.S2(nd6.M0(2131749206, null)));
        a2.setGravity(17);
        a2.setMaxWidth(ei5.a(a2.getText(), a2.getPaint()));
        m.addView(a2, dve.t(-1, -2, 1, 2, 0, 2, 23));
        ncc nccVar = this.Y1;
        if (nccVar != null) {
            nccVar.O(false);
        }
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.n1.setItemAnimator(hd3Var);
        this.n1.setOnItemClickListener(new uh2(this, (byte) 8));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout m2 = ht2.m(activity, 0);
        m2.setPadding(hm.L(14.0f) + this.u0, hm.L(14.0f), hm.L(14.0f) + this.u0, hm.L(14.0f));
        frameLayout3.addView(m2, dve.e(-1, -2, 87));
        c61 c61Var = new c61(this.J0, activity, true);
        this.T1 = c61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new do2(2131232639, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) nd6.M0(2131749203, null));
        c61Var.i(spannableStringBuilder, false, true);
        m2.addView(c61Var, dve.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
        c61Var.setOnClickListener(new View.OnClickListener(this) {
            public final p23 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p23 p23Var = this.b;
                switch (b) {
                    case 0:
                        p23Var.dismiss();
                        return;
                    case 1:
                        p23Var.Z0(false);
                        return;
                    default:
                        p23Var.Z0(true);
                        return;
                }
            }
        });
        c61 c61Var2 = new c61(this.J0, activity, true);
        this.U1 = c61Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new do2(2131232641, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) nd6.M0(2131749204, null));
        c61Var2.i(spannableStringBuilder2, false, true);
        m2.addView(c61Var2, dve.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
        c61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final p23 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p23 p23Var = this.b;
                switch (b) {
                    case 0:
                        p23Var.dismiss();
                        return;
                    case 1:
                        p23Var.Z0(false);
                        return;
                    default:
                        p23Var.Z0(true);
                        return;
                }
            }
        });
        this.b.addView(frameLayout3, dve.e(-1, -2, 87));
        u99 u99Var = this.n1;
        int i3 = this.u0;
        u99Var.setPadding(i3, 0, i3, hm.L(76.0f));
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, true, new q92(this, (byte) 14), this.J0);
        this.Y1 = nccVar;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return nd6.M0(2131749205, null);
    }

    public final void Z0(boolean z) {
        c61 c61Var;
        if (this.X1) {
            return;
        }
        this.X1 = true;
        if (z) {
            c61Var = this.U1;
        } else {
            c61Var = this.T1;
        }
        c61 c61Var2 = c61Var;
        c61Var2.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.W1);
        TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
        createconferencecall.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(createconferencecall, new sj1(this, c61Var2, z, hashSet, (byte) 3));
    }
}
