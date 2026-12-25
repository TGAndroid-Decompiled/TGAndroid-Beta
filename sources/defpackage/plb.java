package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;
public class plb extends FrameLayout implements r28 {
    public final l2b H;
    public boolean I;
    public int J;
    public int K;
    public ValueAnimator L;
    public float M;
    public boolean N;
    public final r7c a;
    public final yg0 b;
    public final RadialProgressView c;
    public final f8b d;
    public final tj6 e;
    public final d81 f;
    public boolean h;
    public final z6c n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public plb(Context context, View view, int i, z6c z6cVar) {
        super(context);
        this.x = yuc.w0;
        this.H = new l2b(this, (byte) 4);
        this.K = d7c.W6;
        this.n = z6cVar;
        this.s = view;
        this.r = i;
        r7c r7cVar = new r7c((byte) 20, context, this);
        this.a = r7cVar;
        r7cVar.setOrientation(1);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setOnClickListener(new usa(this, (byte) 16));
        f8b f8bVar = new f8b(context);
        this.d = f8bVar;
        f8bVar.setTypeface(cn.o());
        int i2 = d7c.A6;
        f8bVar.setTag(Integer.valueOf(i2));
        f8c.X(f8bVar, i2, z6cVar);
        f8bVar.setTextSize(1, 20.0f);
        f8bVar.setGravity(17);
        tj6 tj6Var = new tj6(context, null);
        this.e = tj6Var;
        int i3 = d7c.s6;
        tj6Var.setTag(Integer.valueOf(i3));
        f8c.X(tj6Var, i3, z6cVar);
        f8c.G(tj6Var, d7c.D6, z6cVar);
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setGravity(17);
        d81 g = bxb.g(24, z6cVar, context, true);
        this.f = g;
        g.setVisibility(8);
        r7cVar.addView(yg0Var, eff.r(117, 117, 1));
        r7cVar.addView(f8bVar, eff.t(-2, -2, 1, 0, 12, 0, 0));
        r7cVar.addView(tj6Var, eff.t(-2, -2, 1, 0, 8, 0, 0));
        r7cVar.addView(g, eff.t(-1, 48, 1, 28, 16, 28, 0));
        addView(r7cVar, eff.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, z6cVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, eff.e(-2, -2, 17));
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
                i2 = cn.M(20.0f);
            }
            float f = i3 + i2;
            RadialProgressView radialProgressView = this.c;
            r7c r7cVar = this.a;
            if (z) {
                ViewPropertyAnimator translationY = r7cVar.animate().translationY(f);
                k93 k93Var = k93.f;
                translationY.setInterpolator(k93Var).setDuration(250L);
                if (radialProgressView != null) {
                    radialProgressView.animate().translationY(f).setInterpolator(k93Var).setDuration(250L);
                    return;
                }
                return;
            }
            r7cVar.setTranslationY(f);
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
        yg0 yg0Var = this.b;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                TLRPC.Document document = null;
                int i3 = this.x;
                if (i2 == 16) {
                    tL_messages_stickerSet = null;
                    document = i57.e0(i3).W("👍");
                } else {
                    TLRPC.TL_messages_stickerSet r0 = i57.e0(i3).r0("tg_placeholders_android");
                    if (r0 == null) {
                        r0 = i57.e0(i3).p0("tg_placeholders_android");
                    }
                    if (r0 != null && (i = this.r) >= 0 && i < r0.documents.size()) {
                        document = r0.documents.get(this.r);
                    }
                    tL_messages_stickerSet = r0;
                }
                if (!ml6.e(3)) {
                    str = "130_130_firstframe";
                } else {
                    str = "130_130";
                }
                String str2 = str;
                if (document != null) {
                    jzb d = fw3.d(document.thumbs, this.K, 0.2f, false);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    this.b.o(tz5.b(document), str2, "tgs", d, tL_messages_stickerSet);
                    int i4 = this.r;
                    if (i4 != 9 && i4 != 0) {
                        yg0Var.getImageReceiver().L(2);
                        return;
                    } else {
                        yg0Var.getImageReceiver().L(1);
                        return;
                    }
                }
                i57 e0 = i57.e0(i3);
                if (tL_messages_stickerSet != null) {
                    z = false;
                }
                e0.f1("tg_placeholders_android", false, z);
                yg0Var.getImageReceiver().f();
                return;
            }
        }
        yg0Var.setImageDrawable(new vi9(2131624332, cn.M(130.0f), cn.M(130.0f)));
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
                this.L.setInterpolator(k93.h);
                this.L.addUpdateListener(new nfa(this, (byte) 25));
                this.L.start();
            }
        }
        int visibility = getVisibility();
        yg0 yg0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        r7c r7cVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                r7cVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                r7cVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new olb(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
                } else {
                    radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                }
                yg0Var.getImageReceiver().v0(false);
            }
        }
        super.setVisibility(i);
        if (getVisibility() == 0) {
            c();
            return;
        }
        this.J = 0;
        r7cVar.setAlpha(0.0f);
        r7cVar.setScaleX(0.8f);
        r7cVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new olb(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
        } else {
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.5f);
            radialProgressView.setScaleY(0.5f);
        }
        yg0Var.getImageReceiver().w0();
        yg0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                r7c r7cVar = this.a;
                if (z2) {
                    if (z) {
                        r7cVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.H.run();
                        return;
                    }
                    r7cVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new olb(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().v0(false);
                } else if (z) {
                    r7cVar.animate().cancel();
                    r7cVar.setAlpha(0.0f);
                    r7cVar.setScaleX(0.8f);
                    r7cVar.setScaleY(0.8f);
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
                    r7cVar.animate().cancel();
                    r7cVar.setAlpha(1.0f);
                    r7cVar.setScaleX(1.0f);
                    r7cVar.setScaleY(1.0f);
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
        v28.f(this.x).b(this, v28.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.x).n(this, v28.A0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.I || this.y) && (i5 = this.J) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.J - getMeasuredHeight()) / 2.0f;
            r7c r7cVar = this.a;
            r7cVar.setTranslationY(r7cVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                r7cVar.animate().translationY(0.0f).setInterpolator(k93.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(k93.f).setDuration(250L);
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

    public plb(Context context) {
        this(context, null, 1, null);
    }
}
