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
import org.telegram.tlgen.TLMethod_phone_createConferenceCall;
import org.telegram.ui.ActionBar.e;
public final class h63 extends j11 {
    public final FrameLayout R1;
    public final d81 S1;
    public final d81 T1;
    public final ArrayList U1;
    public final HashSet V1;
    public boolean W1;
    public jtc X1;

    public h63(Activity activity, HashSet hashSet) {
        super((Context) activity, (e) null, false, false, (z6c) new ab3());
        ArrayList arrayList = new ArrayList();
        this.U1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.V1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        H(d7c.b5);
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.R1 = frameLayout;
        LinearLayout m = pl4.m(activity, 1);
        frameLayout.addView(m, eff.e(-1, -1, 119));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131231278);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, eff.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        slf.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final h63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h63 h63Var = this.b;
                switch (b) {
                    case 0:
                        h63Var.dismiss();
                        return;
                    case 1:
                        h63Var.U0(false);
                        return;
                    default:
                        h63Var.U0(true);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = cn.M(80.0f);
        int i = d7c.xi;
        ShapeDrawable I = d7c.I(M, d7c.u0(i, this.K0));
        b8c M2 = f8c.M(i);
        z6c z6cVar = this.K0;
        frameLayout2.setBackground(I);
        f8c.j(frameLayout2, I, M2, null, z6cVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131231097);
        frameLayout2.addView(imageView2, eff.e(56, 56, 17));
        m.addView(frameLayout2, eff.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = d7c.A6;
        tj6 a = eof.a(activity, 20.0f, i2, true, this.K0);
        a.setText(uo6.M0(2131749125, null));
        a.setGravity(17);
        m.addView(a, eff.t(-1, -2, 1, 2, 0, 2, 4));
        tj6 a2 = eof.a(activity, 14.0f, i2, false, this.K0);
        a2.setText(cn.W2(uo6.M0(2131749126, null)));
        a2.setGravity(17);
        a2.setMaxWidth(ss5.a(a2.getText(), a2.getPaint()));
        m.addView(a2, eff.t(-1, -2, 1, 2, 0, 2, 23));
        jtc jtcVar = this.X1;
        if (jtcVar != null) {
            jtcVar.O(false);
        }
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93.h);
        rh3Var.n(350L);
        this.m1.setItemAnimator(rh3Var);
        this.m1.setOnItemClickListener(new uq2(this, (byte) 7));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout m2 = pl4.m(activity, 0);
        m2.setPadding(cn.M(14.0f) + this.v0, cn.M(14.0f), cn.M(14.0f) + this.v0, cn.M(14.0f));
        frameLayout3.addView(m2, eff.e(-1, -2, 87));
        d81 d81Var = new d81(this.K0, activity, true);
        this.S1 = d81Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new nr2(2131232653, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) uo6.M0(2131749123, null));
        d81Var.i(spannableStringBuilder, false, true);
        m2.addView(d81Var, eff.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
        d81Var.setOnClickListener(new View.OnClickListener(this) {
            public final h63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h63 h63Var = this.b;
                switch (b) {
                    case 0:
                        h63Var.dismiss();
                        return;
                    case 1:
                        h63Var.U0(false);
                        return;
                    default:
                        h63Var.U0(true);
                        return;
                }
            }
        });
        d81 d81Var2 = new d81(this.K0, activity, true);
        this.T1 = d81Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new nr2(2131232655, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) uo6.M0(2131749124, null));
        d81Var2.i(spannableStringBuilder2, false, true);
        m2.addView(d81Var2, eff.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
        d81Var2.setOnClickListener(new View.OnClickListener(this) {
            public final h63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h63 h63Var = this.b;
                switch (b) {
                    case 0:
                        h63Var.dismiss();
                        return;
                    case 1:
                        h63Var.U0(false);
                        return;
                    default:
                        h63Var.U0(true);
                        return;
                }
            }
        });
        this.b.addView(frameLayout3, eff.e(-1, -2, 87));
        un9 un9Var = this.m1;
        int i3 = this.v0;
        un9Var.setPadding(i3, 0, i3, cn.M(76.0f));
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, true, new nc2(this, (byte) 14), this.K0);
        this.X1 = jtcVar;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131749125, null);
    }

    public final void U0(boolean z) {
        d81 d81Var;
        if (this.W1) {
            return;
        }
        this.W1 = true;
        if (z) {
            d81Var = this.T1;
        } else {
            d81Var = this.S1;
        }
        d81 d81Var2 = d81Var;
        d81Var2.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.V1);
        TLMethod_phone_createConferenceCall tLMethod_phone_createConferenceCall = new TLMethod_phone_createConferenceCall();
        tLMethod_phone_createConferenceCall.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_phone_createConferenceCall, new xl1(this, d81Var2, z, hashSet, (byte) 3));
    }
}
