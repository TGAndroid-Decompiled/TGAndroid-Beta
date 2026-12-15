package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class c36 extends LinearLayout {
    public final yl5 a;
    public final evb b;
    public final evb c;
    public final qvb d;
    public final qvb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public c36(Context context, TLRPC.Chat chat) {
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
        yl5 yl5Var = new yl5(context, 20);
        this.a = yl5Var;
        yl5Var.setText(ki6.M0(2131752260, null));
        izb.h(gyb.X5, null, yl5Var);
        addView(yl5Var);
        evb evbVar = new evb(context, 20);
        this.b = evbVar;
        String M0 = ki6.M0(2131752259, null);
        boolean z3 = this.f;
        evbVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        evbVar.setEnabled(z);
        evbVar.setOnClickListener(new View.OnClickListener(this) {
            public final c36 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c36 c36Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = c36Var.f;
                        boolean z5 = !z4;
                        if (c36Var.b(z5, new b36(c36Var, c36Var.h, z4, (byte) 0))) {
                            c36Var.setJoinRequest(false);
                            c36Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = c36Var.h;
                        boolean z7 = !z6;
                        if (c36Var.a(z7, new a36(c36Var, z6, (byte) 0))) {
                            c36Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(evbVar);
        evb evbVar2 = new evb(context, 20);
        this.c = evbVar2;
        evbVar2.f(ki6.M0(2131752264, null), this.h, false);
        evbVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        evbVar2.setEnabled(z2);
        evbVar2.setOnClickListener(new View.OnClickListener(this) {
            public final c36 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c36 c36Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = c36Var.f;
                        boolean z5 = !z4;
                        if (c36Var.b(z5, new b36(c36Var, c36Var.h, z4, (byte) 0))) {
                            c36Var.setJoinRequest(false);
                            c36Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = c36Var.h;
                        boolean z7 = !z6;
                        if (c36Var.a(z7, new a36(c36Var, z6, (byte) 0))) {
                            c36Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(evbVar2);
        qvb qvbVar = new qvb(12, null, context);
        this.d = qvbVar;
        qvbVar.setText(ki6.M0(2131752258, null));
        addView(qvbVar);
        qvb qvbVar2 = new qvb(12, null, context);
        this.e = qvbVar2;
        qvbVar2.setText(ki6.M0(2131752263, null));
        addView(qvbVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        evbVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, a36 a36Var);

    public boolean b(boolean z, b36 b36Var) {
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
        evb evbVar = this.c;
        evbVar.setAlpha(f);
        float f2 = 1.0f - f;
        evbVar.setTranslationY((-bm.M(16.0f)) * f2);
        evbVar.setScaleY(1.0f - (0.1f * f2));
        if (evbVar.getMeasuredHeight() <= 0) {
            measuredHeight = bm.M(50.0f);
        } else {
            measuredHeight = evbVar.getMeasuredHeight();
        }
        qvb qvbVar = this.d;
        qvbVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        qvbVar.setTranslationY(((-bm.M(4.0f)) * f) + f3);
        qvb qvbVar2 = this.e;
        qvbVar2.setAlpha(f);
        qvbVar2.setTranslationY((bm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        qvb qvbVar = this.d;
        float alpha = qvbVar.getAlpha() * qvbVar.getHeight();
        qvb qvbVar2 = this.e;
        return (qvbVar2.getAlpha() * qvbVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        evb evbVar = this.b;
        if (evbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            yl5 yl5Var = this.a;
            int measuredHeight = yl5Var.getMeasuredHeight();
            yl5Var.layout(0, 0, i6, measuredHeight);
            i5 = evbVar.getMeasuredHeight() + measuredHeight;
            evbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        evb evbVar2 = this.c;
        int measuredHeight2 = evbVar2.getMeasuredHeight() + i5;
        evbVar2.layout(0, i5, i7, measuredHeight2);
        qvb qvbVar = this.d;
        qvbVar.layout(0, measuredHeight2, i7, qvbVar.getMeasuredHeight() + measuredHeight2);
        qvb qvbVar2 = this.e;
        qvbVar2.layout(0, measuredHeight2, i7, qvbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qvb qvbVar;
        qvb qvbVar2;
        float measuredHeight;
        yl5 yl5Var = this.a;
        int i3 = this.w;
        yl5Var.measure(i, i3);
        evb evbVar = this.b;
        evbVar.measure(i, i3);
        evb evbVar2 = this.c;
        evbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (evbVar.getVisibility() == 0) {
            measuredHeight = (evbVar2.getMeasuredHeight() * this.s) + evbVar.getMeasuredHeight() + yl5Var.getMeasuredHeight();
        } else {
            measuredHeight = evbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + bm.X1(this.s, qvbVar.getMeasuredHeight(), qvbVar2.getMeasuredHeight())), 1073741824));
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
        evb evbVar = this.b;
        evbVar.setChecked(z);
        evbVar.setDivider(this.f);
        boolean z2 = this.h;
        evb evbVar2 = this.c;
        evbVar2.setChecked(z2);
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
        this.r.setInterpolator(f73.f);
        this.r.addUpdateListener(new nd4(this, (byte) 26));
        this.r.addListener(new sx4(this, (byte) 16));
        evbVar2.setVisibility(0);
        this.r.start();
    }
}
