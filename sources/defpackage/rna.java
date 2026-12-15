package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class rna extends cg9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final tna h;

    public rna(tna tnaVar, Context context) {
        this.h = tnaVar;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f != 1) {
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
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        long j;
        int M;
        if (eh9Var.f == 0) {
            coa coaVar = (coa) eh9Var.a;
            if (i == 1 && this.d) {
                coaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                tna tnaVar = this.h;
                TLRPC.Dialog dialog = tnaVar.t2;
                if (E != null && tnaVar.L1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                una unaVar = coaVar.b;
                int i2 = coaVar.f;
                mf0 mf0Var = coaVar.a;
                TextView textView = coaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = lj7.s1(i2).M0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 != null) {
                        if (M0.monoforum) {
                            j = 0;
                            textView.setText(lj7.s1(i2).A1(si3.n(E.from_id), false));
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
                            TLRPC.User X1 = lj7.s1(i2).X1(Long.valueOf(n));
                            ezb.X(textView, cyb.d5, coaVar.h);
                            unaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(by2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            mf0Var.g(X1, unaVar);
                            mf0Var.setRoundRadius(bm.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = lj7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            unaVar.p(M02);
                            mf0Var.g(M0, unaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        mf0Var.setImageDrawable(null);
                        mf0Var.setAnimatedEmojiDrawable(new qm(13, dlc.t0, E.icon_emoji_id));
                    } else {
                        mf0Var.setAnimatedEmojiDrawable(null);
                        ls4 ls4Var = new ls4(E.icon_color);
                        h96 h96Var = new h96(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        h96Var.a(str);
                        h96Var.i = 1.8f;
                        lp2 lp2Var = new lp2(ls4Var, h96Var, 0, 0);
                        lp2Var.x = true;
                        mf0Var.setImageDrawable(lp2Var);
                    }
                    if (M0 != null && M0.forum && !z) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(28.0f);
                    }
                    mf0Var.setRoundRadius(M);
                    coaVar.d = dialog.id;
                    coaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new qg9(-1, a.getCurrentActionBarHeight()));
        } else {
            coa coaVar = new coa(context, this.h.H0);
            coaVar.setLayoutParams(new qg9(-1, bm.M(100.0f)));
            view = coaVar;
        }
        return new eh9(view);
    }
}
