package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
public final class ch4 extends lc9 {
    public final dh4 c;

    public ch4(dh4 dh4Var) {
        this.c = dh4Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.H;
    }

    @Override
    public final int d(int i) {
        if (i != 0) {
            dh4 dh4Var = this.c;
            if (i != dh4Var.O && i != dh4Var.K) {
                if (i == dh4Var.I) {
                    return 3;
                }
                if (i >= dh4Var.M && i < dh4Var.N) {
                    return 4;
                }
                if (i != dh4Var.L && i != dh4Var.J) {
                    return 0;
                }
                return 5;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        String str3;
        float f;
        dh4 dh4Var = this.c;
        ArrayList arrayList = dh4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = dh4Var.d;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            dh4Var.Q = (rg4) view;
            dh4Var.l0();
        } else if (i2 == 2) {
            grb grbVar = (grb) view;
            if (i == dh4Var.O) {
                grbVar.setFixedSize(0);
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    grbVar.setText(pf6.M0(2131750704, null));
                    return;
                } else {
                    grbVar.setText(pf6.M0(2131750703, null));
                    return;
                }
            }
            grbVar.setFixedSize(12);
        } else {
            int i3 = 1;
            if (i2 == 3) {
                vg4 vg4Var = (vg4) view;
                if (tL_exportedChatlistInvite == null) {
                    str3 = null;
                } else {
                    str3 = tL_exportedChatlistInvite.url;
                }
                TextView textView = vg4Var.n;
                ura uraVar = vg4Var.c;
                ImageView imageView = vg4Var.d;
                xb xbVar = vg4Var.f;
                xb xbVar2 = vg4Var.h;
                vg4Var.s = str3;
                if (str3 != null) {
                    if (str3.startsWith("http://")) {
                        str3 = str3.substring(7);
                    }
                    if (str3.startsWith("https://")) {
                        str3 = str3.substring(8);
                    }
                }
                uraVar.l(str3, false);
                float f2 = vg4Var.w;
                if (str3 == null) {
                    i3 = 0;
                }
                if (f2 != i3) {
                    ValueAnimator valueAnimator = vg4Var.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        vg4Var.x = null;
                    }
                    if (str3 != null) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    vg4Var.w = f;
                    ug4 ug4Var = vg4Var.e;
                    ug4Var.d = f;
                    ug4Var.invalidate();
                    xbVar.setAlpha(vg4Var.w);
                    xbVar2.setAlpha(vg4Var.w);
                    imageView.setAlpha(vg4Var.w);
                    vg4Var.n.setAlpha(1.0f - vg4Var.w);
                    uraVar.setAlpha(vg4Var.w);
                    vg4Var.b.setAlpha(1.0f - vg4Var.w);
                    if (str3 == null) {
                        textView.setVisibility(0);
                        imageView.setVisibility(8);
                        xbVar.setVisibility(8);
                        xbVar2.setVisibility(8);
                        return;
                    }
                    textView.setVisibility(8);
                    imageView.setVisibility(0);
                    xbVar.setVisibility(0);
                    xbVar2.setVisibility(0);
                }
            } else if (i2 == 4) {
                vg5 vg5Var = (vg5) view;
                Long l = (Long) dh4Var.h.get(i - dh4Var.M);
                long longValue = l.longValue();
                if (longValue >= 0) {
                    TLRPC.User X1 = dh4Var.getMessagesController().X1(l);
                    if (X1 != null) {
                        str = mhc.r(X1);
                    } else {
                        str = null;
                    }
                    str2 = null;
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = dh4Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        str = M0.title;
                        if (M0.participants_count != 0) {
                            boolean V = ne2.V(M0);
                            int i4 = M0.participants_count;
                            if (V) {
                                str2 = pf6.H(',', "Subscribers", i4);
                                chat = M0;
                            } else {
                                str2 = pf6.H(',', "Members", i4);
                                chat = M0;
                            }
                        } else if (ne2.V(M0)) {
                            str2 = pf6.N0("ChannelPublic");
                            chat = M0;
                        } else {
                            str2 = pf6.N0("MegaPublic");
                            chat = M0;
                        }
                    } else {
                        str = null;
                        str2 = null;
                        chat = M0;
                    }
                }
                if (arrayList.contains(l)) {
                    vg5Var.setForbiddenCheck(false);
                    vg5Var.c(dh4Var.e.contains(l), false);
                } else {
                    vg5Var.setForbiddenCheck(true);
                    vg5Var.c(false, false);
                    if (chat instanceof TLRPC.User) {
                        if (((TLRPC.User) chat).bot) {
                            str2 = pf6.M0(2131750728, null);
                        } else {
                            str2 = pf6.M0(2131750696, null);
                        }
                    } else if (chat instanceof TLRPC.Chat) {
                        if (ne2.V(chat)) {
                            str2 = pf6.M0(2131750726, null);
                        } else {
                            str2 = pf6.M0(2131750715, null);
                        }
                    }
                }
                vg5Var.setTag(l);
                vg5Var.d(chat, str, str2);
            } else if (i2 == 5) {
                fq4 fq4Var = (fq4) view;
                if (fq4Var == dh4Var.P) {
                    dh4Var.P = null;
                }
                if (i == dh4Var.J) {
                    fq4Var.b(pf6.M0(2131748895, null), false);
                    fq4Var.a("", null);
                    return;
                }
                dh4Var.P = fq4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    dh4Var.k0(false);
                    return;
                }
                fq4Var.b(pf6.M0(2131750710, null), false);
                fq4Var.a("", null);
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        dh4 dh4Var = this.c;
        View view2 = null;
        if (i == 0) {
            Activity parentActivity = dh4Var.getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            ?? imageView = new ImageView(parentActivity);
            imageView.f(2131624028, 90, 90, null);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.d();
            imageView.setImportantForAccessibility(2);
            frameLayout.addView(imageView, tye.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            lva lvaVar = new lva(parentActivity);
            frameLayout.a = lvaVar;
            vub.X(lvaVar, xtb.B6, null);
            lvaVar.setTextSize(1, 14.0f);
            lvaVar.setGravity(17);
            lvaVar.setLines(2);
            frameLayout.addView(lvaVar, tye.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            view = frameLayout;
        } else {
            if (i == 2) {
                view2 = new grb(dh4Var.getParentActivity());
            } else if (i == 3) {
                View bh4Var = new bh4(this, dh4Var.getParentActivity(), dh4Var);
                bh4Var.setLayoutParams(new bd9(-1, -2));
                vub.h(xtb.d6, null, bh4Var);
                view2 = bh4Var;
            } else if (i == 4) {
                View vg5Var = new vg5(dh4Var.getParentActivity(), 1, 0, false);
                vub.h(xtb.d6, null, vg5Var);
                view = vg5Var;
            } else if (i == 5) {
                View fq4Var = new fq4(dh4Var.getParentActivity());
                vub.h(xtb.d6, null, fq4Var);
                view = fq4Var;
            }
            return new pd9(view2);
        }
        view2 = view;
        return new pd9(view2);
    }
}
