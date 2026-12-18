package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class rva extends an9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final tva h;

    public rva(tva tvaVar, Context context) {
        this.h = tvaVar;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f != 1) {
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
    public final void t(co9 co9Var, int i) {
        boolean z;
        long j;
        int M;
        if (co9Var.f == 0) {
            dwa dwaVar = (dwa) co9Var.a;
            if (i == 1 && this.d) {
                dwaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                tva tvaVar = this.h;
                TLRPC.Dialog dialog = tvaVar.w2;
                if (E != null && tvaVar.O1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                vva vvaVar = dwaVar.b;
                int i2 = dwaVar.f;
                xf0 xf0Var = dwaVar.a;
                TextView textView = dwaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 != null) {
                        if (M0.monoforum) {
                            j = 0;
                            textView.setText(ep7.s1(i2).A1(gl3.n(E.from_id), false));
                        } else {
                            j = 0;
                            textView.setText(E.title);
                        }
                    } else {
                        j = 0;
                        textView.setText("");
                    }
                    if (dg2.p0(M0)) {
                        xf0Var.setAnimatedEmojiDrawable(null);
                        xf0Var.setImageDrawable(null);
                        long n = gl3.n(E.from_id);
                        if (gl3.D(n)) {
                            TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(n));
                            m7c.X(textView, j6c.d5, dwaVar.h);
                            vvaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(gz2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            xf0Var.g(X1, vvaVar);
                            xf0Var.setRoundRadius(cm.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = ep7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            vvaVar.p(M02);
                            xf0Var.g(M0, vvaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        xf0Var.setImageDrawable(null);
                        xf0Var.setAnimatedEmojiDrawable(new rm(13, ztc.w0, E.icon_emoji_id));
                    } else {
                        xf0Var.setAnimatedEmojiDrawable(null);
                        iw4 iw4Var = new iw4(E.icon_color);
                        oe6 oe6Var = new oe6(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        oe6Var.a(str);
                        oe6Var.i = 1.8f;
                        pq2 pq2Var = new pq2(iw4Var, oe6Var, 0, 0);
                        pq2Var.x = true;
                        xf0Var.setImageDrawable(pq2Var);
                    }
                    if (M0 != null && M0.forum && !z) {
                        M = cm.M(16.0f);
                    } else {
                        M = cm.M(28.0f);
                    }
                    xf0Var.setRoundRadius(M);
                    dwaVar.d = dialog.id;
                    dwaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new on9(-1, a.getCurrentActionBarHeight()));
        } else {
            dwa dwaVar = new dwa(context, this.h.K0);
            dwaVar.setLayoutParams(new on9(-1, cm.M(100.0f)));
            view = dwaVar;
        }
        return new co9(view);
    }
}
