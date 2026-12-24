package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class rpa extends ai9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final tpa h;

    public rpa(tpa tpaVar, Context context) {
        this.h = tpaVar;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f != 1) {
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
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        long j;
        int M;
        if (cj9Var.f == 0) {
            dqa dqaVar = (dqa) cj9Var.a;
            if (i == 1 && this.d) {
                dqaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                tpa tpaVar = this.h;
                TLRPC.Dialog dialog = tpaVar.t2;
                if (E != null && tpaVar.L1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                upa upaVar = dqaVar.b;
                int i2 = dqaVar.f;
                mf0 mf0Var = dqaVar.a;
                TextView textView = dqaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 != null) {
                        if (M0.monoforum) {
                            j = 0;
                            textView.setText(pk7.u1(i2).C1(qi3.n(E.from_id), false));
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
                        long n = qi3.n(E.from_id);
                        if (qi3.D(n)) {
                            TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(n));
                            r1c.X(textView, p0c.d5, dqaVar.h);
                            upaVar.q(Z1);
                            if (Z1 != null) {
                                textView.setText(yx2.m(0, Z1.first_name, Z1.last_name));
                            } else {
                                textView.setText("");
                            }
                            mf0Var.g(Z1, upaVar);
                            mf0Var.setRoundRadius(bm.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = pk7.u1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            upaVar.p(M02);
                            mf0Var.g(M0, upaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        mf0Var.setImageDrawable(null);
                        mf0Var.setAnimatedEmojiDrawable(new qm(13, znc.t0, E.icon_emoji_id));
                    } else {
                        mf0Var.setAnimatedEmojiDrawable(null);
                        ms4 ms4Var = new ms4(E.icon_color);
                        w96 w96Var = new w96(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        w96Var.a(str);
                        w96Var.i = 1.8f;
                        jp2 jp2Var = new jp2(ms4Var, w96Var, 0, 0);
                        jp2Var.x = true;
                        mf0Var.setImageDrawable(jp2Var);
                    }
                    if (M0 != null && M0.forum && !z) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(28.0f);
                    }
                    mf0Var.setRoundRadius(M);
                    dqaVar.d = dialog.id;
                    dqaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new oi9(-1, a.getCurrentActionBarHeight()));
        } else {
            dqa dqaVar = new dqa(context, this.h.H0);
            dqaVar.setLayoutParams(new oi9(-1, bm.M(100.0f)));
            view = dqaVar;
        }
        return new cj9(view);
    }
}
