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
public final class n23 extends zy0 {
    public final FrameLayout O1;
    public final o51 P1;
    public final o51 Q1;
    public final ArrayList R1;
    public final HashSet S1;
    public boolean T1;
    public lec U1;

    public n23(Activity activity, HashSet hashSet) {
        super(activity, null, false, false, new d73());
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.S1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        I(zsb.h5);
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.O1 = frameLayout;
        LinearLayout l = nf4.l(activity, 1);
        frameLayout.addView(l, rxe.e(-1, -1, 119));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131231275);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, rxe.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        c4f.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final n23 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n23 n23Var = this.b;
                switch (b) {
                    case 0:
                        n23Var.dismiss();
                        return;
                    case 1:
                        n23Var.T0(false);
                        return;
                    default:
                        n23Var.T0(true);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = gl.M(80.0f);
        int i = zsb.Fi;
        ShapeDrawable K = zsb.K(M, zsb.v0(i, this.H0));
        ttb M2 = xtb.M(i);
        vsb vsbVar = this.H0;
        frameLayout2.setBackground(K);
        xtb.j(frameLayout2, K, M2, null, vsbVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131231096);
        frameLayout2.addView(imageView2, rxe.e(56, 56, 17));
        l.addView(frameLayout2, rxe.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = zsb.G6;
        t96 a = r5f.a(activity, 20.0f, i2, true, this.H0);
        a.setText(ue6.M0(2131749229, null));
        a.setGravity(17);
        l.addView(a, rxe.t(-1, -2, 1, 2, 0, 2, 4));
        t96 a2 = r5f.a(activity, 14.0f, i2, false, this.H0);
        a2.setText(gl.T2(ue6.M0(2131749230, null)));
        a2.setGravity(17);
        a2.setMaxWidth(kj5.a(a2.getText(), a2.getPaint()));
        l.addView(a2, rxe.t(-1, -2, 1, 2, 0, 2, 23));
        lec lecVar = this.U1;
        if (lecVar != null) {
            lecVar.O(false);
        }
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        this.j1.setOnItemClickListener(new ku2(this, (byte) 6));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout l2 = nf4.l(activity, 0);
        l2.setPadding(gl.M(14.0f) + this.s0, gl.M(14.0f), gl.M(14.0f) + this.s0, gl.M(14.0f));
        frameLayout3.addView(l2, rxe.e(-1, -2, 87));
        o51 o51Var = new o51(this.H0, activity, true);
        this.P1 = o51Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new zn2(2131232641, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ue6.M0(2131749227, null));
        o51Var.i(spannableStringBuilder, false, true);
        l2.addView(o51Var, rxe.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
        o51Var.setOnClickListener(new View.OnClickListener(this) {
            public final n23 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n23 n23Var = this.b;
                switch (b) {
                    case 0:
                        n23Var.dismiss();
                        return;
                    case 1:
                        n23Var.T0(false);
                        return;
                    default:
                        n23Var.T0(true);
                        return;
                }
            }
        });
        o51 o51Var2 = new o51(this.H0, activity, true);
        this.Q1 = o51Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new zn2(2131232643, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) ue6.M0(2131749228, null));
        o51Var2.i(spannableStringBuilder2, false, true);
        l2.addView(o51Var2, rxe.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
        o51Var2.setOnClickListener(new View.OnClickListener(this) {
            public final n23 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n23 n23Var = this.b;
                switch (b) {
                    case 0:
                        n23Var.dismiss();
                        return;
                    case 1:
                        n23Var.T0(false);
                        return;
                    default:
                        n23Var.T0(true);
                        return;
                }
            }
        });
        this.b.addView(frameLayout3, rxe.e(-1, -2, 87));
        qb9 qb9Var = this.j1;
        int i3 = this.s0;
        qb9Var.setPadding(i3, 0, i3, gl.M(76.0f));
    }

    @Override
    public final pb9 B0(qb9 qb9Var) {
        lec lecVar = new lec(qb9Var, getContext(), this.a, 0, true, new o92(this, (byte) 14), this.H0);
        this.U1 = lecVar;
        return lecVar;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131749229, null);
    }

    public final void T0(boolean z) {
        o51 o51Var;
        if (this.T1) {
            return;
        }
        this.T1 = true;
        if (z) {
            o51Var = this.Q1;
        } else {
            o51Var = this.P1;
        }
        o51 o51Var2 = o51Var;
        o51Var2.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.S1);
        TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
        createconferencecall.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(createconferencecall, new gj1(this, o51Var2, z, hashSet, (byte) 3));
    }
}
