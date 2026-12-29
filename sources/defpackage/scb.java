package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;
public class scb extends FrameLayout implements ax7 {
    public final oca H;
    public boolean I;
    public int J;
    public int K;
    public ValueAnimator L;
    public float M;
    public boolean N;
    public final mme a;
    public final cg0 b;
    public final RadialProgressView c;
    public final qza d;
    public final od6 e;
    public final w61 f;
    public boolean h;
    public final ule n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public scb(Context context, View view, int i, ule uleVar) {
        super(context);
        this.x = t9f.w0;
        this.H = new oca(this, (byte) 8);
        this.K = yle.W6;
        this.n = uleVar;
        this.s = view;
        this.r = i;
        mme mmeVar = new mme((byte) 21, context, this);
        this.a = mmeVar;
        mmeVar.setOrientation(1);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setOnClickListener(new yka(this, (byte) 16));
        qza qzaVar = new qza(context);
        this.d = qzaVar;
        qzaVar.setTypeface(nm.o());
        int i2 = yle.A6;
        qzaVar.setTag(Integer.valueOf(i2));
        ane.X(qzaVar, i2, uleVar);
        qzaVar.setTextSize(1, 20.0f);
        qzaVar.setGravity(17);
        od6 od6Var = new od6(context, null);
        this.e = od6Var;
        int i3 = yle.s6;
        od6Var.setTag(Integer.valueOf(i3));
        ane.X(od6Var, i3, uleVar);
        ane.G(od6Var, yle.D6, uleVar);
        od6Var.setTextSize(1, 14.0f);
        od6Var.setGravity(17);
        w61 h = mob.h(24, uleVar, context, true);
        this.f = h;
        h.setVisibility(8);
        mmeVar.addView(cg0Var, euh.r(117, 117, 1));
        mmeVar.addView(qzaVar, euh.t(-2, -2, 1, 0, 12, 0, 0));
        mmeVar.addView(od6Var, euh.t(-2, -2, 1, 0, 8, 0, 0));
        mmeVar.addView(h, euh.t(-1, 48, 1, 28, 16, 28, 0));
        addView(mmeVar, euh.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, uleVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, euh.e(-2, -2, 17));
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
                i2 = nm.M(20.0f);
            }
            float f = i3 + i2;
            RadialProgressView radialProgressView = this.c;
            mme mmeVar = this.a;
            if (z) {
                ViewPropertyAnimator translationY = mmeVar.animate().translationY(f);
                i63 i63Var = i63.f;
                translationY.setInterpolator(i63Var).setDuration(250L);
                if (radialProgressView != null) {
                    radialProgressView.animate().translationY(f).setInterpolator(i63Var).setDuration(250L);
                    return;
                }
                return;
            }
            mmeVar.setTranslationY(f);
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(f);
            }
        }
    }

    public final void c() {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i;
        String str;
        int i2 = this.r;
        cg0 cg0Var = this.b;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                TLRPC.Document document = null;
                int i3 = this.x;
                if (i2 == 16) {
                    tL_messages_stickerSet = null;
                    document = zz6.e0(i3).W("👍");
                } else {
                    TLRPC.TL_messages_stickerSet r0 = zz6.e0(i3).r0("tg_placeholders_android");
                    if (r0 == null) {
                        r0 = zz6.e0(i3).p0("tg_placeholders_android");
                    }
                    if (r0 != null && (i = this.r) >= 0 && i < r0.documents.size()) {
                        document = r0.documents.get(this.r);
                    }
                    tL_messages_stickerSet = r0;
                }
                if (!tuh.e(3)) {
                    str = "130_130_firstframe";
                } else {
                    str = "130_130";
                }
                if (document != null) {
                    tqb d = bt3.d(document.thumbs, this.K, 0.2f, false);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    cg0Var.o(au5.b(document), str, "tgs", d, tL_messages_stickerSet);
                    int i4 = this.r;
                    if (i4 != 9 && i4 != 0) {
                        cg0Var.getImageReceiver().L(2);
                        return;
                    } else {
                        cg0Var.getImageReceiver().L(1);
                        return;
                    }
                }
                zz6 e0 = zz6.e0(i3);
                if (tL_messages_stickerSet != null) {
                    z = false;
                }
                e0.f1("tg_placeholders_android", false, z);
                cg0Var.getImageReceiver().f();
                return;
            }
        }
        cg0Var.setImageDrawable(new ic9(2131624332, nm.M(130.0f), nm.M(130.0f)));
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
                this.L.setInterpolator(i63.h);
                this.L.addUpdateListener(new f8a(this, (byte) 25));
                this.L.start();
            }
        }
        int visibility = getVisibility();
        cg0 cg0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        mme mmeVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                mmeVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                mmeVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new rcb(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
                } else {
                    radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                }
                cg0Var.getImageReceiver().u0(false);
            }
        }
        super.setVisibility(i);
        if (getVisibility() == 0) {
            c();
            return;
        }
        this.J = 0;
        mmeVar.setAlpha(0.0f);
        mmeVar.setScaleX(0.8f);
        mmeVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new rcb(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
        } else {
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.5f);
            radialProgressView.setScaleY(0.5f);
        }
        cg0Var.getImageReceiver().v0();
        cg0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                mme mmeVar = this.a;
                if (z2) {
                    if (z) {
                        mmeVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.H.run();
                        return;
                    }
                    mmeVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new rcb(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().u0(false);
                } else if (z) {
                    mmeVar.animate().cancel();
                    mmeVar.setAlpha(0.0f);
                    mmeVar.setScaleX(0.8f);
                    mmeVar.setScaleY(0.8f);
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
                    mmeVar.animate().cancel();
                    mmeVar.setAlpha(1.0f);
                    mmeVar.setScaleX(1.0f);
                    mmeVar.setScaleY(1.0f);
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
        ex7.f(this.x).b(this, ex7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.x).n(this, ex7.A0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.I || this.y) && (i5 = this.J) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.J - getMeasuredHeight()) / 2.0f;
            mme mmeVar = this.a;
            mmeVar.setTranslationY(mmeVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                mmeVar.animate().translationY(0.0f).setInterpolator(i63.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(i63.f).setDuration(250L);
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

    public scb(Context context) {
        this(context, null, 1, null);
    }
}
