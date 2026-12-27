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
public final class b63 extends e11 {
    public final FrameLayout R1;
    public final z71 S1;
    public final z71 T1;
    public final ArrayList U1;
    public final HashSet V1;
    public boolean W1;
    public wde X1;

    public b63(Activity activity, HashSet hashSet) {
        super((Context) activity, (e) null, false, false, (krd) new ua3());
        ArrayList arrayList = new ArrayList();
        this.U1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.V1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        G(ord.b5);
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.R1 = frameLayout;
        LinearLayout m = kl4.m(activity, 1);
        frameLayout.addView(m, tzg.e(-1, -1, 119));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131231278);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, tzg.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        m6h.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final b63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b63 b63Var = this.b;
                switch (b) {
                    case 0:
                        b63Var.dismiss();
                        return;
                    case 1:
                        b63Var.U0(false);
                        return;
                    default:
                        b63Var.U0(true);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = an.M(80.0f);
        int i = ord.xi;
        ShapeDrawable I = ord.I(M, ord.u0(i, this.K0));
        msd M2 = qsd.M(i);
        krd krdVar = this.K0;
        frameLayout2.setBackground(I);
        qsd.j(frameLayout2, I, M2, null, krdVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131231097);
        frameLayout2.addView(imageView2, tzg.e(56, 56, 17));
        m.addView(frameLayout2, tzg.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = ord.A6;
        pj6 a = c9h.a(activity, 20.0f, i2, true, this.K0);
        a.setText(qo6.M0(2131749125, null));
        a.setGravity(17);
        m.addView(a, tzg.t(-1, -2, 1, 2, 0, 2, 4));
        pj6 a2 = c9h.a(activity, 14.0f, i2, false, this.K0);
        a2.setText(an.X2(qo6.M0(2131749126, null)));
        a2.setGravity(17);
        a2.setMaxWidth(ns5.a(a2.getText(), a2.getPaint()));
        m.addView(a2, tzg.t(-1, -2, 1, 2, 0, 2, 23));
        wde wdeVar = this.X1;
        if (wdeVar != null) {
            wdeVar.O(false);
        }
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.m1.setItemAnimator(lh3Var);
        this.m1.setOnItemClickListener(new oq2(this, (byte) 7));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout m2 = kl4.m(activity, 0);
        m2.setPadding(an.M(14.0f) + this.v0, an.M(14.0f), an.M(14.0f) + this.v0, an.M(14.0f));
        frameLayout3.addView(m2, tzg.e(-1, -2, 87));
        z71 z71Var = new z71(this.K0, activity, true);
        this.S1 = z71Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new hr2(2131232653, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) qo6.M0(2131749123, null));
        z71Var.i(spannableStringBuilder, false, true);
        m2.addView(z71Var, tzg.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
        z71Var.setOnClickListener(new View.OnClickListener(this) {
            public final b63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b63 b63Var = this.b;
                switch (b) {
                    case 0:
                        b63Var.dismiss();
                        return;
                    case 1:
                        b63Var.U0(false);
                        return;
                    default:
                        b63Var.U0(true);
                        return;
                }
            }
        });
        z71 z71Var2 = new z71(this.K0, activity, true);
        this.T1 = z71Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new hr2(2131232655, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) qo6.M0(2131749124, null));
        z71Var2.i(spannableStringBuilder2, false, true);
        m2.addView(z71Var2, tzg.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
        z71Var2.setOnClickListener(new View.OnClickListener(this) {
            public final b63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b63 b63Var = this.b;
                switch (b) {
                    case 0:
                        b63Var.dismiss();
                        return;
                    case 1:
                        b63Var.U0(false);
                        return;
                    default:
                        b63Var.U0(true);
                        return;
                }
            }
        });
        this.b.addView(frameLayout3, tzg.e(-1, -2, 87));
        oo9 oo9Var = this.m1;
        int i3 = this.v0;
        oo9Var.setPadding(i3, 0, i3, an.M(76.0f));
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, true, new hc2(this, (byte) 14), this.K0);
        this.X1 = wdeVar;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        return qo6.M0(2131749125, null);
    }

    public final void U0(boolean z) {
        z71 z71Var;
        if (this.W1) {
            return;
        }
        this.W1 = true;
        if (z) {
            z71Var = this.T1;
        } else {
            z71Var = this.S1;
        }
        z71 z71Var2 = z71Var;
        z71Var2.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.V1);
        ?? tLMethod = new TLMethod();
        tLMethod.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new tl1(this, z71Var2, z, hashSet, (byte) 3));
    }
}
