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
public final class cn4 extends to9 {
    public final dn4 c;

    public cn4(dn4 dn4Var) {
        this.c = dn4Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 4) {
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
            dn4 dn4Var = this.c;
            if (i != dn4Var.R && i != dn4Var.N) {
                if (i == dn4Var.L) {
                    return 3;
                }
                if (i >= dn4Var.P && i < dn4Var.Q) {
                    return 4;
                }
                if (i != dn4Var.O && i != dn4Var.M) {
                    return 0;
                }
                return 5;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        String str3;
        float f;
        dn4 dn4Var = this.c;
        ArrayList arrayList = dn4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = dn4Var.d;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 0) {
            dn4Var.T = (rm4) view;
            dn4Var.s0();
        } else if (i2 == 2) {
            s5c s5cVar = (s5c) view;
            if (i == dn4Var.R) {
                s5cVar.setFixedSize(0);
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    s5cVar.setText(xo6.M0(2131750670, null));
                    return;
                } else {
                    s5cVar.setText(xo6.M0(2131750669, null));
                    return;
                }
            }
            s5cVar.setFixedSize(12);
        } else {
            int i3 = 1;
            if (i2 == 3) {
                vm4 vm4Var = (vm4) view;
                if (tL_exportedChatlistInvite == null) {
                    str3 = null;
                } else {
                    str3 = tL_exportedChatlistInvite.url;
                }
                TextView textView = vm4Var.n;
                p5b p5bVar = vm4Var.c;
                ImageView imageView = vm4Var.d;
                ac acVar = vm4Var.f;
                ac acVar2 = vm4Var.h;
                vm4Var.s = str3;
                if (str3 != null) {
                    if (str3.startsWith("http://")) {
                        str3 = str3.substring(7);
                    }
                    if (str3.startsWith("https://")) {
                        str3 = str3.substring(8);
                    }
                }
                p5bVar.l(str3, false);
                float f2 = vm4Var.w;
                if (str3 == null) {
                    i3 = 0;
                }
                if (f2 != i3) {
                    ValueAnimator valueAnimator = vm4Var.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        vm4Var.x = null;
                    }
                    if (str3 != null) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    vm4Var.w = f;
                    um4 um4Var = vm4Var.e;
                    um4Var.d = f;
                    um4Var.invalidate();
                    acVar.setAlpha(vm4Var.w);
                    acVar2.setAlpha(vm4Var.w);
                    imageView.setAlpha(vm4Var.w);
                    vm4Var.n.setAlpha(1.0f - vm4Var.w);
                    p5bVar.setAlpha(vm4Var.w);
                    vm4Var.b.setAlpha(1.0f - vm4Var.w);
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
                mp5 mp5Var = (mp5) view;
                Long l = (Long) dn4Var.h.get(i - dn4Var.P);
                long longValue = l.longValue();
                if (longValue >= 0) {
                    TLRPC.User a2 = dn4Var.getMessagesController().a2(l);
                    if (a2 != null) {
                        str = uwc.r(a2);
                    } else {
                        str = null;
                    }
                    str2 = null;
                    chat = a2;
                } else {
                    TLRPC.Chat N0 = dn4Var.getMessagesController().N0(Long.valueOf(-longValue));
                    if (N0 != null) {
                        str = N0.title;
                        if (N0.participants_count != 0) {
                            boolean V = hh2.V(N0);
                            int i4 = N0.participants_count;
                            if (V) {
                                str2 = xo6.H(',', "Subscribers", i4);
                                chat = N0;
                            } else {
                                str2 = xo6.H(',', "Members", i4);
                                chat = N0;
                            }
                        } else if (hh2.V(N0)) {
                            str2 = xo6.N0("ChannelPublic");
                            chat = N0;
                        } else {
                            str2 = xo6.N0("MegaPublic");
                            chat = N0;
                        }
                    } else {
                        str = null;
                        str2 = null;
                        chat = N0;
                    }
                }
                if (arrayList.contains(l)) {
                    mp5Var.setForbiddenCheck(false);
                    mp5Var.c(dn4Var.e.contains(l), false);
                } else {
                    mp5Var.setForbiddenCheck(true);
                    mp5Var.c(false, false);
                    if (chat instanceof TLRPC.User) {
                        if (((TLRPC.User) chat).bot) {
                            str2 = xo6.M0(2131750694, null);
                        } else {
                            str2 = xo6.M0(2131750662, null);
                        }
                    } else if (chat instanceof TLRPC.Chat) {
                        if (hh2.V(chat)) {
                            str2 = xo6.M0(2131750692, null);
                        } else {
                            str2 = xo6.M0(2131750681, null);
                        }
                    }
                }
                mp5Var.setTag(l);
                mp5Var.d(chat, str, str2);
            } else if (i2 == 5) {
                kw4 kw4Var = (kw4) view;
                if (kw4Var == dn4Var.S) {
                    dn4Var.S = null;
                }
                if (i == dn4Var.M) {
                    kw4Var.b(xo6.M0(2131748788, null), false);
                    kw4Var.a("", null);
                    return;
                }
                dn4Var.S = kw4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    dn4Var.r0(false);
                    return;
                }
                kw4Var.b(xo6.M0(2131750676, null), false);
                kw4Var.a("", null);
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        dn4 dn4Var = this.c;
        View view2 = null;
        if (i == 0) {
            Activity parentActivity = dn4Var.getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            ?? imageView = new ImageView(parentActivity);
            imageView.f(2131624028, 90, 90, null);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.d();
            imageView.setImportantForAccessibility(2);
            frameLayout.addView(imageView, mgf.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            e9b e9bVar = new e9b(parentActivity);
            frameLayout.a = e9bVar;
            n9c.X(e9bVar, l8c.v6, null);
            e9bVar.setTextSize(1, 14.0f);
            e9bVar.setGravity(17);
            e9bVar.setLines(2);
            frameLayout.addView(e9bVar, mgf.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            view = frameLayout;
        } else {
            if (i == 2) {
                view2 = new s5c(dn4Var.getParentActivity());
            } else if (i == 3) {
                View bn4Var = new bn4(this, dn4Var.getParentActivity(), dn4Var);
                bn4Var.setLayoutParams(new hp9(-1, -2));
                n9c.h(l8c.X5, null, bn4Var);
                view2 = bn4Var;
            } else if (i == 4) {
                View mp5Var = new mp5(dn4Var.getParentActivity(), 1, 0, false);
                n9c.h(l8c.X5, null, mp5Var);
                view = mp5Var;
            } else if (i == 5) {
                View kw4Var = new kw4(dn4Var.getParentActivity());
                n9c.h(l8c.X5, null, kw4Var);
                view = kw4Var;
            }
            return new vp9(view2);
        }
        view2 = view;
        return new vp9(view2);
    }
}
