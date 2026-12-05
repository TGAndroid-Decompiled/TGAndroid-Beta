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
public final class mh4 extends sd9 {
    public final nh4 c;

    public mh4(nh4 nh4Var) {
        this.c = nh4Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 4) {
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
            nh4 nh4Var = this.c;
            if (i != nh4Var.O && i != nh4Var.K) {
                if (i == nh4Var.I) {
                    return 3;
                }
                if (i >= nh4Var.M && i < nh4Var.N) {
                    return 4;
                }
                if (i != nh4Var.L && i != nh4Var.J) {
                    return 0;
                }
                return 5;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        String str3;
        float f;
        nh4 nh4Var = this.c;
        ArrayList arrayList = nh4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = nh4Var.d;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 0) {
            nh4Var.Q = (bh4) view;
            nh4Var.l0();
        } else if (i2 == 2) {
            tsb tsbVar = (tsb) view;
            if (i == nh4Var.O) {
                tsbVar.setFixedSize(0);
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    tsbVar.setText(ag6.M0(2131750704, null));
                    return;
                } else {
                    tsbVar.setText(ag6.M0(2131750703, null));
                    return;
                }
            }
            tsbVar.setFixedSize(12);
        } else {
            int i3 = 1;
            if (i2 == 3) {
                fh4 fh4Var = (fh4) view;
                if (tL_exportedChatlistInvite == null) {
                    str3 = null;
                } else {
                    str3 = tL_exportedChatlistInvite.url;
                }
                TextView textView = fh4Var.n;
                gta gtaVar = fh4Var.c;
                ImageView imageView = fh4Var.d;
                xb xbVar = fh4Var.f;
                xb xbVar2 = fh4Var.h;
                fh4Var.s = str3;
                if (str3 != null) {
                    if (str3.startsWith("http://")) {
                        str3 = str3.substring(7);
                    }
                    if (str3.startsWith("https://")) {
                        str3 = str3.substring(8);
                    }
                }
                gtaVar.l(str3, false);
                float f2 = fh4Var.w;
                if (str3 == null) {
                    i3 = 0;
                }
                if (f2 != i3) {
                    ValueAnimator valueAnimator = fh4Var.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        fh4Var.x = null;
                    }
                    if (str3 != null) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fh4Var.w = f;
                    eh4 eh4Var = fh4Var.e;
                    eh4Var.d = f;
                    eh4Var.invalidate();
                    xbVar.setAlpha(fh4Var.w);
                    xbVar2.setAlpha(fh4Var.w);
                    imageView.setAlpha(fh4Var.w);
                    fh4Var.n.setAlpha(1.0f - fh4Var.w);
                    gtaVar.setAlpha(fh4Var.w);
                    fh4Var.b.setAlpha(1.0f - fh4Var.w);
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
                dh5 dh5Var = (dh5) view;
                Long l = (Long) nh4Var.h.get(i - nh4Var.M);
                long longValue = l.longValue();
                if (longValue >= 0) {
                    TLRPC.User X1 = nh4Var.getMessagesController().X1(l);
                    if (X1 != null) {
                        str = bjc.r(X1);
                    } else {
                        str = null;
                    }
                    str2 = null;
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = nh4Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        str = M0.title;
                        if (M0.participants_count != 0) {
                            boolean V = ne2.V(M0);
                            int i4 = M0.participants_count;
                            if (V) {
                                str2 = ag6.H(',', "Subscribers", i4);
                                chat = M0;
                            } else {
                                str2 = ag6.H(',', "Members", i4);
                                chat = M0;
                            }
                        } else if (ne2.V(M0)) {
                            str2 = ag6.N0("ChannelPublic");
                            chat = M0;
                        } else {
                            str2 = ag6.N0("MegaPublic");
                            chat = M0;
                        }
                    } else {
                        str = null;
                        str2 = null;
                        chat = M0;
                    }
                }
                if (arrayList.contains(l)) {
                    dh5Var.setForbiddenCheck(false);
                    dh5Var.c(nh4Var.e.contains(l), false);
                } else {
                    dh5Var.setForbiddenCheck(true);
                    dh5Var.c(false, false);
                    if (chat instanceof TLRPC.User) {
                        if (((TLRPC.User) chat).bot) {
                            str2 = ag6.M0(2131750728, null);
                        } else {
                            str2 = ag6.M0(2131750696, null);
                        }
                    } else if (chat instanceof TLRPC.Chat) {
                        if (ne2.V(chat)) {
                            str2 = ag6.M0(2131750726, null);
                        } else {
                            str2 = ag6.M0(2131750715, null);
                        }
                    }
                }
                dh5Var.setTag(l);
                dh5Var.d(chat, str, str2);
            } else if (i2 == 5) {
                oq4 oq4Var = (oq4) view;
                if (oq4Var == nh4Var.P) {
                    nh4Var.P = null;
                }
                if (i == nh4Var.J) {
                    oq4Var.b(ag6.M0(2131748895, null), false);
                    oq4Var.a("", null);
                    return;
                }
                nh4Var.P = oq4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    nh4Var.k0(false);
                    return;
                }
                oq4Var.b(ag6.M0(2131750710, null), false);
                oq4Var.a("", null);
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        nh4 nh4Var = this.c;
        View view2 = null;
        if (i == 0) {
            Activity parentActivity = nh4Var.getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            ?? imageView = new ImageView(parentActivity);
            imageView.f(2131624028, 90, 90, null);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.d();
            imageView.setImportantForAccessibility(2);
            frameLayout.addView(imageView, j0f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            ywa ywaVar = new ywa(parentActivity);
            frameLayout.a = ywaVar;
            jwb.X(ywaVar, lvb.B6, null);
            ywaVar.setTextSize(1, 14.0f);
            ywaVar.setGravity(17);
            ywaVar.setLines(2);
            frameLayout.addView(ywaVar, j0f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            view = frameLayout;
        } else {
            if (i == 2) {
                view2 = new tsb(nh4Var.getParentActivity());
            } else if (i == 3) {
                View lh4Var = new lh4(this, nh4Var.getParentActivity(), nh4Var);
                lh4Var.setLayoutParams(new ge9(-1, -2));
                jwb.h(lvb.d6, null, lh4Var);
                view2 = lh4Var;
            } else if (i == 4) {
                View dh5Var = new dh5(nh4Var.getParentActivity(), 1, 0, false);
                jwb.h(lvb.d6, null, dh5Var);
                view = dh5Var;
            } else if (i == 5) {
                View oq4Var = new oq4(nh4Var.getParentActivity());
                jwb.h(lvb.d6, null, oq4Var);
                view = oq4Var;
            }
            return new ue9(view2);
        }
        view2 = view;
        return new ue9(view2);
    }
}
