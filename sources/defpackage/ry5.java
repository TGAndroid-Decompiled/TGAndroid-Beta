package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class ry5 extends LinearLayout {
    public final oh5 a;
    public final tob b;
    public final tob c;
    public final fpb d;
    public final fpb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public ry5(Context context, TLRPC.Chat chat) {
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
        oh5 oh5Var = new oh5(context, 20);
        this.a = oh5Var;
        oh5Var.setText(xd6.M0(2131752258, null));
        vsb.h(xrb.d6, null, oh5Var);
        addView(oh5Var);
        tob tobVar = new tob(context, 20);
        this.b = tobVar;
        String M0 = xd6.M0(2131752257, null);
        boolean z3 = this.f;
        tobVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        tobVar.setEnabled(z);
        tobVar.setOnClickListener(new View.OnClickListener(this) {
            public final ry5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ry5 ry5Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = ry5Var.f;
                        boolean z5 = !z4;
                        if (ry5Var.b(z5, new qy5(ry5Var, ry5Var.h, z4, (byte) 0))) {
                            ry5Var.setJoinRequest(false);
                            ry5Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = ry5Var.h;
                        boolean z7 = !z6;
                        if (ry5Var.a(z7, new py5(ry5Var, z6, (byte) 0))) {
                            ry5Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(tobVar);
        tob tobVar2 = new tob(context, 20);
        this.c = tobVar2;
        tobVar2.f(xd6.M0(2131752262, null), this.h, false);
        tobVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        tobVar2.setEnabled(z2);
        tobVar2.setOnClickListener(new View.OnClickListener(this) {
            public final ry5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ry5 ry5Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = ry5Var.f;
                        boolean z5 = !z4;
                        if (ry5Var.b(z5, new qy5(ry5Var, ry5Var.h, z4, (byte) 0))) {
                            ry5Var.setJoinRequest(false);
                            ry5Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = ry5Var.h;
                        boolean z7 = !z6;
                        if (ry5Var.a(z7, new py5(ry5Var, z6, (byte) 0))) {
                            ry5Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(tobVar2);
        fpb fpbVar = new fpb(12, null, context);
        this.d = fpbVar;
        fpbVar.setText(xd6.M0(2131752256, null));
        addView(fpbVar);
        fpb fpbVar2 = new fpb(12, null, context);
        this.e = fpbVar2;
        fpbVar2.setText(xd6.M0(2131752261, null));
        addView(fpbVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        tobVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, py5 py5Var);

    public boolean b(boolean z, qy5 qy5Var) {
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
        tob tobVar = this.c;
        tobVar.setAlpha(f);
        float f2 = 1.0f - f;
        tobVar.setTranslationY((-hl.M(16.0f)) * f2);
        tobVar.setScaleY(1.0f - (0.1f * f2));
        if (tobVar.getMeasuredHeight() <= 0) {
            measuredHeight = hl.M(50.0f);
        } else {
            measuredHeight = tobVar.getMeasuredHeight();
        }
        fpb fpbVar = this.d;
        fpbVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        fpbVar.setTranslationY(((-hl.M(4.0f)) * f) + f3);
        fpb fpbVar2 = this.e;
        fpbVar2.setAlpha(f);
        fpbVar2.setTranslationY((hl.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        fpb fpbVar = this.d;
        float alpha = fpbVar.getAlpha() * fpbVar.getHeight();
        fpb fpbVar2 = this.e;
        return (fpbVar2.getAlpha() * fpbVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        tob tobVar = this.b;
        if (tobVar.getVisibility() == 0) {
            int i6 = i3 - i;
            oh5 oh5Var = this.a;
            int measuredHeight = oh5Var.getMeasuredHeight();
            oh5Var.layout(0, 0, i6, measuredHeight);
            i5 = tobVar.getMeasuredHeight() + measuredHeight;
            tobVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        tob tobVar2 = this.c;
        int measuredHeight2 = tobVar2.getMeasuredHeight() + i5;
        tobVar2.layout(0, i5, i7, measuredHeight2);
        fpb fpbVar = this.d;
        fpbVar.layout(0, measuredHeight2, i7, fpbVar.getMeasuredHeight() + measuredHeight2);
        fpb fpbVar2 = this.e;
        fpbVar2.layout(0, measuredHeight2, i7, fpbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        fpb fpbVar;
        fpb fpbVar2;
        float measuredHeight;
        oh5 oh5Var = this.a;
        int i3 = this.w;
        oh5Var.measure(i, i3);
        tob tobVar = this.b;
        tobVar.measure(i, i3);
        tob tobVar2 = this.c;
        tobVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (tobVar.getVisibility() == 0) {
            measuredHeight = (tobVar2.getMeasuredHeight() * this.s) + tobVar.getMeasuredHeight() + oh5Var.getMeasuredHeight();
        } else {
            measuredHeight = tobVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + hl.V1(this.s, fpbVar.getMeasuredHeight(), fpbVar2.getMeasuredHeight())), 1073741824));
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
        tob tobVar = this.b;
        tobVar.setChecked(z);
        tobVar.setDivider(this.f);
        boolean z2 = this.h;
        tob tobVar2 = this.c;
        tobVar2.setChecked(z2);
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
        this.r.setInterpolator(v43.f);
        this.r.addUpdateListener(new gi4(this, (byte) 17));
        this.r.addListener(new cf5(this, (byte) 7));
        tobVar2.setVisibility(0);
        this.r.start();
    }
}
