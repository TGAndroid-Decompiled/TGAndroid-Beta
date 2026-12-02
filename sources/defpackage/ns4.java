package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;
public final class ns4 extends o79 {
    public boolean r;
    public boolean s;
    public final ms4 w;
    public final ms4 x;
    public final FragmentContextView y;

    public ns4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        this.w = new Runnable(this) {
            public final ns4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                ns4 ns4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = ns4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            l79 l79Var = fragmentContextView2.E;
                            if (fragmentContextView2.P) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (l79Var.K(i)) {
                                boolean z = fragmentContextView2.P;
                                l79 l79Var2 = fragmentContextView2.E;
                                if (z) {
                                    l79Var2.H(0);
                                } else {
                                    l79Var2.H(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            xtb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = ns4Var.y;
                        if (ns4Var.r && VoIPService.getSharedInstance() != null) {
                            ns4Var.r = false;
                            ns4Var.s = true;
                            fragmentContextView3.P = false;
                            ol.e3(ns4Var.w, 90L);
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
            public final ns4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                ns4 ns4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = ns4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            l79 l79Var = fragmentContextView2.E;
                            if (fragmentContextView2.P) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (l79Var.K(i)) {
                                boolean z = fragmentContextView2.P;
                                l79 l79Var2 = fragmentContextView2.E;
                                if (z) {
                                    l79Var2.H(0);
                                } else {
                                    l79Var2.H(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            xtb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = ns4Var.y;
                        if (ns4Var.r && VoIPService.getSharedInstance() != null) {
                            ns4Var.r = false;
                            ns4Var.s = true;
                            fragmentContextView3.P = false;
                            ol.e3(ns4Var.w, 90L);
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
            i = 2131742868;
        } else {
            i = 2131742931;
        }
        accessibilityNodeInfo.setText(pf6.M0(i, null));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.U;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ms4 ms4Var = this.w;
        ms4 ms4Var2 = this.x;
        if (sharedInstance == null) {
            ol.r(ms4Var2);
            ol.r(ms4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            ol.e3(ms4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ol.r(ms4Var);
            if (this.r) {
                ol.r(ms4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.P = true;
                if (fragmentContextView.E.K(15)) {
                    boolean z = fragmentContextView.P;
                    l79 l79Var = fragmentContextView.E;
                    if (z) {
                        l79Var.H(0);
                    } else {
                        l79Var.H(14);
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
                xtb.E0().c(true);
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
