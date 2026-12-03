package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class j06 extends LinearLayout {
    public final fj5 a;
    public final tqb b;
    public final tqb c;
    public final frb d;
    public final frb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public j06(Context context, TLRPC.Chat chat) {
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
        fj5 fj5Var = new fj5(context, 20);
        this.a = fj5Var;
        fj5Var.setText(of6.M0(2131752258, null));
        uub.h(wtb.d6, null, fj5Var);
        addView(fj5Var);
        tqb tqbVar = new tqb(context, 20);
        this.b = tqbVar;
        String M0 = of6.M0(2131752257, null);
        boolean z3 = this.f;
        tqbVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        tqbVar.setEnabled(z);
        tqbVar.setOnClickListener(new View.OnClickListener(this) {
            public final j06 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j06 j06Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = j06Var.f;
                        boolean z5 = !z4;
                        if (j06Var.b(z5, new i06(j06Var, j06Var.h, z4, (byte) 0))) {
                            j06Var.setJoinRequest(false);
                            j06Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = j06Var.h;
                        boolean z7 = !z6;
                        if (j06Var.a(z7, new h06(j06Var, z6, (byte) 0))) {
                            j06Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(tqbVar);
        tqb tqbVar2 = new tqb(context, 20);
        this.c = tqbVar2;
        tqbVar2.f(of6.M0(2131752262, null), this.h, false);
        tqbVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        tqbVar2.setEnabled(z2);
        tqbVar2.setOnClickListener(new View.OnClickListener(this) {
            public final j06 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j06 j06Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = j06Var.f;
                        boolean z5 = !z4;
                        if (j06Var.b(z5, new i06(j06Var, j06Var.h, z4, (byte) 0))) {
                            j06Var.setJoinRequest(false);
                            j06Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = j06Var.h;
                        boolean z7 = !z6;
                        if (j06Var.a(z7, new h06(j06Var, z6, (byte) 0))) {
                            j06Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(tqbVar2);
        frb frbVar = new frb(12, null, context);
        this.d = frbVar;
        frbVar.setText(of6.M0(2131752256, null));
        addView(frbVar);
        frb frbVar2 = new frb(12, null, context);
        this.e = frbVar2;
        frbVar2.setText(of6.M0(2131752261, null));
        addView(frbVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        tqbVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, h06 h06Var);

    public boolean b(boolean z, i06 i06Var) {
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
        tqb tqbVar = this.c;
        tqbVar.setAlpha(f);
        float f2 = 1.0f - f;
        tqbVar.setTranslationY((-ol.M(16.0f)) * f2);
        tqbVar.setScaleY(1.0f - (0.1f * f2));
        if (tqbVar.getMeasuredHeight() <= 0) {
            measuredHeight = ol.M(50.0f);
        } else {
            measuredHeight = tqbVar.getMeasuredHeight();
        }
        frb frbVar = this.d;
        frbVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        frbVar.setTranslationY(((-ol.M(4.0f)) * f) + f3);
        frb frbVar2 = this.e;
        frbVar2.setAlpha(f);
        frbVar2.setTranslationY((ol.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        frb frbVar = this.d;
        float alpha = frbVar.getAlpha() * frbVar.getHeight();
        frb frbVar2 = this.e;
        return (frbVar2.getAlpha() * frbVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        tqb tqbVar = this.b;
        if (tqbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            fj5 fj5Var = this.a;
            int measuredHeight = fj5Var.getMeasuredHeight();
            fj5Var.layout(0, 0, i6, measuredHeight);
            i5 = tqbVar.getMeasuredHeight() + measuredHeight;
            tqbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        tqb tqbVar2 = this.c;
        int measuredHeight2 = tqbVar2.getMeasuredHeight() + i5;
        tqbVar2.layout(0, i5, i7, measuredHeight2);
        frb frbVar = this.d;
        frbVar.layout(0, measuredHeight2, i7, frbVar.getMeasuredHeight() + measuredHeight2);
        frb frbVar2 = this.e;
        frbVar2.layout(0, measuredHeight2, i7, frbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        frb frbVar;
        frb frbVar2;
        float measuredHeight;
        fj5 fj5Var = this.a;
        int i3 = this.w;
        fj5Var.measure(i, i3);
        tqb tqbVar = this.b;
        tqbVar.measure(i, i3);
        tqb tqbVar2 = this.c;
        tqbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (tqbVar.getVisibility() == 0) {
            measuredHeight = (tqbVar2.getMeasuredHeight() * this.s) + tqbVar.getMeasuredHeight() + fj5Var.getMeasuredHeight();
        } else {
            measuredHeight = tqbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + ol.V1(this.s, frbVar.getMeasuredHeight(), frbVar2.getMeasuredHeight())), 1073741824));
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
        tqb tqbVar = this.b;
        tqbVar.setChecked(z);
        tqbVar.setDivider(this.f);
        boolean z2 = this.h;
        tqb tqbVar2 = this.c;
        tqbVar2.setChecked(z2);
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
        this.r.addUpdateListener(new xh4(this, (byte) 20));
        this.r.addListener(new zd5(this, (byte) 9));
        tqbVar2.setVisibility(0);
        this.r.start();
    }
}
