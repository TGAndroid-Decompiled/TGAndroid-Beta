package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;
public class gab extends FrameLayout implements nt7 {
    public final wqa E;
    public boolean F;
    public int G;
    public int H;
    public ValueAnimator I;
    public float J;
    public boolean K;
    public final zvb a;
    public final bf0 b;
    public final RadialProgressView c;
    public final ywa d;
    public final ya6 e;
    public final b61 f;
    public boolean h;
    public final hvb n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public gab(Context context, View view, int i, hvb hvbVar) {
        super(context);
        this.x = nic.t0;
        this.E = new wqa(this, (byte) 6);
        this.H = lvb.c7;
        this.n = hvbVar;
        this.s = view;
        this.r = i;
        zvb zvbVar = new zvb((byte) 20, context, this);
        this.a = zvbVar;
        zvbVar.setOrientation(1);
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.setOnClickListener(new dya(this, (byte) 8));
        ywa ywaVar = new ywa(context);
        this.d = ywaVar;
        ywaVar.setTypeface(pl.o());
        int i2 = lvb.G6;
        ywaVar.setTag(Integer.valueOf(i2));
        jwb.X(ywaVar, i2, hvbVar);
        ywaVar.setTextSize(1, 20.0f);
        ywaVar.setGravity(17);
        ya6 ya6Var = new ya6(context, null);
        this.e = ya6Var;
        int i3 = lvb.y6;
        ya6Var.setTag(Integer.valueOf(i3));
        jwb.X(ya6Var, i3, hvbVar);
        jwb.G(ya6Var, lvb.J6, hvbVar);
        ya6Var.setTextSize(1, 14.0f);
        ya6Var.setGravity(17);
        b61 i4 = wub.i(24, hvbVar, context, true);
        this.f = i4;
        i4.setVisibility(8);
        zvbVar.addView(bf0Var, j0f.r(117, 117, 1));
        zvbVar.addView(ywaVar, j0f.t(-2, -2, 1, 0, 12, 0, 0));
        zvbVar.addView(ya6Var, j0f.t(-2, -2, 1, 0, 8, 0, 0));
        zvbVar.addView(i4, j0f.t(-1, 48, 1, 28, 16, 28, 0));
        addView(zvbVar, j0f.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, hvbVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, j0f.e(-2, -2, 17));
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
                i2 = pl.M(20.0f);
            }
            float f = i3 + i2;
            RadialProgressView radialProgressView = this.c;
            zvb zvbVar = this.a;
            if (z) {
                ViewPropertyAnimator translationY = zvbVar.animate().translationY(f);
                j63 j63Var = j63.f;
                translationY.setInterpolator(j63Var).setDuration(250L);
                if (radialProgressView != null) {
                    radialProgressView.animate().translationY(f).setInterpolator(j63Var).setDuration(250L);
                    return;
                }
                return;
            }
            zvbVar.setTranslationY(f);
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
        bf0 bf0Var = this.b;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                int i3 = this.x;
                TLRPC.Document document2 = null;
                String str = null;
                document2 = null;
                document2 = null;
                if (i2 == 16) {
                    document = sw6.d0(i3).V("👍");
                    obj = null;
                } else {
                    TLRPC.TL_messages_stickerSet q0 = sw6.d0(i3).q0("tg_placeholders_android");
                    if (q0 == null) {
                        q0 = sw6.d0(i3).o0("tg_placeholders_android");
                    }
                    if (q0 != null && (i = this.r) >= 0 && i < q0.documents.size()) {
                        document2 = q0.documents.get(this.r);
                    }
                    obj = q0;
                    document = document2;
                    str = "130_130";
                }
                if (!rc6.e(3)) {
                    str = tg4.p(str, "_firstframe");
                }
                if (document != null) {
                    pnb d = nr3.d(document.thumbs, this.H, 0.2f, false);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    bf0Var.o(lr5.b(document), str, "tgs", d, obj);
                    int i4 = this.r;
                    if (i4 != 9 && i4 != 0) {
                        bf0Var.getImageReceiver().M(2);
                        return;
                    } else {
                        bf0Var.getImageReceiver().M(1);
                        return;
                    }
                }
                sw6 d0 = sw6.d0(i3);
                if (obj != null) {
                    z = false;
                }
                d0.e1("tg_placeholders_android", false, z);
                bf0Var.getImageReceiver().f();
                return;
            }
        }
        bf0Var.setImageDrawable(new u89(2131624317, pl.M(130.0f), pl.M(130.0f)));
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
                this.I.setInterpolator(j63.h);
                this.I.addUpdateListener(new saa(this, (byte) 19));
                this.I.start();
            }
        }
        int visibility = getVisibility();
        bf0 bf0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        zvb zvbVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                zvbVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                zvbVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new fab(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
                } else {
                    radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                }
                bf0Var.getImageReceiver().w0(false);
            }
        }
        super.setVisibility(i);
        if (getVisibility() == 0) {
            c();
            return;
        }
        this.G = 0;
        zvbVar.setAlpha(0.0f);
        zvbVar.setScaleX(0.8f);
        zvbVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new fab(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
        } else {
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.5f);
            radialProgressView.setScaleY(0.5f);
        }
        bf0Var.getImageReceiver().x0();
        bf0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                zvb zvbVar = this.a;
                if (z2) {
                    if (z) {
                        zvbVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.E.run();
                        return;
                    }
                    zvbVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new fab(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().w0(false);
                } else if (z) {
                    zvbVar.animate().cancel();
                    zvbVar.setAlpha(0.0f);
                    zvbVar.setScaleX(0.8f);
                    zvbVar.setScaleY(0.8f);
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
                    zvbVar.animate().cancel();
                    zvbVar.setAlpha(1.0f);
                    zvbVar.setScaleX(1.0f);
                    zvbVar.setScaleY(1.0f);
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
        rt7.f(this.x).b(this, rt7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.x).n(this, rt7.A0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.F || this.y) && (i5 = this.G) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.G - getMeasuredHeight()) / 2.0f;
            zvb zvbVar = this.a;
            zvbVar.setTranslationY(zvbVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                zvbVar.animate().translationY(0.0f).setInterpolator(j63.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(j63.f).setDuration(250L);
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

    public gab(Context context) {
        this(context, null, 1, null);
    }
}
