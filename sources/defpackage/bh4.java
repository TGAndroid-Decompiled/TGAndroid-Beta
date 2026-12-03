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
public final class bh4 extends kc9 {
    public final ch4 c;

    public bh4(ch4 ch4Var) {
        this.c = ch4Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 4) {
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
            ch4 ch4Var = this.c;
            if (i != ch4Var.O && i != ch4Var.K) {
                if (i == ch4Var.I) {
                    return 3;
                }
                if (i >= ch4Var.M && i < ch4Var.N) {
                    return 4;
                }
                if (i != ch4Var.L && i != ch4Var.J) {
                    return 0;
                }
                return 5;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        String str3;
        float f;
        ch4 ch4Var = this.c;
        ArrayList arrayList = ch4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = ch4Var.d;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 0) {
            ch4Var.Q = (qg4) view;
            ch4Var.l0();
        } else if (i2 == 2) {
            frb frbVar = (frb) view;
            if (i == ch4Var.O) {
                frbVar.setFixedSize(0);
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    frbVar.setText(of6.M0(2131750704, null));
                    return;
                } else {
                    frbVar.setText(of6.M0(2131750703, null));
                    return;
                }
            }
            frbVar.setFixedSize(12);
        } else {
            int i3 = 1;
            if (i2 == 3) {
                ug4 ug4Var = (ug4) view;
                if (tL_exportedChatlistInvite == null) {
                    str3 = null;
                } else {
                    str3 = tL_exportedChatlistInvite.url;
                }
                TextView textView = ug4Var.n;
                tra traVar = ug4Var.c;
                ImageView imageView = ug4Var.d;
                xb xbVar = ug4Var.f;
                xb xbVar2 = ug4Var.h;
                ug4Var.s = str3;
                if (str3 != null) {
                    if (str3.startsWith("http://")) {
                        str3 = str3.substring(7);
                    }
                    if (str3.startsWith("https://")) {
                        str3 = str3.substring(8);
                    }
                }
                traVar.l(str3, false);
                float f2 = ug4Var.w;
                if (str3 == null) {
                    i3 = 0;
                }
                if (f2 != i3) {
                    ValueAnimator valueAnimator = ug4Var.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        ug4Var.x = null;
                    }
                    if (str3 != null) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ug4Var.w = f;
                    tg4 tg4Var = ug4Var.e;
                    tg4Var.d = f;
                    tg4Var.invalidate();
                    xbVar.setAlpha(ug4Var.w);
                    xbVar2.setAlpha(ug4Var.w);
                    imageView.setAlpha(ug4Var.w);
                    ug4Var.n.setAlpha(1.0f - ug4Var.w);
                    traVar.setAlpha(ug4Var.w);
                    ug4Var.b.setAlpha(1.0f - ug4Var.w);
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
                ug5 ug5Var = (ug5) view;
                Long l = (Long) ch4Var.h.get(i - ch4Var.M);
                long longValue = l.longValue();
                if (longValue >= 0) {
                    TLRPC.User X1 = ch4Var.getMessagesController().X1(l);
                    if (X1 != null) {
                        str = lhc.r(X1);
                    } else {
                        str = null;
                    }
                    str2 = null;
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = ch4Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        str = M0.title;
                        if (M0.participants_count != 0) {
                            boolean V = ne2.V(M0);
                            int i4 = M0.participants_count;
                            if (V) {
                                str2 = of6.H(',', "Subscribers", i4);
                                chat = M0;
                            } else {
                                str2 = of6.H(',', "Members", i4);
                                chat = M0;
                            }
                        } else if (ne2.V(M0)) {
                            str2 = of6.N0("ChannelPublic");
                            chat = M0;
                        } else {
                            str2 = of6.N0("MegaPublic");
                            chat = M0;
                        }
                    } else {
                        str = null;
                        str2 = null;
                        chat = M0;
                    }
                }
                if (arrayList.contains(l)) {
                    ug5Var.setForbiddenCheck(false);
                    ug5Var.c(ch4Var.e.contains(l), false);
                } else {
                    ug5Var.setForbiddenCheck(true);
                    ug5Var.c(false, false);
                    if (chat instanceof TLRPC.User) {
                        if (((TLRPC.User) chat).bot) {
                            str2 = of6.M0(2131750728, null);
                        } else {
                            str2 = of6.M0(2131750696, null);
                        }
                    } else if (chat instanceof TLRPC.Chat) {
                        if (ne2.V(chat)) {
                            str2 = of6.M0(2131750726, null);
                        } else {
                            str2 = of6.M0(2131750715, null);
                        }
                    }
                }
                ug5Var.setTag(l);
                ug5Var.d(chat, str, str2);
            } else if (i2 == 5) {
                eq4 eq4Var = (eq4) view;
                if (eq4Var == ch4Var.P) {
                    ch4Var.P = null;
                }
                if (i == ch4Var.J) {
                    eq4Var.b(of6.M0(2131748895, null), false);
                    eq4Var.a("", null);
                    return;
                }
                ch4Var.P = eq4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    ch4Var.k0(false);
                    return;
                }
                eq4Var.b(of6.M0(2131750710, null), false);
                eq4Var.a("", null);
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        ch4 ch4Var = this.c;
        View view2 = null;
        if (i == 0) {
            Activity parentActivity = ch4Var.getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            ?? imageView = new ImageView(parentActivity);
            imageView.f(2131624028, 90, 90, null);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.d();
            imageView.setImportantForAccessibility(2);
            frameLayout.addView(imageView, sye.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            kva kvaVar = new kva(parentActivity);
            frameLayout.a = kvaVar;
            uub.X(kvaVar, wtb.B6, null);
            kvaVar.setTextSize(1, 14.0f);
            kvaVar.setGravity(17);
            kvaVar.setLines(2);
            frameLayout.addView(kvaVar, sye.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            view = frameLayout;
        } else {
            if (i == 2) {
                view2 = new frb(ch4Var.getParentActivity());
            } else if (i == 3) {
                View ah4Var = new ah4(this, ch4Var.getParentActivity(), ch4Var);
                ah4Var.setLayoutParams(new ad9(-1, -2));
                uub.h(wtb.d6, null, ah4Var);
                view2 = ah4Var;
            } else if (i == 4) {
                View ug5Var = new ug5(ch4Var.getParentActivity(), 1, 0, false);
                uub.h(wtb.d6, null, ug5Var);
                view = ug5Var;
            } else if (i == 5) {
                View eq4Var = new eq4(ch4Var.getParentActivity());
                uub.h(wtb.d6, null, eq4Var);
                view = eq4Var;
            }
            return new od9(view2);
        }
        view2 = view;
        return new od9(view2);
    }
}
