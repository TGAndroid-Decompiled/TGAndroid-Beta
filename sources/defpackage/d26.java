package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class d26 extends LinearLayout {
    public final zk5 a;
    public final ktb b;
    public final ktb c;
    public final wtb d;
    public final wtb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public d26(Context context, TLRPC.Chat chat) {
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
        zk5 zk5Var = new zk5(context, 20);
        this.a = zk5Var;
        zk5Var.setText(kh6.M0(2131752259, null));
        lxb.h(nwb.d6, null, zk5Var);
        addView(zk5Var);
        ktb ktbVar = new ktb(context, 20);
        this.b = ktbVar;
        String M0 = kh6.M0(2131752258, null);
        boolean z3 = this.f;
        ktbVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        ktbVar.setEnabled(z);
        ktbVar.setOnClickListener(new View.OnClickListener(this) {
            public final d26 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                d26 d26Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = d26Var.f;
                        boolean z5 = !z4;
                        if (d26Var.b(z5, new c26(d26Var, d26Var.h, z4, (byte) 0))) {
                            d26Var.setJoinRequest(false);
                            d26Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = d26Var.h;
                        boolean z7 = !z6;
                        if (d26Var.a(z7, new b26(d26Var, z6, (byte) 0))) {
                            d26Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(ktbVar);
        ktb ktbVar2 = new ktb(context, 20);
        this.c = ktbVar2;
        ktbVar2.f(kh6.M0(2131752263, null), this.h, false);
        ktbVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        ktbVar2.setEnabled(z2);
        ktbVar2.setOnClickListener(new View.OnClickListener(this) {
            public final d26 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                d26 d26Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = d26Var.f;
                        boolean z5 = !z4;
                        if (d26Var.b(z5, new c26(d26Var, d26Var.h, z4, (byte) 0))) {
                            d26Var.setJoinRequest(false);
                            d26Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = d26Var.h;
                        boolean z7 = !z6;
                        if (d26Var.a(z7, new b26(d26Var, z6, (byte) 0))) {
                            d26Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(ktbVar2);
        wtb wtbVar = new wtb(12, null, context);
        this.d = wtbVar;
        wtbVar.setText(kh6.M0(2131752257, null));
        addView(wtbVar);
        wtb wtbVar2 = new wtb(12, null, context);
        this.e = wtbVar2;
        wtbVar2.setText(kh6.M0(2131752262, null));
        addView(wtbVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        ktbVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, b26 b26Var);

    public boolean b(boolean z, c26 c26Var) {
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
        ktb ktbVar = this.c;
        ktbVar.setAlpha(f);
        float f2 = 1.0f - f;
        ktbVar.setTranslationY((-bm.M(16.0f)) * f2);
        ktbVar.setScaleY(1.0f - (0.1f * f2));
        if (ktbVar.getMeasuredHeight() <= 0) {
            measuredHeight = bm.M(50.0f);
        } else {
            measuredHeight = ktbVar.getMeasuredHeight();
        }
        wtb wtbVar = this.d;
        wtbVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        wtbVar.setTranslationY(((-bm.M(4.0f)) * f) + f3);
        wtb wtbVar2 = this.e;
        wtbVar2.setAlpha(f);
        wtbVar2.setTranslationY((bm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        wtb wtbVar = this.d;
        float alpha = wtbVar.getAlpha() * wtbVar.getHeight();
        wtb wtbVar2 = this.e;
        return (wtbVar2.getAlpha() * wtbVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ktb ktbVar = this.b;
        if (ktbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            zk5 zk5Var = this.a;
            int measuredHeight = zk5Var.getMeasuredHeight();
            zk5Var.layout(0, 0, i6, measuredHeight);
            i5 = ktbVar.getMeasuredHeight() + measuredHeight;
            ktbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        ktb ktbVar2 = this.c;
        int measuredHeight2 = ktbVar2.getMeasuredHeight() + i5;
        ktbVar2.layout(0, i5, i7, measuredHeight2);
        wtb wtbVar = this.d;
        wtbVar.layout(0, measuredHeight2, i7, wtbVar.getMeasuredHeight() + measuredHeight2);
        wtb wtbVar2 = this.e;
        wtbVar2.layout(0, measuredHeight2, i7, wtbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        wtb wtbVar;
        wtb wtbVar2;
        float measuredHeight;
        zk5 zk5Var = this.a;
        int i3 = this.w;
        zk5Var.measure(i, i3);
        ktb ktbVar = this.b;
        ktbVar.measure(i, i3);
        ktb ktbVar2 = this.c;
        ktbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (ktbVar.getVisibility() == 0) {
            measuredHeight = (ktbVar2.getMeasuredHeight() * this.s) + ktbVar.getMeasuredHeight() + zk5Var.getMeasuredHeight();
        } else {
            measuredHeight = ktbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + bm.X1(this.s, wtbVar.getMeasuredHeight(), wtbVar2.getMeasuredHeight())), 1073741824));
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
        ktb ktbVar = this.b;
        ktbVar.setChecked(z);
        ktbVar.setDivider(this.f);
        boolean z2 = this.h;
        ktb ktbVar2 = this.c;
        ktbVar2.setChecked(z2);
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
        this.r.setInterpolator(t63.f);
        this.r.addUpdateListener(new gc4(this, (byte) 28));
        this.r.addListener(new cx4(this, (byte) 15));
        ktbVar2.setVisibility(0);
        this.r.start();
    }
}
