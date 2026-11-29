package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class bha extends t99 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final dha h;

    public bha(dha dhaVar, Context context) {
        this.h = dhaVar;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLRPC.TL_forumTopic E(int i) {
        int i2 = i - 1;
        if (this.d) {
            i2 = i - 2;
        }
        ArrayList arrayList = this.f;
        if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
            return (TLRPC.TL_forumTopic) this.f.get(i2);
        }
        return null;
    }

    @Override
    public final int b() {
        int i;
        ArrayList arrayList = this.f;
        if (arrayList != null) {
            i = arrayList.size() + 1;
        } else {
            i = 0;
        }
        return i + (this.d ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        long j;
        int L;
        if (xa9Var.f == 0) {
            nha nhaVar = (nha) xa9Var.a;
            if (i == 1 && this.d) {
                nhaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                dha dhaVar = this.h;
                TLRPC.Dialog dialog = dhaVar.x2;
                if (E != null && dhaVar.P1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                fha fhaVar = nhaVar.b;
                int i2 = nhaVar.f;
                df0 df0Var = nhaVar.a;
                TextView textView = nhaVar.c;
                if (dialog != null) {
                    TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (N0 != null) {
                        if (N0.monoforum) {
                            j = 0;
                            textView.setText(ye7.t1(i2).B1(fh3.n(E.from_id), false));
                        } else {
                            j = 0;
                            textView.setText(E.title);
                        }
                    } else {
                        j = 0;
                        textView.setText("");
                    }
                    if (de2.p0(N0)) {
                        df0Var.setAnimatedEmojiDrawable(null);
                        df0Var.setImageDrawable(null);
                        long n = fh3.n(E.from_id);
                        if (fh3.D(n)) {
                            TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(n));
                            asb.X(textView, brb.j5, nhaVar.h);
                            fhaVar.q(Y1);
                            if (Y1 != null) {
                                textView.setText(rw2.m(0, Y1.first_name, Y1.last_name));
                            } else {
                                textView.setText("");
                            }
                            df0Var.g(Y1, fhaVar);
                            df0Var.setRoundRadius(hm.L(28.0f));
                        } else {
                            TLRPC.Chat N02 = ye7.t1(i2).N0(Long.valueOf(n));
                            if (N02 != null) {
                                textView.setText(N02.title);
                            } else {
                                textView.setText("");
                            }
                            fhaVar.p(N02);
                            df0Var.g(N0, fhaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        df0Var.setImageDrawable(null);
                        df0Var.setAnimatedEmojiDrawable(new wm(13, aec.t0, E.icon_emoji_id));
                    } else {
                        df0Var.setAnimatedEmojiDrawable(null);
                        rp4 rp4Var = new rp4(E.icon_color);
                        p46 p46Var = new p46(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        p46Var.a(str);
                        p46Var.i = 1.8f;
                        go2 go2Var = new go2(rp4Var, p46Var, 0, 0);
                        go2Var.x = true;
                        df0Var.setImageDrawable(go2Var);
                    }
                    if (N0 != null && N0.forum && !z) {
                        L = hm.L(16.0f);
                    } else {
                        L = hm.L(28.0f);
                    }
                    df0Var.setRoundRadius(L);
                    nhaVar.d = dialog.id;
                    nhaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new ja9(-1, a.getCurrentActionBarHeight()));
        } else {
            nha nhaVar = new nha(context, this.h.J0);
            nhaVar.setLayoutParams(new ja9(-1, hm.L(100.0f)));
            view = nhaVar;
        }
        return new xa9(view);
    }
}
