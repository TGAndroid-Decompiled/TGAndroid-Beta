package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class h96 extends LinearLayout {
    public final or5 a;
    public final lod b;
    public final lod c;
    public final xod d;
    public final xod e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public h96(Context context, TLRPC.Chat chat) {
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
        or5 or5Var = new or5(context, 20);
        this.a = or5Var;
        or5Var.setText(qo6.M0(2131752225, null));
        qsd.h(ord.X5, null, or5Var);
        addView(or5Var);
        lod lodVar = new lod(context, 20);
        this.b = lodVar;
        String M0 = qo6.M0(2131752224, null);
        boolean z3 = this.f;
        lodVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        lodVar.setEnabled(z);
        lodVar.setOnClickListener(new View.OnClickListener(this) {
            public final h96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h96 h96Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = h96Var.f;
                        boolean z5 = !z4;
                        if (h96Var.b(z5, new g96(h96Var, h96Var.h, z4, (byte) 0))) {
                            h96Var.setJoinRequest(false);
                            h96Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = h96Var.h;
                        boolean z7 = !z6;
                        if (h96Var.a(z7, new f96(h96Var, z6, (byte) 0))) {
                            h96Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(lodVar);
        lod lodVar2 = new lod(context, 20);
        this.c = lodVar2;
        lodVar2.f(qo6.M0(2131752229, null), this.h, false);
        lodVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        lodVar2.setEnabled(z2);
        lodVar2.setOnClickListener(new View.OnClickListener(this) {
            public final h96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h96 h96Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = h96Var.f;
                        boolean z5 = !z4;
                        if (h96Var.b(z5, new g96(h96Var, h96Var.h, z4, (byte) 0))) {
                            h96Var.setJoinRequest(false);
                            h96Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = h96Var.h;
                        boolean z7 = !z6;
                        if (h96Var.a(z7, new f96(h96Var, z6, (byte) 0))) {
                            h96Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(lodVar2);
        xod xodVar = new xod(12, null, context);
        this.d = xodVar;
        xodVar.setText(qo6.M0(2131752223, null));
        addView(xodVar);
        xod xodVar2 = new xod(12, null, context);
        this.e = xodVar2;
        xodVar2.setText(qo6.M0(2131752228, null));
        addView(xodVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        lodVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, f96 f96Var);

    public boolean b(boolean z, g96 g96Var) {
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
        lod lodVar = this.c;
        lodVar.setAlpha(f);
        float f2 = 1.0f - f;
        lodVar.setTranslationY((-an.M(16.0f)) * f2);
        lodVar.setScaleY(1.0f - (0.1f * f2));
        if (lodVar.getMeasuredHeight() <= 0) {
            measuredHeight = an.M(50.0f);
        } else {
            measuredHeight = lodVar.getMeasuredHeight();
        }
        xod xodVar = this.d;
        xodVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        xodVar.setTranslationY(((-an.M(4.0f)) * f) + f3);
        xod xodVar2 = this.e;
        xodVar2.setAlpha(f);
        xodVar2.setTranslationY((an.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        xod xodVar = this.d;
        float alpha = xodVar.getAlpha() * xodVar.getHeight();
        xod xodVar2 = this.e;
        return (xodVar2.getAlpha() * xodVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        lod lodVar = this.b;
        if (lodVar.getVisibility() == 0) {
            int i6 = i3 - i;
            or5 or5Var = this.a;
            int measuredHeight = or5Var.getMeasuredHeight();
            or5Var.layout(0, 0, i6, measuredHeight);
            i5 = lodVar.getMeasuredHeight() + measuredHeight;
            lodVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        lod lodVar2 = this.c;
        int measuredHeight2 = lodVar2.getMeasuredHeight() + i5;
        lodVar2.layout(0, i5, i7, measuredHeight2);
        xod xodVar = this.d;
        xodVar.layout(0, measuredHeight2, i7, xodVar.getMeasuredHeight() + measuredHeight2);
        xod xodVar2 = this.e;
        xodVar2.layout(0, measuredHeight2, i7, xodVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        xod xodVar;
        xod xodVar2;
        float measuredHeight;
        or5 or5Var = this.a;
        int i3 = this.w;
        or5Var.measure(i, i3);
        lod lodVar = this.b;
        lodVar.measure(i, i3);
        lod lodVar2 = this.c;
        lodVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (lodVar.getVisibility() == 0) {
            measuredHeight = (lodVar2.getMeasuredHeight() * this.s) + lodVar.getMeasuredHeight() + or5Var.getMeasuredHeight();
        } else {
            measuredHeight = lodVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + an.Y1(this.s, xodVar.getMeasuredHeight(), xodVar2.getMeasuredHeight())), 1073741824));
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
        lod lodVar = this.b;
        lodVar.setChecked(z);
        lodVar.setDivider(this.f);
        boolean z2 = this.h;
        lod lodVar2 = this.c;
        lodVar2.setChecked(z2);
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
        this.r.setInterpolator(d93.f);
        this.r.addUpdateListener(new gh4(this, (byte) 29));
        this.r.addListener(new jo4(this, (byte) 18));
        lodVar2.setVisibility(0);
        this.r.start();
    }
}
