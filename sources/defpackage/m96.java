package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class m96 extends LinearLayout {
    public final tr5 a;
    public final a4c b;
    public final a4c c;
    public final m4c d;
    public final m4c e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public m96(Context context, TLRPC.Chat chat) {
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
        tr5 tr5Var = new tr5(context, 20);
        this.a = tr5Var;
        tr5Var.setText(uo6.M0(2131752225, null));
        f8c.h(d7c.X5, null, tr5Var);
        addView(tr5Var);
        a4c a4cVar = new a4c(context, 20);
        this.b = a4cVar;
        String M0 = uo6.M0(2131752224, null);
        boolean z3 = this.f;
        a4cVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        a4cVar.setEnabled(z);
        a4cVar.setOnClickListener(new View.OnClickListener(this) {
            public final m96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m96 m96Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = m96Var.f;
                        boolean z5 = !z4;
                        if (m96Var.b(z5, new l96(m96Var, m96Var.h, z4, (byte) 0))) {
                            m96Var.setJoinRequest(false);
                            m96Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = m96Var.h;
                        boolean z7 = !z6;
                        if (m96Var.a(z7, new k96(m96Var, z6, (byte) 0))) {
                            m96Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(a4cVar);
        a4c a4cVar2 = new a4c(context, 20);
        this.c = a4cVar2;
        a4cVar2.f(uo6.M0(2131752229, null), this.h, false);
        a4cVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        a4cVar2.setEnabled(z2);
        a4cVar2.setOnClickListener(new View.OnClickListener(this) {
            public final m96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m96 m96Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = m96Var.f;
                        boolean z5 = !z4;
                        if (m96Var.b(z5, new l96(m96Var, m96Var.h, z4, (byte) 0))) {
                            m96Var.setJoinRequest(false);
                            m96Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = m96Var.h;
                        boolean z7 = !z6;
                        if (m96Var.a(z7, new k96(m96Var, z6, (byte) 0))) {
                            m96Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(a4cVar2);
        m4c m4cVar = new m4c(12, null, context);
        this.d = m4cVar;
        m4cVar.setText(uo6.M0(2131752223, null));
        addView(m4cVar);
        m4c m4cVar2 = new m4c(12, null, context);
        this.e = m4cVar2;
        m4cVar2.setText(uo6.M0(2131752228, null));
        addView(m4cVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        a4cVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, k96 k96Var);

    public boolean b(boolean z, l96 l96Var) {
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
        a4c a4cVar = this.c;
        a4cVar.setAlpha(f);
        float f2 = 1.0f - f;
        a4cVar.setTranslationY((-cn.M(16.0f)) * f2);
        a4cVar.setScaleY(1.0f - (0.1f * f2));
        if (a4cVar.getMeasuredHeight() <= 0) {
            measuredHeight = cn.M(50.0f);
        } else {
            measuredHeight = a4cVar.getMeasuredHeight();
        }
        m4c m4cVar = this.d;
        m4cVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        m4cVar.setTranslationY(((-cn.M(4.0f)) * f) + f3);
        m4c m4cVar2 = this.e;
        m4cVar2.setAlpha(f);
        m4cVar2.setTranslationY((cn.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        m4c m4cVar = this.d;
        float alpha = m4cVar.getAlpha() * m4cVar.getHeight();
        m4c m4cVar2 = this.e;
        return (m4cVar2.getAlpha() * m4cVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        a4c a4cVar = this.b;
        if (a4cVar.getVisibility() == 0) {
            int i6 = i3 - i;
            tr5 tr5Var = this.a;
            int measuredHeight = tr5Var.getMeasuredHeight();
            tr5Var.layout(0, 0, i6, measuredHeight);
            i5 = a4cVar.getMeasuredHeight() + measuredHeight;
            a4cVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        a4c a4cVar2 = this.c;
        int measuredHeight2 = a4cVar2.getMeasuredHeight() + i5;
        a4cVar2.layout(0, i5, i7, measuredHeight2);
        m4c m4cVar = this.d;
        m4cVar.layout(0, measuredHeight2, i7, m4cVar.getMeasuredHeight() + measuredHeight2);
        m4c m4cVar2 = this.e;
        m4cVar2.layout(0, measuredHeight2, i7, m4cVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        m4c m4cVar;
        m4c m4cVar2;
        float measuredHeight;
        tr5 tr5Var = this.a;
        int i3 = this.w;
        tr5Var.measure(i, i3);
        a4c a4cVar = this.b;
        a4cVar.measure(i, i3);
        a4c a4cVar2 = this.c;
        a4cVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (a4cVar.getVisibility() == 0) {
            measuredHeight = (a4cVar2.getMeasuredHeight() * this.s) + a4cVar.getMeasuredHeight() + tr5Var.getMeasuredHeight();
        } else {
            measuredHeight = a4cVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + cn.Y1(this.s, m4cVar.getMeasuredHeight(), m4cVar2.getMeasuredHeight())), 1073741824));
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
        a4c a4cVar = this.b;
        a4cVar.setChecked(z);
        a4cVar.setDivider(this.f);
        boolean z2 = this.h;
        a4c a4cVar2 = this.c;
        a4cVar2.setChecked(z2);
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
        this.r.setInterpolator(k93.f);
        this.r.addUpdateListener(new lh4(this, (byte) 29));
        this.r.addListener(new qo4(this, (byte) 18));
        a4cVar2.setVisibility(0);
        this.r.start();
    }
}
