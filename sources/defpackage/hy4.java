package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import org.telegram.ui.Components.FragmentContextView;
public final class hy4 extends AnimatorListenerAdapter {
    public final byte a;
    public final FragmentContextView b;

    public hy4(FragmentContextView fragmentContextView, byte b) {
        this.a = b;
        this.b = fragmentContextView;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        FragmentContextView fragmentContextView = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = fragmentContextView.f;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    fragmentContextView.f = null;
                    return;
                }
                return;
            case 1:
                fragmentContextView.x0.e();
                AnimatorSet animatorSet2 = fragmentContextView.f;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    fragmentContextView.setVisibility(8);
                    oy4 oy4Var = fragmentContextView.s0;
                    if (oy4Var != null) {
                        ((zxa) oy4Var).b(false);
                    }
                    fragmentContextView.f = null;
                    if (fragmentContextView.A0) {
                        fragmentContextView.e(false);
                    } else if (fragmentContextView.z0) {
                        fragmentContextView.a(false);
                    } else if (fragmentContextView.B0) {
                        fragmentContextView.g(false);
                    } else if (fragmentContextView.C0) {
                        fragmentContextView.c(false);
                    }
                    fragmentContextView.A0 = false;
                    fragmentContextView.z0 = false;
                    fragmentContextView.B0 = false;
                    fragmentContextView.C0 = false;
                    return;
                }
                return;
            case 2:
                fragmentContextView.x0.e();
                AnimatorSet animatorSet3 = fragmentContextView.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    oy4 oy4Var2 = fragmentContextView.s0;
                    if (oy4Var2 != null) {
                        ((zxa) oy4Var2).b(false);
                    }
                    fragmentContextView.f = null;
                    if (fragmentContextView.A0) {
                        fragmentContextView.e(false);
                    } else if (fragmentContextView.z0) {
                        fragmentContextView.a(false);
                    } else if (fragmentContextView.B0) {
                        fragmentContextView.g(false);
                    } else if (fragmentContextView.C0) {
                        fragmentContextView.c(false);
                    }
                    fragmentContextView.A0 = false;
                    fragmentContextView.z0 = false;
                    fragmentContextView.B0 = false;
                    fragmentContextView.C0 = false;
                    return;
                }
                return;
            case 3:
                fragmentContextView.x0.e();
                AnimatorSet animatorSet4 = fragmentContextView.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    fragmentContextView.setVisibility(8);
                    fragmentContextView.f = null;
                    if (fragmentContextView.A0) {
                        fragmentContextView.e(false);
                    } else if (fragmentContextView.z0) {
                        fragmentContextView.a(false);
                    } else if (fragmentContextView.B0) {
                        fragmentContextView.g(false);
                    } else if (fragmentContextView.C0) {
                        fragmentContextView.c(false);
                    }
                    fragmentContextView.A0 = false;
                    fragmentContextView.z0 = false;
                    fragmentContextView.B0 = false;
                    fragmentContextView.C0 = false;
                    return;
                }
                return;
            case 4:
                fragmentContextView.x0.e();
                AnimatorSet animatorSet5 = fragmentContextView.f;
                if (animatorSet5 != null && animatorSet5.equals(animator)) {
                    oy4 oy4Var3 = fragmentContextView.s0;
                    if (oy4Var3 != null) {
                        ((zxa) oy4Var3).b(false);
                    }
                    fragmentContextView.f = null;
                    if (fragmentContextView.A0) {
                        fragmentContextView.e(false);
                    } else if (fragmentContextView.z0) {
                        fragmentContextView.a(false);
                    } else if (fragmentContextView.B0) {
                        fragmentContextView.g(false);
                    } else if (fragmentContextView.C0) {
                        fragmentContextView.c(false);
                    }
                    fragmentContextView.A0 = false;
                    fragmentContextView.z0 = false;
                    fragmentContextView.B0 = false;
                    fragmentContextView.C0 = false;
                    return;
                }
                return;
            case 5:
                fragmentContextView.x0.e();
                AnimatorSet animatorSet6 = fragmentContextView.f;
                if (animatorSet6 != null && animatorSet6.equals(animator)) {
                    fragmentContextView.setVisibility(8);
                    fragmentContextView.f = null;
                    if (fragmentContextView.A0) {
                        fragmentContextView.e(false);
                    } else if (fragmentContextView.z0) {
                        fragmentContextView.a(false);
                    } else if (fragmentContextView.B0) {
                        fragmentContextView.g(false);
                    } else if (fragmentContextView.C0) {
                        fragmentContextView.c(false);
                    }
                    fragmentContextView.A0 = false;
                    fragmentContextView.z0 = false;
                    fragmentContextView.B0 = false;
                    fragmentContextView.C0 = false;
                    return;
                }
                return;
            case 6:
                fragmentContextView.x0.e();
                AnimatorSet animatorSet7 = fragmentContextView.f;
                if (animatorSet7 != null && animatorSet7.equals(animator)) {
                    fragmentContextView.W = false;
                    fragmentContextView.f = null;
                    fragmentContextView.e(false);
                    return;
                }
                return;
            case 7:
                fragmentContextView.y0.e();
                AnimatorSet animatorSet8 = fragmentContextView.f;
                if (animatorSet8 != null && animatorSet8.equals(animator)) {
                    fragmentContextView.f = null;
                }
                if (fragmentContextView.A0) {
                    fragmentContextView.e(false);
                } else if (fragmentContextView.z0) {
                    fragmentContextView.a(false);
                } else if (fragmentContextView.B0) {
                    fragmentContextView.g(false);
                } else if (fragmentContextView.C0) {
                    fragmentContextView.c(false);
                }
                fragmentContextView.A0 = false;
                fragmentContextView.z0 = false;
                fragmentContextView.B0 = false;
                fragmentContextView.C0 = false;
                fragmentContextView.n();
                return;
            case 8:
                fragmentContextView.x0.e();
                AnimatorSet animatorSet9 = fragmentContextView.f;
                if (animatorSet9 != null && animatorSet9.equals(animator)) {
                    fragmentContextView.setVisibility(8);
                    fragmentContextView.f = null;
                    if (fragmentContextView.A0) {
                        fragmentContextView.e(false);
                    } else if (fragmentContextView.z0) {
                        fragmentContextView.a(false);
                    } else if (fragmentContextView.B0) {
                        fragmentContextView.g(false);
                    } else if (fragmentContextView.C0) {
                        fragmentContextView.c(false);
                    }
                    fragmentContextView.A0 = false;
                    fragmentContextView.z0 = false;
                    fragmentContextView.B0 = false;
                    fragmentContextView.C0 = false;
                    return;
                }
                return;
            case 9:
                fragmentContextView.x0.e();
                AnimatorSet animatorSet10 = fragmentContextView.f;
                if (animatorSet10 != null && animatorSet10.equals(animator)) {
                    fragmentContextView.W = false;
                    fragmentContextView.f = null;
                    fragmentContextView.a(false);
                    return;
                }
                return;
            case 10:
                fragmentContextView.y0.e();
                AnimatorSet animatorSet11 = fragmentContextView.f;
                if (animatorSet11 != null && animatorSet11.equals(animator)) {
                    fragmentContextView.f = null;
                }
                if (fragmentContextView.A0) {
                    fragmentContextView.e(false);
                } else if (fragmentContextView.z0) {
                    fragmentContextView.a(false);
                } else if (fragmentContextView.B0) {
                    fragmentContextView.g(false);
                } else if (fragmentContextView.C0) {
                    fragmentContextView.c(false);
                }
                fragmentContextView.A0 = false;
                fragmentContextView.z0 = false;
                fragmentContextView.B0 = false;
                fragmentContextView.C0 = false;
                fragmentContextView.n();
                return;
            default:
                AnimatorSet animatorSet12 = fragmentContextView.f;
                if (animatorSet12 != null && animatorSet12.equals(animator)) {
                    fragmentContextView.setVisibility(8);
                    fragmentContextView.f = null;
                    return;
                }
                return;
        }
    }
}
