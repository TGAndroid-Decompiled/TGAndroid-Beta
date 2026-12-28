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
public final class dj4 extends jf9 {
    public final ej4 c;

    public dj4(ej4 ej4Var) {
        this.c = ej4Var;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f == 4) {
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
            ej4 ej4Var = this.c;
            if (i != ej4Var.R && i != ej4Var.N) {
                if (i == ej4Var.L) {
                    return 3;
                }
                if (i >= ej4Var.P && i < ej4Var.Q) {
                    return 4;
                }
                if (i != ej4Var.O && i != ej4Var.M) {
                    return 0;
                }
                return 5;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        String str;
        String str2;
        tub tubVar;
        String str3;
        float f;
        ej4 ej4Var = this.c;
        ArrayList arrayList = ej4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = ej4Var.d;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 0) {
            ej4Var.T = (ri4) view;
            ej4Var.t0();
        } else if (i2 == 2) {
            jge jgeVar = (jge) view;
            if (i == ej4Var.R) {
                jgeVar.setFixedSize(0);
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    jgeVar.setText(ki6.M0(2131750670, null));
                    return;
                } else {
                    jgeVar.setText(ki6.M0(2131750669, null));
                    return;
                }
            }
            jgeVar.setFixedSize(12);
        } else {
            int i3 = 1;
            if (i2 == 3) {
                wi4 wi4Var = (wi4) view;
                if (tL_exportedChatlistInvite == null) {
                    str3 = null;
                } else {
                    str3 = tL_exportedChatlistInvite.url;
                }
                TextView textView = wi4Var.n;
                hua huaVar = wi4Var.c;
                ImageView imageView = wi4Var.d;
                yb ybVar = wi4Var.f;
                yb ybVar2 = wi4Var.h;
                wi4Var.s = str3;
                if (str3 != null) {
                    if (str3.startsWith("http://")) {
                        str3 = str3.substring(7);
                    }
                    if (str3.startsWith("https://")) {
                        str3 = str3.substring(8);
                    }
                }
                huaVar.l(str3, false);
                float f2 = wi4Var.w;
                if (str3 == null) {
                    i3 = 0;
                }
                if (f2 != i3) {
                    ValueAnimator valueAnimator = wi4Var.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        wi4Var.x = null;
                    }
                    if (str3 != null) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    wi4Var.w = f;
                    vi4 vi4Var = wi4Var.e;
                    vi4Var.d = f;
                    vi4Var.invalidate();
                    ybVar.setAlpha(wi4Var.w);
                    ybVar2.setAlpha(wi4Var.w);
                    imageView.setAlpha(wi4Var.w);
                    wi4Var.n.setAlpha(1.0f - wi4Var.w);
                    huaVar.setAlpha(wi4Var.w);
                    wi4Var.b.setAlpha(1.0f - wi4Var.w);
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
                qj5 qj5Var = (qj5) view;
                Long l = (Long) ej4Var.h.get(i - ej4Var.P);
                long longValue = l.longValue();
                if (longValue >= 0) {
                    qzc b2 = ej4Var.getMessagesController().b2(l);
                    if (b2 != null) {
                        str = n6f.r(b2);
                    } else {
                        str = null;
                    }
                    str2 = null;
                    tubVar = b2;
                } else {
                    tub O0 = ej4Var.getMessagesController().O0(Long.valueOf(-longValue));
                    if (O0 != null) {
                        str = O0.title;
                        if (O0.participants_count != 0) {
                            boolean V = pe2.V(O0);
                            int i4 = O0.participants_count;
                            if (V) {
                                str2 = ki6.H(',', "Subscribers", i4);
                                tubVar = O0;
                            } else {
                                str2 = ki6.H(',', "Members", i4);
                                tubVar = O0;
                            }
                        } else if (pe2.V(O0)) {
                            str2 = ki6.N0("ChannelPublic");
                            tubVar = O0;
                        } else {
                            str2 = ki6.N0("MegaPublic");
                            tubVar = O0;
                        }
                    } else {
                        str = null;
                        str2 = null;
                        tubVar = O0;
                    }
                }
                if (arrayList.contains(l)) {
                    qj5Var.setForbiddenCheck(false);
                    qj5Var.c(ej4Var.e.contains(l), false);
                } else {
                    qj5Var.setForbiddenCheck(true);
                    qj5Var.c(false, false);
                    if (tubVar instanceof qzc) {
                        if (((qzc) tubVar).bot) {
                            str2 = ki6.M0(2131750694, null);
                        } else {
                            str2 = ki6.M0(2131750662, null);
                        }
                    } else if (tubVar instanceof tub) {
                        if (pe2.V(tubVar)) {
                            str2 = ki6.M0(2131750692, null);
                        } else {
                            str2 = ki6.M0(2131750681, null);
                        }
                    }
                }
                qj5Var.setTag(l);
                qj5Var.d(tubVar, str, str2);
            } else if (i2 == 5) {
                fs4 fs4Var = (fs4) view;
                if (fs4Var == ej4Var.S) {
                    ej4Var.S = null;
                }
                if (i == ej4Var.M) {
                    fs4Var.b(ki6.M0(2131748791, null), false);
                    fs4Var.a("", null);
                    return;
                }
                ej4Var.S = fs4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    ej4Var.s0(false);
                    return;
                }
                fs4Var.b(ki6.M0(2131750676, null), false);
                fs4Var.a("", null);
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        ej4 ej4Var = this.c;
        View view2 = null;
        if (i == 0) {
            Activity parentActivity = ej4Var.getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            ?? imageView = new ImageView(parentActivity);
            imageView.f(2131624028, 90, 90, null);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.d();
            imageView.setImportantForAccessibility(2);
            frameLayout.addView(imageView, nqh.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            vxa vxaVar = new vxa(parentActivity);
            frameLayout.a = vxaVar;
            cke.X(vxaVar, aje.v6, null);
            vxaVar.setTextSize(1, 14.0f);
            vxaVar.setGravity(17);
            vxaVar.setLines(2);
            frameLayout.addView(vxaVar, nqh.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            view = frameLayout;
        } else {
            if (i == 2) {
                view2 = new jge(ej4Var.getParentActivity());
            } else if (i == 3) {
                View cj4Var = new cj4(this, ej4Var.getParentActivity(), ej4Var);
                cj4Var.setLayoutParams(new wf9(-1, -2));
                cke.h(aje.X5, null, cj4Var);
                view2 = cj4Var;
            } else if (i == 4) {
                View qj5Var = new qj5(ej4Var.getParentActivity(), 1, 0, false);
                cke.h(aje.X5, null, qj5Var);
                view = qj5Var;
            } else if (i == 5) {
                View fs4Var = new fs4(ej4Var.getParentActivity());
                cke.h(aje.X5, null, fs4Var);
                view = fs4Var;
            }
            return new kg9(view2);
        }
        view2 = view;
        return new kg9(view2);
    }
}
