package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class qz5 extends LinearLayout {
    public final mi5 a;
    public final zpb b;
    public final zpb c;
    public final lqb d;
    public final lqb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public qz5(Context context, TLRPC.Chat chat) {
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
        mi5 mi5Var = new mi5(context, 20);
        this.a = mi5Var;
        mi5Var.setText(ve6.M0(2131752258, null));
        aub.h(ctb.d6, null, mi5Var);
        addView(mi5Var);
        zpb zpbVar = new zpb(context, 20);
        this.b = zpbVar;
        String M0 = ve6.M0(2131752257, null);
        boolean z3 = this.f;
        zpbVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        zpbVar.setEnabled(z);
        zpbVar.setOnClickListener(new View.OnClickListener(this) {
            public final qz5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qz5 qz5Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = qz5Var.f;
                        boolean z5 = !z4;
                        if (qz5Var.b(z5, new pz5(qz5Var, qz5Var.h, z4, (byte) 0))) {
                            qz5Var.setJoinRequest(false);
                            qz5Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = qz5Var.h;
                        boolean z7 = !z6;
                        if (qz5Var.a(z7, new oz5(qz5Var, z6, (byte) 0))) {
                            qz5Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(zpbVar);
        zpb zpbVar2 = new zpb(context, 20);
        this.c = zpbVar2;
        zpbVar2.f(ve6.M0(2131752262, null), this.h, false);
        zpbVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        zpbVar2.setEnabled(z2);
        zpbVar2.setOnClickListener(new View.OnClickListener(this) {
            public final qz5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qz5 qz5Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = qz5Var.f;
                        boolean z5 = !z4;
                        if (qz5Var.b(z5, new pz5(qz5Var, qz5Var.h, z4, (byte) 0))) {
                            qz5Var.setJoinRequest(false);
                            qz5Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = qz5Var.h;
                        boolean z7 = !z6;
                        if (qz5Var.a(z7, new oz5(qz5Var, z6, (byte) 0))) {
                            qz5Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(zpbVar2);
        lqb lqbVar = new lqb(12, null, context);
        this.d = lqbVar;
        lqbVar.setText(ve6.M0(2131752256, null));
        addView(lqbVar);
        lqb lqbVar2 = new lqb(12, null, context);
        this.e = lqbVar2;
        lqbVar2.setText(ve6.M0(2131752261, null));
        addView(lqbVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        zpbVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, oz5 oz5Var);

    public boolean b(boolean z, pz5 pz5Var) {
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
        zpb zpbVar = this.c;
        zpbVar.setAlpha(f);
        float f2 = 1.0f - f;
        zpbVar.setTranslationY((-gl.M(16.0f)) * f2);
        zpbVar.setScaleY(1.0f - (0.1f * f2));
        if (zpbVar.getMeasuredHeight() <= 0) {
            measuredHeight = gl.M(50.0f);
        } else {
            measuredHeight = zpbVar.getMeasuredHeight();
        }
        lqb lqbVar = this.d;
        lqbVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        lqbVar.setTranslationY(((-gl.M(4.0f)) * f) + f3);
        lqb lqbVar2 = this.e;
        lqbVar2.setAlpha(f);
        lqbVar2.setTranslationY((gl.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        lqb lqbVar = this.d;
        float alpha = lqbVar.getAlpha() * lqbVar.getHeight();
        lqb lqbVar2 = this.e;
        return (lqbVar2.getAlpha() * lqbVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        zpb zpbVar = this.b;
        if (zpbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            mi5 mi5Var = this.a;
            int measuredHeight = mi5Var.getMeasuredHeight();
            mi5Var.layout(0, 0, i6, measuredHeight);
            i5 = zpbVar.getMeasuredHeight() + measuredHeight;
            zpbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        zpb zpbVar2 = this.c;
        int measuredHeight2 = zpbVar2.getMeasuredHeight() + i5;
        zpbVar2.layout(0, i5, i7, measuredHeight2);
        lqb lqbVar = this.d;
        lqbVar.layout(0, measuredHeight2, i7, lqbVar.getMeasuredHeight() + measuredHeight2);
        lqb lqbVar2 = this.e;
        lqbVar2.layout(0, measuredHeight2, i7, lqbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lqb lqbVar;
        lqb lqbVar2;
        float measuredHeight;
        mi5 mi5Var = this.a;
        int i3 = this.w;
        mi5Var.measure(i, i3);
        zpb zpbVar = this.b;
        zpbVar.measure(i, i3);
        zpb zpbVar2 = this.c;
        zpbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (zpbVar.getVisibility() == 0) {
            measuredHeight = (zpbVar2.getMeasuredHeight() * this.s) + zpbVar.getMeasuredHeight() + mi5Var.getMeasuredHeight();
        } else {
            measuredHeight = zpbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + gl.V1(this.s, lqbVar.getMeasuredHeight(), lqbVar2.getMeasuredHeight())), 1073741824));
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
        zpb zpbVar = this.b;
        zpbVar.setChecked(z);
        zpbVar.setDivider(this.f);
        boolean z2 = this.h;
        zpb zpbVar2 = this.c;
        zpbVar2.setChecked(z2);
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
        this.r.setInterpolator(q53.f);
        this.r.addUpdateListener(new dh4(this, (byte) 20));
        this.r.addListener(new gd5(this, (byte) 9));
        zpbVar2.setVisibility(0);
        this.r.start();
    }
}
