package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class dla extends sd9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final fla h;

    public dla(fla flaVar, Context context) {
        this.h = flaVar;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f != 1) {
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
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        long j;
        int M;
        if (ue9Var.f == 0) {
            ola olaVar = (ola) ue9Var.a;
            if (i == 1 && this.d) {
                olaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                fla flaVar = this.h;
                TLRPC.Dialog dialog = flaVar.t2;
                if (E != null && flaVar.L1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                gla glaVar = olaVar.b;
                int i2 = olaVar.f;
                bf0 bf0Var = olaVar.a;
                TextView textView = olaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 != null) {
                        if (M0.monoforum) {
                            j = 0;
                            textView.setText(kh7.s1(i2).A1(uh3.n(E.from_id), false));
                        } else {
                            j = 0;
                            textView.setText(E.title);
                        }
                    } else {
                        j = 0;
                        textView.setText("");
                    }
                    if (ne2.p0(M0)) {
                        bf0Var.setAnimatedEmojiDrawable(null);
                        bf0Var.setImageDrawable(null);
                        long n = uh3.n(E.from_id);
                        if (uh3.D(n)) {
                            TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(n));
                            jwb.X(textView, lvb.j5, olaVar.h);
                            glaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(ix2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            bf0Var.g(X1, glaVar);
                            bf0Var.setRoundRadius(pl.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = kh7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            glaVar.p(M02);
                            bf0Var.g(M0, glaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        bf0Var.setImageDrawable(null);
                        bf0Var.setAnimatedEmojiDrawable(new em(13, nic.t0, E.icon_emoji_id));
                    } else {
                        bf0Var.setAnimatedEmojiDrawable(null);
                        qr4 qr4Var = new qr4(E.icon_color);
                        z66 z66Var = new z66(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        z66Var.a(str);
                        z66Var.i = 1.8f;
                        qo2 qo2Var = new qo2(qr4Var, z66Var, 0, 0);
                        qo2Var.x = true;
                        bf0Var.setImageDrawable(qo2Var);
                    }
                    if (M0 != null && M0.forum && !z) {
                        M = pl.M(16.0f);
                    } else {
                        M = pl.M(28.0f);
                    }
                    bf0Var.setRoundRadius(M);
                    olaVar.d = dialog.id;
                    olaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new ge9(-1, a.getCurrentActionBarHeight()));
        } else {
            ola olaVar = new ola(context, this.h.H0);
            olaVar.setLayoutParams(new ge9(-1, pl.M(100.0f)));
            view = olaVar;
        }
        return new ue9(view);
    }
}
