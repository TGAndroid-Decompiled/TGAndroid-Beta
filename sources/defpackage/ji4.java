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
public final class ji4 extends dg9 {
    public final ki4 c;

    public ji4(ki4 ki4Var) {
        this.c = ki4Var;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 4) {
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
            ki4 ki4Var = this.c;
            if (i != ki4Var.O && i != ki4Var.K) {
                if (i == ki4Var.I) {
                    return 3;
                }
                if (i >= ki4Var.M && i < ki4Var.N) {
                    return 4;
                }
                if (i != ki4Var.L && i != ki4Var.J) {
                    return 0;
                }
                return 5;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        String str3;
        float f;
        ki4 ki4Var = this.c;
        ArrayList arrayList = ki4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = ki4Var.d;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 == 0) {
            ki4Var.Q = (yh4) view;
            ki4Var.m0();
        } else if (i2 == 2) {
            ovb ovbVar = (ovb) view;
            if (i == ki4Var.O) {
                ovbVar.setFixedSize(0);
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    ovbVar.setText(ii6.M0(2131750706, null));
                    return;
                } else {
                    ovbVar.setText(ii6.M0(2131750705, null));
                    return;
                }
            }
            ovbVar.setFixedSize(12);
        } else {
            int i3 = 1;
            if (i2 == 3) {
                ci4 ci4Var = (ci4) view;
                if (tL_exportedChatlistInvite == null) {
                    str3 = null;
                } else {
                    str3 = tL_exportedChatlistInvite.url;
                }
                TextView textView = ci4Var.n;
                wva wvaVar = ci4Var.c;
                ImageView imageView = ci4Var.d;
                ac acVar = ci4Var.f;
                ac acVar2 = ci4Var.h;
                ci4Var.s = str3;
                if (str3 != null) {
                    if (str3.startsWith("http://")) {
                        str3 = str3.substring(7);
                    }
                    if (str3.startsWith("https://")) {
                        str3 = str3.substring(8);
                    }
                }
                wvaVar.l(str3, false);
                float f2 = ci4Var.w;
                if (str3 == null) {
                    i3 = 0;
                }
                if (f2 != i3) {
                    ValueAnimator valueAnimator = ci4Var.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        ci4Var.x = null;
                    }
                    if (str3 != null) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ci4Var.w = f;
                    bi4 bi4Var = ci4Var.e;
                    bi4Var.d = f;
                    bi4Var.invalidate();
                    acVar.setAlpha(ci4Var.w);
                    acVar2.setAlpha(ci4Var.w);
                    imageView.setAlpha(ci4Var.w);
                    ci4Var.n.setAlpha(1.0f - ci4Var.w);
                    wvaVar.setAlpha(ci4Var.w);
                    ci4Var.b.setAlpha(1.0f - ci4Var.w);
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
                kj5 kj5Var = (kj5) view;
                Long l = (Long) ki4Var.h.get(i - ki4Var.M);
                long longValue = l.longValue();
                if (longValue >= 0) {
                    TLRPC.User X1 = ki4Var.getMessagesController().X1(l);
                    if (X1 != null) {
                        str = tlc.r(X1);
                    } else {
                        str = null;
                    }
                    str2 = null;
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = ki4Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        str = M0.title;
                        if (M0.participants_count != 0) {
                            boolean V = bf2.V(M0);
                            int i4 = M0.participants_count;
                            if (V) {
                                str2 = ii6.H(',', "Subscribers", i4);
                                chat = M0;
                            } else {
                                str2 = ii6.H(',', "Members", i4);
                                chat = M0;
                            }
                        } else if (bf2.V(M0)) {
                            str2 = ii6.N0("ChannelPublic");
                            chat = M0;
                        } else {
                            str2 = ii6.N0("MegaPublic");
                            chat = M0;
                        }
                    } else {
                        str = null;
                        str2 = null;
                        chat = M0;
                    }
                }
                if (arrayList.contains(l)) {
                    kj5Var.setForbiddenCheck(false);
                    kj5Var.c(ki4Var.e.contains(l), false);
                } else {
                    kj5Var.setForbiddenCheck(true);
                    kj5Var.c(false, false);
                    if (chat instanceof TLRPC.User) {
                        if (((TLRPC.User) chat).bot) {
                            str2 = ii6.M0(2131750730, null);
                        } else {
                            str2 = ii6.M0(2131750698, null);
                        }
                    } else if (chat instanceof TLRPC.Chat) {
                        if (bf2.V(chat)) {
                            str2 = ii6.M0(2131750728, null);
                        } else {
                            str2 = ii6.M0(2131750717, null);
                        }
                    }
                }
                kj5Var.setTag(l);
                kj5Var.d(chat, str, str2);
            } else if (i2 == 5) {
                kr4 kr4Var = (kr4) view;
                if (kr4Var == ki4Var.P) {
                    ki4Var.P = null;
                }
                if (i == ki4Var.J) {
                    kr4Var.b(ii6.M0(2131748870, null), false);
                    kr4Var.a("", null);
                    return;
                }
                ki4Var.P = kr4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    ki4Var.l0(false);
                    return;
                }
                kr4Var.b(ii6.M0(2131750712, null), false);
                kr4Var.a("", null);
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        ki4 ki4Var = this.c;
        View view2 = null;
        if (i == 0) {
            Activity parentActivity = ki4Var.getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            ?? imageView = new ImageView(parentActivity);
            imageView.f(2131624028, 90, 90, null);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.d();
            imageView.setImportantForAccessibility(2);
            frameLayout.addView(imageView, j3f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            lza lzaVar = new lza(parentActivity);
            frameLayout.a = lzaVar;
            gzb.X(lzaVar, eyb.v6, null);
            lzaVar.setTextSize(1, 14.0f);
            lzaVar.setGravity(17);
            lzaVar.setLines(2);
            frameLayout.addView(lzaVar, j3f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            view = frameLayout;
        } else {
            if (i == 2) {
                view2 = new ovb(ki4Var.getParentActivity());
            } else if (i == 3) {
                View ii4Var = new ii4(this, ki4Var.getParentActivity(), ki4Var);
                ii4Var.setLayoutParams(new rg9(-1, -2));
                gzb.h(eyb.X5, null, ii4Var);
                view2 = ii4Var;
            } else if (i == 4) {
                View kj5Var = new kj5(ki4Var.getParentActivity(), 1, 0, false);
                gzb.h(eyb.X5, null, kj5Var);
                view = kj5Var;
            } else if (i == 5) {
                View kr4Var = new kr4(ki4Var.getParentActivity());
                gzb.h(eyb.X5, null, kr4Var);
                view = kr4Var;
            }
            return new fh9(view2);
        }
        view2 = view;
        return new fh9(view2);
    }
}
