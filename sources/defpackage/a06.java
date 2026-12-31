package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
public abstract class a06 extends LinearLayout {
    public final xi5 a;
    public final vre b;
    public final vre c;
    public final hse d;
    public final hse e;
    public boolean f;
    public boolean h;
    public iqb n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public a06(Context context, iqb iqbVar) {
        super(context);
        boolean z;
        boolean z2;
        jqb jqbVar;
        jqb jqbVar2;
        this.w = -2146483649;
        this.n = iqbVar;
        this.f = iqbVar.join_to_send;
        this.h = iqbVar.join_request;
        setOrientation(1);
        xi5 xi5Var = new xi5(context, 20);
        this.a = xi5Var;
        xi5Var.setText(rf6.M0(2131752225, null));
        bwe.h(ave.X5, null, xi5Var);
        addView(xi5Var);
        vre vreVar = new vre(context, 20);
        this.b = vreVar;
        String M0 = rf6.M0(2131752224, null);
        boolean z3 = this.f;
        vreVar.f(M0, z3, z3);
        if (!iqbVar.creator && ((jqbVar2 = iqbVar.admin_rights) == null || !jqbVar2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        vreVar.setEnabled(z);
        vreVar.setOnClickListener(new View.OnClickListener(this) {
            public final a06 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a06 a06Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = a06Var.f;
                        boolean z5 = !z4;
                        if (a06Var.b(z5, new zz5(a06Var, a06Var.h, z4, (byte) 0))) {
                            a06Var.setJoinRequest(false);
                            a06Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = a06Var.h;
                        boolean z7 = !z6;
                        if (a06Var.a(z7, new yz5(a06Var, z6, (byte) 0))) {
                            a06Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(vreVar);
        vre vreVar2 = new vre(context, 20);
        this.c = vreVar2;
        vreVar2.f(rf6.M0(2131752229, null), this.h, false);
        vreVar2.setPivotY(0.0f);
        if (!iqbVar.creator && ((jqbVar = iqbVar.admin_rights) == null || !jqbVar.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        vreVar2.setEnabled(z2);
        vreVar2.setOnClickListener(new View.OnClickListener(this) {
            public final a06 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a06 a06Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = a06Var.f;
                        boolean z5 = !z4;
                        if (a06Var.b(z5, new zz5(a06Var, a06Var.h, z4, (byte) 0))) {
                            a06Var.setJoinRequest(false);
                            a06Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = a06Var.h;
                        boolean z7 = !z6;
                        if (a06Var.a(z7, new yz5(a06Var, z6, (byte) 0))) {
                            a06Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(vreVar2);
        hse hseVar = new hse(12, null, context);
        this.d = hseVar;
        hseVar.setText(rf6.M0(2131752223, null));
        addView(hseVar);
        hse hseVar2 = new hse(12, null, context);
        this.e = hseVar2;
        hseVar2.setText(rf6.M0(2131752228, null));
        addView(hseVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        vreVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, yz5 yz5Var);

    public boolean b(boolean z, zz5 zz5Var) {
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
        vre vreVar = this.c;
        vreVar.setAlpha(f);
        float f2 = 1.0f - f;
        vreVar.setTranslationY((-pm.M(16.0f)) * f2);
        vreVar.setScaleY(1.0f - (0.1f * f2));
        if (vreVar.getMeasuredHeight() <= 0) {
            measuredHeight = pm.M(50.0f);
        } else {
            measuredHeight = vreVar.getMeasuredHeight();
        }
        hse hseVar = this.d;
        hseVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        hseVar.setTranslationY(((-pm.M(4.0f)) * f) + f3);
        hse hseVar2 = this.e;
        hseVar2.setAlpha(f);
        hseVar2.setTranslationY((pm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        hse hseVar = this.d;
        float alpha = hseVar.getAlpha() * hseVar.getHeight();
        hse hseVar2 = this.e;
        return (hseVar2.getAlpha() * hseVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        vre vreVar = this.b;
        if (vreVar.getVisibility() == 0) {
            int i6 = i3 - i;
            xi5 xi5Var = this.a;
            int measuredHeight = xi5Var.getMeasuredHeight();
            xi5Var.layout(0, 0, i6, measuredHeight);
            i5 = vreVar.getMeasuredHeight() + measuredHeight;
            vreVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        vre vreVar2 = this.c;
        int measuredHeight2 = vreVar2.getMeasuredHeight() + i5;
        vreVar2.layout(0, i5, i7, measuredHeight2);
        hse hseVar = this.d;
        hseVar.layout(0, measuredHeight2, i7, hseVar.getMeasuredHeight() + measuredHeight2);
        hse hseVar2 = this.e;
        hseVar2.layout(0, measuredHeight2, i7, hseVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        hse hseVar;
        hse hseVar2;
        float measuredHeight;
        xi5 xi5Var = this.a;
        int i3 = this.w;
        xi5Var.measure(i, i3);
        vre vreVar = this.b;
        vreVar.measure(i, i3);
        vre vreVar2 = this.c;
        vreVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (vreVar.getVisibility() == 0) {
            measuredHeight = (vreVar2.getMeasuredHeight() * this.s) + vreVar.getMeasuredHeight() + xi5Var.getMeasuredHeight();
        } else {
            measuredHeight = vreVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + pm.Y1(this.s, hseVar.getMeasuredHeight(), hseVar2.getMeasuredHeight())), 1073741824));
    }

    public void setChat(iqb iqbVar) {
        boolean z;
        jqb jqbVar;
        jqb jqbVar2;
        this.n = iqbVar;
        boolean z2 = true;
        if (!iqbVar.creator && ((jqbVar2 = iqbVar.admin_rights) == null || !jqbVar2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        this.b.setEnabled(z);
        iqb iqbVar2 = this.n;
        if (!iqbVar2.creator && ((jqbVar = iqbVar2.admin_rights) == null || !jqbVar.ban_users)) {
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
        vre vreVar = this.b;
        vreVar.setChecked(z);
        vreVar.setDivider(this.f);
        boolean z2 = this.h;
        vre vreVar2 = this.c;
        vreVar2.setChecked(z2);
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
        this.r.setInterpolator(t43.f);
        this.r.addUpdateListener(new nb4(this, (byte) 29));
        this.r.addListener(new qg4(this, (byte) 19));
        vreVar2.setVisibility(0);
        this.r.start();
    }
}
