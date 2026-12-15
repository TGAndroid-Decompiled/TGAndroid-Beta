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
public final class gi4 extends zf9 {
    public final hi4 c;

    public gi4(hi4 hi4Var) {
        this.c = hi4Var;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 4) {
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
            hi4 hi4Var = this.c;
            if (i != hi4Var.O && i != hi4Var.K) {
                if (i == hi4Var.I) {
                    return 3;
                }
                if (i >= hi4Var.M && i < hi4Var.N) {
                    return 4;
                }
                if (i != hi4Var.L && i != hi4Var.J) {
                    return 0;
                }
                return 5;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        String str3;
        float f;
        hi4 hi4Var = this.c;
        ArrayList arrayList = hi4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = hi4Var.d;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 == 0) {
            hi4Var.Q = (vh4) view;
            hi4Var.m0();
        } else if (i2 == 2) {
            fvb fvbVar = (fvb) view;
            if (i == hi4Var.O) {
                fvbVar.setFixedSize(0);
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    fvbVar.setText(fi6.M0(2131750706, null));
                    return;
                } else {
                    fvbVar.setText(fi6.M0(2131750705, null));
                    return;
                }
            }
            fvbVar.setFixedSize(12);
        } else {
            int i3 = 1;
            if (i2 == 3) {
                zh4 zh4Var = (zh4) view;
                if (tL_exportedChatlistInvite == null) {
                    str3 = null;
                } else {
                    str3 = tL_exportedChatlistInvite.url;
                }
                TextView textView = zh4Var.n;
                sva svaVar = zh4Var.c;
                ImageView imageView = zh4Var.d;
                ac acVar = zh4Var.f;
                ac acVar2 = zh4Var.h;
                zh4Var.s = str3;
                if (str3 != null) {
                    if (str3.startsWith("http://")) {
                        str3 = str3.substring(7);
                    }
                    if (str3.startsWith("https://")) {
                        str3 = str3.substring(8);
                    }
                }
                svaVar.l(str3, false);
                float f2 = zh4Var.w;
                if (str3 == null) {
                    i3 = 0;
                }
                if (f2 != i3) {
                    ValueAnimator valueAnimator = zh4Var.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        zh4Var.x = null;
                    }
                    if (str3 != null) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    zh4Var.w = f;
                    yh4 yh4Var = zh4Var.e;
                    yh4Var.d = f;
                    yh4Var.invalidate();
                    acVar.setAlpha(zh4Var.w);
                    acVar2.setAlpha(zh4Var.w);
                    imageView.setAlpha(zh4Var.w);
                    zh4Var.n.setAlpha(1.0f - zh4Var.w);
                    svaVar.setAlpha(zh4Var.w);
                    zh4Var.b.setAlpha(1.0f - zh4Var.w);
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
                hj5 hj5Var = (hj5) view;
                Long l = (Long) hi4Var.h.get(i - hi4Var.M);
                long longValue = l.longValue();
                if (longValue >= 0) {
                    TLRPC.User X1 = hi4Var.getMessagesController().X1(l);
                    if (X1 != null) {
                        str = klc.r(X1);
                    } else {
                        str = null;
                    }
                    str2 = null;
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = hi4Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        str = M0.title;
                        if (M0.participants_count != 0) {
                            boolean V = bf2.V(M0);
                            int i4 = M0.participants_count;
                            if (V) {
                                str2 = fi6.H(',', "Subscribers", i4);
                                chat = M0;
                            } else {
                                str2 = fi6.H(',', "Members", i4);
                                chat = M0;
                            }
                        } else if (bf2.V(M0)) {
                            str2 = fi6.N0("ChannelPublic");
                            chat = M0;
                        } else {
                            str2 = fi6.N0("MegaPublic");
                            chat = M0;
                        }
                    } else {
                        str = null;
                        str2 = null;
                        chat = M0;
                    }
                }
                if (arrayList.contains(l)) {
                    hj5Var.setForbiddenCheck(false);
                    hj5Var.c(hi4Var.e.contains(l), false);
                } else {
                    hj5Var.setForbiddenCheck(true);
                    hj5Var.c(false, false);
                    if (chat instanceof TLRPC.User) {
                        if (((TLRPC.User) chat).bot) {
                            str2 = fi6.M0(2131750730, null);
                        } else {
                            str2 = fi6.M0(2131750698, null);
                        }
                    } else if (chat instanceof TLRPC.Chat) {
                        if (bf2.V(chat)) {
                            str2 = fi6.M0(2131750728, null);
                        } else {
                            str2 = fi6.M0(2131750717, null);
                        }
                    }
                }
                hj5Var.setTag(l);
                hj5Var.d(chat, str, str2);
            } else if (i2 == 5) {
                hr4 hr4Var = (hr4) view;
                if (hr4Var == hi4Var.P) {
                    hi4Var.P = null;
                }
                if (i == hi4Var.J) {
                    hr4Var.b(fi6.M0(2131748870, null), false);
                    hr4Var.a("", null);
                    return;
                }
                hi4Var.P = hr4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    hi4Var.l0(false);
                    return;
                }
                hr4Var.b(fi6.M0(2131750712, null), false);
                hr4Var.a("", null);
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        hi4 hi4Var = this.c;
        View view2 = null;
        if (i == 0) {
            Activity parentActivity = hi4Var.getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            ?? imageView = new ImageView(parentActivity);
            imageView.f(2131624028, 90, 90, null);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.d();
            imageView.setImportantForAccessibility(2);
            frameLayout.addView(imageView, x2f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            hza hzaVar = new hza(parentActivity);
            frameLayout.a = hzaVar;
            xyb.X(hzaVar, vxb.v6, null);
            hzaVar.setTextSize(1, 14.0f);
            hzaVar.setGravity(17);
            hzaVar.setLines(2);
            frameLayout.addView(hzaVar, x2f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            view = frameLayout;
        } else {
            if (i == 2) {
                view2 = new fvb(hi4Var.getParentActivity());
            } else if (i == 3) {
                View fi4Var = new fi4(this, hi4Var.getParentActivity(), hi4Var);
                fi4Var.setLayoutParams(new ng9(-1, -2));
                xyb.h(vxb.X5, null, fi4Var);
                view2 = fi4Var;
            } else if (i == 4) {
                View hj5Var = new hj5(hi4Var.getParentActivity(), 1, 0, false);
                xyb.h(vxb.X5, null, hj5Var);
                view = hj5Var;
            } else if (i == 5) {
                View hr4Var = new hr4(hi4Var.getParentActivity());
                xyb.h(vxb.X5, null, hr4Var);
                view = hr4Var;
            }
            return new bh9(view2);
        }
        view2 = view;
        return new bh9(view2);
    }
}
