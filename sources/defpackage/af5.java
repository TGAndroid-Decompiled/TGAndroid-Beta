package defpackage;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class af5 extends FrameLayout implements nt7, VoIPService.StateListener {
    public float E;
    public final int F;
    public final x89 G;
    public final u89 H;
    public boolean I;
    public final ze5[] J;
    public boolean K;
    public float L;
    public float M;
    public final OvershootInterpolator N;
    public float O;
    public final Paint a;
    public final el0 b;
    public final el0 c;
    public float d;
    public float e;
    public float f;
    public ze5 h;
    public ze5 n;
    public float r;
    public boolean s;
    public float w;
    public final LinearGradient x;
    public final Matrix y;

    public af5(Context context, int i) {
        super(context);
        this.a = new Paint(1);
        this.b = new el0(8);
        this.c = new el0(9);
        this.r = 1.0f;
        this.y = new Matrix();
        this.E = 0.0f;
        this.J = new ze5[4];
        this.N = new OvershootInterpolator();
        this.F = i;
        for (int i2 = 0; i2 < 4; i2++) {
            this.J[i2] = new ze5(i2);
        }
        this.b.b = pl.M(37.0f);
        this.b.a = pl.M(32.0f);
        this.c.b = pl.M(37.0f);
        this.c.a = pl.M(32.0f);
        this.b.b();
        this.c.b();
        u89 u89Var = new u89(2131624331, pl.M(22.0f), pl.M(30.0f), true, null);
        this.H = u89Var;
        setWillNotDraw(false);
        ?? imageView = new ImageView(context);
        this.G = imageView;
        imageView.setAnimation(u89Var);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        this.x = new LinearGradient(0.0f, 0.0f, pl.M(350.0f), 0.0f, new int[]{-2801343, -561538, 0}, new float[]{0.0f, 0.4f, 1.0f}, Shader.TileMode.CLAMP);
    }

    private void setAmplitude(double d) {
        float min = (float) (Math.min(8500.0d, d) / 8500.0d);
        this.e = min;
        this.f = (min - this.d) / 265.0f;
    }

    public final void a() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.groupCall != null) {
            int callState = sharedInstance.getCallState();
            if (callState != 1 && callState != 2 && callState != 6 && callState != 5) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ne2.w(14, sharedInstance.getChat())) {
                    if (!sharedInstance.isMicMute()) {
                        sharedInstance.setMicMute(true, false, false);
                    }
                    setState(3);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    if (getParent() != null) {
                        ((View) getParent()).dispatchTouchEvent(obtain);
                        return;
                    }
                    return;
                }
                setState(sharedInstance.isMicMute() ? 1 : 0);
                return;
            }
            setState(2);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.S4) {
            setAmplitude(((Float) objArr[0]).floatValue() * 4000.0f);
        } else if (i == rt7.x2) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        int i;
        super.onAttachedToWindow();
        setAmplitude(0.0d);
        rt7.e().b(this, rt7.S4);
        rt7.f(this.F).b(this, rt7.x2);
        if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
            z = true;
        } else {
            z = false;
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().registerStateListener(this);
        }
        if (z) {
            i = 13;
        } else {
            i = 24;
        }
        u89 u89Var = this.H;
        u89Var.L(i);
        u89Var.J(u89Var.f - 1, false, true);
        a();
    }

    @Override
    public final void onAudioSettingsChanged() {
        boolean z;
        int i;
        if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 13;
        } else {
            i = 24;
        }
        u89 u89Var = this.H;
        if (u89Var.L(i)) {
            if (z) {
                u89Var.I(0);
            } else {
                u89Var.I(12);
            }
        }
        this.G.d();
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.e().n(this, rt7.S4);
        rt7.f(this.F).n(this, rt7.x2);
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af5.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ue5 ue5Var = ue5.f0;
        if (ue5Var != null) {
            if (ue5Var.y) {
                i = 2131754897;
            } else {
                i = 2131754811;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ag6.M0(i, null)));
        }
    }

    @Override
    public final void onStateChanged(int i) {
        a();
    }

    public void setPinnedProgress(float f) {
        this.M = f;
    }

    public void setPressedState(boolean z) {
        this.K = z;
    }

    public void setRemoveAngle(double d) {
        this.O = (float) d;
    }

    public void setState(int i) {
        String M0;
        ze5 ze5Var = this.h;
        if (ze5Var != null && ze5Var.i == i) {
            return;
        }
        this.n = ze5Var;
        ze5 ze5Var2 = this.J[i];
        this.h = ze5Var2;
        float f = 0.0f;
        if (ze5Var != null) {
            this.r = 0.0f;
        } else {
            this.r = 1.0f;
            int i2 = ze5Var2.i;
            if (i2 != 3 && i2 != 2) {
                f = 1.0f;
            }
            this.E = f;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && ne2.W(sharedInstance.getChat())) {
            M0 = ag6.M0(2131743040, null);
        } else {
            M0 = ag6.M0(2131742899, null);
        }
        if (i == 0) {
            StringBuilder l = a10.l(M0, ", ");
            l.append(ag6.M0(2131742826, null));
            M0 = l.toString();
        } else if (i == 2) {
            StringBuilder l2 = a10.l(M0, ", ");
            l2.append(ag6.M0(2131751766, null));
            M0 = l2.toString();
        } else if (i == 3) {
            StringBuilder l3 = a10.l(M0, ", ");
            l3.append(ag6.M0(2131742885, null));
            M0 = l3.toString();
        }
        setContentDescription(M0);
        invalidate();
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onCameraSwitch(boolean z) {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
