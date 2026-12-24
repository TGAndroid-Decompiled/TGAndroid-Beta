package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;
public class omb extends FrameLayout implements f38 {
    public final l3b H;
    public boolean I;
    public int J;
    public int K;
    public ValueAnimator L;
    public float M;
    public boolean N;
    public final z8c a;
    public final yg0 b;
    public final RadialProgressView c;
    public final e9b d;
    public final vj6 e;
    public final f81 f;
    public boolean h;
    public final h8c n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public omb(Context context, View view, int i, h8c h8cVar) {
        super(context);
        this.x = hwc.w0;
        this.H = new l3b(this, (byte) 4);
        this.K = l8c.W6;
        this.n = h8cVar;
        this.s = view;
        this.r = i;
        z8c z8cVar = new z8c((byte) 20, context, this);
        this.a = z8cVar;
        z8cVar.setOrientation(1);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setOnClickListener(new rxa(this, (byte) 15));
        e9b e9bVar = new e9b(context);
        this.d = e9bVar;
        e9bVar.setTypeface(cn.o());
        int i2 = l8c.A6;
        e9bVar.setTag(Integer.valueOf(i2));
        n9c.X(e9bVar, i2, h8cVar);
        e9bVar.setTextSize(1, 20.0f);
        e9bVar.setGravity(17);
        vj6 vj6Var = new vj6(context, null);
        this.e = vj6Var;
        int i3 = l8c.s6;
        vj6Var.setTag(Integer.valueOf(i3));
        n9c.X(vj6Var, i3, h8cVar);
        n9c.G(vj6Var, l8c.D6, h8cVar);
        vj6Var.setTextSize(1, 14.0f);
        vj6Var.setGravity(17);
        f81 g = xyb.g(24, h8cVar, context, true);
        this.f = g;
        g.setVisibility(8);
        z8cVar.addView(yg0Var, mgf.r(117, 117, 1));
        z8cVar.addView(e9bVar, mgf.t(-2, -2, 1, 0, 12, 0, 0));
        z8cVar.addView(vj6Var, mgf.t(-2, -2, 1, 0, 8, 0, 0));
        z8cVar.addView(g, mgf.t(-1, 48, 1, 28, 16, 28, 0));
        addView(z8cVar, mgf.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, h8cVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, mgf.e(-2, -2, 17));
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
            z8c z8cVar = this.a;
            if (z) {
                ViewPropertyAnimator translationY = z8cVar.animate().translationY(f);
                m93 m93Var = m93.f;
                translationY.setInterpolator(m93Var).setDuration(250L);
                if (radialProgressView != null) {
                    radialProgressView.animate().translationY(f).setInterpolator(m93Var).setDuration(250L);
                    return;
                }
                return;
            }
            z8cVar.setTranslationY(f);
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
                    document = x57.e0(i3).W("👍");
                } else {
                    TLRPC.TL_messages_stickerSet r0 = x57.e0(i3).r0("tg_placeholders_android");
                    if (r0 == null) {
                        r0 = x57.e0(i3).p0("tg_placeholders_android");
                    }
                    if (r0 != null && (i = this.r) >= 0 && i < r0.documents.size()) {
                        document = r0.documents.get(this.r);
                    }
                    tL_messages_stickerSet = r0;
                }
                if (!ol6.e(3)) {
                    str = "130_130_firstframe";
                } else {
                    str = "130_130";
                }
                String str2 = str;
                if (document != null) {
                    q0c d = hw3.d(document.thumbs, this.K, 0.2f, false);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    this.b.o(xz5.b(document), str2, "tgs", d, tL_messages_stickerSet);
                    int i4 = this.r;
                    if (i4 != 9 && i4 != 0) {
                        yg0Var.getImageReceiver().L(2);
                        return;
                    } else {
                        yg0Var.getImageReceiver().L(1);
                        return;
                    }
                }
                x57 e0 = x57.e0(i3);
                if (tL_messages_stickerSet != null) {
                    z = false;
                }
                e0.f1("tg_placeholders_android", false, z);
                yg0Var.getImageReceiver().f();
                return;
            }
        }
        yg0Var.setImageDrawable(new vj9(2131624332, cn.M(130.0f), cn.M(130.0f)));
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
                this.L.setInterpolator(m93.h);
                this.L.addUpdateListener(new mia(this, (byte) 24));
                this.L.start();
            }
        }
        int visibility = getVisibility();
        yg0 yg0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        z8c z8cVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                z8cVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                z8cVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new nmb(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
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
        z8cVar.setAlpha(0.0f);
        z8cVar.setScaleX(0.8f);
        z8cVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new nmb(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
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
        if (i == j38.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                z8c z8cVar = this.a;
                if (z2) {
                    if (z) {
                        z8cVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.H.run();
                        return;
                    }
                    z8cVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new nmb(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().v0(false);
                } else if (z) {
                    z8cVar.animate().cancel();
                    z8cVar.setAlpha(0.0f);
                    z8cVar.setScaleX(0.8f);
                    z8cVar.setScaleY(0.8f);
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
                    z8cVar.animate().cancel();
                    z8cVar.setAlpha(1.0f);
                    z8cVar.setScaleX(1.0f);
                    z8cVar.setScaleY(1.0f);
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
        j38.f(this.x).b(this, j38.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.x).n(this, j38.A0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.I || this.y) && (i5 = this.J) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.J - getMeasuredHeight()) / 2.0f;
            z8c z8cVar = this.a;
            z8cVar.setTranslationY(z8cVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                z8cVar.animate().translationY(0.0f).setInterpolator(m93.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(m93.f).setDuration(250L);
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

    public omb(Context context) {
        this(context, null, 1, null);
    }
}
