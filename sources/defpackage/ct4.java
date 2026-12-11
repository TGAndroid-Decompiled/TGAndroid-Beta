package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;
public final class ct4 extends ca9 {
    public boolean r;
    public boolean s;
    public final bt4 w;
    public final bt4 x;
    public final FragmentContextView y;

    public ct4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        this.w = new Runnable(this) {
            public final ct4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                ct4 ct4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = ct4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            z99 z99Var = fragmentContextView2.E;
                            if (fragmentContextView2.P) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (z99Var.L(i)) {
                                boolean z = fragmentContextView2.P;
                                z99 z99Var2 = fragmentContextView2.E;
                                if (z) {
                                    z99Var2.I(0);
                                } else {
                                    z99Var2.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            jwb.F0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = ct4Var.y;
                        if (ct4Var.r && VoIPService.getSharedInstance() != null) {
                            ct4Var.r = false;
                            ct4Var.s = true;
                            fragmentContextView3.P = false;
                            am.g3(ct4Var.w, 90L);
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
            public final ct4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                ct4 ct4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = ct4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            z99 z99Var = fragmentContextView2.E;
                            if (fragmentContextView2.P) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (z99Var.L(i)) {
                                boolean z = fragmentContextView2.P;
                                z99 z99Var2 = fragmentContextView2.E;
                                if (z) {
                                    z99Var2.I(0);
                                } else {
                                    z99Var2.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            jwb.F0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = ct4Var.y;
                        if (ct4Var.r && VoIPService.getSharedInstance() != null) {
                            ct4Var.r = false;
                            ct4Var.s = true;
                            fragmentContextView3.P = false;
                            am.g3(ct4Var.w, 90L);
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
            i = 2131742801;
        } else {
            i = 2131742864;
        }
        accessibilityNodeInfo.setText(jh6.M0(i, null));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.U;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        bt4 bt4Var = this.w;
        bt4 bt4Var2 = this.x;
        if (sharedInstance == null) {
            am.r(bt4Var2);
            am.r(bt4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            am.g3(bt4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            am.r(bt4Var);
            if (this.r) {
                am.r(bt4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.P = true;
                if (fragmentContextView.E.L(15)) {
                    boolean z = fragmentContextView.P;
                    z99 z99Var = fragmentContextView.E;
                    if (z) {
                        z99Var.I(0);
                    } else {
                        z99Var.I(14);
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
                jwb.F0().c(true);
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
