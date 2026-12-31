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
public final class r13 extends sz0 {
    public final FrameLayout R1;
    public final k61 S1;
    public final k61 T1;
    public final ArrayList U1;
    public final HashSet V1;
    public boolean W1;
    public kgf X1;

    public r13(Activity activity, HashSet hashSet) {
        super((Context) activity, (e) null, false, false, (wue) new j63());
        ArrayList arrayList = new ArrayList();
        this.U1 = arrayList;
        HashSet hashSet2 = new HashSet();
        this.V1 = hashSet2;
        arrayList.addAll(hashSet);
        hashSet2.addAll(hashSet);
        F(ave.b5);
        this.r = false;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.R1 = frameLayout;
        LinearLayout n = of4.n(activity, 1);
        frameLayout.addView(n, g2i.e(-1, -1, 119));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131231278);
        imageView.setColorFilter(new PorterDuffColorFilter(-8090220, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, g2i.d(24, 24.0f, 53, 0.0f, 14.0f, 14.0f, 0.0f));
        u8i.a(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r13 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r13 r13Var = this.b;
                switch (b) {
                    case 0:
                        r13Var.dismiss();
                        return;
                    case 1:
                        r13Var.U0(false);
                        return;
                    default:
                        r13Var.U0(true);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = pm.M(80.0f);
        int i = ave.xi;
        ShapeDrawable I = ave.I(M, ave.u0(i, this.K0));
        xve M2 = bwe.M(i);
        wue wueVar = this.K0;
        frameLayout2.setBackground(I);
        bwe.j(frameLayout2, I, M2, null, wueVar);
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131231097);
        frameLayout2.addView(imageView2, g2i.e(56, 56, 17));
        n.addView(frameLayout2, g2i.t(80, 80, 1, 2, 21, 2, 13));
        int i2 = ave.A6;
        aa6 a = nci.a(activity, 20.0f, i2, true, this.K0);
        a.setText(rf6.M0(2131749125, null));
        a.setGravity(17);
        n.addView(a, g2i.t(-1, -2, 1, 2, 0, 2, 4));
        aa6 a2 = nci.a(activity, 14.0f, i2, false, this.K0);
        a2.setText(pm.X2(rf6.M0(2131749126, null)));
        a2.setGravity(17);
        a2.setMaxWidth(wj5.a(a2.getText(), a2.getPaint()));
        n.addView(a2, g2i.t(-1, -2, 1, 2, 0, 2, 23));
        kgf kgfVar = this.X1;
        if (kgfVar != null) {
            kgfVar.O(false);
        }
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        this.m1.setOnItemClickListener(new mm2(this, (byte) 7));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        LinearLayout n2 = of4.n(activity, 0);
        n2.setPadding(pm.M(14.0f) + this.v0, pm.M(14.0f), pm.M(14.0f) + this.v0, pm.M(14.0f));
        frameLayout3.addView(n2, g2i.e(-1, -2, 87));
        k61 k61Var = new k61(this.K0, activity, true);
        this.S1 = k61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "x  ");
        spannableStringBuilder.setSpan(new fn2(2131232653, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) rf6.M0(2131749123, null));
        k61Var.i(spannableStringBuilder, false, true);
        n2.addView(k61Var, g2i.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
        k61Var.setOnClickListener(new View.OnClickListener(this) {
            public final r13 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r13 r13Var = this.b;
                switch (b) {
                    case 0:
                        r13Var.dismiss();
                        return;
                    case 1:
                        r13Var.U0(false);
                        return;
                    default:
                        r13Var.U0(true);
                        return;
                }
            }
        });
        k61 k61Var2 = new k61(this.K0, activity, true);
        this.T1 = k61Var2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "x  ");
        spannableStringBuilder2.setSpan(new fn2(2131232655, 0), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) rf6.M0(2131749124, null));
        k61Var2.i(spannableStringBuilder2, false, true);
        n2.addView(k61Var2, g2i.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
        k61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final r13 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r13 r13Var = this.b;
                switch (b) {
                    case 0:
                        r13Var.dismiss();
                        return;
                    case 1:
                        r13Var.U0(false);
                        return;
                    default:
                        r13Var.U0(true);
                        return;
                }
            }
        });
        this.b.addView(frameLayout3, g2i.e(-1, -2, 87));
        rb9 rb9Var = this.m1;
        int i3 = this.v0;
        rb9Var.setPadding(i3, 0, i3, pm.M(76.0f));
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, true, new z82(this, (byte) 14), this.K0);
        this.X1 = kgfVar;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131749125, null);
    }

    public final void U0(boolean z) {
        k61 k61Var;
        if (this.W1) {
            return;
        }
        this.W1 = true;
        if (z) {
            k61Var = this.T1;
        } else {
            k61Var = this.S1;
        }
        k61 k61Var2 = k61Var;
        k61Var2.setLoading(true);
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.V1);
        ?? tLMethod = new TLMethod();
        tLMethod.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new tj1(this, k61Var2, z, hashSet, (byte) 3));
    }
}
