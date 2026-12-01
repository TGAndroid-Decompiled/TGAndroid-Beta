package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;
public final class tr4 extends r69 {
    public boolean r;
    public boolean s;
    public final sr4 w;
    public final sr4 x;
    public final FragmentContextView y;

    public tr4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        this.w = new Runnable(this) {
            public final tr4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                tr4 tr4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = tr4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            o69 o69Var = fragmentContextView2.E;
                            if (fragmentContextView2.P) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (o69Var.K(i)) {
                                boolean z = fragmentContextView2.P;
                                o69 o69Var2 = fragmentContextView2.E;
                                if (z) {
                                    o69Var2.H(0);
                                } else {
                                    o69Var2.H(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            zsb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = tr4Var.y;
                        if (tr4Var.r && VoIPService.getSharedInstance() != null) {
                            tr4Var.r = false;
                            tr4Var.s = true;
                            fragmentContextView3.P = false;
                            gl.e3(tr4Var.w, 90L);
                            try {
                                fragmentContextView3.y.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        return;
                }
            }
        };
        this.x = new Runnable(this) {
            public final tr4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                tr4 tr4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = tr4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            o69 o69Var = fragmentContextView2.E;
                            if (fragmentContextView2.P) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (o69Var.K(i)) {
                                boolean z = fragmentContextView2.P;
                                o69 o69Var2 = fragmentContextView2.E;
                                if (z) {
                                    o69Var2.H(0);
                                } else {
                                    o69Var2.H(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            zsb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = tr4Var.y;
                        if (tr4Var.r && VoIPService.getSharedInstance() != null) {
                            tr4Var.r = false;
                            tr4Var.s = true;
                            fragmentContextView3.P = false;
                            gl.e3(tr4Var.w, 90L);
                            try {
                                fragmentContextView3.y.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        return;
                }
            }
        };
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        if (this.y.P) {
            i = 2131742874;
        } else {
            i = 2131742937;
        }
        accessibilityNodeInfo.setText(ue6.M0(i, null));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.U;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        sr4 sr4Var = this.w;
        sr4 sr4Var2 = this.x;
        if (sharedInstance == null) {
            gl.r(sr4Var2);
            gl.r(sr4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            gl.e3(sr4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            gl.r(sr4Var);
            if (this.r) {
                gl.r(sr4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.P = true;
                if (fragmentContextView.E.K(15)) {
                    boolean z = fragmentContextView.P;
                    o69 o69Var = fragmentContextView.E;
                    if (z) {
                        o69Var.H(0);
                    } else {
                        o69Var.H(14);
                    }
                }
                fragmentContextView.y.d();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        fragmentContextView.y.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                this.s = false;
                zsb.E0().c(true);
                fragmentContextView.a.h(true);
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
