package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class daa extends d01 {
    public tub R1;
    public final qzc S1;
    public final xe T1;
    public TLObject U1;
    public final FrameLayout V1;
    public final wc W1;
    public final am8 X1;
    public final caa Y1;
    public final caa Z1;
    public final caa a2;
    public final v61 b2;
    public o4f c2;
    public Context d2;

    public daa(Activity activity, tub tubVar, qzc qzcVar, xe xeVar, wie wieVar) {
        super(2, wieVar, (Context) activity, true);
        this.D1 = nm.M(12.0f);
        this.R0 = true;
        this.R1 = tubVar;
        this.S1 = qzcVar;
        this.U1 = qzcVar;
        this.T1 = xeVar;
        b6f.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = nm.M(20.0f);
        int i = aje.I5;
        ShapeDrawable Z = aje.Z(M, aje.u0(i, this.K0));
        yje M2 = cke.M(i);
        frameLayout2.setBackground(Z);
        cke.j(frameLayout2, Z, M2, null, wieVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232769);
        int i2 = aje.J5;
        cke.s(imageView, i2, wieVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, nqh.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        wc wcVar = new wc(activity, (byte) 7);
        this.W1 = wcVar;
        cke.X(wcVar, aje.L5, wieVar);
        cke.D(wcVar, i2, wieVar);
        wcVar.setTextSize(1, 15.0f);
        wcVar.setSingleLine(true);
        wcVar.setBackground(null);
        wcVar.setCursorWidth(1.5f);
        wcVar.setGravity(112);
        wcVar.setClipToPadding(true);
        wcVar.setPadding(nm.M(46.0f), 0, nm.M(16.0f), 0);
        wcVar.setTranslationY(-nm.M(0.66f));
        wcVar.setInputType(wcVar.getInputType() | 524288);
        wcVar.setImeOptions(33554435);
        wcVar.setTextIsSelectable(false);
        wcVar.setOnEditorActionListener(new s6(this, (byte) 25));
        wcVar.addTextChangedListener(new q00(this));
        wcVar.setHint(ki6.M0(2131745319, null));
        frameLayout2.addView(wcVar, nqh.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, nqh.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.n1));
        float f = this.v0 / nm.p;
        viewGroup.addView(frameLayout, max, nqh.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        am8 am8Var = new am8(activity, (byte) 11);
        this.X1 = am8Var;
        cg0 cg0Var = new cg0(activity);
        cg0Var.setImageDrawable(new pa9(2131624332, nm.M(130.0f), nm.M(130.0f)));
        am8Var.addView(cg0Var, nqh.e(130, 130, 17));
        caa caaVar = new caa(this.a, tubVar.id, new oub((byte) 0));
        caaVar.e.add(new i7a(this, (byte) 2));
        this.Y1 = caaVar;
        caa caaVar2 = new caa(this.a, tubVar.id, new oub((byte) 3));
        caaVar2.e.add(new i7a(this, (byte) 2));
        this.Z1 = caaVar2;
        caa caaVar3 = new caa(this.a, tubVar.id, new TLObject());
        caaVar3.e.add(new i7a(this, (byte) 2));
        this.a2 = caaVar3;
        kf9 kf9Var = this.m1;
        int i3 = this.v0;
        kf9Var.setPadding(i3, 0, i3, nm.M(68.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new i79(this, (byte) 6));
        baa baaVar = new baa(this);
        baaVar.m = false;
        baaVar.C = false;
        baaVar.o(h63.h);
        baaVar.n(350L);
        this.m1.setItemAnimator(baaVar);
        this.m1.addOnLayoutChangeListener(new zx0(this, (byte) 3));
        this.m1.l(new rc7(this, (byte) 22));
        this.b.addView(new z97(this, getContext()), nqh.e(-1, 68, 87));
        v61 v61Var = new v61(wieVar, getContext(), true);
        v61Var.setRoundRadius(24);
        this.b2 = v61Var;
        v61Var.setColor(aje.u0(aje.l7, this.K0));
        V0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.v0 / nm.p) + 10.0f;
        viewGroup2.addView(v61Var, nqh.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        v61Var.setOnClickListener(new fr8(this, (byte) 27));
        o4f o4fVar = this.c2;
        if (o4fVar != null) {
            o4fVar.O(false);
        }
        caaVar.b();
        caaVar2.b();
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, false, new xq8(this, (byte) 18), this.K0);
        this.c2 = o4fVar;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131754163, null);
    }

    public final void U0(qzc qzcVar, y2c y2cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        y2c y2cVar2;
        if (getContext() != null) {
            this.d2 = getContext();
        }
        if (this.d2 != null) {
            if (y2cVar != null && !pe2.T(this.R1)) {
                e T = LaunchActivity.T();
                if (T == null) {
                    return;
                }
                gj7.w1(this.a).R(this.d2, this.R1.id, T, new yu(this, qzcVar, y2cVar, twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            ?? tLMethod = new TLMethod();
            if (pe2.T(this.R1)) {
                ?? tLObject = new TLObject();
                tLMethod.channel = tLObject;
                tub tubVar = this.R1;
                tLObject.channel_id = tubVar.id;
                tLObject.access_hash = tubVar.access_hash;
            } else {
                tLMethod.channel = new TLObject();
            }
            if (y2cVar != null) {
                y2cVar2 = y2cVar;
            } else {
                y2cVar2 = new TLObject();
            }
            tLMethod.password = y2cVar2;
            tLMethod.user_id = gj7.w1(this.a).u1(qzcVar);
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new hp0(this, y2cVar, qzcVar, twoStepVerificationActivity, (Object) tLMethod, (byte) 15));
        }
    }

    public final void V0(boolean z) {
        int i;
        int M;
        String str;
        if (pe2.V(this.R1)) {
            i = 2131748642;
        } else {
            i = 2131748633;
        }
        float M2 = nm.M(32.0f);
        v61 v61Var = this.b2;
        if (v61Var.getWidth() > 0) {
            M = v61Var.getWidth();
        } else {
            M = nm.q.x - nm.M(20.0f);
        }
        float max = Math.max(M2, (M - nm.M(16.0f)) - v61Var.getTextPaint().measureText(ki6.M0(i, null)));
        TLObject tLObject = this.U1;
        if (tLObject instanceof qzc) {
            str = n6f.l((qzc) tLObject);
        } else if (tLObject instanceof tub) {
            str = ((tub) tLObject).title;
        } else {
            str = "";
        }
        v61Var.i(ki6.a0(null, null, i, TextUtils.ellipsize(str, v61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void W0() {
        float f = -nm.M(64.0f);
        int i = 0;
        while (true) {
            kf9 kf9Var = this.m1;
            if (i >= kf9Var.getChildCount()) {
                break;
            }
            View childAt = kf9Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.V1.setTranslationY(f);
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.Y1.a();
        this.Z1.a();
        this.a2.a();
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            v61 v61Var = this.b2;
            if (v61Var != null) {
                v61Var.setColor(aje.u0(aje.l7, this.K0));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
