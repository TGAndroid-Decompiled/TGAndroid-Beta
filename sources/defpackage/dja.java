package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class dja extends pb9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final fja h;

    public dja(fja fjaVar, Context context) {
        this.h = fjaVar;
        this.c = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (vc9Var.f != 1) {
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
    public final void t(vc9 vc9Var, int i) {
        boolean z;
        long j;
        int M;
        if (vc9Var.f == 0) {
            oja ojaVar = (oja) vc9Var.a;
            if (i == 1 && this.d) {
                ojaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                fja fjaVar = this.h;
                TLRPC.Dialog dialog = fjaVar.t2;
                if (E != null && fjaVar.L1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                gja gjaVar = ojaVar.b;
                int i2 = ojaVar.f;
                ne0 ne0Var = ojaVar.a;
                TextView textView = ojaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 != null) {
                        if (M0.monoforum) {
                            j = 0;
                            textView.setText(fg7.s1(i2).A1(bh3.n(E.from_id), false));
                        } else {
                            j = 0;
                            textView.setText(E.title);
                        }
                    } else {
                        j = 0;
                        textView.setText("");
                    }
                    if (ae2.p0(M0)) {
                        ne0Var.setAnimatedEmojiDrawable(null);
                        ne0Var.setImageDrawable(null);
                        long n = bh3.n(E.from_id);
                        if (bh3.D(n)) {
                            TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(n));
                            xtb.X(textView, zsb.j5, ojaVar.h);
                            gjaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(pw2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            ne0Var.g(X1, gjaVar);
                            ne0Var.setRoundRadius(gl.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = fg7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            gjaVar.p(M02);
                            ne0Var.g(M0, gjaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        ne0Var.setImageDrawable(null);
                        ne0Var.setAnimatedEmojiDrawable(new vl(13, yfc.t0, E.icon_emoji_id));
                    } else {
                        ne0Var.setAnimatedEmojiDrawable(null);
                        nq4 nq4Var = new nq4(E.icon_color);
                        u56 u56Var = new u56(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        u56Var.a(str);
                        u56Var.i = 1.8f;
                        co2 co2Var = new co2(nq4Var, u56Var, 0, 0);
                        co2Var.x = true;
                        ne0Var.setImageDrawable(co2Var);
                    }
                    if (M0 != null && M0.forum && !z) {
                        M = gl.M(16.0f);
                    } else {
                        M = gl.M(28.0f);
                    }
                    ne0Var.setRoundRadius(M);
                    ojaVar.d = dialog.id;
                    ojaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new hc9(-1, a.getCurrentActionBarHeight()));
        } else {
            oja ojaVar = new oja(context, this.h.H0);
            ojaVar.setLayoutParams(new hc9(-1, gl.M(100.0f)));
            view = ojaVar;
        }
        return new vc9(view);
    }
}
