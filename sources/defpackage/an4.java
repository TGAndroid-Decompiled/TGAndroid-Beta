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
public final class an4 extends tn9 {
    public final bn4 c;

    public an4(bn4 bn4Var) {
        this.c = bn4Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 4) {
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
            bn4 bn4Var = this.c;
            if (i != bn4Var.R && i != bn4Var.N) {
                if (i == bn4Var.L) {
                    return 3;
                }
                if (i >= bn4Var.P && i < bn4Var.Q) {
                    return 4;
                }
                if (i != bn4Var.O && i != bn4Var.M) {
                    return 0;
                }
                return 5;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        String str3;
        float f;
        bn4 bn4Var = this.c;
        ArrayList arrayList = bn4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = bn4Var.d;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 0) {
            bn4Var.T = (pm4) view;
            bn4Var.s0();
        } else if (i2 == 2) {
            m4c m4cVar = (m4c) view;
            if (i == bn4Var.R) {
                m4cVar.setFixedSize(0);
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    m4cVar.setText(uo6.M0(2131750670, null));
                    return;
                } else {
                    m4cVar.setText(uo6.M0(2131750669, null));
                    return;
                }
            }
            m4cVar.setFixedSize(12);
        } else {
            int i3 = 1;
            if (i2 == 3) {
                tm4 tm4Var = (tm4) view;
                if (tL_exportedChatlistInvite == null) {
                    str3 = null;
                } else {
                    str3 = tL_exportedChatlistInvite.url;
                }
                TextView textView = tm4Var.n;
                q4b q4bVar = tm4Var.c;
                ImageView imageView = tm4Var.d;
                ac acVar = tm4Var.f;
                ac acVar2 = tm4Var.h;
                tm4Var.s = str3;
                if (str3 != null) {
                    if (str3.startsWith("http://")) {
                        str3 = str3.substring(7);
                    }
                    if (str3.startsWith("https://")) {
                        str3 = str3.substring(8);
                    }
                }
                q4bVar.l(str3, false);
                float f2 = tm4Var.w;
                if (str3 == null) {
                    i3 = 0;
                }
                if (f2 != i3) {
                    ValueAnimator valueAnimator = tm4Var.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        tm4Var.x = null;
                    }
                    if (str3 != null) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    tm4Var.w = f;
                    sm4 sm4Var = tm4Var.e;
                    sm4Var.d = f;
                    sm4Var.invalidate();
                    acVar.setAlpha(tm4Var.w);
                    acVar2.setAlpha(tm4Var.w);
                    imageView.setAlpha(tm4Var.w);
                    tm4Var.n.setAlpha(1.0f - tm4Var.w);
                    q4bVar.setAlpha(tm4Var.w);
                    tm4Var.b.setAlpha(1.0f - tm4Var.w);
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
                ip5 ip5Var = (ip5) view;
                Long l = (Long) bn4Var.h.get(i - bn4Var.P);
                long longValue = l.longValue();
                if (longValue >= 0) {
                    TLRPC.User b2 = bn4Var.getMessagesController().b2(l);
                    if (b2 != null) {
                        str = lvc.r(b2);
                    } else {
                        str = null;
                    }
                    str2 = null;
                    chat = b2;
                } else {
                    TLRPC.Chat O0 = bn4Var.getMessagesController().O0(Long.valueOf(-longValue));
                    if (O0 != null) {
                        str = O0.title;
                        if (O0.participants_count != 0) {
                            boolean V = fh2.V(O0);
                            int i4 = O0.participants_count;
                            if (V) {
                                str2 = uo6.H(',', "Subscribers", i4);
                                chat = O0;
                            } else {
                                str2 = uo6.H(',', "Members", i4);
                                chat = O0;
                            }
                        } else if (fh2.V(O0)) {
                            str2 = uo6.N0("ChannelPublic");
                            chat = O0;
                        } else {
                            str2 = uo6.N0("MegaPublic");
                            chat = O0;
                        }
                    } else {
                        str = null;
                        str2 = null;
                        chat = O0;
                    }
                }
                if (arrayList.contains(l)) {
                    ip5Var.setForbiddenCheck(false);
                    ip5Var.c(bn4Var.e.contains(l), false);
                } else {
                    ip5Var.setForbiddenCheck(true);
                    ip5Var.c(false, false);
                    if (chat instanceof TLRPC.User) {
                        if (((TLRPC.User) chat).bot) {
                            str2 = uo6.M0(2131750694, null);
                        } else {
                            str2 = uo6.M0(2131750662, null);
                        }
                    } else if (chat instanceof TLRPC.Chat) {
                        if (fh2.V(chat)) {
                            str2 = uo6.M0(2131750692, null);
                        } else {
                            str2 = uo6.M0(2131750681, null);
                        }
                    }
                }
                ip5Var.setTag(l);
                ip5Var.d(chat, str, str2);
            } else if (i2 == 5) {
                iw4 iw4Var = (iw4) view;
                if (iw4Var == bn4Var.S) {
                    bn4Var.S = null;
                }
                if (i == bn4Var.M) {
                    iw4Var.b(uo6.M0(2131748791, null), false);
                    iw4Var.a("", null);
                    return;
                }
                bn4Var.S = iw4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    bn4Var.r0(false);
                    return;
                }
                iw4Var.b(uo6.M0(2131750676, null), false);
                iw4Var.a("", null);
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        bn4 bn4Var = this.c;
        View view2 = null;
        if (i == 0) {
            Activity parentActivity = bn4Var.getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            ?? imageView = new ImageView(parentActivity);
            imageView.f(2131624028, 90, 90, null);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.d();
            imageView.setImportantForAccessibility(2);
            frameLayout.addView(imageView, eff.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            f8b f8bVar = new f8b(parentActivity);
            frameLayout.a = f8bVar;
            f8c.X(f8bVar, d7c.v6, null);
            f8bVar.setTextSize(1, 14.0f);
            f8bVar.setGravity(17);
            f8bVar.setLines(2);
            frameLayout.addView(f8bVar, eff.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            view = frameLayout;
        } else {
            if (i == 2) {
                view2 = new m4c(bn4Var.getParentActivity());
            } else if (i == 3) {
                View zm4Var = new zm4(this, bn4Var.getParentActivity(), bn4Var);
                zm4Var.setLayoutParams(new ho9(-1, -2));
                f8c.h(d7c.X5, null, zm4Var);
                view2 = zm4Var;
            } else if (i == 4) {
                View ip5Var = new ip5(bn4Var.getParentActivity(), 1, 0, false);
                f8c.h(d7c.X5, null, ip5Var);
                view = ip5Var;
            } else if (i == 5) {
                View iw4Var = new iw4(bn4Var.getParentActivity());
                f8c.h(d7c.X5, null, iw4Var);
                view = iw4Var;
            }
            return new vo9(view2);
        }
        view2 = view;
        return new vo9(view2);
    }
}
