package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class jy5 extends LinearLayout {
    public final fh5 a;
    public final xnb b;
    public final xnb c;
    public final job d;
    public final job e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public jy5(Context context, TLRPC.Chat chat) {
        super(context);
        boolean z;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        setOrientation(1);
        fh5 fh5Var = new fh5(context, 20);
        this.a = fh5Var;
        fh5Var.setText(nd6.M0(2131752234, null));
        asb.h(brb.d6, null, fh5Var);
        addView(fh5Var);
        xnb xnbVar = new xnb(context, 20);
        this.b = xnbVar;
        String M0 = nd6.M0(2131752233, null);
        boolean z3 = this.f;
        xnbVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        xnbVar.setEnabled(z);
        xnbVar.setOnClickListener(new View.OnClickListener(this) {
            public final jy5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                jy5 jy5Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = jy5Var.f;
                        boolean z5 = !z4;
                        if (jy5Var.b(z5, new iy5(jy5Var, jy5Var.h, z4, (byte) 0))) {
                            jy5Var.setJoinRequest(false);
                            jy5Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = jy5Var.h;
                        boolean z7 = !z6;
                        if (jy5Var.a(z7, new hy5(jy5Var, z6, (byte) 0))) {
                            jy5Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(xnbVar);
        xnb xnbVar2 = new xnb(context, 20);
        this.c = xnbVar2;
        xnbVar2.f(nd6.M0(2131752238, null), this.h, false);
        xnbVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        xnbVar2.setEnabled(z2);
        xnbVar2.setOnClickListener(new View.OnClickListener(this) {
            public final jy5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                jy5 jy5Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = jy5Var.f;
                        boolean z5 = !z4;
                        if (jy5Var.b(z5, new iy5(jy5Var, jy5Var.h, z4, (byte) 0))) {
                            jy5Var.setJoinRequest(false);
                            jy5Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = jy5Var.h;
                        boolean z7 = !z6;
                        if (jy5Var.a(z7, new hy5(jy5Var, z6, (byte) 0))) {
                            jy5Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(xnbVar2);
        job jobVar = new job(12, null, context);
        this.d = jobVar;
        jobVar.setText(nd6.M0(2131752232, null));
        addView(jobVar);
        job jobVar2 = new job(12, null, context);
        this.e = jobVar2;
        jobVar2.setText(nd6.M0(2131752237, null));
        addView(jobVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        xnbVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, hy5 hy5Var);

    public boolean b(boolean z, iy5 iy5Var) {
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
        xnb xnbVar = this.c;
        xnbVar.setAlpha(f);
        float f2 = 1.0f - f;
        xnbVar.setTranslationY((-hm.L(16.0f)) * f2);
        xnbVar.setScaleY(1.0f - (0.1f * f2));
        if (xnbVar.getMeasuredHeight() <= 0) {
            measuredHeight = hm.L(50.0f);
        } else {
            measuredHeight = xnbVar.getMeasuredHeight();
        }
        job jobVar = this.d;
        jobVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        jobVar.setTranslationY(((-hm.L(4.0f)) * f) + f3);
        job jobVar2 = this.e;
        jobVar2.setAlpha(f);
        jobVar2.setTranslationY((hm.L(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        job jobVar = this.d;
        float alpha = jobVar.getAlpha() * jobVar.getHeight();
        job jobVar2 = this.e;
        return (jobVar2.getAlpha() * jobVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        xnb xnbVar = this.b;
        if (xnbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            fh5 fh5Var = this.a;
            int measuredHeight = fh5Var.getMeasuredHeight();
            fh5Var.layout(0, 0, i6, measuredHeight);
            i5 = xnbVar.getMeasuredHeight() + measuredHeight;
            xnbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        xnb xnbVar2 = this.c;
        int measuredHeight2 = xnbVar2.getMeasuredHeight() + i5;
        xnbVar2.layout(0, i5, i7, measuredHeight2);
        job jobVar = this.d;
        jobVar.layout(0, measuredHeight2, i7, jobVar.getMeasuredHeight() + measuredHeight2);
        job jobVar2 = this.e;
        jobVar2.layout(0, measuredHeight2, i7, jobVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        job jobVar;
        job jobVar2;
        float measuredHeight;
        fh5 fh5Var = this.a;
        int i3 = this.w;
        fh5Var.measure(i, i3);
        xnb xnbVar = this.b;
        xnbVar.measure(i, i3);
        xnb xnbVar2 = this.c;
        xnbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (xnbVar.getVisibility() == 0) {
            measuredHeight = (xnbVar2.getMeasuredHeight() * this.s) + xnbVar.getMeasuredHeight() + fh5Var.getMeasuredHeight();
        } else {
            measuredHeight = xnbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + hm.U1(this.s, jobVar.getMeasuredHeight(), jobVar2.getMeasuredHeight())), 1073741824));
    }

    public void setChat(TLRPC.Chat chat) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.n = chat;
        boolean z2 = true;
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        this.b.setEnabled(z);
        TLRPC.Chat chat2 = this.n;
        if (!chat2.creator && ((tL_chatAdminRights = chat2.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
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
        xnb xnbVar = this.b;
        xnbVar.setChecked(z);
        xnbVar.setDivider(this.f);
        boolean z2 = this.h;
        xnb xnbVar2 = this.c;
        xnbVar2.setChecked(z2);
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
        this.r.setInterpolator(r53.f);
        this.r.addUpdateListener(new ah4(this, (byte) 18));
        this.r.addListener(new zb5(this, (byte) 9));
        xnbVar2.setVisibility(0);
        this.r.start();
    }
}
