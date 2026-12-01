package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class pz5 extends LinearLayout {
    public final li5 a;
    public final bqb b;
    public final bqb c;
    public final nqb d;
    public final nqb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public pz5(Context context, TLRPC.Chat chat) {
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
        li5 li5Var = new li5(context, 20);
        this.a = li5Var;
        li5Var.setText(ue6.M0(2131752258, null));
        cub.h(etb.d6, null, li5Var);
        addView(li5Var);
        bqb bqbVar = new bqb(context, 20);
        this.b = bqbVar;
        String M0 = ue6.M0(2131752257, null);
        boolean z3 = this.f;
        bqbVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        bqbVar.setEnabled(z);
        bqbVar.setOnClickListener(new View.OnClickListener(this) {
            public final pz5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pz5 pz5Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = pz5Var.f;
                        boolean z5 = !z4;
                        if (pz5Var.b(z5, new oz5(pz5Var, pz5Var.h, z4, (byte) 0))) {
                            pz5Var.setJoinRequest(false);
                            pz5Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = pz5Var.h;
                        boolean z7 = !z6;
                        if (pz5Var.a(z7, new nz5(pz5Var, z6, (byte) 0))) {
                            pz5Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(bqbVar);
        bqb bqbVar2 = new bqb(context, 20);
        this.c = bqbVar2;
        bqbVar2.f(ue6.M0(2131752262, null), this.h, false);
        bqbVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        bqbVar2.setEnabled(z2);
        bqbVar2.setOnClickListener(new View.OnClickListener(this) {
            public final pz5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pz5 pz5Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = pz5Var.f;
                        boolean z5 = !z4;
                        if (pz5Var.b(z5, new oz5(pz5Var, pz5Var.h, z4, (byte) 0))) {
                            pz5Var.setJoinRequest(false);
                            pz5Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = pz5Var.h;
                        boolean z7 = !z6;
                        if (pz5Var.a(z7, new nz5(pz5Var, z6, (byte) 0))) {
                            pz5Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(bqbVar2);
        nqb nqbVar = new nqb(12, null, context);
        this.d = nqbVar;
        nqbVar.setText(ue6.M0(2131752256, null));
        addView(nqbVar);
        nqb nqbVar2 = new nqb(12, null, context);
        this.e = nqbVar2;
        nqbVar2.setText(ue6.M0(2131752261, null));
        addView(nqbVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        bqbVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, nz5 nz5Var);

    public boolean b(boolean z, oz5 oz5Var) {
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
        bqb bqbVar = this.c;
        bqbVar.setAlpha(f);
        float f2 = 1.0f - f;
        bqbVar.setTranslationY((-gl.M(16.0f)) * f2);
        bqbVar.setScaleY(1.0f - (0.1f * f2));
        if (bqbVar.getMeasuredHeight() <= 0) {
            measuredHeight = gl.M(50.0f);
        } else {
            measuredHeight = bqbVar.getMeasuredHeight();
        }
        nqb nqbVar = this.d;
        nqbVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        nqbVar.setTranslationY(((-gl.M(4.0f)) * f) + f3);
        nqb nqbVar2 = this.e;
        nqbVar2.setAlpha(f);
        nqbVar2.setTranslationY((gl.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        nqb nqbVar = this.d;
        float alpha = nqbVar.getAlpha() * nqbVar.getHeight();
        nqb nqbVar2 = this.e;
        return (nqbVar2.getAlpha() * nqbVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        bqb bqbVar = this.b;
        if (bqbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            li5 li5Var = this.a;
            int measuredHeight = li5Var.getMeasuredHeight();
            li5Var.layout(0, 0, i6, measuredHeight);
            i5 = bqbVar.getMeasuredHeight() + measuredHeight;
            bqbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        bqb bqbVar2 = this.c;
        int measuredHeight2 = bqbVar2.getMeasuredHeight() + i5;
        bqbVar2.layout(0, i5, i7, measuredHeight2);
        nqb nqbVar = this.d;
        nqbVar.layout(0, measuredHeight2, i7, nqbVar.getMeasuredHeight() + measuredHeight2);
        nqb nqbVar2 = this.e;
        nqbVar2.layout(0, measuredHeight2, i7, nqbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        nqb nqbVar;
        nqb nqbVar2;
        float measuredHeight;
        li5 li5Var = this.a;
        int i3 = this.w;
        li5Var.measure(i, i3);
        bqb bqbVar = this.b;
        bqbVar.measure(i, i3);
        bqb bqbVar2 = this.c;
        bqbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (bqbVar.getVisibility() == 0) {
            measuredHeight = (bqbVar2.getMeasuredHeight() * this.s) + bqbVar.getMeasuredHeight() + li5Var.getMeasuredHeight();
        } else {
            measuredHeight = bqbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + gl.V1(this.s, nqbVar.getMeasuredHeight(), nqbVar2.getMeasuredHeight())), 1073741824));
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
        bqb bqbVar = this.b;
        bqbVar.setChecked(z);
        bqbVar.setDivider(this.f);
        boolean z2 = this.h;
        bqb bqbVar2 = this.c;
        bqbVar2.setChecked(z2);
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
        this.r.addUpdateListener(new ch4(this, (byte) 20));
        this.r.addListener(new fd5(this, (byte) 9));
        bqbVar2.setVisibility(0);
        this.r.start();
    }
}
