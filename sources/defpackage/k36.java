package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class k36 extends LinearLayout {
    public final zl5 a;
    public final xfe b;
    public final xfe c;
    public final jge d;
    public final jge e;
    public boolean f;
    public boolean h;
    public tub n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public k36(Context context, tub tubVar) {
        super(context);
        boolean z;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = tubVar;
        this.f = tubVar.join_to_send;
        this.h = tubVar.join_request;
        setOrientation(1);
        zl5 zl5Var = new zl5(context, 20);
        this.a = zl5Var;
        zl5Var.setText(ki6.M0(2131752225, null));
        cke.h(aje.X5, null, zl5Var);
        addView(zl5Var);
        xfe xfeVar = new xfe(context, 20);
        this.b = xfeVar;
        String M0 = ki6.M0(2131752224, null);
        boolean z3 = this.f;
        xfeVar.f(M0, z3, z3);
        if (!tubVar.creator && ((tL_chatAdminRights2 = tubVar.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        xfeVar.setEnabled(z);
        xfeVar.setOnClickListener(new View.OnClickListener(this) {
            public final k36 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k36 k36Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = k36Var.f;
                        boolean z5 = !z4;
                        if (k36Var.b(z5, new j36(k36Var, k36Var.h, z4, (byte) 0))) {
                            k36Var.setJoinRequest(false);
                            k36Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = k36Var.h;
                        boolean z7 = !z6;
                        if (k36Var.a(z7, new i36(k36Var, z6, (byte) 0))) {
                            k36Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(xfeVar);
        xfe xfeVar2 = new xfe(context, 20);
        this.c = xfeVar2;
        xfeVar2.f(ki6.M0(2131752229, null), this.h, false);
        xfeVar2.setPivotY(0.0f);
        if (!tubVar.creator && ((tL_chatAdminRights = tubVar.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        xfeVar2.setEnabled(z2);
        xfeVar2.setOnClickListener(new View.OnClickListener(this) {
            public final k36 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k36 k36Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = k36Var.f;
                        boolean z5 = !z4;
                        if (k36Var.b(z5, new j36(k36Var, k36Var.h, z4, (byte) 0))) {
                            k36Var.setJoinRequest(false);
                            k36Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = k36Var.h;
                        boolean z7 = !z6;
                        if (k36Var.a(z7, new i36(k36Var, z6, (byte) 0))) {
                            k36Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(xfeVar2);
        jge jgeVar = new jge(12, null, context);
        this.d = jgeVar;
        jgeVar.setText(ki6.M0(2131752223, null));
        addView(jgeVar);
        jge jgeVar2 = new jge(12, null, context);
        this.e = jgeVar2;
        jgeVar2.setText(ki6.M0(2131752228, null));
        addView(jgeVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        xfeVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, i36 i36Var);

    public boolean b(boolean z, j36 j36Var) {
        return true;
    }

    public final void c(boolean z) {
        int i;
        int i2 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.a.setVisibility(i);
        if (z) {
            i2 = 0;
        }
        this.b.setVisibility(i2);
        if (!z) {
            this.f = true;
            this.c.setVisibility(0);
            d(1.0f);
        }
        requestLayout();
    }

    public final void d(float f) {
        int measuredHeight;
        this.s = f;
        xfe xfeVar = this.c;
        xfeVar.setAlpha(f);
        float f2 = 1.0f - f;
        xfeVar.setTranslationY((-nm.M(16.0f)) * f2);
        xfeVar.setScaleY(1.0f - (0.1f * f2));
        if (xfeVar.getMeasuredHeight() <= 0) {
            measuredHeight = nm.M(50.0f);
        } else {
            measuredHeight = xfeVar.getMeasuredHeight();
        }
        jge jgeVar = this.d;
        jgeVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        jgeVar.setTranslationY(((-nm.M(4.0f)) * f) + f3);
        jge jgeVar2 = this.e;
        jgeVar2.setAlpha(f);
        jgeVar2.setTranslationY((nm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        jge jgeVar = this.d;
        float alpha = jgeVar.getAlpha() * jgeVar.getHeight();
        jge jgeVar2 = this.e;
        return (jgeVar2.getAlpha() * jgeVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        xfe xfeVar = this.b;
        if (xfeVar.getVisibility() == 0) {
            int i6 = i3 - i;
            zl5 zl5Var = this.a;
            int measuredHeight = zl5Var.getMeasuredHeight();
            zl5Var.layout(0, 0, i6, measuredHeight);
            i5 = xfeVar.getMeasuredHeight() + measuredHeight;
            xfeVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        xfe xfeVar2 = this.c;
        int measuredHeight2 = xfeVar2.getMeasuredHeight() + i5;
        xfeVar2.layout(0, i5, i7, measuredHeight2);
        jge jgeVar = this.d;
        jgeVar.layout(0, measuredHeight2, i7, jgeVar.getMeasuredHeight() + measuredHeight2);
        jge jgeVar2 = this.e;
        jgeVar2.layout(0, measuredHeight2, i7, jgeVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        jge jgeVar;
        jge jgeVar2;
        float measuredHeight;
        zl5 zl5Var = this.a;
        int i3 = this.w;
        zl5Var.measure(i, i3);
        xfe xfeVar = this.b;
        xfeVar.measure(i, i3);
        xfe xfeVar2 = this.c;
        xfeVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (xfeVar.getVisibility() == 0) {
            measuredHeight = (xfeVar2.getMeasuredHeight() * this.s) + xfeVar.getMeasuredHeight() + zl5Var.getMeasuredHeight();
        } else {
            measuredHeight = xfeVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + nm.Y1(this.s, jgeVar.getMeasuredHeight(), jgeVar2.getMeasuredHeight())), 1073741824));
    }

    public void setChat(tub tubVar) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.n = tubVar;
        boolean z2 = true;
        if (!tubVar.creator && ((tL_chatAdminRights2 = tubVar.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        this.b.setEnabled(z);
        tub tubVar2 = this.n;
        if (!tubVar2.creator && ((tL_chatAdminRights = tubVar2.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        }
        this.c.setEnabled(z2);
    }

    public void setJoinRequest(boolean z) {
        this.h = z;
        this.c.setChecked(z);
    }

    public void setJoinToSend(boolean z) {
        float f;
        this.f = z;
        xfe xfeVar = this.b;
        xfeVar.setChecked(z);
        xfeVar.setDivider(this.f);
        boolean z2 = this.h;
        xfe xfeVar2 = this.c;
        xfeVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.s;
        if (this.f) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(h63.f);
        this.r.addUpdateListener(new nd4(this, (byte) 29));
        this.r.addListener(new ti4(this, (byte) 19));
        xfeVar2.setVisibility(0);
        this.r.start();
    }
}
