package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;
public final class rt4 extends gb9 {
    public boolean r;
    public boolean s;
    public final qt4 w;
    public final qt4 x;
    public final FragmentContextView y;

    public rt4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        this.w = new Runnable(this) {
            public final rt4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                rt4 rt4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = rt4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            db9 db9Var = fragmentContextView2.E;
                            if (fragmentContextView2.P) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (db9Var.L(i)) {
                                boolean z = fragmentContextView2.P;
                                db9 db9Var2 = fragmentContextView2.E;
                                if (z) {
                                    db9Var2.I(0);
                                } else {
                                    db9Var2.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            cyb.D0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = rt4Var.y;
                        if (rt4Var.r && VoIPService.getSharedInstance() != null) {
                            rt4Var.r = false;
                            rt4Var.s = true;
                            fragmentContextView3.P = false;
                            bm.g3(rt4Var.w, 90L);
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
            public final rt4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                rt4 rt4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = rt4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            db9 db9Var = fragmentContextView2.E;
                            if (fragmentContextView2.P) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (db9Var.L(i)) {
                                boolean z = fragmentContextView2.P;
                                db9 db9Var2 = fragmentContextView2.E;
                                if (z) {
                                    db9Var2.I(0);
                                } else {
                                    db9Var2.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            cyb.D0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = rt4Var.y;
                        if (rt4Var.r && VoIPService.getSharedInstance() != null) {
                            rt4Var.r = false;
                            rt4Var.s = true;
                            fragmentContextView3.P = false;
                            bm.g3(rt4Var.w, 90L);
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
            i = 2131742784;
        } else {
            i = 2131742847;
        }
        accessibilityNodeInfo.setText(hi6.M0(i, null));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.U;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        qt4 qt4Var = this.w;
        qt4 qt4Var2 = this.x;
        if (sharedInstance == null) {
            bm.r(qt4Var2);
            bm.r(qt4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            bm.g3(qt4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bm.r(qt4Var);
            if (this.r) {
                bm.r(qt4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.P = true;
                if (fragmentContextView.E.L(15)) {
                    boolean z = fragmentContextView.P;
                    db9 db9Var = fragmentContextView.E;
                    if (z) {
                        db9Var.I(0);
                    } else {
                        db9Var.I(14);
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
                cyb.D0().c(true);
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
