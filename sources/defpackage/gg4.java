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
public final class gg4 extends tb9 {
    public final hg4 c;

    public gg4(hg4 hg4Var) {
        this.c = hg4Var;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 4) {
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
            hg4 hg4Var = this.c;
            if (i != hg4Var.O && i != hg4Var.K) {
                if (i == hg4Var.I) {
                    return 3;
                }
                if (i >= hg4Var.M && i < hg4Var.N) {
                    return 4;
                }
                if (i != hg4Var.L && i != hg4Var.J) {
                    return 0;
                }
                return 5;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        String str3;
        float f;
        hg4 hg4Var = this.c;
        ArrayList arrayList = hg4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = hg4Var.d;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 0) {
            hg4Var.Q = (vf4) view;
            hg4Var.l0();
        } else if (i2 == 2) {
            nqb nqbVar = (nqb) view;
            if (i == hg4Var.O) {
                nqbVar.setFixedSize(0);
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    nqbVar.setText(ue6.M0(2131750704, null));
                    return;
                } else {
                    nqbVar.setText(ue6.M0(2131750703, null));
                    return;
                }
            }
            nqbVar.setFixedSize(12);
        } else {
            int i3 = 1;
            if (i2 == 3) {
                zf4 zf4Var = (zf4) view;
                if (tL_exportedChatlistInvite == null) {
                    str3 = null;
                } else {
                    str3 = tL_exportedChatlistInvite.url;
                }
                TextView textView = zf4Var.n;
                era eraVar = zf4Var.c;
                ImageView imageView = zf4Var.d;
                wb wbVar = zf4Var.f;
                wb wbVar2 = zf4Var.h;
                zf4Var.s = str3;
                if (str3 != null) {
                    if (str3.startsWith("http://")) {
                        str3 = str3.substring(7);
                    }
                    if (str3.startsWith("https://")) {
                        str3 = str3.substring(8);
                    }
                }
                eraVar.l(str3, false);
                float f2 = zf4Var.w;
                if (str3 == null) {
                    i3 = 0;
                }
                if (f2 != i3) {
                    ValueAnimator valueAnimator = zf4Var.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        zf4Var.x = null;
                    }
                    if (str3 != null) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    zf4Var.w = f;
                    yf4 yf4Var = zf4Var.e;
                    yf4Var.d = f;
                    yf4Var.invalidate();
                    wbVar.setAlpha(zf4Var.w);
                    wbVar2.setAlpha(zf4Var.w);
                    imageView.setAlpha(zf4Var.w);
                    zf4Var.n.setAlpha(1.0f - zf4Var.w);
                    eraVar.setAlpha(zf4Var.w);
                    zf4Var.b.setAlpha(1.0f - zf4Var.w);
                    if (str3 == null) {
                        textView.setVisibility(0);
                        imageView.setVisibility(8);
                        wbVar.setVisibility(8);
                        wbVar2.setVisibility(8);
                        return;
                    }
                    textView.setVisibility(8);
                    imageView.setVisibility(0);
                    wbVar.setVisibility(0);
                    wbVar2.setVisibility(0);
                }
            } else if (i2 == 4) {
                ag5 ag5Var = (ag5) view;
                Long l = (Long) hg4Var.h.get(i - hg4Var.M);
                long longValue = l.longValue();
                if (longValue >= 0) {
                    TLRPC.User X1 = hg4Var.getMessagesController().X1(l);
                    if (X1 != null) {
                        str = rgc.r(X1);
                    } else {
                        str = null;
                    }
                    str2 = null;
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = hg4Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        str = M0.title;
                        if (M0.participants_count != 0) {
                            boolean V = ae2.V(M0);
                            int i4 = M0.participants_count;
                            if (V) {
                                str2 = ue6.H(',', "Subscribers", i4);
                                chat = M0;
                            } else {
                                str2 = ue6.H(',', "Members", i4);
                                chat = M0;
                            }
                        } else if (ae2.V(M0)) {
                            str2 = ue6.N0("ChannelPublic");
                            chat = M0;
                        } else {
                            str2 = ue6.N0("MegaPublic");
                            chat = M0;
                        }
                    } else {
                        str = null;
                        str2 = null;
                        chat = M0;
                    }
                }
                if (arrayList.contains(l)) {
                    ag5Var.setForbiddenCheck(false);
                    ag5Var.c(hg4Var.e.contains(l), false);
                } else {
                    ag5Var.setForbiddenCheck(true);
                    ag5Var.c(false, false);
                    if (chat instanceof TLRPC.User) {
                        if (((TLRPC.User) chat).bot) {
                            str2 = ue6.M0(2131750728, null);
                        } else {
                            str2 = ue6.M0(2131750696, null);
                        }
                    } else if (chat instanceof TLRPC.Chat) {
                        if (ae2.V(chat)) {
                            str2 = ue6.M0(2131750726, null);
                        } else {
                            str2 = ue6.M0(2131750715, null);
                        }
                    }
                }
                ag5Var.setTag(l);
                ag5Var.d(chat, str, str2);
            } else if (i2 == 5) {
                lp4 lp4Var = (lp4) view;
                if (lp4Var == hg4Var.P) {
                    hg4Var.P = null;
                }
                if (i == hg4Var.J) {
                    lp4Var.b(ue6.M0(2131748895, null), false);
                    lp4Var.a("", null);
                    return;
                }
                hg4Var.P = lp4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    hg4Var.k0(false);
                    return;
                }
                lp4Var.b(ue6.M0(2131750710, null), false);
                lp4Var.a("", null);
            }
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        hg4 hg4Var = this.c;
        View view2 = null;
        if (i == 0) {
            Activity parentActivity = hg4Var.getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            ?? imageView = new ImageView(parentActivity);
            imageView.f(2131624028, 90, 90, null);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.d();
            imageView.setImportantForAccessibility(2);
            frameLayout.addView(imageView, vxe.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            sua suaVar = new sua(parentActivity);
            frameLayout.a = suaVar;
            cub.X(suaVar, etb.B6, null);
            suaVar.setTextSize(1, 14.0f);
            suaVar.setGravity(17);
            suaVar.setLines(2);
            frameLayout.addView(suaVar, vxe.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            view = frameLayout;
        } else {
            if (i == 2) {
                view2 = new nqb(hg4Var.getParentActivity());
            } else if (i == 3) {
                View fg4Var = new fg4(this, hg4Var.getParentActivity(), hg4Var);
                fg4Var.setLayoutParams(new lc9(-1, -2));
                cub.h(etb.d6, null, fg4Var);
                view2 = fg4Var;
            } else if (i == 4) {
                View ag5Var = new ag5(hg4Var.getParentActivity(), 1, 0, false);
                cub.h(etb.d6, null, ag5Var);
                view = ag5Var;
            } else if (i == 5) {
                View lp4Var = new lp4(hg4Var.getParentActivity());
                cub.h(etb.d6, null, lp4Var);
                view = lp4Var;
            }
            return new zc9(view2);
        }
        view2 = view;
        return new zc9(view2);
    }
}
