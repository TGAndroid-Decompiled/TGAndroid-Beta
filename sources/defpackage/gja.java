package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class gja extends sb9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final ija h;

    public gja(ija ijaVar, Context context) {
        this.h = ijaVar;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f != 1) {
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
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        long j;
        int M;
        if (yc9Var.f == 0) {
            rja rjaVar = (rja) yc9Var.a;
            if (i == 1 && this.d) {
                rjaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                ija ijaVar = this.h;
                TLRPC.Dialog dialog = ijaVar.t2;
                if (E != null && ijaVar.L1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                jja jjaVar = rjaVar.b;
                int i2 = rjaVar.f;
                ne0 ne0Var = rjaVar.a;
                TextView textView = rjaVar.c;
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
                            aub.X(textView, ctb.j5, rjaVar.h);
                            jjaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(pw2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            ne0Var.g(X1, jjaVar);
                            ne0Var.setRoundRadius(gl.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = fg7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            jjaVar.p(M02);
                            ne0Var.g(M0, jjaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        ne0Var.setImageDrawable(null);
                        ne0Var.setAnimatedEmojiDrawable(new vl(13, bgc.t0, E.icon_emoji_id));
                    } else {
                        ne0Var.setAnimatedEmojiDrawable(null);
                        oq4 oq4Var = new oq4(E.icon_color);
                        v56 v56Var = new v56(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        v56Var.a(str);
                        v56Var.i = 1.8f;
                        co2 co2Var = new co2(oq4Var, v56Var, 0, 0);
                        co2Var.x = true;
                        ne0Var.setImageDrawable(co2Var);
                    }
                    if (M0 != null && M0.forum && !z) {
                        M = gl.M(16.0f);
                    } else {
                        M = gl.M(28.0f);
                    }
                    ne0Var.setRoundRadius(M);
                    rjaVar.d = dialog.id;
                    rjaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new kc9(-1, a.getCurrentActionBarHeight()));
        } else {
            rja rjaVar = new rja(context, this.h.H0);
            rjaVar.setLayoutParams(new kc9(-1, gl.M(100.0f)));
            view = rjaVar;
        }
        return new yc9(view);
    }
}
