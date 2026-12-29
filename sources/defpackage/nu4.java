package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;
public final class nu4 extends lc9 {
    public boolean r;
    public boolean s;
    public final mu4 w;
    public final mu4 x;
    public final FragmentContextView y;

    public nu4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        this.w = new Runnable(this) {
            public final nu4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                nu4 nu4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = nu4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            ic9 ic9Var = fragmentContextView2.H;
                            if (fragmentContextView2.S) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (ic9Var.L(i)) {
                                boolean z = fragmentContextView2.S;
                                ic9 ic9Var2 = fragmentContextView2.H;
                                if (z) {
                                    ic9Var2.I(0);
                                } else {
                                    ic9Var2.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            yle.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = nu4Var.y;
                        if (nu4Var.r && VoIPService.getSharedInstance() != null) {
                            nu4Var.r = false;
                            nu4Var.s = true;
                            fragmentContextView3.S = false;
                            nm.i3(nu4Var.w, 90L);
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
            public final nu4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                nu4 nu4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = nu4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            ic9 ic9Var = fragmentContextView2.H;
                            if (fragmentContextView2.S) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (ic9Var.L(i)) {
                                boolean z = fragmentContextView2.S;
                                ic9 ic9Var2 = fragmentContextView2.H;
                                if (z) {
                                    ic9Var2.I(0);
                                } else {
                                    ic9Var2.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            yle.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = nu4Var.y;
                        if (nu4Var.r && VoIPService.getSharedInstance() != null) {
                            nu4Var.r = false;
                            nu4Var.s = true;
                            fragmentContextView3.S = false;
                            nm.i3(nu4Var.w, 90L);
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
            i = 2131742640;
        } else {
            i = 2131742703;
        }
        accessibilityNodeInfo.setText(fj6.M0(i, null));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.a0;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        mu4 mu4Var = this.w;
        mu4 mu4Var2 = this.x;
        if (sharedInstance == null) {
            nm.r(mu4Var2);
            nm.r(mu4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            nm.i3(mu4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            nm.r(mu4Var);
            if (this.r) {
                nm.r(mu4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.S = true;
                if (fragmentContextView.H.L(15)) {
                    boolean z = fragmentContextView.S;
                    ic9 ic9Var = fragmentContextView.H;
                    if (z) {
                        ic9Var.I(0);
                    } else {
                        ic9Var.I(14);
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
                yle.E0().c(true);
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
