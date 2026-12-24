package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;
public class teb extends FrameLayout implements tw7 {
    public final uva E;
    public boolean F;
    public int G;
    public int H;
    public ValueAnimator I;
    public float J;
    public boolean K;
    public final d1c a;
    public final mf0 b;
    public final RadialProgressView c;
    public final j1b d;
    public final ud6 e;
    public final l61 f;
    public boolean h;
    public final k0c n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public teb(Context context, View view, int i, k0c k0cVar) {
        super(context);
        this.x = znc.t0;
        this.E = new uva(this, (byte) 4);
        this.H = p0c.W6;
        this.n = k0cVar;
        this.s = view;
        this.r = i;
        d1c d1cVar = new d1c((byte) 19, context, this);
        this.a = d1cVar;
        d1cVar.setOrientation(1);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setOnClickListener(new wsa(this, (byte) 14));
        j1b j1bVar = new j1b(context);
        this.d = j1bVar;
        j1bVar.setTypeface(bm.o());
        int i2 = p0c.A6;
        j1bVar.setTag(Integer.valueOf(i2));
        r1c.X(j1bVar, i2, k0cVar);
        j1bVar.setTextSize(1, 20.0f);
        j1bVar.setGravity(17);
        ud6 ud6Var = new ud6(context, null);
        this.e = ud6Var;
        int i3 = p0c.s6;
        ud6Var.setTag(Integer.valueOf(i3));
        r1c.X(ud6Var, i3, k0cVar);
        r1c.G(ud6Var, p0c.D6, k0cVar);
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setGravity(17);
        l61 i4 = m0c.i(24, k0cVar, context, true);
        this.f = i4;
        i4.setVisibility(8);
        d1cVar.addView(mf0Var, n6f.r(117, 117, 1));
        d1cVar.addView(j1bVar, n6f.t(-2, -2, 1, 0, 12, 0, 0));
        d1cVar.addView(ud6Var, n6f.t(-2, -2, 1, 0, 8, 0, 0));
        d1cVar.addView(i4, n6f.t(-1, 48, 1, 28, 16, 28, 0));
        addView(d1cVar, n6f.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, k0cVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, n6f.e(-2, -2, 17));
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
            d1c d1cVar = this.a;
            if (z) {
                ViewPropertyAnimator translationY = d1cVar.animate().translationY(f);
                a73 a73Var = a73.f;
                translationY.setInterpolator(a73Var).setDuration(250L);
                if (radialProgressView != null) {
                    radialProgressView.animate().translationY(f).setInterpolator(a73Var).setDuration(250L);
                    return;
                }
                return;
            }
            d1cVar.setTranslationY(f);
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
        mf0 mf0Var = this.b;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                TLRPC.Document document = null;
                int i3 = this.x;
                if (i2 == 16) {
                    tL_messages_stickerSet = null;
                    document = uz6.e0(i3).W("👍");
                } else {
                    TLRPC.TL_messages_stickerSet r0 = uz6.e0(i3).r0("tg_placeholders_android");
                    if (r0 == null) {
                        r0 = uz6.e0(i3).p0("tg_placeholders_android");
                    }
                    if (r0 != null && (i = this.r) >= 0 && i < r0.documents.size()) {
                        document = r0.documents.get(this.r);
                    }
                    tL_messages_stickerSet = r0;
                }
                if (!nf6.e(3)) {
                    str = "130_130_firstframe";
                } else {
                    str = "130_130";
                }
                if (document != null) {
                    tsb d = os3.d(document.thumbs, this.H, 0.2f, false);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    mf0Var.o(gu5.b(document), str, "tgs", d, tL_messages_stickerSet);
                    int i4 = this.r;
                    if (i4 != 9 && i4 != 0) {
                        mf0Var.getImageReceiver().L(2);
                        return;
                    } else {
                        mf0Var.getImageReceiver().L(1);
                        return;
                    }
                }
                uz6 e0 = uz6.e0(i3);
                if (tL_messages_stickerSet != null) {
                    z = false;
                }
                e0.f1("tg_placeholders_android", false, z);
                mf0Var.getImageReceiver().f();
                return;
            }
        }
        mf0Var.setImageDrawable(new cd9(2131624319, bm.M(130.0f), bm.M(130.0f)));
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
                this.I.setInterpolator(a73.h);
                this.I.addUpdateListener(new bca(this, (byte) 22));
                this.I.start();
            }
        }
        int visibility = getVisibility();
        mf0 mf0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        d1c d1cVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                d1cVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                d1cVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new seb(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
                } else {
                    radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                }
                mf0Var.getImageReceiver().u0(false);
            }
        }
        super.setVisibility(i);
        if (getVisibility() == 0) {
            c();
            return;
        }
        this.G = 0;
        d1cVar.setAlpha(0.0f);
        d1cVar.setScaleX(0.8f);
        d1cVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new seb(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
        } else {
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.5f);
            radialProgressView.setScaleY(0.5f);
        }
        mf0Var.getImageReceiver().v0();
        mf0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                d1c d1cVar = this.a;
                if (z2) {
                    if (z) {
                        d1cVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.E.run();
                        return;
                    }
                    d1cVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new seb(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().u0(false);
                } else if (z) {
                    d1cVar.animate().cancel();
                    d1cVar.setAlpha(0.0f);
                    d1cVar.setScaleX(0.8f);
                    d1cVar.setScaleY(0.8f);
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
                    d1cVar.animate().cancel();
                    d1cVar.setAlpha(1.0f);
                    d1cVar.setScaleX(1.0f);
                    d1cVar.setScaleY(1.0f);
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
        xw7.f(this.x).b(this, xw7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.x).n(this, xw7.A0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.F || this.y) && (i5 = this.G) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.G - getMeasuredHeight()) / 2.0f;
            d1c d1cVar = this.a;
            d1cVar.setTranslationY(d1cVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                d1cVar.animate().translationY(0.0f).setInterpolator(a73.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(a73.f).setDuration(250L);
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

    public teb(Context context) {
        this(context, null, 1, null);
    }
}
