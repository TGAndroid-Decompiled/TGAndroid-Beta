package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;
public final class os4 extends o79 {
    public boolean r;
    public boolean s;
    public final ns4 w;
    public final ns4 x;
    public final FragmentContextView y;

    public os4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        this.w = new Runnable(this) {
            public final os4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                os4 os4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = os4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            l79 l79Var = fragmentContextView2.E;
                            if (fragmentContextView2.P) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (l79Var.L(i)) {
                                boolean z = fragmentContextView2.P;
                                l79 l79Var2 = fragmentContextView2.E;
                                if (z) {
                                    l79Var2.I(0);
                                } else {
                                    l79Var2.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            wtb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = os4Var.y;
                        if (os4Var.r && VoIPService.getSharedInstance() != null) {
                            os4Var.r = false;
                            os4Var.s = true;
                            fragmentContextView3.P = false;
                            pl.f3(os4Var.w, 90L);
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
            public final os4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                os4 os4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = os4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            l79 l79Var = fragmentContextView2.E;
                            if (fragmentContextView2.P) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (l79Var.L(i)) {
                                boolean z = fragmentContextView2.P;
                                l79 l79Var2 = fragmentContextView2.E;
                                if (z) {
                                    l79Var2.I(0);
                                } else {
                                    l79Var2.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            wtb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = os4Var.y;
                        if (os4Var.r && VoIPService.getSharedInstance() != null) {
                            os4Var.r = false;
                            os4Var.s = true;
                            fragmentContextView3.P = false;
                            pl.f3(os4Var.w, 90L);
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
            i = 2131742865;
        } else {
            i = 2131742928;
        }
        accessibilityNodeInfo.setText(qf6.M0(i, null));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.U;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ns4 ns4Var = this.w;
        ns4 ns4Var2 = this.x;
        if (sharedInstance == null) {
            pl.r(ns4Var2);
            pl.r(ns4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            pl.f3(ns4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pl.r(ns4Var);
            if (this.r) {
                pl.r(ns4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.P = true;
                if (fragmentContextView.E.L(15)) {
                    boolean z = fragmentContextView.P;
                    l79 l79Var = fragmentContextView.E;
                    if (z) {
                        l79Var.I(0);
                    } else {
                        l79Var.I(14);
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
                wtb.E0().c(true);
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
