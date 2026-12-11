package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class ema extends xe9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final gma h;

    public ema(gma gmaVar, Context context) {
        this.h = gmaVar;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f != 1) {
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
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        long j;
        int M;
        if (zf9Var.f == 0) {
            pma pmaVar = (pma) zf9Var.a;
            if (i == 1 && this.d) {
                pmaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                gma gmaVar = this.h;
                TLRPC.Dialog dialog = gmaVar.t2;
                if (E != null && gmaVar.L1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                hma hmaVar = pmaVar.b;
                int i2 = pmaVar.f;
                lf0 lf0Var = pmaVar.a;
                TextView textView = pmaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 != null) {
                        if (M0.monoforum) {
                            j = 0;
                            textView.setText(li7.s1(i2).A1(fi3.n(E.from_id), false));
                        } else {
                            j = 0;
                            textView.setText(E.title);
                        }
                    } else {
                        j = 0;
                        textView.setText("");
                    }
                    if (ve2.p0(M0)) {
                        lf0Var.setAnimatedEmojiDrawable(null);
                        lf0Var.setImageDrawable(null);
                        long n = fi3.n(E.from_id);
                        if (fi3.D(n)) {
                            TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(n));
                            hxb.X(textView, jwb.j5, pmaVar.h);
                            hmaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(px2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            lf0Var.g(X1, hmaVar);
                            lf0Var.setRoundRadius(am.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = li7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            hmaVar.p(M02);
                            lf0Var.g(M0, hmaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        lf0Var.setImageDrawable(null);
                        lf0Var.setAnimatedEmojiDrawable(new pm(13, djc.t0, E.icon_emoji_id));
                    } else {
                        lf0Var.setAnimatedEmojiDrawable(null);
                        wr4 wr4Var = new wr4(E.icon_color);
                        j86 j86Var = new j86(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        j86Var.a(str);
                        j86Var.i = 1.8f;
                        zo2 zo2Var = new zo2(wr4Var, j86Var, 0, 0);
                        zo2Var.x = true;
                        lf0Var.setImageDrawable(zo2Var);
                    }
                    if (M0 != null && M0.forum && !z) {
                        M = am.M(16.0f);
                    } else {
                        M = am.M(28.0f);
                    }
                    lf0Var.setRoundRadius(M);
                    pmaVar.d = dialog.id;
                    pmaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new lf9(-1, a.getCurrentActionBarHeight()));
        } else {
            pma pmaVar = new pma(context, this.h.H0);
            pmaVar.setLayoutParams(new lf9(-1, am.M(100.0f)));
            view = pmaVar;
        }
        return new zf9(view);
    }
}
