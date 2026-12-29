package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class l36 extends LinearLayout {
    public final bm5 a;
    public final tie b;
    public final tie c;
    public final fje d;
    public final fje e;
    public boolean f;
    public boolean h;
    public bxb n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public l36(Context context, bxb bxbVar) {
        super(context);
        boolean z;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = bxbVar;
        this.f = bxbVar.join_to_send;
        this.h = bxbVar.join_request;
        setOrientation(1);
        bm5 bm5Var = new bm5(context, 20);
        this.a = bm5Var;
        bm5Var.setText(fj6.M0(2131752225, null));
        ane.h(yle.X5, null, bm5Var);
        addView(bm5Var);
        tie tieVar = new tie(context, 20);
        this.b = tieVar;
        String M0 = fj6.M0(2131752224, null);
        boolean z3 = this.f;
        tieVar.f(M0, z3, z3);
        if (!bxbVar.creator && ((tL_chatAdminRights2 = bxbVar.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        tieVar.setEnabled(z);
        tieVar.setOnClickListener(new View.OnClickListener(this) {
            public final l36 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l36 l36Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = l36Var.f;
                        boolean z5 = !z4;
                        if (l36Var.b(z5, new k36(l36Var, l36Var.h, z4, (byte) 0))) {
                            l36Var.setJoinRequest(false);
                            l36Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = l36Var.h;
                        boolean z7 = !z6;
                        if (l36Var.a(z7, new j36(l36Var, z6, (byte) 0))) {
                            l36Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(tieVar);
        tie tieVar2 = new tie(context, 20);
        this.c = tieVar2;
        tieVar2.f(fj6.M0(2131752229, null), this.h, false);
        tieVar2.setPivotY(0.0f);
        if (!bxbVar.creator && ((tL_chatAdminRights = bxbVar.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        tieVar2.setEnabled(z2);
        tieVar2.setOnClickListener(new View.OnClickListener(this) {
            public final l36 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l36 l36Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = l36Var.f;
                        boolean z5 = !z4;
                        if (l36Var.b(z5, new k36(l36Var, l36Var.h, z4, (byte) 0))) {
                            l36Var.setJoinRequest(false);
                            l36Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = l36Var.h;
                        boolean z7 = !z6;
                        if (l36Var.a(z7, new j36(l36Var, z6, (byte) 0))) {
                            l36Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(tieVar2);
        fje fjeVar = new fje(12, null, context);
        this.d = fjeVar;
        fjeVar.setText(fj6.M0(2131752223, null));
        addView(fjeVar);
        fje fjeVar2 = new fje(12, null, context);
        this.e = fjeVar2;
        fjeVar2.setText(fj6.M0(2131752228, null));
        addView(fjeVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        tieVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, j36 j36Var);

    public boolean b(boolean z, k36 k36Var) {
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
        tie tieVar = this.c;
        tieVar.setAlpha(f);
        float f2 = 1.0f - f;
        tieVar.setTranslationY((-nm.M(16.0f)) * f2);
        tieVar.setScaleY(1.0f - (0.1f * f2));
        if (tieVar.getMeasuredHeight() <= 0) {
            measuredHeight = nm.M(50.0f);
        } else {
            measuredHeight = tieVar.getMeasuredHeight();
        }
        fje fjeVar = this.d;
        fjeVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        fjeVar.setTranslationY(((-nm.M(4.0f)) * f) + f3);
        fje fjeVar2 = this.e;
        fjeVar2.setAlpha(f);
        fjeVar2.setTranslationY((nm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        fje fjeVar = this.d;
        float alpha = fjeVar.getAlpha() * fjeVar.getHeight();
        fje fjeVar2 = this.e;
        return (fjeVar2.getAlpha() * fjeVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        tie tieVar = this.b;
        if (tieVar.getVisibility() == 0) {
            int i6 = i3 - i;
            bm5 bm5Var = this.a;
            int measuredHeight = bm5Var.getMeasuredHeight();
            bm5Var.layout(0, 0, i6, measuredHeight);
            i5 = tieVar.getMeasuredHeight() + measuredHeight;
            tieVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        tie tieVar2 = this.c;
        int measuredHeight2 = tieVar2.getMeasuredHeight() + i5;
        tieVar2.layout(0, i5, i7, measuredHeight2);
        fje fjeVar = this.d;
        fjeVar.layout(0, measuredHeight2, i7, fjeVar.getMeasuredHeight() + measuredHeight2);
        fje fjeVar2 = this.e;
        fjeVar2.layout(0, measuredHeight2, i7, fjeVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        fje fjeVar;
        fje fjeVar2;
        float measuredHeight;
        bm5 bm5Var = this.a;
        int i3 = this.w;
        bm5Var.measure(i, i3);
        tie tieVar = this.b;
        tieVar.measure(i, i3);
        tie tieVar2 = this.c;
        tieVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (tieVar.getVisibility() == 0) {
            measuredHeight = (tieVar2.getMeasuredHeight() * this.s) + tieVar.getMeasuredHeight() + bm5Var.getMeasuredHeight();
        } else {
            measuredHeight = tieVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + nm.Y1(this.s, fjeVar.getMeasuredHeight(), fjeVar2.getMeasuredHeight())), 1073741824));
    }

    public void setChat(bxb bxbVar) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.n = bxbVar;
        boolean z2 = true;
        if (!bxbVar.creator && ((tL_chatAdminRights2 = bxbVar.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        this.b.setEnabled(z);
        bxb bxbVar2 = this.n;
        if (!bxbVar2.creator && ((tL_chatAdminRights = bxbVar2.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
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
        tie tieVar = this.b;
        tieVar.setChecked(z);
        tieVar.setDivider(this.f);
        boolean z2 = this.h;
        tie tieVar2 = this.c;
        tieVar2.setChecked(z2);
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
        this.r.setInterpolator(i63.f);
        this.r.addUpdateListener(new od4(this, (byte) 29));
        this.r.addListener(new ui4(this, (byte) 19));
        tieVar2.setVisibility(0);
        this.r.start();
    }
}
