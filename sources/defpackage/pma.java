package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class pma extends jf9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final rma h;

    public pma(rma rmaVar, Context context) {
        this.h = rmaVar;
        this.c = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f != 1) {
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
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        long j;
        int M;
        if (kg9Var.f == 0) {
            bna bnaVar = (bna) kg9Var.a;
            if (i == 1 && this.d) {
                bnaVar.setAsNewBotForumTopic(this.e);
            } else if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                rma rmaVar = this.h;
                yxb yxbVar = rmaVar.w2;
                if (E != null && rmaVar.O1.h(E.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                sma smaVar = bnaVar.b;
                int i2 = bnaVar.f;
                cg0 cg0Var = bnaVar.a;
                TextView textView = bnaVar.c;
                if (yxbVar != null) {
                    tub O0 = gj7.w1(i2).O0(Long.valueOf(-yxbVar.id));
                    String str = "";
                    if (yxbVar.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (O0 != null) {
                        if (O0.monoforum) {
                            j = 0;
                            textView.setText(gj7.w1(i2).E1(fj3.n(E.from_id), false));
                        } else {
                            j = 0;
                            textView.setText(E.title);
                        }
                    } else {
                        j = 0;
                        textView.setText("");
                    }
                    if (pe2.p0(O0)) {
                        cg0Var.setAnimatedEmojiDrawable(null);
                        cg0Var.setImageDrawable(null);
                        long n = fj3.n(E.from_id);
                        if (fj3.D(n)) {
                            qzc b2 = gj7.w1(i2).b2(Long.valueOf(n));
                            cke.X(textView, aje.d5, bnaVar.h);
                            smaVar.p(b2);
                            if (b2 != null) {
                                textView.setText(hx2.m(0, b2.first_name, b2.last_name));
                            } else {
                                textView.setText("");
                            }
                            cg0Var.g(b2, smaVar);
                            cg0Var.setRoundRadius(nm.M(28.0f));
                        } else {
                            tub O02 = gj7.w1(i2).O0(Long.valueOf(n));
                            if (O02 != null) {
                                textView.setText(O02.title);
                            } else {
                                textView.setText("");
                            }
                            smaVar.o(O02);
                            cg0Var.g(O0, smaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        cg0Var.setImageDrawable(null);
                        cg0Var.setAnimatedEmojiDrawable(new cn(13, b6f.w0, E.icon_emoji_id));
                    } else {
                        cg0Var.setAnimatedEmojiDrawable(null);
                        ht4 ht4Var = new ht4(E.icon_color);
                        n96 n96Var = new n96(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        if (upperCase.length() >= 1) {
                            str = upperCase.substring(0, 1);
                        }
                        n96Var.a(str);
                        n96Var.i = 1.8f;
                        vo2 vo2Var = new vo2(ht4Var, n96Var, 0, 0);
                        vo2Var.x = true;
                        cg0Var.setImageDrawable(vo2Var);
                    }
                    if (O0 != null && O0.forum && !z) {
                        M = nm.M(16.0f);
                    } else {
                        M = nm.M(28.0f);
                    }
                    cg0Var.setRoundRadius(M);
                    bnaVar.d = yxbVar.id;
                    bnaVar.e = E.id;
                }
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i != 0 && i != 2) {
            view = new View(context);
            view.setLayoutParams(new wf9(-1, a.getCurrentActionBarHeight()));
        } else {
            bna bnaVar = new bna(context, this.h.K0);
            bnaVar.setLayoutParams(new wf9(-1, nm.M(100.0f)));
            view = bnaVar;
        }
        return new kg9(view);
    }
}
