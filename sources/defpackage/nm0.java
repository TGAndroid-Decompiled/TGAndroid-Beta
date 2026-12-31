package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.a;
public final class nm0 extends FrameLayout implements ss7, tue {
    public boolean H;
    public int I;
    public int J;
    public TextView a;
    public TextView b;
    public ke c;
    public ke d;
    public f79 e;
    public ScrollView f;
    public AnimatorSet h;
    public ljd n;
    public String r;
    public int s;
    public int w;
    public GradientDrawable x;
    public GradientDrawable y;

    public final void a(boolean z) {
        ke keVar = this.d;
        TextView textView = this.b;
        ke keVar2 = this.c;
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.h = new AnimatorSet();
        Property property = View.ALPHA;
        Property property2 = View.SCALE_Y;
        Property property3 = View.SCALE_X;
        if (z) {
            keVar2.setVisibility(0);
            keVar.setEnabled(false);
            this.h.playTogether(ObjectAnimator.ofFloat(textView, property3, 0.1f), ObjectAnimator.ofFloat(textView, property2, 0.1f), ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(keVar2, property3, 1.0f), ObjectAnimator.ofFloat(keVar2, property2, 1.0f), ObjectAnimator.ofFloat(keVar2, property, 1.0f));
        } else {
            textView.setVisibility(0);
            keVar.setEnabled(true);
            this.h.playTogether(ObjectAnimator.ofFloat(keVar2, property3, 0.1f), ObjectAnimator.ofFloat(keVar2, property2, 0.1f), ObjectAnimator.ofFloat(keVar2, property, 0.0f), ObjectAnimator.ofFloat(textView, property3, 1.0f), ObjectAnimator.ofFloat(textView, property2, 1.0f), ObjectAnimator.ofFloat(textView, property, 1.0f));
        }
        this.h.addListener(new a8(this, z, (byte) 5));
        this.h.setDuration(150L);
        this.h.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.a2) {
            String str = (String) objArr[0];
            String str2 = this.r;
            if (str2 != null && str2.equals(str)) {
                a(false);
                a.a.u((Activity) getContext(), this.n.document);
            }
        } else if (i == ws7.b2) {
            String str3 = (String) objArr[0];
            String str4 = this.r;
            if (str4 != null && str4.equals(str3)) {
                a(false);
            }
        } else if (i == ws7.Z1) {
            String str5 = (String) objArr[0];
            String str6 = this.r;
            if (str6 != null && str6.equals(str5)) {
                this.e.e(true, Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue())));
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        GradientDrawable gradientDrawable = this.x;
        ScrollView scrollView = this.f;
        gradientDrawable.setBounds(scrollView.getLeft(), scrollView.getTop(), scrollView.getRight(), pm.M(16.0f) + scrollView.getTop());
        gradientDrawable.draw(canvas);
        GradientDrawable gradientDrawable2 = this.y;
        gradientDrawable2.setBounds(scrollView.getLeft(), scrollView.getBottom() - pm.M(18.0f), scrollView.getRight(), scrollView.getBottom());
        gradientDrawable2.draw(canvas);
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            ws7.f(this.s).n(this, ws7.a2);
            ws7.f(this.s).n(this, ws7.b2);
            ws7.f(this.s).n(this, ws7.Z1);
        }
    }

    @Override
    public final void updateColors() {
        boolean z;
        boolean z2;
        GradientDrawable gradientDrawable = this.y;
        GradientDrawable gradientDrawable2 = this.x;
        try {
            int v0 = ave.v0(null, ave.X5, false);
            if (!this.H || v0 != this.I) {
                this.I = v0;
                if (gradientDrawable2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    gradientDrawable2.setColors(new int[]{v0, 0});
                }
                if (gradientDrawable != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    gradientDrawable.setColors(new int[]{v0, 0});
                }
            }
            int v02 = ave.v0(null, ave.m8, false);
            ScrollView scrollView = this.f;
            if (scrollView != null && (!this.H || v02 != this.J)) {
                this.J = v02;
                pm.z3(scrollView, v02);
            }
            this.H = true;
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
