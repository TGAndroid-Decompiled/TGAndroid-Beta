package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class bia extends qa9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final dia h;

    public bia(dia diaVar, Context context) {
        this.h = diaVar;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f != 1) {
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
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        long j;
        int M;
        if (ub9Var.f == 0) {
            mia miaVar = (mia) ub9Var.a;
            if (i == 1 && this.d) {
                miaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                dia diaVar = this.h;
                TLRPC.Dialog dialog = diaVar.x2;
                if (E != null && diaVar.P1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                eia eiaVar = miaVar.b;
                int i2 = miaVar.f;
                de0 de0Var = miaVar.a;
                TextView textView = miaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 != null) {
                        if (M0.monoforum) {
                            j = 0;
                            textView.setText(ef7.s1(i2).A1(ig3.n(E.from_id), false));
                        } else {
                            j = 0;
                            textView.setText(E.title);
                        }
                    } else {
                        j = 0;
                        textView.setText("");
                    }
                    if (gd2.p0(M0)) {
                        de0Var.setAnimatedEmojiDrawable(null);
                        de0Var.setImageDrawable(null);
                        long n = ig3.n(E.from_id);
                        if (ig3.D(n)) {
                            TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(n));
                            vsb.X(textView, xrb.j5, miaVar.h);
                            eiaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(wv2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            de0Var.g(X1, eiaVar);
                            de0Var.setRoundRadius(hl.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = ef7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            eiaVar.p(M02);
                            de0Var.g(M0, eiaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        de0Var.setImageDrawable(null);
                        de0Var.setAnimatedEmojiDrawable(new wl(13, wec.t0, E.icon_emoji_id));
                    } else {
                        de0Var.setAnimatedEmojiDrawable(null);
                        rp4 rp4Var = new rp4(E.icon_color);
                        x46 x46Var = new x46(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        x46Var.a(str);
                        x46Var.i = 1.8f;
                        jn2 jn2Var = new jn2(rp4Var, x46Var, 0, 0);
                        jn2Var.x = true;
                        de0Var.setImageDrawable(jn2Var);
                    }
                    if (M0 != null && M0.forum && !z) {
                        M = hl.M(16.0f);
                    } else {
                        M = hl.M(28.0f);
                    }
                    de0Var.setRoundRadius(M);
                    miaVar.d = dialog.id;
                    miaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new gb9(-1, a.getCurrentActionBarHeight()));
        } else {
            mia miaVar = new mia(context, this.h.J0);
            miaVar.setLayoutParams(new gb9(-1, hl.M(100.0f)));
            view = miaVar;
        }
        return new ub9(view);
    }
}
