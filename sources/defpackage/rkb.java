package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;
public class rkb extends FrameLayout implements r18 {
    public final x1b H;
    public boolean I;
    public int J;
    public int K;
    public ValueAnimator L;
    public float M;
    public boolean N;
    public final y6c a;
    public final xf0 b;
    public final RadialProgressView c;
    public final h7b d;
    public final mi6 e;
    public final f71 f;
    public boolean h;
    public final f6c n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public rkb(Context context, View view, int i, f6c f6cVar) {
        super(context);
        this.x = ztc.w0;
        this.H = new x1b(this, (byte) 4);
        this.K = j6c.W6;
        this.n = f6cVar;
        this.s = view;
        this.r = i;
        y6c y6cVar = new y6c((byte) 20, context, this);
        this.a = y6cVar;
        y6cVar.setOrientation(1);
        xf0 xf0Var = new xf0(context);
        this.b = xf0Var;
        xf0Var.setOnClickListener(new wya(this, (byte) 13));
        h7b h7bVar = new h7b(context);
        this.d = h7bVar;
        h7bVar.setTypeface(cm.o());
        int i2 = j6c.A6;
        h7bVar.setTag(Integer.valueOf(i2));
        m7c.X(h7bVar, i2, f6cVar);
        h7bVar.setTextSize(1, 20.0f);
        h7bVar.setGravity(17);
        mi6 mi6Var = new mi6(context, null);
        this.e = mi6Var;
        int i3 = j6c.s6;
        mi6Var.setTag(Integer.valueOf(i3));
        m7c.X(mi6Var, i3, f6cVar);
        m7c.G(mi6Var, j6c.D6, f6cVar);
        mi6Var.setTextSize(1, 14.0f);
        mi6Var.setGravity(17);
        f71 f = cyb.f(24, f6cVar, context, true);
        this.f = f;
        f.setVisibility(8);
        y6cVar.addView(xf0Var, zdf.r(117, 117, 1));
        y6cVar.addView(h7bVar, zdf.t(-2, -2, 1, 0, 12, 0, 0));
        y6cVar.addView(mi6Var, zdf.t(-2, -2, 1, 0, 8, 0, 0));
        y6cVar.addView(f, zdf.t(-1, 48, 1, 28, 16, 28, 0));
        addView(y6cVar, zdf.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, f6cVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, zdf.e(-2, -2, 17));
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
                i2 = cm.M(20.0f);
            }
            float f = i3 + i2;
            RadialProgressView radialProgressView = this.c;
            y6c y6cVar = this.a;
            if (z) {
                ViewPropertyAnimator translationY = y6cVar.animate().translationY(f);
                i83 i83Var = i83.f;
                translationY.setInterpolator(i83Var).setDuration(250L);
                if (radialProgressView != null) {
                    radialProgressView.animate().translationY(f).setInterpolator(i83Var).setDuration(250L);
                    return;
                }
                return;
            }
            y6cVar.setTranslationY(f);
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
        xf0 xf0Var = this.b;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                int i3 = this.x;
                TLRPC.Document document2 = null;
                String str = null;
                document2 = null;
                document2 = null;
                if (i2 == 16) {
                    document = l47.d0(i3).V("👍");
                    tL_messages_stickerSet = null;
                } else {
                    TLRPC.TL_messages_stickerSet q0 = l47.d0(i3).q0("tg_placeholders_android");
                    if (q0 == null) {
                        q0 = l47.d0(i3).o0("tg_placeholders_android");
                    }
                    if (q0 != null && (i = this.r) >= 0 && i < q0.documents.size()) {
                        document2 = q0.documents.get(this.r);
                    }
                    tL_messages_stickerSet = q0;
                    document = document2;
                    str = "130_130";
                }
                if (!fk6.e(3)) {
                    str = nk4.q(str, "_firstframe");
                }
                String str2 = str;
                if (document != null) {
                    oyb d = av3.d(document.thumbs, this.K, 0.2f, false);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    this.b.o(qy5.b(document), str2, "tgs", d, tL_messages_stickerSet);
                    int i4 = this.r;
                    if (i4 != 9 && i4 != 0) {
                        xf0Var.getImageReceiver().L(2);
                        return;
                    } else {
                        xf0Var.getImageReceiver().L(1);
                        return;
                    }
                }
                l47 d0 = l47.d0(i3);
                if (tL_messages_stickerSet != null) {
                    z = false;
                }
                d0.e1("tg_placeholders_android", false, z);
                xf0Var.getImageReceiver().f();
                return;
            }
        }
        xf0Var.setImageDrawable(new bi9(2131624331, cm.M(130.0f), cm.M(130.0f)));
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
                this.L.setInterpolator(i83.h);
                this.L.addUpdateListener(new vha(this, (byte) 23));
                this.L.start();
            }
        }
        int visibility = getVisibility();
        xf0 xf0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        y6c y6cVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                y6cVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                y6cVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new qkb(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
                } else {
                    radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                }
                xf0Var.getImageReceiver().v0(false);
            }
        }
        super.setVisibility(i);
        if (getVisibility() == 0) {
            c();
            return;
        }
        this.J = 0;
        y6cVar.setAlpha(0.0f);
        y6cVar.setScaleX(0.8f);
        y6cVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new qkb(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
        } else {
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.5f);
            radialProgressView.setScaleY(0.5f);
        }
        xf0Var.getImageReceiver().w0();
        xf0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                y6c y6cVar = this.a;
                if (z2) {
                    if (z) {
                        y6cVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.H.run();
                        return;
                    }
                    y6cVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new qkb(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().v0(false);
                } else if (z) {
                    y6cVar.animate().cancel();
                    y6cVar.setAlpha(0.0f);
                    y6cVar.setScaleX(0.8f);
                    y6cVar.setScaleY(0.8f);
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
                    y6cVar.animate().cancel();
                    y6cVar.setAlpha(1.0f);
                    y6cVar.setScaleX(1.0f);
                    y6cVar.setScaleY(1.0f);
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
        v18.f(this.x).b(this, v18.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.x).n(this, v18.A0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.I || this.y) && (i5 = this.J) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.J - getMeasuredHeight()) / 2.0f;
            y6c y6cVar = this.a;
            y6cVar.setTranslationY(y6cVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                y6cVar.animate().translationY(0.0f).setInterpolator(i83.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(i83.f).setDuration(250L);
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

    public rkb(Context context) {
        this(context, null, 1, null);
    }
}
