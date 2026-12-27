package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;
public class hmb extends FrameLayout implements a38 {
    public final d3b H;
    public boolean I;
    public int J;
    public int K;
    public ValueAnimator L;
    public float M;
    public boolean N;
    public final csd a;
    public final vg0 b;
    public final RadialProgressView c;
    public final x8b d;
    public final pj6 e;
    public final z71 f;
    public boolean h;
    public final krd n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public hmb(Context context, View view, int i, krd krdVar) {
        super(context);
        this.x = mfe.w0;
        this.H = new d3b(this, (byte) 4);
        this.K = ord.W6;
        this.n = krdVar;
        this.s = view;
        this.r = i;
        csd csdVar = new csd((byte) 20, context, this);
        this.a = csdVar;
        csdVar.setOrientation(1);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setOnClickListener(new nta(this, (byte) 16));
        x8b x8bVar = new x8b(context);
        this.d = x8bVar;
        x8bVar.setTypeface(an.o());
        int i2 = ord.A6;
        x8bVar.setTag(Integer.valueOf(i2));
        qsd.X(x8bVar, i2, krdVar);
        x8bVar.setTextSize(1, 20.0f);
        x8bVar.setGravity(17);
        pj6 pj6Var = new pj6(context, null);
        this.e = pj6Var;
        int i3 = ord.s6;
        pj6Var.setTag(Integer.valueOf(i3));
        qsd.X(pj6Var, i3, krdVar);
        qsd.G(pj6Var, ord.D6, krdVar);
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setGravity(17);
        z71 g = ayb.g(24, krdVar, context, true);
        this.f = g;
        g.setVisibility(8);
        csdVar.addView(vg0Var, tzg.r(117, 117, 1));
        csdVar.addView(x8bVar, tzg.t(-2, -2, 1, 0, 12, 0, 0));
        csdVar.addView(pj6Var, tzg.t(-2, -2, 1, 0, 8, 0, 0));
        csdVar.addView(g, tzg.t(-1, 48, 1, 28, 16, 28, 0));
        addView(csdVar, tzg.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, krdVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, tzg.e(-2, -2, 17));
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
                i2 = an.M(20.0f);
            }
            float f = i3 + i2;
            RadialProgressView radialProgressView = this.c;
            csd csdVar = this.a;
            if (z) {
                ViewPropertyAnimator translationY = csdVar.animate().translationY(f);
                d93 d93Var = d93.f;
                translationY.setInterpolator(d93Var).setDuration(250L);
                if (radialProgressView != null) {
                    radialProgressView.animate().translationY(f).setInterpolator(d93Var).setDuration(250L);
                    return;
                }
                return;
            }
            csdVar.setTranslationY(f);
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
        vg0 vg0Var = this.b;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                TLRPC.Document document = null;
                int i3 = this.x;
                if (i2 == 16) {
                    tL_messages_stickerSet = null;
                    document = q57.e0(i3).W("👍");
                } else {
                    TLRPC.TL_messages_stickerSet r0 = q57.e0(i3).r0("tg_placeholders_android");
                    if (r0 == null) {
                        r0 = q57.e0(i3).p0("tg_placeholders_android");
                    }
                    if (r0 != null && (i = this.r) >= 0 && i < r0.documents.size()) {
                        document = r0.documents.get(this.r);
                    }
                    tL_messages_stickerSet = r0;
                }
                if (!il6.e(3)) {
                    str = "130_130_firstframe";
                } else {
                    str = "130_130";
                }
                if (document != null) {
                    j0c d = bw3.d(document.thumbs, this.K, 0.2f, false);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    vg0Var.o(oz5.b(document), str, "tgs", d, tL_messages_stickerSet);
                    int i4 = this.r;
                    if (i4 != 9 && i4 != 0) {
                        vg0Var.getImageReceiver().L(2);
                        return;
                    } else {
                        vg0Var.getImageReceiver().L(1);
                        return;
                    }
                }
                q57 e0 = q57.e0(i3);
                if (tL_messages_stickerSet != null) {
                    z = false;
                }
                e0.f1("tg_placeholders_android", false, z);
                vg0Var.getImageReceiver().f();
                return;
            }
        }
        vg0Var.setImageDrawable(new qj9(2131624332, an.M(130.0f), an.M(130.0f)));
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
                this.L.setInterpolator(d93.h);
                this.L.addUpdateListener(new fga(this, (byte) 25));
                this.L.start();
            }
        }
        int visibility = getVisibility();
        vg0 vg0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        csd csdVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                csdVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                csdVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new gmb(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
                } else {
                    radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                }
                vg0Var.getImageReceiver().v0(false);
            }
        }
        super.setVisibility(i);
        if (getVisibility() == 0) {
            c();
            return;
        }
        this.J = 0;
        csdVar.setAlpha(0.0f);
        csdVar.setScaleX(0.8f);
        csdVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new gmb(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
        } else {
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.5f);
            radialProgressView.setScaleY(0.5f);
        }
        vg0Var.getImageReceiver().w0();
        vg0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                csd csdVar = this.a;
                if (z2) {
                    if (z) {
                        csdVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.H.run();
                        return;
                    }
                    csdVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new gmb(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().v0(false);
                } else if (z) {
                    csdVar.animate().cancel();
                    csdVar.setAlpha(0.0f);
                    csdVar.setScaleX(0.8f);
                    csdVar.setScaleY(0.8f);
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
                    csdVar.animate().cancel();
                    csdVar.setAlpha(1.0f);
                    csdVar.setScaleX(1.0f);
                    csdVar.setScaleY(1.0f);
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
        e38.f(this.x).b(this, e38.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.x).n(this, e38.A0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.I || this.y) && (i5 = this.J) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.J - getMeasuredHeight()) / 2.0f;
            csd csdVar = this.a;
            csdVar.setTranslationY(csdVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                csdVar.animate().translationY(0.0f).setInterpolator(d93.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(d93.f).setDuration(250L);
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

    public hmb(Context context) {
        this(context, null, 1, null);
    }
}
