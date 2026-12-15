package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;
public class tcb extends FrameLayout implements kv7 {
    public final xta E;
    public boolean F;
    public int G;
    public int H;
    public ValueAnimator I;
    public float J;
    public boolean K;
    public final jyb a;
    public final mf0 b;
    public final RadialProgressView c;
    public final hza d;
    public final dd6 e;
    public final o61 f;
    public boolean h;
    public final rxb n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public tcb(Context context, View view, int i, rxb rxbVar) {
        super(context);
        this.x = wkc.t0;
        this.E = new xta(this, (byte) 4);
        this.H = vxb.W6;
        this.n = rxbVar;
        this.s = view;
        this.r = i;
        jyb jybVar = new jyb((byte) 19, context, this);
        this.a = jybVar;
        jybVar.setOrientation(1);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setOnClickListener(new jra(this, (byte) 12));
        hza hzaVar = new hza(context);
        this.d = hzaVar;
        hzaVar.setTypeface(bm.o());
        int i2 = vxb.A6;
        hzaVar.setTag(Integer.valueOf(i2));
        xyb.X(hzaVar, i2, rxbVar);
        hzaVar.setTextSize(1, 20.0f);
        hzaVar.setGravity(17);
        dd6 dd6Var = new dd6(context, null);
        this.e = dd6Var;
        int i3 = vxb.s6;
        dd6Var.setTag(Integer.valueOf(i3));
        xyb.X(dd6Var, i3, rxbVar);
        xyb.G(dd6Var, vxb.D6, rxbVar);
        dd6Var.setTextSize(1, 14.0f);
        dd6Var.setGravity(17);
        o61 i4 = c4c.i(24, rxbVar, context, true);
        this.f = i4;
        i4.setVisibility(8);
        jybVar.addView(mf0Var, x2f.r(117, 117, 1));
        jybVar.addView(hzaVar, x2f.t(-2, -2, 1, 0, 12, 0, 0));
        jybVar.addView(dd6Var, x2f.t(-2, -2, 1, 0, 8, 0, 0));
        jybVar.addView(i4, x2f.t(-1, 48, 1, 28, 16, 28, 0));
        addView(jybVar, x2f.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, rxbVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, x2f.e(-2, -2, 17));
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
                i2 = bm.M(20.0f);
            }
            float f = i3 + i2;
            RadialProgressView radialProgressView = this.c;
            jyb jybVar = this.a;
            if (z) {
                ViewPropertyAnimator translationY = jybVar.animate().translationY(f);
                f73 f73Var = f73.f;
                translationY.setInterpolator(f73Var).setDuration(250L);
                if (radialProgressView != null) {
                    radialProgressView.animate().translationY(f).setInterpolator(f73Var).setDuration(250L);
                    return;
                }
                return;
            }
            jybVar.setTranslationY(f);
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(f);
            }
        }
    }

    public final void c() {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.Document document;
        int i;
        int i2 = this.r;
        mf0 mf0Var = this.b;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                int i3 = this.x;
                TLRPC.Document document2 = null;
                String str = null;
                document2 = null;
                document2 = null;
                if (i2 == 16) {
                    document = my6.d0(i3).V("👍");
                    tL_messages_stickerSet = null;
                } else {
                    TLRPC.TL_messages_stickerSet q0 = my6.d0(i3).q0("tg_placeholders_android");
                    if (q0 == null) {
                        q0 = my6.d0(i3).o0("tg_placeholders_android");
                    }
                    if (q0 != null && (i = this.r) >= 0 && i < q0.documents.size()) {
                        document2 = q0.documents.get(this.r);
                    }
                    tL_messages_stickerSet = q0;
                    document = document2;
                    str = "130_130";
                }
                if (!we6.e(3)) {
                    str = go4.o(str, "_firstframe");
                }
                String str2 = str;
                if (document != null) {
                    aqb d = is3.d(document.thumbs, this.H, 0.2f, false);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    this.b.o(qt5.b(document), str2, "tgs", d, tL_messages_stickerSet);
                    int i4 = this.r;
                    if (i4 != 9 && i4 != 0) {
                        mf0Var.getImageReceiver().M(2);
                        return;
                    } else {
                        mf0Var.getImageReceiver().M(1);
                        return;
                    }
                }
                my6 d0 = my6.d0(i3);
                if (tL_messages_stickerSet != null) {
                    z = false;
                }
                d0.e1("tg_placeholders_android", false, z);
                mf0Var.getImageReceiver().f();
                return;
            }
        }
        mf0Var.setImageDrawable(new ab9(2131624318, bm.M(130.0f), bm.M(130.0f)));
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
        if (this.K != z2) {
            this.K = z2;
            setEnabled(z2);
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.I = null;
            }
            if (!z) {
                if (z2) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                this.J = f2;
                a();
            } else {
                float f3 = this.J;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
                this.I = ofFloat;
                ofFloat.setDuration(480L);
                this.I.setInterpolator(f73.h);
                this.I.addUpdateListener(new aaa(this, (byte) 22));
                this.I.start();
            }
        }
        int visibility = getVisibility();
        mf0 mf0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        jyb jybVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                jybVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                jybVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new scb(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
                } else {
                    radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                }
                mf0Var.getImageReceiver().w0(false);
            }
        }
        super.setVisibility(i);
        if (getVisibility() == 0) {
            c();
            return;
        }
        this.G = 0;
        jybVar.setAlpha(0.0f);
        jybVar.setScaleX(0.8f);
        jybVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new scb(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
        } else {
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.5f);
            radialProgressView.setScaleY(0.5f);
        }
        mf0Var.getImageReceiver().x0();
        mf0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                jyb jybVar = this.a;
                if (z2) {
                    if (z) {
                        jybVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.E.run();
                        return;
                    }
                    jybVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new scb(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().w0(false);
                } else if (z) {
                    jybVar.animate().cancel();
                    jybVar.setAlpha(0.0f);
                    jybVar.setScaleX(0.8f);
                    jybVar.setScaleY(0.8f);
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
                    jybVar.animate().cancel();
                    jybVar.setAlpha(1.0f);
                    jybVar.setScaleX(1.0f);
                    jybVar.setScaleY(1.0f);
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
        return this.J;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            c();
        }
        ov7.f(this.x).b(this, ov7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.x).n(this, ov7.A0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.F || this.y) && (i5 = this.G) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.G - getMeasuredHeight()) / 2.0f;
            jyb jybVar = this.a;
            jybVar.setTranslationY(jybVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                jybVar.animate().translationY(0.0f).setInterpolator(f73.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(f73.f).setDuration(250L);
                }
            }
        }
        this.G = getMeasuredHeight();
    }

    public void setAnimateLayoutChange(boolean z) {
        this.F = z;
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

    public tcb(Context context) {
        this(context, null, 1, null);
    }
}
