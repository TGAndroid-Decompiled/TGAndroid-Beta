package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class n36 extends LinearLayout {
    public final jm5 a;
    public final kxb b;
    public final kxb c;
    public final wxb d;
    public final wxb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public n36(Context context, TLRPC.Chat chat) {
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
        jm5 jm5Var = new jm5(context, 20);
        this.a = jm5Var;
        jm5Var.setText(wi6.M0(2131752257, null));
        r1c.h(p0c.X5, null, jm5Var);
        addView(jm5Var);
        kxb kxbVar = new kxb(context, 20);
        this.b = kxbVar;
        String M0 = wi6.M0(2131752256, null);
        boolean z3 = this.f;
        kxbVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        kxbVar.setEnabled(z);
        kxbVar.setOnClickListener(new View.OnClickListener(this) {
            public final n36 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n36 n36Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = n36Var.f;
                        boolean z5 = !z4;
                        if (n36Var.b(z5, new m36(n36Var, n36Var.h, z4, (byte) 0))) {
                            n36Var.setJoinRequest(false);
                            n36Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = n36Var.h;
                        boolean z7 = !z6;
                        if (n36Var.a(z7, new l36(n36Var, z6, (byte) 0))) {
                            n36Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(kxbVar);
        kxb kxbVar2 = new kxb(context, 20);
        this.c = kxbVar2;
        kxbVar2.f(wi6.M0(2131752261, null), this.h, false);
        kxbVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        kxbVar2.setEnabled(z2);
        kxbVar2.setOnClickListener(new View.OnClickListener(this) {
            public final n36 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n36 n36Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = n36Var.f;
                        boolean z5 = !z4;
                        if (n36Var.b(z5, new m36(n36Var, n36Var.h, z4, (byte) 0))) {
                            n36Var.setJoinRequest(false);
                            n36Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = n36Var.h;
                        boolean z7 = !z6;
                        if (n36Var.a(z7, new l36(n36Var, z6, (byte) 0))) {
                            n36Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(kxbVar2);
        wxb wxbVar = new wxb(12, null, context);
        this.d = wxbVar;
        wxbVar.setText(wi6.M0(2131752255, null));
        addView(wxbVar);
        wxb wxbVar2 = new wxb(12, null, context);
        this.e = wxbVar2;
        wxbVar2.setText(wi6.M0(2131752260, null));
        addView(wxbVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        kxbVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, l36 l36Var);

    public boolean b(boolean z, m36 m36Var) {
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
        kxb kxbVar = this.c;
        kxbVar.setAlpha(f);
        float f2 = 1.0f - f;
        kxbVar.setTranslationY((-bm.M(16.0f)) * f2);
        kxbVar.setScaleY(1.0f - (0.1f * f2));
        if (kxbVar.getMeasuredHeight() <= 0) {
            measuredHeight = bm.M(50.0f);
        } else {
            measuredHeight = kxbVar.getMeasuredHeight();
        }
        wxb wxbVar = this.d;
        wxbVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        wxbVar.setTranslationY(((-bm.M(4.0f)) * f) + f3);
        wxb wxbVar2 = this.e;
        wxbVar2.setAlpha(f);
        wxbVar2.setTranslationY((bm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        wxb wxbVar = this.d;
        float alpha = wxbVar.getAlpha() * wxbVar.getHeight();
        wxb wxbVar2 = this.e;
        return (wxbVar2.getAlpha() * wxbVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        kxb kxbVar = this.b;
        if (kxbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            jm5 jm5Var = this.a;
            int measuredHeight = jm5Var.getMeasuredHeight();
            jm5Var.layout(0, 0, i6, measuredHeight);
            i5 = kxbVar.getMeasuredHeight() + measuredHeight;
            kxbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        kxb kxbVar2 = this.c;
        int measuredHeight2 = kxbVar2.getMeasuredHeight() + i5;
        kxbVar2.layout(0, i5, i7, measuredHeight2);
        wxb wxbVar = this.d;
        wxbVar.layout(0, measuredHeight2, i7, wxbVar.getMeasuredHeight() + measuredHeight2);
        wxb wxbVar2 = this.e;
        wxbVar2.layout(0, measuredHeight2, i7, wxbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        wxb wxbVar;
        wxb wxbVar2;
        float measuredHeight;
        jm5 jm5Var = this.a;
        int i3 = this.w;
        jm5Var.measure(i, i3);
        kxb kxbVar = this.b;
        kxbVar.measure(i, i3);
        kxb kxbVar2 = this.c;
        kxbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (kxbVar.getVisibility() == 0) {
            measuredHeight = (kxbVar2.getMeasuredHeight() * this.s) + kxbVar.getMeasuredHeight() + jm5Var.getMeasuredHeight();
        } else {
            measuredHeight = kxbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + bm.Y1(this.s, wxbVar.getMeasuredHeight(), wxbVar2.getMeasuredHeight())), 1073741824));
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
        kxb kxbVar = this.b;
        kxbVar.setChecked(z);
        kxbVar.setDivider(this.f);
        boolean z2 = this.h;
        kxb kxbVar2 = this.c;
        kxbVar2.setChecked(z2);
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
        this.r.setInterpolator(a73.f);
        this.r.addUpdateListener(new kd4(this, (byte) 26));
        this.r.addListener(new xx4(this, (byte) 16));
        kxbVar2.setVisibility(0);
        this.r.start();
    }
}
