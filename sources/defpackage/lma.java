package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class lma extends gf9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final nma h;

    public lma(nma nmaVar, Context context) {
        this.h = nmaVar;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f != 1) {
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
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        long j;
        int M;
        if (ig9Var.f == 0) {
            wma wmaVar = (wma) ig9Var.a;
            if (i == 1 && this.d) {
                wmaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                nma nmaVar = this.h;
                TLRPC.Dialog dialog = nmaVar.t2;
                if (E != null && nmaVar.L1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                oma omaVar = wmaVar.b;
                int i2 = wmaVar.f;
                lf0 lf0Var = wmaVar.a;
                TextView textView = wmaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 != null) {
                        if (M0.monoforum) {
                            j = 0;
                            textView.setText(xi7.s1(i2).A1(gi3.n(E.from_id), false));
                        } else {
                            j = 0;
                            textView.setText(E.title);
                        }
                    } else {
                        j = 0;
                        textView.setText("");
                    }
                    if (we2.p0(M0)) {
                        lf0Var.setAnimatedEmojiDrawable(null);
                        lf0Var.setImageDrawable(null);
                        long n = gi3.n(E.from_id);
                        if (gi3.D(n)) {
                            TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(n));
                            lxb.X(textView, nwb.j5, wmaVar.h);
                            omaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(sx2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            lf0Var.g(X1, omaVar);
                            lf0Var.setRoundRadius(bm.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = xi7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            omaVar.p(M02);
                            lf0Var.g(M0, omaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        lf0Var.setImageDrawable(null);
                        lf0Var.setAnimatedEmojiDrawable(new qm(13, njc.t0, E.icon_emoji_id));
                    } else {
                        lf0Var.setAnimatedEmojiDrawable(null);
                        yr4 yr4Var = new yr4(E.icon_color);
                        l86 l86Var = new l86(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        l86Var.a(str);
                        l86Var.i = 1.8f;
                        zo2 zo2Var = new zo2(yr4Var, l86Var, 0, 0);
                        zo2Var.x = true;
                        lf0Var.setImageDrawable(zo2Var);
                    }
                    if (M0 != null && M0.forum && !z) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(28.0f);
                    }
                    lf0Var.setRoundRadius(M);
                    wmaVar.d = dialog.id;
                    wmaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new uf9(-1, a.getCurrentActionBarHeight()));
        } else {
            wma wmaVar = new wma(context, this.h.H0);
            wmaVar.setLayoutParams(new uf9(-1, bm.M(100.0f)));
            view = wmaVar;
        }
        return new ig9(view);
    }
}
