package defpackage;

import android.app.Activity;
import android.content.Context;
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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class e33 extends d01 {
    public final FrameLayout R1;
    public final v61 S1;
    public final v61 T1;
    public final ArrayList U1;
    public final HashSet V1;
    public boolean W1;
    public o4f X1;

    public e33(Activity activity, HashSet hashSet) {
        super((Context) activity, (e) null, false, false, (wie) new x73());
        ArrayList arrayList = new ArrayList();
        this.U1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.V1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        F(aje.b5);
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.R1 = frameLayout;
        LinearLayout m = rh4.m(activity, 1);
        frameLayout.addView(m, nqh.e(-1, -1, 119));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131231278);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, nqh.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        cxh.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final e33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e33 e33Var = this.b;
                switch (b) {
                    case 0:
                        e33Var.dismiss();
                        return;
                    case 1:
                        e33Var.U0(false);
                        return;
                    default:
                        e33Var.U0(true);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = nm.M(80.0f);
        int i = aje.xi;
        ShapeDrawable I = aje.I(M, aje.u0(i, this.K0));
        yje M2 = cke.M(i);
        wie wieVar = this.K0;
        frameLayout2.setBackground(I);
        cke.j(frameLayout2, I, M2, null, wieVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131231097);
        frameLayout2.addView(imageView2, nqh.e(56, 56, 17));
        m.addView(frameLayout2, nqh.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = aje.A6;
        kd6 a = c0i.a(activity, 20.0f, i2, true, this.K0);
        a.setText(ki6.M0(2131749125, null));
        a.setGravity(17);
        m.addView(a, nqh.t(-1, -2, 1, 2, 0, 2, 4));
        kd6 a2 = c0i.a(activity, 14.0f, i2, false, this.K0);
        a2.setText(nm.X2(ki6.M0(2131749126, null)));
        a2.setGravity(17);
        a2.setMaxWidth(ym5.a(a2.getText(), a2.getPaint()));
        m.addView(a2, nqh.t(-1, -2, 1, 2, 0, 2, 23));
        o4f o4fVar = this.X1;
        if (o4fVar != null) {
            o4fVar.O(false);
        }
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.m1.setItemAnimator(qe3Var);
        this.m1.setOnItemClickListener(new zn2(this, (byte) 7));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout m2 = rh4.m(activity, 0);
        m2.setPadding(nm.M(14.0f) + this.v0, nm.M(14.0f), nm.M(14.0f) + this.v0, nm.M(14.0f));
        frameLayout3.addView(m2, nqh.e(-1, -2, 87));
        v61 v61Var = new v61(this.K0, activity, true);
        this.S1 = v61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new so2(2131232653, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ki6.M0(2131749123, null));
        v61Var.i(spannableStringBuilder, false, true);
        m2.addView(v61Var, nqh.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
        v61Var.setOnClickListener(new View.OnClickListener(this) {
            public final e33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e33 e33Var = this.b;
                switch (b) {
                    case 0:
                        e33Var.dismiss();
                        return;
                    case 1:
                        e33Var.U0(false);
                        return;
                    default:
                        e33Var.U0(true);
                        return;
                }
            }
        });
        v61 v61Var2 = new v61(this.K0, activity, true);
        this.T1 = v61Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new so2(2131232655, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) ki6.M0(2131749124, null));
        v61Var2.i(spannableStringBuilder2, false, true);
        m2.addView(v61Var2, nqh.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
        v61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final e33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e33 e33Var = this.b;
                switch (b) {
                    case 0:
                        e33Var.dismiss();
                        return;
                    case 1:
                        e33Var.U0(false);
                        return;
                    default:
                        e33Var.U0(true);
                        return;
                }
            }
        });
        this.b.addView(frameLayout3, nqh.e(-1, -2, 87));
        kf9 kf9Var = this.m1;
        int i3 = this.v0;
        kf9Var.setPadding(i3, 0, i3, nm.M(76.0f));
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, true, new fa2(this, (byte) 14), this.K0);
        this.X1 = o4fVar;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131749125, null);
    }

    public final void U0(boolean z) {
        v61 v61Var;
        if (this.W1) {
            return;
        }
        this.W1 = true;
        if (z) {
            v61Var = this.T1;
        } else {
            v61Var = this.S1;
        }
        v61 v61Var2 = v61Var;
        v61Var2.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.V1);
        ?? tLMethod = new TLMethod();
        tLMethod.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ik1(this, v61Var2, z, hashSet, (byte) 3));
    }
}
