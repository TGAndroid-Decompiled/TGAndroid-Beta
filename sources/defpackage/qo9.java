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
public final class qo9 extends d01 {
    public final int R1;
    public final ubf S1;
    public f8f T1;
    public final FrameLayout U1;
    public final FrameLayout V1;
    public final pt9 W1;
    public final FrameLayout X1;
    public final qx3 Y1;
    public final w61 Z1;
    public boolean a2;
    public int b2;
    public qoc c2;

    public qo9(int i, ule uleVar, ubf ubfVar, Context context) {
        super(context, (e) null, true, false, uleVar);
        this.R1 = i;
        this.S1 = ubfVar;
        int i2 = yle.U6;
        q0(i2);
        F(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131754013, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        int i3 = yle.A6;
        ane.X(textView, i3, uleVar);
        textView.setGravity(19);
        frameLayout.addView(textView, euh.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.B1 = nm.M(-8.0f);
        ImageView l = sh4.l(context, 2131231278);
        l.setScaleType(ImageView.ScaleType.CENTER);
        ane.s(l, i3, uleVar, PorterDuff.Mode.SRC_IN);
        u0i.a(l);
        l.setOnClickListener(new View.OnClickListener(this) {
            public final qo9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qo9 qo9Var = this.b;
                switch (b) {
                    case 0:
                        qo9Var.dismiss();
                        return;
                    default:
                        qx3 qx3Var = qo9Var.Y1;
                        if (!qo9Var.a2) {
                            qoc qocVar = qo9Var.c2;
                            if (qocVar != null) {
                                ubf ubfVar2 = qo9Var.S1;
                                if (ubfVar2 != null) {
                                    ubfVar2.a(qocVar);
                                }
                                qo9Var.dismiss();
                                return;
                            }
                            String trim = qx3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                qo9Var.a2 = true;
                                qo9Var.Z1.setLoading(true);
                                ?? tLMethod = new TLMethod();
                                ?? tLObject = new TLObject();
                                tLObject.custom_prompt = trim;
                                tLMethod.tone = tLObject;
                                qo9Var.b2 = ConnectionsManager.getInstance(qo9Var.R1).sendRequest(tLMethod, new yj5(qo9Var, (byte) 24));
                                nm.x1(qx3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(l, euh.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V1 = frameLayout2;
        pt9 pt9Var = new pt9(i, uleVar, context);
        this.W1 = pt9Var;
        pt9Var.setPadding(nm.M(14.0f), nm.M(12.0f), nm.M(14.0f), nm.M(12.0f));
        int M = nm.M(12.0f);
        int i4 = yle.X5;
        ShapeDrawable Z = yle.Z(M, yle.u0(i4, uleVar));
        wme M2 = ane.M(i4);
        pt9Var.setBackground(Z);
        ane.j(pt9Var, Z, M2, null, uleVar);
        frameLayout2.addView(pt9Var, euh.c(-2.0f, -1));
        frameLayout2.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.X1 = frameLayout3;
        qx3 qx3Var = new qx3(context, fj6.M0(2131754011, null), true, false, mk7.w1(i).r4.j0.f(), uleVar);
        this.Y1 = qx3Var;
        px3 px3Var = qx3Var.d;
        px3Var.setImeOptions(6);
        px3Var.setMaxLines(5);
        ShapeDrawable Z2 = yle.Z(nm.M(20.0f), yle.u0(i4, uleVar));
        wme M3 = ane.M(i4);
        qx3Var.setBackground(Z2);
        ane.j(qx3Var, Z2, M3, null, uleVar);
        px3Var.addTextChangedListener(new i25(this, (byte) 16));
        frameLayout3.addView(qx3Var, euh.c(-2.0f, -1));
        frameLayout3.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        w61 h = mob.h(24, uleVar, context, true);
        this.Z1 = h;
        h.i(fj6.M0(2131754012, null), false, true);
        h.setOnClickListener(new View.OnClickListener(this) {
            public final qo9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qo9 qo9Var = this.b;
                switch (b) {
                    case 0:
                        qo9Var.dismiss();
                        return;
                    default:
                        qx3 qx3Var2 = qo9Var.Y1;
                        if (!qo9Var.a2) {
                            qoc qocVar = qo9Var.c2;
                            if (qocVar != null) {
                                ubf ubfVar2 = qo9Var.S1;
                                if (ubfVar2 != null) {
                                    ubfVar2.a(qocVar);
                                }
                                qo9Var.dismiss();
                                return;
                            }
                            String trim = qx3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                qo9Var.a2 = true;
                                qo9Var.Z1.setLoading(true);
                                ?? tLMethod = new TLMethod();
                                ?? tLObject = new TLObject();
                                tLObject.custom_prompt = trim;
                                tLMethod.tone = tLObject;
                                qo9Var.b2 = ConnectionsManager.getInstance(qo9Var.R1).sendRequest(tLMethod, new yj5(qo9Var, (byte) 24));
                                nm.x1(qx3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(h, euh.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) h.getLayoutParams()).leftMargin += this.v0;
        ((ViewGroup.MarginLayoutParams) h.getLayoutParams()).rightMargin += this.v0;
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.m1.setItemAnimator(re3Var);
        ch9 ch9Var = this.m1;
        int i5 = this.v0;
        ch9Var.setPadding(i5, 0, i5, nm.M(72.0f));
        this.m1.setClipToPadding(false);
        this.T1.O(false);
        U0();
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.R1, 0, true, new ps8(this, (byte) 13), this.K0);
        this.T1 = f8fVar;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        return fj6.M0(2131754013, null);
    }

    public final void U0() {
        qoc qocVar = this.c2;
        w61 w61Var = this.Z1;
        if (qocVar != null) {
            w61Var.setEnabled(true);
        } else {
            w61Var.setEnabled(!TextUtils.isEmpty(this.Y1.d.getText().toString().trim()));
        }
    }

    @Override
    public final void dismiss() {
        if (this.b2 != 0) {
            ConnectionsManager.getInstance(this.R1).cancelRequest(this.b2, true);
            this.b2 = 0;
        }
        nm.x1(this.Y1.d);
        super.dismiss();
    }

    @Override
    public final void show() {
        super.show();
        nm.i3(new um9(this, (byte) 2), 200L);
    }
}
