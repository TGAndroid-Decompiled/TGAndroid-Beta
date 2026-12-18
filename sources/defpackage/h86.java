package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class h86 extends LinearLayout {
    public final qq5 a;
    public final f3c b;
    public final f3c c;
    public final r3c d;
    public final r3c e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public h86(Context context, TLRPC.Chat chat) {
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
        qq5 qq5Var = new qq5(context, 20);
        this.a = qq5Var;
        qq5Var.setText(on6.M0(2131752260, null));
        m7c.h(j6c.X5, null, qq5Var);
        addView(qq5Var);
        f3c f3cVar = new f3c(context, 20);
        this.b = f3cVar;
        String M0 = on6.M0(2131752259, null);
        boolean z3 = this.f;
        f3cVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        f3cVar.setEnabled(z);
        f3cVar.setOnClickListener(new View.OnClickListener(this) {
            public final h86 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h86 h86Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = h86Var.f;
                        boolean z5 = !z4;
                        if (h86Var.b(z5, new g86(h86Var, h86Var.h, z4, (byte) 0))) {
                            h86Var.setJoinRequest(false);
                            h86Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = h86Var.h;
                        boolean z7 = !z6;
                        if (h86Var.a(z7, new f86(h86Var, z6, (byte) 0))) {
                            h86Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(f3cVar);
        f3c f3cVar2 = new f3c(context, 20);
        this.c = f3cVar2;
        f3cVar2.f(on6.M0(2131752264, null), this.h, false);
        f3cVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        f3cVar2.setEnabled(z2);
        f3cVar2.setOnClickListener(new View.OnClickListener(this) {
            public final h86 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h86 h86Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = h86Var.f;
                        boolean z5 = !z4;
                        if (h86Var.b(z5, new g86(h86Var, h86Var.h, z4, (byte) 0))) {
                            h86Var.setJoinRequest(false);
                            h86Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = h86Var.h;
                        boolean z7 = !z6;
                        if (h86Var.a(z7, new f86(h86Var, z6, (byte) 0))) {
                            h86Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(f3cVar2);
        r3c r3cVar = new r3c(12, null, context);
        this.d = r3cVar;
        r3cVar.setText(on6.M0(2131752258, null));
        addView(r3cVar);
        r3c r3cVar2 = new r3c(12, null, context);
        this.e = r3cVar2;
        r3cVar2.setText(on6.M0(2131752263, null));
        addView(r3cVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        f3cVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, f86 f86Var);

    public boolean b(boolean z, g86 g86Var) {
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
        f3c f3cVar = this.c;
        f3cVar.setAlpha(f);
        float f2 = 1.0f - f;
        f3cVar.setTranslationY((-cm.M(16.0f)) * f2);
        f3cVar.setScaleY(1.0f - (0.1f * f2));
        if (f3cVar.getMeasuredHeight() <= 0) {
            measuredHeight = cm.M(50.0f);
        } else {
            measuredHeight = f3cVar.getMeasuredHeight();
        }
        r3c r3cVar = this.d;
        r3cVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        r3cVar.setTranslationY(((-cm.M(4.0f)) * f) + f3);
        r3c r3cVar2 = this.e;
        r3cVar2.setAlpha(f);
        r3cVar2.setTranslationY((cm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        r3c r3cVar = this.d;
        float alpha = r3cVar.getAlpha() * r3cVar.getHeight();
        r3c r3cVar2 = this.e;
        return (r3cVar2.getAlpha() * r3cVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        f3c f3cVar = this.b;
        if (f3cVar.getVisibility() == 0) {
            int i6 = i3 - i;
            qq5 qq5Var = this.a;
            int measuredHeight = qq5Var.getMeasuredHeight();
            qq5Var.layout(0, 0, i6, measuredHeight);
            i5 = f3cVar.getMeasuredHeight() + measuredHeight;
            f3cVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        f3c f3cVar2 = this.c;
        int measuredHeight2 = f3cVar2.getMeasuredHeight() + i5;
        f3cVar2.layout(0, i5, i7, measuredHeight2);
        r3c r3cVar = this.d;
        r3cVar.layout(0, measuredHeight2, i7, r3cVar.getMeasuredHeight() + measuredHeight2);
        r3c r3cVar2 = this.e;
        r3cVar2.layout(0, measuredHeight2, i7, r3cVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        r3c r3cVar;
        r3c r3cVar2;
        float measuredHeight;
        qq5 qq5Var = this.a;
        int i3 = this.w;
        qq5Var.measure(i, i3);
        f3c f3cVar = this.b;
        f3cVar.measure(i, i3);
        f3c f3cVar2 = this.c;
        f3cVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (f3cVar.getVisibility() == 0) {
            measuredHeight = (f3cVar2.getMeasuredHeight() * this.s) + f3cVar.getMeasuredHeight() + qq5Var.getMeasuredHeight();
        } else {
            measuredHeight = f3cVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + cm.X1(this.s, r3cVar.getMeasuredHeight(), r3cVar2.getMeasuredHeight())), 1073741824));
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
        f3c f3cVar = this.b;
        f3cVar.setChecked(z);
        f3cVar.setDivider(this.f);
        boolean z2 = this.h;
        f3c f3cVar2 = this.c;
        f3cVar2.setChecked(z2);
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
        this.r.setInterpolator(i83.f);
        this.r.addUpdateListener(new kg4(this, (byte) 27));
        this.r.addListener(new g15(this, (byte) 16));
        f3cVar2.setVisibility(0);
        this.r.start();
    }
}
