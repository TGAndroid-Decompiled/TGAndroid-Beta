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
public final class lf4 extends qa9 {
    public final mf4 c;

    public lf4(mf4 mf4Var) {
        this.c = mf4Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 4) {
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
            mf4 mf4Var = this.c;
            if (i != mf4Var.O && i != mf4Var.K) {
                if (i == mf4Var.I) {
                    return 3;
                }
                if (i >= mf4Var.M && i < mf4Var.N) {
                    return 4;
                }
                if (i != mf4Var.L && i != mf4Var.J) {
                    return 0;
                }
                return 5;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        String str3;
        float f;
        mf4 mf4Var = this.c;
        ArrayList arrayList = mf4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = mf4Var.d;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 == 0) {
            mf4Var.Q = (af4) view;
            mf4Var.k0();
        } else if (i2 == 2) {
            fpb fpbVar = (fpb) view;
            if (i == mf4Var.O) {
                fpbVar.setFixedSize(0);
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    fpbVar.setText(xd6.M0(2131750704, null));
                    return;
                } else {
                    fpbVar.setText(xd6.M0(2131750703, null));
                    return;
                }
            }
            fpbVar.setFixedSize(12);
        } else {
            int i3 = 1;
            if (i2 == 3) {
                ef4 ef4Var = (ef4) view;
                if (tL_exportedChatlistInvite == null) {
                    str3 = null;
                } else {
                    str3 = tL_exportedChatlistInvite.url;
                }
                TextView textView = ef4Var.n;
                xpa xpaVar = ef4Var.c;
                ImageView imageView = ef4Var.d;
                xb xbVar = ef4Var.f;
                xb xbVar2 = ef4Var.h;
                ef4Var.s = str3;
                if (str3 != null) {
                    if (str3.startsWith("http://")) {
                        str3 = str3.substring(7);
                    }
                    if (str3.startsWith("https://")) {
                        str3 = str3.substring(8);
                    }
                }
                xpaVar.l(str3, false);
                float f2 = ef4Var.w;
                if (str3 == null) {
                    i3 = 0;
                }
                if (f2 != i3) {
                    ValueAnimator valueAnimator = ef4Var.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        ef4Var.x = null;
                    }
                    if (str3 != null) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ef4Var.w = f;
                    df4 df4Var = ef4Var.e;
                    df4Var.d = f;
                    df4Var.invalidate();
                    xbVar.setAlpha(ef4Var.w);
                    xbVar2.setAlpha(ef4Var.w);
                    imageView.setAlpha(ef4Var.w);
                    ef4Var.n.setAlpha(1.0f - ef4Var.w);
                    xpaVar.setAlpha(ef4Var.w);
                    ef4Var.b.setAlpha(1.0f - ef4Var.w);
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
                df5 df5Var = (df5) view;
                Long l = (Long) mf4Var.h.get(i - mf4Var.M);
                long longValue = l.longValue();
                if (longValue >= 0) {
                    TLRPC.User X1 = mf4Var.getMessagesController().X1(l);
                    if (X1 != null) {
                        str = jfc.r(X1);
                    } else {
                        str = null;
                    }
                    str2 = null;
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = mf4Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        str = M0.title;
                        if (M0.participants_count != 0) {
                            boolean V = gd2.V(M0);
                            int i4 = M0.participants_count;
                            if (V) {
                                str2 = xd6.H(',', "Subscribers", i4);
                                chat = M0;
                            } else {
                                str2 = xd6.H(',', "Members", i4);
                                chat = M0;
                            }
                        } else if (gd2.V(M0)) {
                            str2 = xd6.N0("ChannelPublic");
                            chat = M0;
                        } else {
                            str2 = xd6.N0("MegaPublic");
                            chat = M0;
                        }
                    } else {
                        str = null;
                        str2 = null;
                        chat = M0;
                    }
                }
                if (arrayList.contains(l)) {
                    df5Var.setForbiddenCheck(false);
                    df5Var.c(mf4Var.e.contains(l), false);
                } else {
                    df5Var.setForbiddenCheck(true);
                    df5Var.c(false, false);
                    if (chat instanceof TLRPC.User) {
                        if (((TLRPC.User) chat).bot) {
                            str2 = xd6.M0(2131750728, null);
                        } else {
                            str2 = xd6.M0(2131750696, null);
                        }
                    } else if (chat instanceof TLRPC.Chat) {
                        if (gd2.V(chat)) {
                            str2 = xd6.M0(2131750726, null);
                        } else {
                            str2 = xd6.M0(2131750715, null);
                        }
                    }
                }
                df5Var.setTag(l);
                df5Var.d(chat, str, str2);
            } else if (i2 == 5) {
                po4 po4Var = (po4) view;
                if (po4Var == mf4Var.P) {
                    mf4Var.P = null;
                }
                if (i == mf4Var.J) {
                    po4Var.b(xd6.M0(2131748895, null), false);
                    po4Var.a("", null);
                    return;
                }
                mf4Var.P = po4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    mf4Var.j0(false);
                    return;
                }
                po4Var.b(xd6.M0(2131750710, null), false);
                po4Var.a("", null);
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        mf4 mf4Var = this.c;
        View view2 = null;
        if (i == 0) {
            Activity parentActivity = mf4Var.getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            ?? imageView = new ImageView(parentActivity);
            imageView.f(2131624028, 90, 90, null);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.d();
            imageView.setImportantForAccessibility(2);
            frameLayout.addView(imageView, rwe.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            nta ntaVar = new nta(parentActivity);
            frameLayout.a = ntaVar;
            vsb.X(ntaVar, xrb.B6, null);
            ntaVar.setTextSize(1, 14.0f);
            ntaVar.setGravity(17);
            ntaVar.setLines(2);
            frameLayout.addView(ntaVar, rwe.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            view = frameLayout;
        } else {
            if (i == 2) {
                view2 = new fpb(mf4Var.getParentActivity());
            } else if (i == 3) {
                View kf4Var = new kf4(this, mf4Var.getParentActivity(), mf4Var);
                kf4Var.setLayoutParams(new gb9(-1, -2));
                vsb.h(xrb.d6, null, kf4Var);
                view2 = kf4Var;
            } else if (i == 4) {
                View df5Var = new df5(mf4Var.getParentActivity(), 1, 0, false);
                vsb.h(xrb.d6, null, df5Var);
                view = df5Var;
            } else if (i == 5) {
                View po4Var = new po4(mf4Var.getParentActivity());
                vsb.h(xrb.d6, null, po4Var);
                view = po4Var;
            }
            return new ub9(view2);
        }
        view2 = view;
        return new ub9(view2);
    }
}
