package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class u06 extends LinearLayout {
    public final pj5 a;
    public final hsb b;
    public final hsb c;
    public final tsb d;
    public final tsb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public u06(Context context, TLRPC.Chat chat) {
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
        pj5 pj5Var = new pj5(context, 20);
        this.a = pj5Var;
        pj5Var.setText(ag6.M0(2131752258, null));
        jwb.h(lvb.d6, null, pj5Var);
        addView(pj5Var);
        hsb hsbVar = new hsb(context, 20);
        this.b = hsbVar;
        String M0 = ag6.M0(2131752257, null);
        boolean z3 = this.f;
        hsbVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        hsbVar.setEnabled(z);
        hsbVar.setOnClickListener(new View.OnClickListener(this) {
            public final u06 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u06 u06Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = u06Var.f;
                        boolean z5 = !z4;
                        if (u06Var.b(z5, new t06(u06Var, u06Var.h, z4, (byte) 0))) {
                            u06Var.setJoinRequest(false);
                            u06Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = u06Var.h;
                        boolean z7 = !z6;
                        if (u06Var.a(z7, new s06(u06Var, z6, (byte) 0))) {
                            u06Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(hsbVar);
        hsb hsbVar2 = new hsb(context, 20);
        this.c = hsbVar2;
        hsbVar2.f(ag6.M0(2131752262, null), this.h, false);
        hsbVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        hsbVar2.setEnabled(z2);
        hsbVar2.setOnClickListener(new View.OnClickListener(this) {
            public final u06 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u06 u06Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = u06Var.f;
                        boolean z5 = !z4;
                        if (u06Var.b(z5, new t06(u06Var, u06Var.h, z4, (byte) 0))) {
                            u06Var.setJoinRequest(false);
                            u06Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = u06Var.h;
                        boolean z7 = !z6;
                        if (u06Var.a(z7, new s06(u06Var, z6, (byte) 0))) {
                            u06Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(hsbVar2);
        tsb tsbVar = new tsb(12, null, context);
        this.d = tsbVar;
        tsbVar.setText(ag6.M0(2131752256, null));
        addView(tsbVar);
        tsb tsbVar2 = new tsb(12, null, context);
        this.e = tsbVar2;
        tsbVar2.setText(ag6.M0(2131752261, null));
        addView(tsbVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        hsbVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, s06 s06Var);

    public boolean b(boolean z, t06 t06Var) {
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
        hsb hsbVar = this.c;
        hsbVar.setAlpha(f);
        float f2 = 1.0f - f;
        hsbVar.setTranslationY((-pl.M(16.0f)) * f2);
        hsbVar.setScaleY(1.0f - (0.1f * f2));
        if (hsbVar.getMeasuredHeight() <= 0) {
            measuredHeight = pl.M(50.0f);
        } else {
            measuredHeight = hsbVar.getMeasuredHeight();
        }
        tsb tsbVar = this.d;
        tsbVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        tsbVar.setTranslationY(((-pl.M(4.0f)) * f) + f3);
        tsb tsbVar2 = this.e;
        tsbVar2.setAlpha(f);
        tsbVar2.setTranslationY((pl.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        tsb tsbVar = this.d;
        float alpha = tsbVar.getAlpha() * tsbVar.getHeight();
        tsb tsbVar2 = this.e;
        return (tsbVar2.getAlpha() * tsbVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        hsb hsbVar = this.b;
        if (hsbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            pj5 pj5Var = this.a;
            int measuredHeight = pj5Var.getMeasuredHeight();
            pj5Var.layout(0, 0, i6, measuredHeight);
            i5 = hsbVar.getMeasuredHeight() + measuredHeight;
            hsbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        hsb hsbVar2 = this.c;
        int measuredHeight2 = hsbVar2.getMeasuredHeight() + i5;
        hsbVar2.layout(0, i5, i7, measuredHeight2);
        tsb tsbVar = this.d;
        tsbVar.layout(0, measuredHeight2, i7, tsbVar.getMeasuredHeight() + measuredHeight2);
        tsb tsbVar2 = this.e;
        tsbVar2.layout(0, measuredHeight2, i7, tsbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tsb tsbVar;
        tsb tsbVar2;
        float measuredHeight;
        pj5 pj5Var = this.a;
        int i3 = this.w;
        pj5Var.measure(i, i3);
        hsb hsbVar = this.b;
        hsbVar.measure(i, i3);
        hsb hsbVar2 = this.c;
        hsbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (hsbVar.getVisibility() == 0) {
            measuredHeight = (hsbVar2.getMeasuredHeight() * this.s) + hsbVar.getMeasuredHeight() + pj5Var.getMeasuredHeight();
        } else {
            measuredHeight = hsbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + pl.W1(this.s, tsbVar.getMeasuredHeight(), tsbVar2.getMeasuredHeight())), 1073741824));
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
        hsb hsbVar = this.b;
        hsbVar.setChecked(z);
        hsbVar.setDivider(this.f);
        boolean z2 = this.h;
        hsb hsbVar2 = this.c;
        hsbVar2.setChecked(z2);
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
        this.r.setInterpolator(j63.f);
        this.r.addUpdateListener(new zb4(this, (byte) 24));
        this.r.addListener(new sw4(this, (byte) 13));
        hsbVar2.setVisibility(0);
        this.r.start();
    }
}
