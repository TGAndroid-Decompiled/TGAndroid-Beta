package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;
public class r5b extends FrameLayout implements ss7 {
    public final o6a H;
    public boolean I;
    public int J;
    public int K;
    public ValueAnimator L;
    public float M;
    public boolean N;
    public final nve a;
    public final wf0 b;
    public final RadialProgressView c;
    public final ysa d;
    public final aa6 e;
    public final k61 f;
    public boolean h;
    public final wue n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public r5b(Context context, View view, int i, wue wueVar) {
        super(context);
        this.x = zhf.w0;
        this.H = new o6a(this, (byte) 8);
        this.K = ave.W6;
        this.n = wueVar;
        this.s = view;
        this.r = i;
        nve nveVar = new nve((byte) 21, context, this);
        this.a = nveVar;
        nveVar.setOrientation(1);
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        wf0Var.setOnClickListener(new nea(this, (byte) 16));
        ysa ysaVar = new ysa(context);
        this.d = ysaVar;
        ysaVar.setTypeface(pm.o());
        int i2 = ave.A6;
        ysaVar.setTag(Integer.valueOf(i2));
        bwe.X(ysaVar, i2, wueVar);
        ysaVar.setTextSize(1, 20.0f);
        ysaVar.setGravity(17);
        aa6 aa6Var = new aa6(context, null);
        this.e = aa6Var;
        int i3 = ave.s6;
        aa6Var.setTag(Integer.valueOf(i3));
        bwe.X(aa6Var, i3, wueVar);
        bwe.G(aa6Var, ave.D6, wueVar);
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setGravity(17);
        k61 i4 = loa.i(24, wueVar, context, true);
        this.f = i4;
        i4.setVisibility(8);
        nveVar.addView(wf0Var, g2i.r(117, 117, 1));
        nveVar.addView(ysaVar, g2i.t(-2, -2, 1, 0, 12, 0, 0));
        nveVar.addView(aa6Var, g2i.t(-2, -2, 1, 0, 8, 0, 0));
        nveVar.addView(i4, g2i.t(-1, 48, 1, 28, 16, 28, 0));
        addView(nveVar, g2i.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, wueVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, g2i.e(-2, -2, 17));
        }
    }

    public void a() {
        invalidate();
    }

    public final void b(int i, boolean z) {
        if (this.w != i) {
            int i2 = 0;
            if (getVisibility() != 0) {
                z = false;
            }
            this.w = i;
            int i3 = -(i >> 1);
            if (i > 0) {
                i2 = pm.M(20.0f);
            }
            float f = i3 + i2;
            RadialProgressView radialProgressView = this.c;
            nve nveVar = this.a;
            if (z) {
                ViewPropertyAnimator translationY = nveVar.animate().translationY(f);
                t43 t43Var = t43.f;
                translationY.setInterpolator(t43Var).setDuration(250L);
                if (radialProgressView != null) {
                    radialProgressView.animate().translationY(f).setInterpolator(t43Var).setDuration(250L);
                    return;
                }
                return;
            }
            nveVar.setTranslationY(f);
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(f);
            }
        }
    }

    public final void c() {
        dpd dpdVar;
        int i;
        String str;
        int i2 = this.r;
        wf0 wf0Var = this.b;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                TLRPC.Document document = null;
                int i3 = this.x;
                if (i2 == 16) {
                    dpdVar = null;
                    document = cw6.e0(i3).W("👍");
                } else {
                    dpd r0 = cw6.e0(i3).r0("tg_placeholders_android");
                    if (r0 == null) {
                        r0 = cw6.e0(i3).p0("tg_placeholders_android");
                    }
                    if (r0 != null && (i = this.r) >= 0 && i < r0.documents.size()) {
                        document = r0.documents.get(this.r);
                    }
                    dpdVar = r0;
                }
                if (!a3i.e(3)) {
                    str = "130_130_firstframe";
                } else {
                    str = "130_130";
                }
                if (document != null) {
                    ijb d = lr3.d(document.thumbs, this.K, 0.2f, false);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    wf0Var.o(tq5.c(document), str, "tgs", d, dpdVar);
                    int i4 = this.r;
                    if (i4 != 9 && i4 != 0) {
                        wf0Var.getImageReceiver().L(2);
                        return;
                    } else {
                        wf0Var.getImageReceiver().L(1);
                        return;
                    }
                }
                cw6 e0 = cw6.e0(i3);
                if (dpdVar != null) {
                    z = false;
                }
                e0.f1("tg_placeholders_android", false, z);
                wf0Var.getImageReceiver().f();
                return;
            }
        }
        wf0Var.setImageDrawable(new a79(2131624332, pm.M(130.0f), pm.M(130.0f)));
    }

    public final void d(int i, boolean z) {
        boolean z2;
        float f;
        float f2;
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.N != z2) {
            this.N = z2;
            setEnabled(z2);
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            if (!z) {
                if (z2) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                this.M = f2;
                a();
            } else {
                float f3 = this.M;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
                this.L = ofFloat;
                ofFloat.setDuration(480L);
                this.L.setInterpolator(t43.h);
                this.L.addUpdateListener(new f2a(this, (byte) 25));
                this.L.start();
            }
        }
        int visibility = getVisibility();
        wf0 wf0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        nve nveVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                nveVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                nveVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new q5b(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
                } else {
                    radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                }
                wf0Var.getImageReceiver().u0(false);
            }
        }
        super.setVisibility(i);
        if (getVisibility() == 0) {
            c();
            return;
        }
        this.J = 0;
        nveVar.setAlpha(0.0f);
        nveVar.setScaleX(0.8f);
        nveVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new q5b(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
        } else {
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.5f);
            radialProgressView.setScaleY(0.5f);
        }
        wf0Var.getImageReceiver().v0();
        wf0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                nve nveVar = this.a;
                if (z2) {
                    if (z) {
                        nveVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.H.run();
                        return;
                    }
                    nveVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new q5b(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().u0(false);
                } else if (z) {
                    nveVar.animate().cancel();
                    nveVar.setAlpha(0.0f);
                    nveVar.setScaleX(0.8f);
                    nveVar.setScaleY(0.8f);
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.setAlpha(1.0f);
                        view.setVisibility(0);
                        return;
                    }
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setScaleX(1.0f);
                    radialProgressView.setScaleY(1.0f);
                } else {
                    nveVar.animate().cancel();
                    nveVar.setAlpha(1.0f);
                    nveVar.setScaleX(1.0f);
                    nveVar.setScaleY(1.0f);
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.setVisibility(8);
                        return;
                    }
                    radialProgressView.setAlpha(0.0f);
                    radialProgressView.setScaleX(0.5f);
                    radialProgressView.setScaleY(0.5f);
                }
            }
        }
    }

    public float getVisibilityFactor() {
        return this.M;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            c();
        }
        ws7.f(this.x).b(this, ws7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.x).n(this, ws7.A0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.I || this.y) && (i5 = this.J) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.J - getMeasuredHeight()) / 2.0f;
            nve nveVar = this.a;
            nveVar.setTranslationY(nveVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                nveVar.animate().translationY(0.0f).setInterpolator(t43.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(t43.f).setDuration(250L);
                }
            }
        }
        this.J = getMeasuredHeight();
    }

    public void setAnimateLayoutChange(boolean z) {
        this.I = z;
    }

    public void setPreventMoving(boolean z) {
        this.y = z;
        if (!z) {
            this.a.setTranslationY(0.0f);
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(0.0f);
            }
        }
    }

    public void setStickerType(int i) {
        if (this.r != i) {
            this.r = i;
            c();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        int i = 0;
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (Character.isWhitespace(charSequence.charAt(i2))) {
                i++;
            }
        }
        if (i > 4 && charSequence.length() > 20) {
            int length = charSequence.length() >> 1;
            int i3 = 0;
            int i4 = -1;
            for (int i5 = 0; i5 < charSequence.length(); i5++) {
                if (Character.isWhitespace(charSequence.charAt(i5))) {
                    int abs = Math.abs(length - i5);
                    if (i4 == -1 || abs < i3) {
                        i4 = i5;
                        i3 = abs;
                    }
                }
            }
            if (i4 > 0) {
                charSequence = ((Object) charSequence.subSequence(0, i4)) + "\n" + ((Object) charSequence.subSequence(i4 + 1, charSequence.length()));
            }
        }
        this.e.setText(charSequence);
    }

    @Override
    public void setVisibility(int i) {
        d(i, true);
    }

    public r5b(Context context) {
        this(context, null, 1, null);
    }
}
