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
public final class vm4 extends no9 {
    public final wm4 c;

    public vm4(wm4 wm4Var) {
        this.c = wm4Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 4) {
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
            wm4 wm4Var = this.c;
            if (i != wm4Var.R && i != wm4Var.N) {
                if (i == wm4Var.L) {
                    return 3;
                }
                if (i >= wm4Var.P && i < wm4Var.Q) {
                    return 4;
                }
                if (i != wm4Var.O && i != wm4Var.M) {
                    return 0;
                }
                return 5;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        String str3;
        float f;
        wm4 wm4Var = this.c;
        ArrayList arrayList = wm4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = wm4Var.d;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 == 0) {
            wm4Var.T = (km4) view;
            wm4Var.t0();
        } else if (i2 == 2) {
            xod xodVar = (xod) view;
            if (i == wm4Var.R) {
                xodVar.setFixedSize(0);
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    xodVar.setText(qo6.M0(2131750670, null));
                    return;
                } else {
                    xodVar.setText(qo6.M0(2131750669, null));
                    return;
                }
            }
            xodVar.setFixedSize(12);
        } else {
            int i3 = 1;
            if (i2 == 3) {
                om4 om4Var = (om4) view;
                if (tL_exportedChatlistInvite == null) {
                    str3 = null;
                } else {
                    str3 = tL_exportedChatlistInvite.url;
                }
                TextView textView = om4Var.n;
                i5b i5bVar = om4Var.c;
                ImageView imageView = om4Var.d;
                ac acVar = om4Var.f;
                ac acVar2 = om4Var.h;
                om4Var.s = str3;
                if (str3 != null) {
                    if (str3.startsWith("http://")) {
                        str3 = str3.substring(7);
                    }
                    if (str3.startsWith("https://")) {
                        str3 = str3.substring(8);
                    }
                }
                i5bVar.l(str3, false);
                float f2 = om4Var.w;
                if (str3 == null) {
                    i3 = 0;
                }
                if (f2 != i3) {
                    ValueAnimator valueAnimator = om4Var.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        om4Var.x = null;
                    }
                    if (str3 != null) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    om4Var.w = f;
                    nm4 nm4Var = om4Var.e;
                    nm4Var.d = f;
                    nm4Var.invalidate();
                    acVar.setAlpha(om4Var.w);
                    acVar2.setAlpha(om4Var.w);
                    imageView.setAlpha(om4Var.w);
                    om4Var.n.setAlpha(1.0f - om4Var.w);
                    i5bVar.setAlpha(om4Var.w);
                    om4Var.b.setAlpha(1.0f - om4Var.w);
                    if (str3 == null) {
                        textView.setVisibility(0);
                        imageView.setVisibility(8);
                        acVar.setVisibility(8);
                        acVar2.setVisibility(8);
                        return;
                    }
                    textView.setVisibility(8);
                    imageView.setVisibility(0);
                    acVar.setVisibility(0);
                    acVar2.setVisibility(0);
                }
            } else if (i2 == 4) {
                dp5 dp5Var = (dp5) view;
                Long l = (Long) wm4Var.h.get(i - wm4Var.P);
                long longValue = l.longValue();
                if (longValue >= 0) {
                    TLRPC.User b2 = wm4Var.getMessagesController().b2(l);
                    if (b2 != null) {
                        str = zfe.r(b2);
                    } else {
                        str = null;
                    }
                    str2 = null;
                    chat = b2;
                } else {
                    TLRPC.Chat O0 = wm4Var.getMessagesController().O0(Long.valueOf(-longValue));
                    if (O0 != null) {
                        str = O0.title;
                        if (O0.participants_count != 0) {
                            boolean V = yg2.V(O0);
                            int i4 = O0.participants_count;
                            if (V) {
                                str2 = qo6.H(',', "Subscribers", i4);
                                chat = O0;
                            } else {
                                str2 = qo6.H(',', "Members", i4);
                                chat = O0;
                            }
                        } else if (yg2.V(O0)) {
                            str2 = qo6.N0("ChannelPublic");
                            chat = O0;
                        } else {
                            str2 = qo6.N0("MegaPublic");
                            chat = O0;
                        }
                    } else {
                        str = null;
                        str2 = null;
                        chat = O0;
                    }
                }
                if (arrayList.contains(l)) {
                    dp5Var.setForbiddenCheck(false);
                    dp5Var.c(wm4Var.e.contains(l), false);
                } else {
                    dp5Var.setForbiddenCheck(true);
                    dp5Var.c(false, false);
                    if (chat instanceof TLRPC.User) {
                        if (((TLRPC.User) chat).bot) {
                            str2 = qo6.M0(2131750694, null);
                        } else {
                            str2 = qo6.M0(2131750662, null);
                        }
                    } else if (chat instanceof TLRPC.Chat) {
                        if (yg2.V(chat)) {
                            str2 = qo6.M0(2131750692, null);
                        } else {
                            str2 = qo6.M0(2131750681, null);
                        }
                    }
                }
                dp5Var.setTag(l);
                dp5Var.d(chat, str, str2);
            } else if (i2 == 5) {
                ew4 ew4Var = (ew4) view;
                if (ew4Var == wm4Var.S) {
                    wm4Var.S = null;
                }
                if (i == wm4Var.M) {
                    ew4Var.b(qo6.M0(2131748791, null), false);
                    ew4Var.a("", null);
                    return;
                }
                wm4Var.S = ew4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    wm4Var.s0(false);
                    return;
                }
                ew4Var.b(qo6.M0(2131750676, null), false);
                ew4Var.a("", null);
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        wm4 wm4Var = this.c;
        View view2 = null;
        if (i == 0) {
            Activity parentActivity = wm4Var.getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            ?? imageView = new ImageView(parentActivity);
            imageView.f(2131624028, 90, 90, null);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.d();
            imageView.setImportantForAccessibility(2);
            frameLayout.addView(imageView, tzg.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            x8b x8bVar = new x8b(parentActivity);
            frameLayout.a = x8bVar;
            qsd.X(x8bVar, ord.v6, null);
            x8bVar.setTextSize(1, 14.0f);
            x8bVar.setGravity(17);
            x8bVar.setLines(2);
            frameLayout.addView(x8bVar, tzg.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            view = frameLayout;
        } else {
            if (i == 2) {
                view2 = new xod(wm4Var.getParentActivity());
            } else if (i == 3) {
                View um4Var = new um4(this, wm4Var.getParentActivity(), wm4Var);
                um4Var.setLayoutParams(new bp9(-1, -2));
                qsd.h(ord.X5, null, um4Var);
                view2 = um4Var;
            } else if (i == 4) {
                View dp5Var = new dp5(wm4Var.getParentActivity(), 1, 0, false);
                qsd.h(ord.X5, null, dp5Var);
                view = dp5Var;
            } else if (i == 5) {
                View ew4Var = new ew4(wm4Var.getParentActivity());
                qsd.h(ord.X5, null, ew4Var);
                view = ew4Var;
            }
            return new pp9(view2);
        }
        view2 = view;
        return new pp9(view2);
    }
}
