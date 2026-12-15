package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class una extends fg9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final wna h;

    public una(wna wnaVar, Context context) {
        this.h = wnaVar;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f != 1) {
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
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        long j;
        int M;
        if (hh9Var.f == 0) {
            foa foaVar = (foa) hh9Var.a;
            if (i == 1 && this.d) {
                foaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                wna wnaVar = this.h;
                TLRPC.Dialog dialog = wnaVar.t2;
                if (E != null && wnaVar.L1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                xna xnaVar = foaVar.b;
                int i2 = foaVar.f;
                mf0 mf0Var = foaVar.a;
                TextView textView = foaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 != null) {
                        if (M0.monoforum) {
                            j = 0;
                            textView.setText(oj7.s1(i2).A1(si3.n(E.from_id), false));
                        } else {
                            j = 0;
                            textView.setText(E.title);
                        }
                    } else {
                        j = 0;
                        textView.setText("");
                    }
                    if (bf2.p0(M0)) {
                        mf0Var.setAnimatedEmojiDrawable(null);
                        mf0Var.setImageDrawable(null);
                        long n = si3.n(E.from_id);
                        if (si3.D(n)) {
                            TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(n));
                            izb.X(textView, gyb.d5, foaVar.h);
                            xnaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(by2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            mf0Var.g(X1, xnaVar);
                            mf0Var.setRoundRadius(bm.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = oj7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            xnaVar.p(M02);
                            mf0Var.g(M0, xnaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        mf0Var.setImageDrawable(null);
                        mf0Var.setAnimatedEmojiDrawable(new qm(13, ilc.t0, E.icon_emoji_id));
                    } else {
                        mf0Var.setAnimatedEmojiDrawable(null);
                        ms4 ms4Var = new ms4(E.icon_color);
                        k96 k96Var = new k96(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        k96Var.a(str);
                        k96Var.i = 1.8f;
                        lp2 lp2Var = new lp2(ms4Var, k96Var, 0, 0);
                        lp2Var.x = true;
                        mf0Var.setImageDrawable(lp2Var);
                    }
                    if (M0 != null && M0.forum && !z) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(28.0f);
                    }
                    mf0Var.setRoundRadius(M);
                    foaVar.d = dialog.id;
                    foaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new tg9(-1, a.getCurrentActionBarHeight()));
        } else {
            foa foaVar = new foa(context, this.h.H0);
            foaVar.setLayoutParams(new tg9(-1, bm.M(100.0f)));
            view = foaVar;
        }
        return new hh9(view);
    }
}
