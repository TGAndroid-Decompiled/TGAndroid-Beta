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
public final class th4 extends xe9 {
    public final uh4 c;

    public th4(uh4 uh4Var) {
        this.c = uh4Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 4) {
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
            uh4 uh4Var = this.c;
            if (i != uh4Var.O && i != uh4Var.K) {
                if (i == uh4Var.I) {
                    return 3;
                }
                if (i >= uh4Var.M && i < uh4Var.N) {
                    return 4;
                }
                if (i != uh4Var.L && i != uh4Var.J) {
                    return 0;
                }
                return 5;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        String str3;
        float f;
        uh4 uh4Var = this.c;
        ArrayList arrayList = uh4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = uh4Var.d;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 0) {
            uh4Var.Q = (ih4) view;
            uh4Var.m0();
        } else if (i2 == 2) {
            rtb rtbVar = (rtb) view;
            if (i == uh4Var.O) {
                rtbVar.setFixedSize(0);
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    rtbVar.setText(jh6.M0(2131750706, null));
                    return;
                } else {
                    rtbVar.setText(jh6.M0(2131750705, null));
                    return;
                }
            }
            rtbVar.setFixedSize(12);
        } else {
            int i3 = 1;
            if (i2 == 3) {
                mh4 mh4Var = (mh4) view;
                if (tL_exportedChatlistInvite == null) {
                    str3 = null;
                } else {
                    str3 = tL_exportedChatlistInvite.url;
                }
                TextView textView = mh4Var.n;
                kua kuaVar = mh4Var.c;
                ImageView imageView = mh4Var.d;
                zb zbVar = mh4Var.f;
                zb zbVar2 = mh4Var.h;
                mh4Var.s = str3;
                if (str3 != null) {
                    if (str3.startsWith("http://")) {
                        str3 = str3.substring(7);
                    }
                    if (str3.startsWith("https://")) {
                        str3 = str3.substring(8);
                    }
                }
                kuaVar.l(str3, false);
                float f2 = mh4Var.w;
                if (str3 == null) {
                    i3 = 0;
                }
                if (f2 != i3) {
                    ValueAnimator valueAnimator = mh4Var.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        mh4Var.x = null;
                    }
                    if (str3 != null) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    mh4Var.w = f;
                    lh4 lh4Var = mh4Var.e;
                    lh4Var.d = f;
                    lh4Var.invalidate();
                    zbVar.setAlpha(mh4Var.w);
                    zbVar2.setAlpha(mh4Var.w);
                    imageView.setAlpha(mh4Var.w);
                    mh4Var.n.setAlpha(1.0f - mh4Var.w);
                    kuaVar.setAlpha(mh4Var.w);
                    mh4Var.b.setAlpha(1.0f - mh4Var.w);
                    if (str3 == null) {
                        textView.setVisibility(0);
                        imageView.setVisibility(8);
                        zbVar.setVisibility(8);
                        zbVar2.setVisibility(8);
                        return;
                    }
                    textView.setVisibility(8);
                    imageView.setVisibility(0);
                    zbVar.setVisibility(0);
                    zbVar2.setVisibility(0);
                }
            } else if (i2 == 4) {
                mi5 mi5Var = (mi5) view;
                Long l = (Long) uh4Var.h.get(i - uh4Var.M);
                long longValue = l.longValue();
                if (longValue >= 0) {
                    TLRPC.User X1 = uh4Var.getMessagesController().X1(l);
                    if (X1 != null) {
                        str = rjc.r(X1);
                    } else {
                        str = null;
                    }
                    str2 = null;
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = uh4Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        str = M0.title;
                        if (M0.participants_count != 0) {
                            boolean V = ve2.V(M0);
                            int i4 = M0.participants_count;
                            if (V) {
                                str2 = jh6.H(',', "Subscribers", i4);
                                chat = M0;
                            } else {
                                str2 = jh6.H(',', "Members", i4);
                                chat = M0;
                            }
                        } else if (ve2.V(M0)) {
                            str2 = jh6.N0("ChannelPublic");
                            chat = M0;
                        } else {
                            str2 = jh6.N0("MegaPublic");
                            chat = M0;
                        }
                    } else {
                        str = null;
                        str2 = null;
                        chat = M0;
                    }
                }
                if (arrayList.contains(l)) {
                    mi5Var.setForbiddenCheck(false);
                    mi5Var.c(uh4Var.e.contains(l), false);
                } else {
                    mi5Var.setForbiddenCheck(true);
                    mi5Var.c(false, false);
                    if (chat instanceof TLRPC.User) {
                        if (((TLRPC.User) chat).bot) {
                            str2 = jh6.M0(2131750730, null);
                        } else {
                            str2 = jh6.M0(2131750698, null);
                        }
                    } else if (chat instanceof TLRPC.Chat) {
                        if (ve2.V(chat)) {
                            str2 = jh6.M0(2131750728, null);
                        } else {
                            str2 = jh6.M0(2131750717, null);
                        }
                    }
                }
                mi5Var.setTag(l);
                mi5Var.d(chat, str, str2);
            } else if (i2 == 5) {
                uq4 uq4Var = (uq4) view;
                if (uq4Var == uh4Var.P) {
                    uh4Var.P = null;
                }
                if (i == uh4Var.J) {
                    uq4Var.b(jh6.M0(2131748879, null), false);
                    uq4Var.a("", null);
                    return;
                }
                uh4Var.P = uq4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    uh4Var.l0(false);
                    return;
                }
                uq4Var.b(jh6.M0(2131750712, null), false);
                uq4Var.a("", null);
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        uh4 uh4Var = this.c;
        View view2 = null;
        if (i == 0) {
            Activity parentActivity = uh4Var.getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            ?? imageView = new ImageView(parentActivity);
            imageView.f(2131624028, 90, 90, null);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.d();
            imageView.setImportantForAccessibility(2);
            frameLayout.addView(imageView, b1f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            xxa xxaVar = new xxa(parentActivity);
            frameLayout.a = xxaVar;
            hxb.X(xxaVar, jwb.B6, null);
            xxaVar.setTextSize(1, 14.0f);
            xxaVar.setGravity(17);
            xxaVar.setLines(2);
            frameLayout.addView(xxaVar, b1f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            view = frameLayout;
        } else {
            if (i == 2) {
                view2 = new rtb(uh4Var.getParentActivity());
            } else if (i == 3) {
                View sh4Var = new sh4(this, uh4Var.getParentActivity(), uh4Var);
                sh4Var.setLayoutParams(new lf9(-1, -2));
                hxb.h(jwb.d6, null, sh4Var);
                view2 = sh4Var;
            } else if (i == 4) {
                View mi5Var = new mi5(uh4Var.getParentActivity(), 1, 0, false);
                hxb.h(jwb.d6, null, mi5Var);
                view = mi5Var;
            } else if (i == 5) {
                View uq4Var = new uq4(uh4Var.getParentActivity());
                hxb.h(jwb.d6, null, uq4Var);
                view = uq4Var;
            }
            return new zf9(view2);
        }
        view2 = view;
        return new zf9(view2);
    }
}
