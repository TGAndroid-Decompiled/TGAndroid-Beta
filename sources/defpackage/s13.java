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
public final class s13 extends oy0 {
    public final FrameLayout S1;
    public final d51 T1;
    public final d51 U1;
    public final ArrayList V1;
    public final HashSet W1;
    public boolean X1;
    public ccc Y1;

    public s13(Activity activity, HashSet hashSet) {
        super(activity, null, false, false, new g63());
        ArrayList arrayList = new ArrayList();
        this.V1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.W1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        L(pqb.h5);
        this.s = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        LinearLayout m = ks2.m(activity, 1);
        frameLayout.addView(m, que.e(-1, -1, 119));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131231275);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, que.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        g1f.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final s13 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                s13 s13Var = this.b;
                switch (b) {
                    case 0:
                        s13Var.dismiss();
                        return;
                    case 1:
                        s13Var.Z0(false);
                        return;
                    default:
                        s13Var.Z0(true);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = gl.M(80.0f);
        int i = pqb.Fi;
        ShapeDrawable K = pqb.K(M, pqb.v0(i, this.J0));
        jrb M2 = nrb.M(i);
        kqb kqbVar = this.J0;
        frameLayout2.setBackground(K);
        nrb.j(frameLayout2, K, M2, null, kqbVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131231096);
        frameLayout2.addView(imageView2, que.e(56, 56, 17));
        m.addView(frameLayout2, que.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = pqb.G6;
        s76 a = y2f.a(activity, 20.0f, i2, true, this.J0);
        a.setText(sc6.M0(2131749229, null));
        a.setGravity(17);
        m.addView(a, que.t(-1, -2, 1, 2, 0, 2, 4));
        s76 a2 = y2f.a(activity, 14.0f, i2, false, this.J0);
        a2.setText(gl.T2(sc6.M0(2131749230, null)));
        a2.setGravity(17);
        a2.setMaxWidth(jh5.a(a2.getText(), a2.getPaint()));
        m.addView(a2, que.t(-1, -2, 1, 2, 0, 2, 23));
        ccc cccVar = this.Y1;
        if (cccVar != null) {
            cccVar.O(false);
        }
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.n1.setItemAnimator(ic3Var);
        this.n1.setOnItemClickListener(new qt2(this, (byte) 6));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout m2 = ks2.m(activity, 0);
        m2.setPadding(gl.M(14.0f) + this.u0, gl.M(14.0f), gl.M(14.0f) + this.u0, gl.M(14.0f));
        frameLayout3.addView(m2, que.e(-1, -2, 87));
        d51 d51Var = new d51(this.J0, activity, true);
        this.T1 = d51Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new fn2(2131232641, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) sc6.M0(2131749227, null));
        d51Var.i(spannableStringBuilder, false, true);
        m2.addView(d51Var, que.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
        d51Var.setOnClickListener(new View.OnClickListener(this) {
            public final s13 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                s13 s13Var = this.b;
                switch (b) {
                    case 0:
                        s13Var.dismiss();
                        return;
                    case 1:
                        s13Var.Z0(false);
                        return;
                    default:
                        s13Var.Z0(true);
                        return;
                }
            }
        });
        d51 d51Var2 = new d51(this.J0, activity, true);
        this.U1 = d51Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new fn2(2131232643, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) sc6.M0(2131749228, null));
        d51Var2.i(spannableStringBuilder2, false, true);
        m2.addView(d51Var2, que.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
        d51Var2.setOnClickListener(new View.OnClickListener(this) {
            public final s13 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                s13 s13Var = this.b;
                switch (b) {
                    case 0:
                        s13Var.dismiss();
                        return;
                    case 1:
                        s13Var.Z0(false);
                        return;
                    default:
                        s13Var.Z0(true);
                        return;
                }
            }
        });
        this.b.addView(frameLayout3, que.e(-1, -2, 87));
        l99 l99Var = this.n1;
        int i3 = this.u0;
        l99Var.setPadding(i3, 0, i3, gl.M(76.0f));
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, true, new t82(this, (byte) 14), this.J0);
        this.Y1 = cccVar;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        return sc6.M0(2131749229, null);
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
