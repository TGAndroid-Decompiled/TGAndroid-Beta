package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;
public final class sy4 extends yj9 {
    public boolean r;
    public boolean s;
    public final ry4 w;
    public final ry4 x;
    public final FragmentContextView y;

    public sy4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        this.w = new Runnable(this) {
            public final sy4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                sy4 sy4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = sy4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            vj9 vj9Var = fragmentContextView2.H;
                            if (fragmentContextView2.S) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (vj9Var.L(i)) {
                                boolean z = fragmentContextView2.S;
                                vj9 vj9Var2 = fragmentContextView2.H;
                                if (z) {
                                    vj9Var2.I(0);
                                } else {
                                    vj9Var2.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            l8c.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = sy4Var.y;
                        if (sy4Var.r && VoIPService.getSharedInstance() != null) {
                            sy4Var.r = false;
                            sy4Var.s = true;
                            fragmentContextView3.S = false;
                            cn.h3(sy4Var.w, 90L);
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
            public final sy4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                sy4 sy4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = sy4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            vj9 vj9Var = fragmentContextView2.H;
                            if (fragmentContextView2.S) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (vj9Var.L(i)) {
                                boolean z = fragmentContextView2.S;
                                vj9 vj9Var2 = fragmentContextView2.H;
                                if (z) {
                                    vj9Var2.I(0);
                                } else {
                                    vj9Var2.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            l8c.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = sy4Var.y;
                        if (sy4Var.r && VoIPService.getSharedInstance() != null) {
                            sy4Var.r = false;
                            sy4Var.s = true;
                            fragmentContextView3.S = false;
                            cn.h3(sy4Var.w, 90L);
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
        if (this.y.S) {
            i = 2131742672;
        } else {
            i = 2131742735;
        }
        accessibilityNodeInfo.setText(xo6.M0(i, null));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.a0;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ry4 ry4Var = this.w;
        ry4 ry4Var2 = this.x;
        if (sharedInstance == null) {
            cn.r(ry4Var2);
            cn.r(ry4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            cn.h3(ry4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cn.r(ry4Var);
            if (this.r) {
                cn.r(ry4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.S = true;
                if (fragmentContextView.H.L(15)) {
                    boolean z = fragmentContextView.S;
                    vj9 vj9Var = fragmentContextView.H;
                    if (z) {
                        vj9Var.I(0);
                    } else {
                        vj9Var.I(14);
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
                l8c.E0().c(true);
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
