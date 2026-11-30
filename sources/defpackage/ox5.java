package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class ox5 extends LinearLayout {
    public final kg5 a;
    public final lnb b;
    public final lnb c;
    public final xnb d;
    public final xnb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public ox5(Context context, TLRPC.Chat chat) {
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
        kg5 kg5Var = new kg5(context, 20);
        this.a = kg5Var;
        kg5Var.setText(sc6.M0(2131752258, null));
        nrb.h(pqb.d6, null, kg5Var);
        addView(kg5Var);
        lnb lnbVar = new lnb(context, 20);
        this.b = lnbVar;
        String M0 = sc6.M0(2131752257, null);
        boolean z3 = this.f;
        lnbVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        lnbVar.setEnabled(z);
        lnbVar.setOnClickListener(new View.OnClickListener(this) {
            public final ox5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ox5 ox5Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = ox5Var.f;
                        boolean z5 = !z4;
                        if (ox5Var.b(z5, new nx5(ox5Var, ox5Var.h, z4, (byte) 0))) {
                            ox5Var.setJoinRequest(false);
                            ox5Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = ox5Var.h;
                        boolean z7 = !z6;
                        if (ox5Var.a(z7, new mx5(ox5Var, z6, (byte) 0))) {
                            ox5Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(lnbVar);
        lnb lnbVar2 = new lnb(context, 20);
        this.c = lnbVar2;
        lnbVar2.f(sc6.M0(2131752262, null), this.h, false);
        lnbVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        lnbVar2.setEnabled(z2);
        lnbVar2.setOnClickListener(new View.OnClickListener(this) {
            public final ox5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ox5 ox5Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = ox5Var.f;
                        boolean z5 = !z4;
                        if (ox5Var.b(z5, new nx5(ox5Var, ox5Var.h, z4, (byte) 0))) {
                            ox5Var.setJoinRequest(false);
                            ox5Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = ox5Var.h;
                        boolean z7 = !z6;
                        if (ox5Var.a(z7, new mx5(ox5Var, z6, (byte) 0))) {
                            ox5Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(lnbVar2);
        xnb xnbVar = new xnb(12, null, context);
        this.d = xnbVar;
        xnbVar.setText(sc6.M0(2131752256, null));
        addView(xnbVar);
        xnb xnbVar2 = new xnb(12, null, context);
        this.e = xnbVar2;
        xnbVar2.setText(sc6.M0(2131752261, null));
        addView(xnbVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        lnbVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, mx5 mx5Var);

    public boolean b(boolean z, nx5 nx5Var) {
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
        lnb lnbVar = this.c;
        lnbVar.setAlpha(f);
        float f2 = 1.0f - f;
        lnbVar.setTranslationY((-gl.M(16.0f)) * f2);
        lnbVar.setScaleY(1.0f - (0.1f * f2));
        if (lnbVar.getMeasuredHeight() <= 0) {
            measuredHeight = gl.M(50.0f);
        } else {
            measuredHeight = lnbVar.getMeasuredHeight();
        }
        xnb xnbVar = this.d;
        xnbVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        xnbVar.setTranslationY(((-gl.M(4.0f)) * f) + f3);
        xnb xnbVar2 = this.e;
        xnbVar2.setAlpha(f);
        xnbVar2.setTranslationY((gl.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        xnb xnbVar = this.d;
        float alpha = xnbVar.getAlpha() * xnbVar.getHeight();
        xnb xnbVar2 = this.e;
        return (xnbVar2.getAlpha() * xnbVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        lnb lnbVar = this.b;
        if (lnbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            kg5 kg5Var = this.a;
            int measuredHeight = kg5Var.getMeasuredHeight();
            kg5Var.layout(0, 0, i6, measuredHeight);
            i5 = lnbVar.getMeasuredHeight() + measuredHeight;
            lnbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        lnb lnbVar2 = this.c;
        int measuredHeight2 = lnbVar2.getMeasuredHeight() + i5;
        lnbVar2.layout(0, i5, i7, measuredHeight2);
        xnb xnbVar = this.d;
        xnbVar.layout(0, measuredHeight2, i7, xnbVar.getMeasuredHeight() + measuredHeight2);
        xnb xnbVar2 = this.e;
        xnbVar2.layout(0, measuredHeight2, i7, xnbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        xnb xnbVar;
        xnb xnbVar2;
        float measuredHeight;
        kg5 kg5Var = this.a;
        int i3 = this.w;
        kg5Var.measure(i, i3);
        lnb lnbVar = this.b;
        lnbVar.measure(i, i3);
        lnb lnbVar2 = this.c;
        lnbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (lnbVar.getVisibility() == 0) {
            measuredHeight = (lnbVar2.getMeasuredHeight() * this.s) + lnbVar.getMeasuredHeight() + kg5Var.getMeasuredHeight();
        } else {
            measuredHeight = lnbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + gl.V1(this.s, xnbVar.getMeasuredHeight(), xnbVar2.getMeasuredHeight())), 1073741824));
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
        lnb lnbVar = this.b;
        lnbVar.setChecked(z);
        lnbVar.setDivider(this.f);
        boolean z2 = this.h;
        lnb lnbVar2 = this.c;
        lnbVar2.setChecked(z2);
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
        this.r.addUpdateListener(new zh4(this, (byte) 17));
        this.r.addListener(new yd5(this, (byte) 7));
        lnbVar2.setVisibility(0);
        this.r.start();
    }
}
