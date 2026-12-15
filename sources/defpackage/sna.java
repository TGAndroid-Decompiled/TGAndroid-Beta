package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class sna extends dg9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final una h;

    public sna(una unaVar, Context context) {
        this.h = unaVar;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f != 1) {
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
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        long j;
        int M;
        if (fh9Var.f == 0) {
            doa doaVar = (doa) fh9Var.a;
            if (i == 1 && this.d) {
                doaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                una unaVar = this.h;
                TLRPC.Dialog dialog = unaVar.t2;
                if (E != null && unaVar.L1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                vna vnaVar = doaVar.b;
                int i2 = doaVar.f;
                mf0 mf0Var = doaVar.a;
                TextView textView = doaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = mj7.s1(i2).M0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 != null) {
                        if (M0.monoforum) {
                            j = 0;
                            textView.setText(mj7.s1(i2).A1(si3.n(E.from_id), false));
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
                            TLRPC.User X1 = mj7.s1(i2).X1(Long.valueOf(n));
                            gzb.X(textView, eyb.d5, doaVar.h);
                            vnaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(by2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            mf0Var.g(X1, vnaVar);
                            mf0Var.setRoundRadius(bm.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = mj7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            vnaVar.p(M02);
                            mf0Var.g(M0, vnaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        mf0Var.setImageDrawable(null);
                        mf0Var.setAnimatedEmojiDrawable(new qm(13, glc.t0, E.icon_emoji_id));
                    } else {
                        mf0Var.setAnimatedEmojiDrawable(null);
                        ms4 ms4Var = new ms4(E.icon_color);
                        i96 i96Var = new i96(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        i96Var.a(str);
                        i96Var.i = 1.8f;
                        lp2 lp2Var = new lp2(ms4Var, i96Var, 0, 0);
                        lp2Var.x = true;
                        mf0Var.setImageDrawable(lp2Var);
                    }
                    if (M0 != null && M0.forum && !z) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(28.0f);
                    }
                    mf0Var.setRoundRadius(M);
                    doaVar.d = dialog.id;
                    doaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new rg9(-1, a.getCurrentActionBarHeight()));
        } else {
            doa doaVar = new doa(context, this.h.H0);
            doaVar.setLayoutParams(new rg9(-1, bm.M(100.0f)));
            view = doaVar;
        }
        return new fh9(view);
    }
}
