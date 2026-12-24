package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class p96 extends LinearLayout {
    public final xr5 a;
    public final g5c b;
    public final g5c c;
    public final s5c d;
    public final s5c e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public p96(Context context, TLRPC.Chat chat) {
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
        xr5 xr5Var = new xr5(context, 20);
        this.a = xr5Var;
        xr5Var.setText(xo6.M0(2131752225, null));
        n9c.h(l8c.X5, null, xr5Var);
        addView(xr5Var);
        g5c g5cVar = new g5c(context, 20);
        this.b = g5cVar;
        String M0 = xo6.M0(2131752224, null);
        boolean z3 = this.f;
        g5cVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        g5cVar.setEnabled(z);
        g5cVar.setOnClickListener(new View.OnClickListener(this) {
            public final p96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p96 p96Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = p96Var.f;
                        boolean z5 = !z4;
                        if (p96Var.b(z5, new o96(p96Var, p96Var.h, z4, (byte) 0))) {
                            p96Var.setJoinRequest(false);
                            p96Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = p96Var.h;
                        boolean z7 = !z6;
                        if (p96Var.a(z7, new n96(p96Var, z6, (byte) 0))) {
                            p96Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(g5cVar);
        g5c g5cVar2 = new g5c(context, 20);
        this.c = g5cVar2;
        g5cVar2.f(xo6.M0(2131752229, null), this.h, false);
        g5cVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        g5cVar2.setEnabled(z2);
        g5cVar2.setOnClickListener(new View.OnClickListener(this) {
            public final p96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p96 p96Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = p96Var.f;
                        boolean z5 = !z4;
                        if (p96Var.b(z5, new o96(p96Var, p96Var.h, z4, (byte) 0))) {
                            p96Var.setJoinRequest(false);
                            p96Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = p96Var.h;
                        boolean z7 = !z6;
                        if (p96Var.a(z7, new n96(p96Var, z6, (byte) 0))) {
                            p96Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(g5cVar2);
        s5c s5cVar = new s5c(12, null, context);
        this.d = s5cVar;
        s5cVar.setText(xo6.M0(2131752223, null));
        addView(s5cVar);
        s5c s5cVar2 = new s5c(12, null, context);
        this.e = s5cVar2;
        s5cVar2.setText(xo6.M0(2131752228, null));
        addView(s5cVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        g5cVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, n96 n96Var);

    public boolean b(boolean z, o96 o96Var) {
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
        g5c g5cVar = this.c;
        g5cVar.setAlpha(f);
        float f2 = 1.0f - f;
        g5cVar.setTranslationY((-cn.M(16.0f)) * f2);
        g5cVar.setScaleY(1.0f - (0.1f * f2));
        if (g5cVar.getMeasuredHeight() <= 0) {
            measuredHeight = cn.M(50.0f);
        } else {
            measuredHeight = g5cVar.getMeasuredHeight();
        }
        s5c s5cVar = this.d;
        s5cVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        s5cVar.setTranslationY(((-cn.M(4.0f)) * f) + f3);
        s5c s5cVar2 = this.e;
        s5cVar2.setAlpha(f);
        s5cVar2.setTranslationY((cn.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        s5c s5cVar = this.d;
        float alpha = s5cVar.getAlpha() * s5cVar.getHeight();
        s5c s5cVar2 = this.e;
        return (s5cVar2.getAlpha() * s5cVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        g5c g5cVar = this.b;
        if (g5cVar.getVisibility() == 0) {
            int i6 = i3 - i;
            xr5 xr5Var = this.a;
            int measuredHeight = xr5Var.getMeasuredHeight();
            xr5Var.layout(0, 0, i6, measuredHeight);
            i5 = g5cVar.getMeasuredHeight() + measuredHeight;
            g5cVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        g5c g5cVar2 = this.c;
        int measuredHeight2 = g5cVar2.getMeasuredHeight() + i5;
        g5cVar2.layout(0, i5, i7, measuredHeight2);
        s5c s5cVar = this.d;
        s5cVar.layout(0, measuredHeight2, i7, s5cVar.getMeasuredHeight() + measuredHeight2);
        s5c s5cVar2 = this.e;
        s5cVar2.layout(0, measuredHeight2, i7, s5cVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        s5c s5cVar;
        s5c s5cVar2;
        float measuredHeight;
        xr5 xr5Var = this.a;
        int i3 = this.w;
        xr5Var.measure(i, i3);
        g5c g5cVar = this.b;
        g5cVar.measure(i, i3);
        g5c g5cVar2 = this.c;
        g5cVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (g5cVar.getVisibility() == 0) {
            measuredHeight = (g5cVar2.getMeasuredHeight() * this.s) + g5cVar.getMeasuredHeight() + xr5Var.getMeasuredHeight();
        } else {
            measuredHeight = g5cVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + cn.Y1(this.s, s5cVar.getMeasuredHeight(), s5cVar2.getMeasuredHeight())), 1073741824));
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
        g5c g5cVar = this.b;
        g5cVar.setChecked(z);
        g5cVar.setDivider(this.f);
        boolean z2 = this.h;
        g5c g5cVar2 = this.c;
        g5cVar2.setChecked(z2);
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
        this.r.setInterpolator(m93.f);
        this.r.addUpdateListener(new nh4(this, (byte) 28));
        this.r.addListener(new so4(this, (byte) 18));
        g5cVar2.setVisibility(0);
        this.r.start();
    }
}
