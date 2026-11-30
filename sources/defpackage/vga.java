package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class vga extends k99 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final xga h;

    public vga(xga xgaVar, Context context) {
        this.h = xgaVar;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f != 1) {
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
    public final void t(na9 na9Var, int i) {
        boolean z;
        long j;
        int M;
        if (na9Var.f == 0) {
            gha ghaVar = (gha) na9Var.a;
            if (i == 1 && this.d) {
                ghaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                xga xgaVar = this.h;
                TLRPC.Dialog dialog = xgaVar.x2;
                if (E != null && xgaVar.P1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                yga ygaVar = ghaVar.b;
                int i2 = ghaVar.f;
                de0 de0Var = ghaVar.a;
                TextView textView = ghaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 != null) {
                        if (M0.monoforum) {
                            j = 0;
                            textView.setText(ce7.s1(i2).A1(fg3.n(E.from_id), false));
                        } else {
                            j = 0;
                            textView.setText(E.title);
                        }
                    } else {
                        j = 0;
                        textView.setText("");
                    }
                    if (fd2.p0(M0)) {
                        de0Var.setAnimatedEmojiDrawable(null);
                        de0Var.setImageDrawable(null);
                        long n = fg3.n(E.from_id);
                        if (fg3.D(n)) {
                            TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(n));
                            nrb.X(textView, pqb.j5, ghaVar.h);
                            ygaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(uv2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            de0Var.g(X1, ygaVar);
                            de0Var.setRoundRadius(gl.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = ce7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            ygaVar.p(M02);
                            de0Var.g(M0, ygaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        de0Var.setImageDrawable(null);
                        de0Var.setAnimatedEmojiDrawable(new vl(13, pdc.t0, E.icon_emoji_id));
                    } else {
                        de0Var.setAnimatedEmojiDrawable(null);
                        mp4 mp4Var = new mp4(E.icon_color);
                        u36 u36Var = new u36(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        u36Var.a(str);
                        u36Var.i = 1.8f;
                        in2 in2Var = new in2(mp4Var, u36Var, 0, 0);
                        in2Var.x = true;
                        de0Var.setImageDrawable(in2Var);
                    }
                    if (M0 != null && M0.forum && !z) {
                        M = gl.M(16.0f);
                    } else {
                        M = gl.M(28.0f);
                    }
                    de0Var.setRoundRadius(M);
                    ghaVar.d = dialog.id;
                    ghaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new z99(-1, a.getCurrentActionBarHeight()));
        } else {
            gha ghaVar = new gha(context, this.h.J0);
            ghaVar.setLayoutParams(new z99(-1, gl.M(100.0f)));
            view = ghaVar;
        }
        return new na9(view);
    }
}
