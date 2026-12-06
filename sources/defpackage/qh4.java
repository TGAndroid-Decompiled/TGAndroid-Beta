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
public final class qh4 extends be9 {
    public final rh4 c;

    public qh4(rh4 rh4Var) {
        this.c = rh4Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 4) {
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
            rh4 rh4Var = this.c;
            if (i != rh4Var.O && i != rh4Var.K) {
                if (i == rh4Var.I) {
                    return 3;
                }
                if (i >= rh4Var.M && i < rh4Var.N) {
                    return 4;
                }
                if (i != rh4Var.L && i != rh4Var.J) {
                    return 0;
                }
                return 5;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        String str3;
        float f;
        rh4 rh4Var = this.c;
        ArrayList arrayList = rh4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = rh4Var.d;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 0) {
            rh4Var.Q = (fh4) view;
            rh4Var.l0();
        } else if (i2 == 2) {
            atb atbVar = (atb) view;
            if (i == rh4Var.O) {
                atbVar.setFixedSize(0);
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    atbVar.setText(fg6.M0(2131750705, null));
                    return;
                } else {
                    atbVar.setText(fg6.M0(2131750704, null));
                    return;
                }
            }
            atbVar.setFixedSize(12);
        } else {
            int i3 = 1;
            if (i2 == 3) {
                jh4 jh4Var = (jh4) view;
                if (tL_exportedChatlistInvite == null) {
                    str3 = null;
                } else {
                    str3 = tL_exportedChatlistInvite.url;
                }
                TextView textView = jh4Var.n;
                tta ttaVar = jh4Var.c;
                ImageView imageView = jh4Var.d;
                zb zbVar = jh4Var.f;
                zb zbVar2 = jh4Var.h;
                jh4Var.s = str3;
                if (str3 != null) {
                    if (str3.startsWith("http://")) {
                        str3 = str3.substring(7);
                    }
                    if (str3.startsWith("https://")) {
                        str3 = str3.substring(8);
                    }
                }
                ttaVar.l(str3, false);
                float f2 = jh4Var.w;
                if (str3 == null) {
                    i3 = 0;
                }
                if (f2 != i3) {
                    ValueAnimator valueAnimator = jh4Var.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        jh4Var.x = null;
                    }
                    if (str3 != null) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    jh4Var.w = f;
                    ih4 ih4Var = jh4Var.e;
                    ih4Var.d = f;
                    ih4Var.invalidate();
                    zbVar.setAlpha(jh4Var.w);
                    zbVar2.setAlpha(jh4Var.w);
                    imageView.setAlpha(jh4Var.w);
                    jh4Var.n.setAlpha(1.0f - jh4Var.w);
                    ttaVar.setAlpha(jh4Var.w);
                    jh4Var.b.setAlpha(1.0f - jh4Var.w);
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
                jh5 jh5Var = (jh5) view;
                Long l = (Long) rh4Var.h.get(i - rh4Var.M);
                long longValue = l.longValue();
                if (longValue >= 0) {
                    TLRPC.User X1 = rh4Var.getMessagesController().X1(l);
                    if (X1 != null) {
                        str = ijc.r(X1);
                    } else {
                        str = null;
                    }
                    str2 = null;
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = rh4Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        str = M0.title;
                        if (M0.participants_count != 0) {
                            boolean V = se2.V(M0);
                            int i4 = M0.participants_count;
                            if (V) {
                                str2 = fg6.H(',', "Subscribers", i4);
                                chat = M0;
                            } else {
                                str2 = fg6.H(',', "Members", i4);
                                chat = M0;
                            }
                        } else if (se2.V(M0)) {
                            str2 = fg6.N0("ChannelPublic");
                            chat = M0;
                        } else {
                            str2 = fg6.N0("MegaPublic");
                            chat = M0;
                        }
                    } else {
                        str = null;
                        str2 = null;
                        chat = M0;
                    }
                }
                if (arrayList.contains(l)) {
                    jh5Var.setForbiddenCheck(false);
                    jh5Var.c(rh4Var.e.contains(l), false);
                } else {
                    jh5Var.setForbiddenCheck(true);
                    jh5Var.c(false, false);
                    if (chat instanceof TLRPC.User) {
                        if (((TLRPC.User) chat).bot) {
                            str2 = fg6.M0(2131750729, null);
                        } else {
                            str2 = fg6.M0(2131750697, null);
                        }
                    } else if (chat instanceof TLRPC.Chat) {
                        if (se2.V(chat)) {
                            str2 = fg6.M0(2131750727, null);
                        } else {
                            str2 = fg6.M0(2131750716, null);
                        }
                    }
                }
                jh5Var.setTag(l);
                jh5Var.d(chat, str, str2);
            } else if (i2 == 5) {
                qq4 qq4Var = (qq4) view;
                if (qq4Var == rh4Var.P) {
                    rh4Var.P = null;
                }
                if (i == rh4Var.J) {
                    qq4Var.b(fg6.M0(2131748896, null), false);
                    qq4Var.a("", null);
                    return;
                }
                rh4Var.P = qq4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    rh4Var.k0(false);
                    return;
                }
                qq4Var.b(fg6.M0(2131750711, null), false);
                qq4Var.a("", null);
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        rh4 rh4Var = this.c;
        View view2 = null;
        if (i == 0) {
            Activity parentActivity = rh4Var.getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            ?? imageView = new ImageView(parentActivity);
            imageView.f(2131624028, 90, 90, null);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.d();
            imageView.setImportantForAccessibility(2);
            frameLayout.addView(imageView, n0f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            hxa hxaVar = new hxa(parentActivity);
            frameLayout.a = hxaVar;
            qwb.X(hxaVar, svb.B6, null);
            hxaVar.setTextSize(1, 14.0f);
            hxaVar.setGravity(17);
            hxaVar.setLines(2);
            frameLayout.addView(hxaVar, n0f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            view = frameLayout;
        } else {
            if (i == 2) {
                view2 = new atb(rh4Var.getParentActivity());
            } else if (i == 3) {
                View ph4Var = new ph4(this, rh4Var.getParentActivity(), rh4Var);
                ph4Var.setLayoutParams(new qe9(-1, -2));
                qwb.h(svb.d6, null, ph4Var);
                view2 = ph4Var;
            } else if (i == 4) {
                View jh5Var = new jh5(rh4Var.getParentActivity(), 1, 0, false);
                qwb.h(svb.d6, null, jh5Var);
                view = jh5Var;
            } else if (i == 5) {
                View qq4Var = new qq4(rh4Var.getParentActivity());
                qwb.h(svb.d6, null, qq4Var);
                view = qq4Var;
            }
            return new ef9(view2);
        }
        view2 = view;
        return new ef9(view2);
    }
}
