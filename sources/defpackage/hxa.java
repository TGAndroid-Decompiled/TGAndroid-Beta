package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class hxa extends to9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final jxa h;

    public hxa(jxa jxaVar, Context context) {
        this.h = jxaVar;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f != 1) {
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
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        long j;
        int M;
        if (vp9Var.f == 0) {
            uxa uxaVar = (uxa) vp9Var.a;
            if (i == 1 && this.d) {
                uxaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                jxa jxaVar = this.h;
                TLRPC.Dialog dialog = jxaVar.w2;
                if (E != null && jxaVar.O1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                kxa kxaVar = uxaVar.b;
                int i2 = uxaVar.f;
                yg0 yg0Var = uxaVar.a;
                TextView textView = uxaVar.c;
                if (dialog != null) {
                    TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-dialog.id));
                    String str = "";
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (N0 != null) {
                        if (N0.monoforum) {
                            j = 0;
                            textView.setText(pq7.v1(i2).D1(km3.n(E.from_id), false));
                        } else {
                            j = 0;
                            textView.setText(E.title);
                        }
                    } else {
                        j = 0;
                        textView.setText("");
                    }
                    if (hh2.p0(N0)) {
                        yg0Var.setAnimatedEmojiDrawable(null);
                        yg0Var.setImageDrawable(null);
                        long n = km3.n(E.from_id);
                        if (km3.D(n)) {
                            TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(n));
                            n9c.X(textView, l8c.d5, uxaVar.h);
                            kxaVar.q(a2);
                            if (a2 != null) {
                                textView.setText(j03.m(0, a2.first_name, a2.last_name));
                            } else {
                                textView.setText("");
                            }
                            yg0Var.g(a2, kxaVar);
                            yg0Var.setRoundRadius(cn.M(28.0f));
                        } else {
                            TLRPC.Chat N02 = pq7.v1(i2).N0(Long.valueOf(n));
                            if (N02 != null) {
                                textView.setText(N02.title);
                            } else {
                                textView.setText("");
                            }
                            kxaVar.p(N02);
                            yg0Var.g(N0, kxaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        yg0Var.setImageDrawable(null);
                        yg0Var.setAnimatedEmojiDrawable(new rn(13, hwc.w0, E.icon_emoji_id));
                    } else {
                        yg0Var.setAnimatedEmojiDrawable(null);
                        mx4 mx4Var = new mx4(E.icon_color);
                        xf6 xf6Var = new xf6(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        xf6Var.a(str);
                        xf6Var.i = 1.8f;
                        sr2 sr2Var = new sr2(mx4Var, xf6Var, 0, 0);
                        sr2Var.x = true;
                        yg0Var.setImageDrawable(sr2Var);
                    }
                    if (N0 != null && N0.forum && !z) {
                        M = cn.M(16.0f);
                    } else {
                        M = cn.M(28.0f);
                    }
                    yg0Var.setRoundRadius(M);
                    uxaVar.d = dialog.id;
                    uxaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new hp9(-1, a.getCurrentActionBarHeight()));
        } else {
            uxa uxaVar = new uxa(context, this.h.K0);
            uxaVar.setLayoutParams(new hp9(-1, cn.M(100.0f)));
            view = uxaVar;
        }
        return new vp9(view);
    }
}
