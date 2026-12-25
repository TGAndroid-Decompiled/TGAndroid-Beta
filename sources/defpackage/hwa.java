package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class hwa extends tn9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final jwa h;

    public hwa(jwa jwaVar, Context context) {
        this.h = jwaVar;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f != 1) {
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
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        long j;
        int M;
        if (vo9Var.f == 0) {
            twa twaVar = (twa) vo9Var.a;
            if (i == 1 && this.d) {
                twaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                jwa jwaVar = this.h;
                TLRPC.Dialog dialog = jwaVar.w2;
                if (E != null && jwaVar.O1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                kwa kwaVar = twaVar.b;
                int i2 = twaVar.f;
                yg0 yg0Var = twaVar.a;
                TextView textView = twaVar.c;
                if (dialog != null) {
                    TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (O0 != null) {
                        if (O0.monoforum) {
                            j = 0;
                            textView.setText(cq7.w1(i2).E1(im3.n(E.from_id), false));
                        } else {
                            j = 0;
                            textView.setText(E.title);
                        }
                    } else {
                        j = 0;
                        textView.setText("");
                    }
                    if (fh2.p0(O0)) {
                        yg0Var.setAnimatedEmojiDrawable(null);
                        yg0Var.setImageDrawable(null);
                        long n = im3.n(E.from_id);
                        if (im3.D(n)) {
                            TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(n));
                            f8c.X(textView, d7c.d5, twaVar.h);
                            kwaVar.q(b2);
                            if (b2 != null) {
                                textView.setText(h03.m(0, b2.first_name, b2.last_name));
                            } else {
                                textView.setText("");
                            }
                            yg0Var.g(b2, kwaVar);
                            yg0Var.setRoundRadius(cn.M(28.0f));
                        } else {
                            TLRPC.Chat O02 = cq7.w1(i2).O0(Long.valueOf(n));
                            if (O02 != null) {
                                textView.setText(O02.title);
                            } else {
                                textView.setText("");
                            }
                            kwaVar.p(O02);
                            yg0Var.g(O0, kwaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        yg0Var.setImageDrawable(null);
                        yg0Var.setAnimatedEmojiDrawable(new rn(13, yuc.w0, E.icon_emoji_id));
                    } else {
                        yg0Var.setAnimatedEmojiDrawable(null);
                        kx4 kx4Var = new kx4(E.icon_color);
                        uf6 uf6Var = new uf6(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        uf6Var.a(str);
                        uf6Var.i = 1.8f;
                        qr2 qr2Var = new qr2(kx4Var, uf6Var, 0, 0);
                        qr2Var.x = true;
                        yg0Var.setImageDrawable(qr2Var);
                    }
                    if (O0 != null && O0.forum && !z) {
                        M = cn.M(16.0f);
                    } else {
                        M = cn.M(28.0f);
                    }
                    yg0Var.setRoundRadius(M);
                    twaVar.d = dialog.id;
                    twaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new ho9(-1, a.getCurrentActionBarHeight()));
        } else {
            twa twaVar = new twa(context, this.h.K0);
            twaVar.setLayoutParams(new ho9(-1, cn.M(100.0f)));
            view = twaVar;
        }
        return new vo9(view);
    }
}
