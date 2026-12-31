package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class dj9 extends sz0 {
    public final int R1;
    public final yjf S1;
    public kgf T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final xn9 W1;
    public final FrameLayout X1;
    public final zv3 Y1;
    public final k61 Z1;
    public boolean a2;
    public int b2;
    public trc c2;

    public dj9(int i, wue wueVar, yjf yjfVar, Context context) {
        super(context, (e) null, true, false, wueVar);
        this.R1 = i;
        this.S1 = yjfVar;
        int i2 = ave.U6;
        p0(i2);
        F(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131754013, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        int i3 = ave.A6;
        bwe.X(textView, i3, wueVar);
        textView.setGravity(19);
        frameLayout.addView(textView, g2i.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.B1 = pm.M(-8.0f);
        ImageView m = of4.m(context, 2131231278);
        m.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(m, i3, wueVar, PorterDuff.Mode.SRC_IN);
        u8i.a(m);
        m.setOnClickListener(new View.OnClickListener(this) {
            public final dj9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dj9 dj9Var = this.b;
                switch (b) {
                    case 0:
                        dj9Var.dismiss();
                        return;
                    default:
                        zv3 zv3Var = dj9Var.Y1;
                        if (!dj9Var.a2) {
                            trc trcVar = dj9Var.c2;
                            if (trcVar != null) {
                                yjf yjfVar2 = dj9Var.S1;
                                if (yjfVar2 != null) {
                                    yjfVar2.a(trcVar);
                                }
                                dj9Var.dismiss();
                                return;
                            }
                            String trim = zv3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                dj9Var.a2 = true;
                                dj9Var.Z1.setLoading(true);
                                ?? tLMethod = new TLMethod();
                                ?? tLObject = new TLObject();
                                tLObject.custom_prompt = trim;
                                tLMethod.tone = tLObject;
                                dj9Var.b2 = ConnectionsManager.getInstance(dj9Var.R1).sendRequest(tLMethod, new zg5(dj9Var, (byte) 24));
                                pm.x1(zv3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(m, g2i.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V1 = frameLayout2;
        xn9 xn9Var = new xn9(i, wueVar, context);
        this.W1 = xn9Var;
        xn9Var.setPadding(pm.M(14.0f), pm.M(12.0f), pm.M(14.0f), pm.M(12.0f));
        int M = pm.M(12.0f);
        int i4 = ave.X5;
        ShapeDrawable Z = ave.Z(M, ave.u0(i4, wueVar));
        xve M2 = bwe.M(i4);
        xn9Var.setBackground(Z);
        bwe.j(xn9Var, Z, M2, null, wueVar);
        frameLayout2.addView(xn9Var, g2i.c(-2.0f, -1));
        frameLayout2.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        zv3 zv3Var = new zv3(context, rf6.M0(2131754011, null), true, false, gg7.w1(i).r4.j0.f(), wueVar);
        this.Y1 = zv3Var;
        yv3 yv3Var = zv3Var.d;
        yv3Var.setImeOptions(6);
        yv3Var.setMaxLines(5);
        ShapeDrawable Z2 = ave.Z(pm.M(20.0f), ave.u0(i4, wueVar));
        xve M3 = bwe.M(i4);
        zv3Var.setBackground(Z2);
        bwe.j(zv3Var, Z2, M3, null, wueVar);
        yv3Var.addTextChangedListener(new ez4(this, (byte) 20));
        frameLayout3.addView(zv3Var, g2i.c(-2.0f, -1));
        frameLayout3.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        k61 i5 = loa.i(24, wueVar, context, true);
        this.Z1 = i5;
        i5.i(rf6.M0(2131754012, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final dj9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dj9 dj9Var = this.b;
                switch (b) {
                    case 0:
                        dj9Var.dismiss();
                        return;
                    default:
                        zv3 zv3Var2 = dj9Var.Y1;
                        if (!dj9Var.a2) {
                            trc trcVar = dj9Var.c2;
                            if (trcVar != null) {
                                yjf yjfVar2 = dj9Var.S1;
                                if (yjfVar2 != null) {
                                    yjfVar2.a(trcVar);
                                }
                                dj9Var.dismiss();
                                return;
                            }
                            String trim = zv3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                dj9Var.a2 = true;
                                dj9Var.Z1.setLoading(true);
                                ?? tLMethod = new TLMethod();
                                ?? tLObject = new TLObject();
                                tLObject.custom_prompt = trim;
                                tLMethod.tone = tLObject;
                                dj9Var.b2 = ConnectionsManager.getInstance(dj9Var.R1).sendRequest(tLMethod, new zg5(dj9Var, (byte) 24));
                                pm.x1(zv3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(i5, g2i.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).leftMargin += this.v0;
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).rightMargin += this.v0;
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        rb9 rb9Var = this.m1;
        int i6 = this.v0;
        rb9Var.setPadding(i6, 0, i6, pm.M(72.0f));
        this.m1.setClipToPadding(false);
        this.T1.O(false);
        U0();
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.R1, 0, true, new un8(this, (byte) 13), this.K0);
        this.T1 = kgfVar;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131754013, null);
    }

    public final void U0() {
        trc trcVar = this.c2;
        k61 k61Var = this.Z1;
        if (trcVar != null) {
            k61Var.setEnabled(true);
        } else {
            k61Var.setEnabled(!TextUtils.isEmpty(this.Y1.d.getText().toString().trim()));
        }
    }

    @Override
    public final void dismiss() {
        if (this.b2 != 0) {
            ConnectionsManager.getInstance(this.R1).cancelRequest(this.b2, true);
            this.b2 = 0;
        }
        pm.x1(this.Y1.d);
        super.dismiss();
    }

    @Override
    public final void show() {
        super.show();
        pm.i3(new nv8(this, (byte) 29), 200L);
    }
}
