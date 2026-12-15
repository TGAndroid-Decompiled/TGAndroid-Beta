package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class a36 extends LinearLayout {
    public final wl5 a;
    public final cvb b;
    public final cvb c;
    public final ovb d;
    public final ovb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public a36(Context context, TLRPC.Chat chat) {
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
        wl5 wl5Var = new wl5(context, 20);
        this.a = wl5Var;
        wl5Var.setText(ii6.M0(2131752260, null));
        gzb.h(eyb.X5, null, wl5Var);
        addView(wl5Var);
        cvb cvbVar = new cvb(context, 20);
        this.b = cvbVar;
        String M0 = ii6.M0(2131752259, null);
        boolean z3 = this.f;
        cvbVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        cvbVar.setEnabled(z);
        cvbVar.setOnClickListener(new View.OnClickListener(this) {
            public final a36 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a36 a36Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = a36Var.f;
                        boolean z5 = !z4;
                        if (a36Var.b(z5, new z26(a36Var, a36Var.h, z4, (byte) 0))) {
                            a36Var.setJoinRequest(false);
                            a36Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = a36Var.h;
                        boolean z7 = !z6;
                        if (a36Var.a(z7, new y26(a36Var, z6, (byte) 0))) {
                            a36Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(cvbVar);
        cvb cvbVar2 = new cvb(context, 20);
        this.c = cvbVar2;
        cvbVar2.f(ii6.M0(2131752264, null), this.h, false);
        cvbVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        cvbVar2.setEnabled(z2);
        cvbVar2.setOnClickListener(new View.OnClickListener(this) {
            public final a36 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a36 a36Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = a36Var.f;
                        boolean z5 = !z4;
                        if (a36Var.b(z5, new z26(a36Var, a36Var.h, z4, (byte) 0))) {
                            a36Var.setJoinRequest(false);
                            a36Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = a36Var.h;
                        boolean z7 = !z6;
                        if (a36Var.a(z7, new y26(a36Var, z6, (byte) 0))) {
                            a36Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(cvbVar2);
        ovb ovbVar = new ovb(12, null, context);
        this.d = ovbVar;
        ovbVar.setText(ii6.M0(2131752258, null));
        addView(ovbVar);
        ovb ovbVar2 = new ovb(12, null, context);
        this.e = ovbVar2;
        ovbVar2.setText(ii6.M0(2131752263, null));
        addView(ovbVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        cvbVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, y26 y26Var);

    public boolean b(boolean z, z26 z26Var) {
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
        cvb cvbVar = this.c;
        cvbVar.setAlpha(f);
        float f2 = 1.0f - f;
        cvbVar.setTranslationY((-bm.M(16.0f)) * f2);
        cvbVar.setScaleY(1.0f - (0.1f * f2));
        if (cvbVar.getMeasuredHeight() <= 0) {
            measuredHeight = bm.M(50.0f);
        } else {
            measuredHeight = cvbVar.getMeasuredHeight();
        }
        ovb ovbVar = this.d;
        ovbVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        ovbVar.setTranslationY(((-bm.M(4.0f)) * f) + f3);
        ovb ovbVar2 = this.e;
        ovbVar2.setAlpha(f);
        ovbVar2.setTranslationY((bm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        ovb ovbVar = this.d;
        float alpha = ovbVar.getAlpha() * ovbVar.getHeight();
        ovb ovbVar2 = this.e;
        return (ovbVar2.getAlpha() * ovbVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        cvb cvbVar = this.b;
        if (cvbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            wl5 wl5Var = this.a;
            int measuredHeight = wl5Var.getMeasuredHeight();
            wl5Var.layout(0, 0, i6, measuredHeight);
            i5 = cvbVar.getMeasuredHeight() + measuredHeight;
            cvbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        cvb cvbVar2 = this.c;
        int measuredHeight2 = cvbVar2.getMeasuredHeight() + i5;
        cvbVar2.layout(0, i5, i7, measuredHeight2);
        ovb ovbVar = this.d;
        ovbVar.layout(0, measuredHeight2, i7, ovbVar.getMeasuredHeight() + measuredHeight2);
        ovb ovbVar2 = this.e;
        ovbVar2.layout(0, measuredHeight2, i7, ovbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ovb ovbVar;
        ovb ovbVar2;
        float measuredHeight;
        wl5 wl5Var = this.a;
        int i3 = this.w;
        wl5Var.measure(i, i3);
        cvb cvbVar = this.b;
        cvbVar.measure(i, i3);
        cvb cvbVar2 = this.c;
        cvbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (cvbVar.getVisibility() == 0) {
            measuredHeight = (cvbVar2.getMeasuredHeight() * this.s) + cvbVar.getMeasuredHeight() + wl5Var.getMeasuredHeight();
        } else {
            measuredHeight = cvbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + bm.X1(this.s, ovbVar.getMeasuredHeight(), ovbVar2.getMeasuredHeight())), 1073741824));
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
        cvb cvbVar = this.b;
        cvbVar.setChecked(z);
        cvbVar.setDivider(this.f);
        boolean z2 = this.h;
        cvb cvbVar2 = this.c;
        cvbVar2.setChecked(z2);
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
        this.r.addListener(new qx4(this, (byte) 16));
        cvbVar2.setVisibility(0);
        this.r.start();
    }
}
