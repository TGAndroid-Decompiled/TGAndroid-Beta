package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;
public class pab extends FrameLayout implements ut7 {
    public final jra E;
    public boolean F;
    public int G;
    public int H;
    public ValueAnimator I;
    public float J;
    public boolean K;
    public final gwb a;
    public final gf0 b;
    public final RadialProgressView c;
    public final hxa d;
    public final db6 e;
    public final g61 f;
    public boolean h;
    public final nvb n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public pab(Context context, View view, int i, nvb nvbVar) {
        super(context);
        this.x = uic.t0;
        this.E = new jra(this, (byte) 5);
        this.H = svb.c7;
        this.n = nvbVar;
        this.s = view;
        this.r = i;
        gwb gwbVar = new gwb((byte) 20, context, this);
        this.a = gwbVar;
        gwbVar.setOrientation(1);
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        gf0Var.setOnClickListener(new mya(this, (byte) 8));
        hxa hxaVar = new hxa(context);
        this.d = hxaVar;
        hxaVar.setTypeface(ul.o());
        int i2 = svb.G6;
        hxaVar.setTag(Integer.valueOf(i2));
        qwb.X(hxaVar, i2, nvbVar);
        hxaVar.setTextSize(1, 20.0f);
        hxaVar.setGravity(17);
        db6 db6Var = new db6(context, null);
        this.e = db6Var;
        int i3 = svb.y6;
        db6Var.setTag(Integer.valueOf(i3));
        qwb.X(db6Var, i3, nvbVar);
        qwb.G(db6Var, svb.J6, nvbVar);
        db6Var.setTextSize(1, 14.0f);
        db6Var.setGravity(17);
        g61 i4 = pvb.i(24, nvbVar, context, true);
        this.f = i4;
        i4.setVisibility(8);
        gwbVar.addView(gf0Var, n0f.r(117, 117, 1));
        gwbVar.addView(hxaVar, n0f.t(-2, -2, 1, 0, 12, 0, 0));
        gwbVar.addView(db6Var, n0f.t(-2, -2, 1, 0, 8, 0, 0));
        gwbVar.addView(i4, n0f.t(-1, 48, 1, 28, 16, 28, 0));
        addView(gwbVar, n0f.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, nvbVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, n0f.e(-2, -2, 17));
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
                i2 = ul.M(20.0f);
            }
            float f = i3 + i2;
            RadialProgressView radialProgressView = this.c;
            gwb gwbVar = this.a;
            if (z) {
                ViewPropertyAnimator translationY = gwbVar.animate().translationY(f);
                n63 n63Var = n63.f;
                translationY.setInterpolator(n63Var).setDuration(250L);
                if (radialProgressView != null) {
                    radialProgressView.animate().translationY(f).setInterpolator(n63Var).setDuration(250L);
                    return;
                }
                return;
            }
            gwbVar.setTranslationY(f);
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(f);
            }
        }
    }

    public final void c() {
        Object obj;
        TLRPC.Document document;
        int i;
        int i2 = this.r;
        gf0 gf0Var = this.b;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                int i3 = this.x;
                TLRPC.Document document2 = null;
                String str = null;
                document2 = null;
                document2 = null;
                if (i2 == 16) {
                    document = yw6.d0(i3).V("👍");
                    obj = null;
                } else {
                    TLRPC.TL_messages_stickerSet q0 = yw6.d0(i3).q0("tg_placeholders_android");
                    if (q0 == null) {
                        q0 = yw6.d0(i3).o0("tg_placeholders_android");
                    }
                    if (q0 != null && (i = this.r) >= 0 && i < q0.documents.size()) {
                        document2 = q0.documents.get(this.r);
                    }
                    obj = q0;
                    document = document2;
                    str = "130_130";
                }
                if (!wc6.e(3)) {
                    str = xg4.o(str, "_firstframe");
                }
                if (document != null) {
                    xnb d = sr3.d(document.thumbs, this.H, 0.2f, false);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    gf0Var.o(sr5.b(document), str, "tgs", d, obj);
                    int i4 = this.r;
                    if (i4 != 9 && i4 != 0) {
                        gf0Var.getImageReceiver().M(2);
                        return;
                    } else {
                        gf0Var.getImageReceiver().M(1);
                        return;
                    }
                }
                yw6 d0 = yw6.d0(i3);
                if (obj != null) {
                    z = false;
                }
                d0.e1("tg_placeholders_android", false, z);
                gf0Var.getImageReceiver().f();
                return;
            }
        }
        gf0Var.setImageDrawable(new d99(2131624318, ul.M(130.0f), ul.M(130.0f)));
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
                this.I.setInterpolator(n63.h);
                this.I.addUpdateListener(new dba(this, (byte) 19));
                this.I.start();
            }
        }
        int visibility = getVisibility();
        gf0 gf0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        gwb gwbVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                gwbVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                gwbVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new oab(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
                } else {
                    radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                }
                gf0Var.getImageReceiver().w0(false);
            }
        }
        super.setVisibility(i);
        if (getVisibility() == 0) {
            c();
            return;
        }
        this.G = 0;
        gwbVar.setAlpha(0.0f);
        gwbVar.setScaleX(0.8f);
        gwbVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new oab(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
        } else {
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.5f);
            radialProgressView.setScaleY(0.5f);
        }
        gf0Var.getImageReceiver().x0();
        gf0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                gwb gwbVar = this.a;
                if (z2) {
                    if (z) {
                        gwbVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.E.run();
                        return;
                    }
                    gwbVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new oab(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().w0(false);
                } else if (z) {
                    gwbVar.animate().cancel();
                    gwbVar.setAlpha(0.0f);
                    gwbVar.setScaleX(0.8f);
                    gwbVar.setScaleY(0.8f);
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
                    gwbVar.animate().cancel();
                    gwbVar.setAlpha(1.0f);
                    gwbVar.setScaleX(1.0f);
                    gwbVar.setScaleY(1.0f);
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
        yt7.f(this.x).b(this, yt7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.x).n(this, yt7.A0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.F || this.y) && (i5 = this.G) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.G - getMeasuredHeight()) / 2.0f;
            gwb gwbVar = this.a;
            gwbVar.setTranslationY(gwbVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                gwbVar.animate().translationY(0.0f).setInterpolator(n63.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(n63.f).setDuration(250L);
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

    public pab(Context context) {
        this(context, null, 1, null);
    }
}
