package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_chatlists;
public final class ej4 extends bh9 {
    public final fj4 c;

    public ej4(fj4 fj4Var) {
        this.c = fj4Var;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.K;
    }

    @Override
    public final int d(int i) {
        if (i != 0) {
            fj4 fj4Var = this.c;
            if (i != fj4Var.R && i != fj4Var.N) {
                if (i == fj4Var.L) {
                    return 3;
                }
                if (i >= fj4Var.P && i < fj4Var.Q) {
                    return 4;
                }
                if (i != fj4Var.O && i != fj4Var.M) {
                    return 0;
                }
                return 5;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        String str;
        String str2;
        bxb bxbVar;
        String str3;
        float f;
        fj4 fj4Var = this.c;
        ArrayList arrayList = fj4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = fj4Var.d;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 0) {
            fj4Var.T = (si4) view;
            fj4Var.t0();
        } else if (i2 == 2) {
            fje fjeVar = (fje) view;
            if (i == fj4Var.R) {
                fjeVar.setFixedSize(0);
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    fjeVar.setText(fj6.M0(2131750670, null));
                    return;
                } else {
                    fjeVar.setText(fj6.M0(2131750669, null));
                    return;
                }
            }
            fjeVar.setFixedSize(12);
        } else {
            int i3 = 1;
            if (i2 == 3) {
                xi4 xi4Var = (xi4) view;
                if (tL_exportedChatlistInvite == null) {
                    str3 = null;
                } else {
                    str3 = tL_exportedChatlistInvite.url;
                }
                TextView textView = xi4Var.n;
                bwa bwaVar = xi4Var.c;
                ImageView imageView = xi4Var.d;
                yb ybVar = xi4Var.f;
                yb ybVar2 = xi4Var.h;
                xi4Var.s = str3;
                if (str3 != null) {
                    if (str3.startsWith("http://")) {
                        str3 = str3.substring(7);
                    }
                    if (str3.startsWith("https://")) {
                        str3 = str3.substring(8);
                    }
                }
                bwaVar.l(str3, false);
                float f2 = xi4Var.w;
                if (str3 == null) {
                    i3 = 0;
                }
                if (f2 != i3) {
                    ValueAnimator valueAnimator = xi4Var.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        xi4Var.x = null;
                    }
                    if (str3 != null) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    xi4Var.w = f;
                    wi4 wi4Var = xi4Var.e;
                    wi4Var.d = f;
                    wi4Var.invalidate();
                    ybVar.setAlpha(xi4Var.w);
                    ybVar2.setAlpha(xi4Var.w);
                    imageView.setAlpha(xi4Var.w);
                    xi4Var.n.setAlpha(1.0f - xi4Var.w);
                    bwaVar.setAlpha(xi4Var.w);
                    xi4Var.b.setAlpha(1.0f - xi4Var.w);
                    if (str3 == null) {
                        textView.setVisibility(0);
                        imageView.setVisibility(8);
                        ybVar.setVisibility(8);
                        ybVar2.setVisibility(8);
                        return;
                    }
                    textView.setVisibility(8);
                    imageView.setVisibility(0);
                    ybVar.setVisibility(0);
                    ybVar2.setVisibility(0);
                }
            } else if (i2 == 4) {
                sj5 sj5Var = (sj5) view;
                Long l = (Long) fj4Var.h.get(i - fj4Var.P);
                long longValue = l.longValue();
                if (longValue >= 0) {
                    k2d b2 = fj4Var.getMessagesController().b2(l);
                    if (b2 != null) {
                        str = faf.r(b2);
                    } else {
                        str = null;
                    }
                    str2 = null;
                    bxbVar = b2;
                } else {
                    bxb O0 = fj4Var.getMessagesController().O0(Long.valueOf(-longValue));
                    if (O0 != null) {
                        str = O0.title;
                        if (O0.participants_count != 0) {
                            boolean V = qe2.V(O0);
                            int i4 = O0.participants_count;
                            if (V) {
                                str2 = fj6.H(',', "Subscribers", i4);
                                bxbVar = O0;
                            } else {
                                str2 = fj6.H(',', "Members", i4);
                                bxbVar = O0;
                            }
                        } else if (qe2.V(O0)) {
                            str2 = fj6.N0("ChannelPublic");
                            bxbVar = O0;
                        } else {
                            str2 = fj6.N0("MegaPublic");
                            bxbVar = O0;
                        }
                    } else {
                        str = null;
                        str2 = null;
                        bxbVar = O0;
                    }
                }
                if (arrayList.contains(l)) {
                    sj5Var.setForbiddenCheck(false);
                    sj5Var.c(fj4Var.e.contains(l), false);
                } else {
                    sj5Var.setForbiddenCheck(true);
                    sj5Var.c(false, false);
                    if (bxbVar instanceof k2d) {
                        if (((k2d) bxbVar).bot) {
                            str2 = fj6.M0(2131750694, null);
                        } else {
                            str2 = fj6.M0(2131750662, null);
                        }
                    } else if (bxbVar instanceof bxb) {
                        if (qe2.V(bxbVar)) {
                            str2 = fj6.M0(2131750692, null);
                        } else {
                            str2 = fj6.M0(2131750681, null);
                        }
                    }
                }
                sj5Var.setTag(l);
                sj5Var.d(bxbVar, str, str2);
            } else if (i2 == 5) {
                gs4 gs4Var = (gs4) view;
                if (gs4Var == fj4Var.S) {
                    fj4Var.S = null;
                }
                if (i == fj4Var.M) {
                    gs4Var.b(fj6.M0(2131748791, null), false);
                    gs4Var.a("", null);
                    return;
                }
                fj4Var.S = gs4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    fj4Var.s0(false);
                    return;
                }
                gs4Var.b(fj6.M0(2131750676, null), false);
                gs4Var.a("", null);
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        fj4 fj4Var = this.c;
        View view2 = null;
        if (i == 0) {
            Activity parentActivity = fj4Var.getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            ?? imageView = new ImageView(parentActivity);
            imageView.f(2131624028, 90, 90, null);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.d();
            imageView.setImportantForAccessibility(2);
            frameLayout.addView(imageView, euh.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            qza qzaVar = new qza(parentActivity);
            frameLayout.a = qzaVar;
            ane.X(qzaVar, yle.v6, null);
            qzaVar.setTextSize(1, 14.0f);
            qzaVar.setGravity(17);
            qzaVar.setLines(2);
            frameLayout.addView(qzaVar, euh.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            view = frameLayout;
        } else {
            if (i == 2) {
                view2 = new fje(fj4Var.getParentActivity());
            } else if (i == 3) {
                View dj4Var = new dj4(this, fj4Var.getParentActivity(), fj4Var);
                dj4Var.setLayoutParams(new oh9(-1, -2));
                ane.h(yle.X5, null, dj4Var);
                view2 = dj4Var;
            } else if (i == 4) {
                View sj5Var = new sj5(fj4Var.getParentActivity(), 1, 0, false);
                ane.h(yle.X5, null, sj5Var);
                view = sj5Var;
            } else if (i == 5) {
                View gs4Var = new gs4(fj4Var.getParentActivity());
                ane.h(yle.X5, null, gs4Var);
                view = gs4Var;
            }
            return new ci9(view2);
        }
        view2 = view;
        return new ci9(view2);
    }
}
